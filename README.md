# EZER Rondas

Aplicación móvil para registrar y supervisar rondas de seguridad privada. Conserva la identidad visual EZER y está preparada para ejecutarse como PWA o como APK Android.

## Estado actual: prototipo de demostración

La versión Android y el OCR nativo ya están integrados en la rama principal `main`. La aplicación todavía **no está lista para operar en una planta real**: los datos se guardan en el almacenamiento local del teléfono (`localStorage`) y no existe un servidor compartido.

### Lectura de credenciales (OCR)

- **Android:** Google ML Kit Text Recognition procesa la fotografía directamente en el teléfono. No necesita descargar Tesseract en el primer uso ni enviar la imagen a un servicio externo.
- **PWA/navegador:** conserva Tesseract como alternativa web.
- El flujo se redujo a una acción principal: fotografiar la credencial, revisar los datos detectados y confirmar.
- Una credencial que no figure en el listado de prueba no se autoriza automáticamente: se deriva al ingreso alternativo. El OCR lee texto; no sustituye la autenticación.
- La precisión debe validarse con credenciales DPGSP reales, diferentes teléfonos, iluminación y desgaste antes de habilitar el uso operativo.

### Funciones incluidas en el prototipo

- Perfiles: Vigilador, Supervisor, Referente y GEO/Monitoreo.
- Lectura de QR de puntos, recorrido secuencial o aleatorio y tiempos mínimos configurables.
- Registro local de GPS, novedades, evidencia fotográfica y reportes de turno.
- Alertas locales de demora, credenciales y novedades.
- Acceso SOS y llamadas; la radio PTT es solamente una simulación local, no transmite audio entre teléfonos.
- PWA instalable con caché para uso sin conexión después de la primera carga.

Los usuarios y contraseñas que aparecen en la pantalla de pruebas son ficticios. No se deben incorporar DNI, contraseñas ni datos personales reales al código público.

## Qué falta antes de producción

1. Firebase Authentication y Firestore para autenticar personas y guardar datos en un backend compartido.
2. Autorización del dispositivo en servidor y cumplimiento efectivo de la regla de un solo teléfono para Supervisor y Referente.
3. Sincronización y funcionamiento offline con cola de envío, resolución de conflictos y protección de datos.
4. Almacenamiento de fotos en Google Drive o un servicio equivalente, con permisos y retención definidos.
5. Envío real de alertas e informes a Supervisor, Referentes y GEO/Monitoreo (correo/WhatsApp).
6. Carga y validación de los puntos QR y coordenadas GPS de cada objetivo.
7. Pruebas de campo y auditoría de seguridad antes de utilizar datos o credenciales reales.

## Objetivos de prueba

- ACSA La Plata: pendiente de configuración.
- Conteplat: 7 puntos previstos.
- ACSA Pacheco: recorrido de puestos 1 → 2 → 3.
- Cimepro: recorrido de puestos 4 → 1 → 2 → 3.

## Generar la APK Android

Requisitos: Node.js 22+, JDK 21 y Android SDK API 36. La aplicación Android requiere API 24 o superior. Capacitor 8 usa JDK 21.

```bash
npm ci
npm run build:apk
```

El APK de depuración se genera en `android/app/build/outputs/apk/debug/app-debug.apk`. También se publica como artefacto `ezer-rondas-debug-apk` en la ejecución correcta del workflow **Build Android APK** de GitHub Actions.

La APK se identifica como **EZER Rondas Control**. Android solicita permisos de cámara y ubicación cuando se utilizan esas funciones. Las llamadas SOS abren el marcador para que el usuario confirme la llamada.
