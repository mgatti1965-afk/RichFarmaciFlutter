APP "RICHFARMACI" - RIEPILOGO TECNICO
=====================================

1. VERSIONI / PIATTAFORME
-------------------------
- Android: SVILUPPATA E CONCLUSA (APK release pronti).
- Web: SVILUPPATA E PUBBLICATA (build locale pronta + deploy automatico su GitHub Pages).
  Workflow: C:\dev\RichFarmaci\.github\workflows\deploy-web.yml
- iOS: CONFIGURATA E COMPILATA SU CI (simulatore senza firma, per Appetize.io).
  Cartella: C:\dev\RichFarmaci\ios\
  Workflow: C:\dev\RichFarmaci\.github\workflows\ios.yml
- Desktop (Windows / macOS / Linux): NON presenti / non sviluppate.

Versione app attuale: 0.1.0+1 (in C:\dev\RichFarmaci\pubspec.yaml)
ID pacchetto Android: com.aistudio.richfarmaci
Nome visualizzato: RichFarmaci


2. COMANDI DA TERMINALE (dalla cartella C:\dev\RichFarmaci)
-----------------------------------------------------------
- Scaricare/aggiornare dipendenze:
  flutter pub get

- Generare codice database Drift (se si modificano tabelle):
  dart run build_runner build --delete-conflicting-outputs

- Controllo codice:
  flutter analyze

- Eseguire i test:
  flutter test

- Avviare in debug su dispositivo/emulatore collegato:
  flutter run

- Compilare APK release unico (universale):
  flutter build apk --release

- Compilare APK release separati per architettura (più leggeri):
  flutter build apk --release --split-per-abi

- Compilare versione Web (per GitHub Pages /RichFarmaciFlutter/):
  flutter build web --release --base-href "/RichFarmaciFlutter/" --no-web-resources-cdn

- Compilare iOS per simulatore (solo su macOS o tramite workflow GitHub):
  flutter build ios --simulator --no-codesign

- Pulire la build (se ci sono problemi):
  flutter clean


3. DOVE TROVARE I FILE COMPILATI
--------------------------------
- Android (cartella):
  C:\dev\RichFarmaci\build\app\outputs\flutter-apk\
  Grazie a uno script in C:\dev\RichFarmaci\android\app\build.gradle.kts, dopo la
  compilazione gli APK vengono copiati e rinominati in automatico:
  - RichFarmaci-release.apk          (universale, ~62 MB)
  - RichFarmaci-arm64-release.apk    (telefoni Android moderni, ~22 MB)
  - RichFarmaci-armeabi-release.apk  (telefoni Android meno recenti, ~20 MB)
  - RichFarmaci-x86_64-release.apk   (emulatori / x86_64, ~23 MB)

- Web (cartella):
  C:\dev\RichFarmaci\build\web\

- iOS (archivio simulatore per Appetize):
  C:\dev\RichFarmaci\Runner.zip


4. ALTRE INFORMAZIONI PRATICHE
------------------------------
- Tecnologia: Flutter / Dart (SDK ^3.13.5, Java 17, Riverpod, Drift).
- Firma release Android: al momento l'APK release è firmato con la chiave di debug.
  Va bene per installazione diretta sul telefono, NON ancora per Google Play.
- Permessi Android usati:
  - POST_NOTIFICATIONS, VIBRATE, RECEIVE_BOOT_COMPLETED, SCHEDULE_EXACT_ALARM (promemoria)
  - READ_CONTACTS (importare dati medico dalla rubrica)
  - Invio richieste tramite WhatsApp, SMS ed email.
- Salvataggio dati: database locale Drift/SQLite + SharedPreferences (nessun server/cloud).
  Esportazione/condivisione tramite file_picker e share_plus.
- Istruzioni e documentazione:
  - C:\dev\RichFarmaci\docs\istruzioni_installazione_android.txt
  - C:\dev\RichFarmaci\docs\istruzioni_installazione_web.txt
  - C:\dev\RichFarmaci\assets\manuale_utente.md
