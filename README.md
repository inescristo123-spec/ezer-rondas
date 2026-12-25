# EZER Rondas

## Estado real del proyecto

- La rama de trabajo es `glowing-fiesta`; la rama predeterminada `main` todavía no contiene esta versión Android.
- La APK Android se construye mediante GitHub Actions. La versión con OCR nativo está en validación de compilación.
- En Android, la lectura de credenciales usa Google ML Kit en el propio teléfono; no necesita descargar Tesseract al primer uso. La PWA conserva Tesseract como alternativa web.
- El OCR extrae texto, pero no autentica por sí solo. La persona debe revisar los datos antes de confirmar.
- **No está listo para operación real:** los datos siguen guardándose en `localStorage`; no hay autenticación Firebase/Firestore, autorización real de dispositivos, sincronización entre teléfonos ni envío de informes/archivos a Drive. Los accesos incluidos son de demostración y no deben usarse como credenciales reales.

## Generar la APK Android

Requisitos: Node.js 20+, JDK 21 y Android SDK API 34.

```bash
npm install
npm run build:apk
```

El APK de prueba se genera en `android/app/build/outputs/apk/debug/app-debug.apk`.
También se puede descargar desde **Actions** en GitHub: ejecutar **Build Android APK** y descargar el artefacto `ezer-rondas-debug-apk` cuando finalice.
La APK usa el logo EZER y se identifica como **EZER Rondas Control**.

Android solicita acceso a la ubicación y a la cámara cuando se usan esas funciones. Las llamadas SOS abren el marcador para que el usuario confirme la llamada; no requieren permiso para llamar directamente.
GEO/Monitoreo, Referente y Supervisor disponen de una interfaz de radio PTT en modo de prueba por objetivo. Mantener pulsado solo simula la transmisión en ese teléfono; todavía no se graba ni se transmite audio entre dispositivos.

Aplicación PWA de gestión, control y supervisión de rondas del personal de seguridad privada (**EZER Seguridad Privada** · base **Albano Cozzuol**). Proyecto independiente.

## Estado actual

- **Etapa 1:** Prototipo web móvil / PWA y pantallas de operación implementadas en modo local de prueba.
- **Etapa 2:** Empaquetado Android y flujo de compilación de APK implementados; OCR nativo ML Kit en validación.
- **Etapa 3 (pendiente y necesaria para producción):** Firebase / Firestore, autenticación real, dispositivo único autorizado para Supervisor/Referente, sincronización en la nube y Google Drive para imágenes.

## Objetivos configurados

1. `ACSA La Plata` (0 puntos iniciales, pendiente de carga/configuración)
2. `Conteplat` — Parque Industrial La Plata (7 puntos, puestos `1` y `2`)
3. `ACSA Pacheco` (27 puntos base, puestos `1 → 2 → 3 → 1`)
4. `Cimepro` (21 puntos base, puestos `4 → 1 → 2 → 3 → 4`, puesto principal `4`)

**Base GEO/Monitoreo:** `Albano Cozzuol`.

## Cambios recientes (`feat/dpgsp-registry-alerts`)

- **Credencial DPGSP (Provincia de Buenos Aires):**
  - Verificación visual (colores/zonas celeste, rojo y azul + fondo claro) y lectura de texto (`DPGSP`, `BUENOS AIRES`, `DNI`, número rojo y fecha de vencimiento azul).
  - En la pantalla de confirmación del Vigilador quedan visibles **únicamente nombre completo y número de credencial**.
  - Si la imagen no coincide con el formato DPGSP (ej. papel escrito, DNI u otra tarjeta), se deriva al ingreso por usuario y contraseña **adjuntando automáticamente la imagen capturada** en la alerta para **GEO/Monitoreo, Referente de la planta y Supervisor**.
- **Registro oculto de credenciales (`db.credentials`):**
  - Guarda Apellido, Nombres, DNI, número de credencial, fecha de vencimiento, objetivo y legajo.
  - **GEO/Monitoreo** puede editar datos, fecha de vencimiento y legajo.
  - **Referente** (filtrado a sus plantas) y **Supervisor** ven el perfil completo en modo solo lectura.
  - **Vigilador** no tiene acceso al registro ni recibe avisos de vencimiento.
- **Alertas de ingreso y vencimiento:**
  - Las alertas de **credencial vencida** (por nombre y fecha de detección), **ingreso sin credencial / deteriorada / ilegible** y **credencial fuera de formato DPGSP (con imagen)** se muestran a **GEO/Monitoreo, Referente de la planta y Supervisor** (no al Vigilador).
  - Persistencia real de fechas de vencimiento en `localStorage` (ya no se pierden al recargar).
  - `archivo()` ahora respeta los objetivos asignados al Referente.
- **Base GEO/Monitoreo:** actualizada a `Albano Cozzuol` con migración compatible de datos previos (`Albano Cozzuol La Plata`).
- **Correcciones y funciones adicionales:**
  - Corrección del modo de **orden aleatorio** en ingreso manual de número, justificación y pantalla de evidencia.
  - Soporte opcional para guardar coordenadas GPS de referencia por punto y calcular distancia real (5–8 m) con fórmula Haversine cuando existan coordenadas cargadas.
  - Soporte opcional de **audio breve** (máx. 30 s, `MediaRecorder` nativo) en novedades y justificación de puntos.
  - Registro automático de **desconexión y reconexión** (`offline`/`online`) dentro del turno y del informe de servicio.
  - Actualización de versión de caché del service worker (`ezer-cloud-v02`).
  - Se conservaron el logo original, la paleta de colores, la tipografía y todas las funciones existentes.