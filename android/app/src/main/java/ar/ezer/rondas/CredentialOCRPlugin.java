package ar.ezer.rondas;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;

@CapacitorPlugin(name = "CredentialOCR")
public class CredentialOCRPlugin extends Plugin {
    @PluginMethod
    public void recognize(PluginCall call) {
        String encoded = call.getString("image");
        if (encoded == null || encoded.isEmpty()) {
            call.reject("No se recibió la imagen de la credencial.");
            return;
        }
        Bitmap bitmap = null;
        try {
            byte[] bytes = Base64.decode(encoded, Base64.DEFAULT);
            bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
            if (bitmap == null) {
                call.reject("No se pudo abrir la imagen.");
                return;
            }
            Bitmap source = bitmap;
            InputImage image = InputImage.fromBitmap(source, 0);
            com.google.mlkit.vision.text.TextRecognizer recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);
            recognizer.process(image)
                .addOnSuccessListener(result -> {
                    JSObject response = new JSObject();
                    response.put("text", result.getText());
                    call.resolve(response);
                    source.recycle();
                    recognizer.close();
                })
                .addOnFailureListener(error -> {
                    source.recycle();
                    recognizer.close();
                    call.reject("Falló la lectura de texto: " + error.getMessage(), error);
                });
        } catch (Exception error) {
            if (bitmap != null && !bitmap.isRecycled()) bitmap.recycle();
            call.reject("No se pudo procesar la credencial: " + error.getMessage(), error);
        }
    }
}
