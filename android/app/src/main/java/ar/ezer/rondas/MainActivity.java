package ar.ezer.rondas;

import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        registerPlugin(CredentialOCRPlugin.class);
        super.onCreate(savedInstanceState);
    }
}
