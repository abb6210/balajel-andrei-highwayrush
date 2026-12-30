# Raport de verificare

Am rulat trei compilări curate cu Gradle 8.9, JDK 17 și Android SDK 35. Fiecare rulare a inclus clean, testDebugUnitTest și assembleDebug, urmate de verificarea semnăturii cu apksigner și citirea manifestului cu aapt. Bibliotecile au fost descărcate în cache printr-un depozit local temporar. Proiectul livrat folosește Google Maven și Maven Central.

| Rulare | Configurație | Compilare | JUnit | Semnătură |
| --- | --- | --- | --- | --- |
| 1 | Fără Firebase configurat | Reușită | 9/9 | Validă |
| 2 | JSON fictiv pentru verificarea generării resurselor | Reușită | 9/9 | Validă |
| 3 | Mod local, APK livrat | Reușită | 9/9 | Validă |

Cele 27 de execuții sunt repetări ale celor nouă teste distincte. La pasul 2 am confirmat prezența resursei google_app_id. Datele fictive au fost eliminate înainte de pasul 3. APK-ul este semnat pentru depanare. Verificatorul a emis avertismente pentru intrări META-INF ale bibliotecilor la verificarea de tip JAR, dar a validat semnătura APK.

Nu am rulat interfața pe telefon sau emulator, nu am testat persistența pe dispozitiv și nu am efectuat apeluri către un proiect Firebase real. Pașii pentru aceste probe sunt în README.

## Extrase din verificări

~~~
BUILD SUCCESSFUL in 14s
<testsuite name="ro.balajel.highwayrush.GameEngineTest" tests="9" skipped="0" failures="0" errors="0" timestamp="2026-12-30T11:17:24" time="0.05">
Verified using v2 scheme (APK Signature Scheme v2): true
launchable-activity: name='ro.balajel.highwayrush.MainActivity'  label='' icon=''
~~~

~~~
BUILD SUCCESSFUL in 5s
<testsuite name="ro.balajel.highwayrush.GameEngineTest" tests="9" skipped="0" failures="0" errors="0" timestamp="2026-12-30T11:17:31" time="0.027">
Verified using v2 scheme (APK Signature Scheme v2): true
launchable-activity: name='ro.balajel.highwayrush.MainActivity'  label='' icon=''
~~~

~~~
BUILD SUCCESSFUL in 3s
<testsuite name="ro.balajel.highwayrush.GameEngineTest" tests="9" skipped="0" failures="0" errors="0" timestamp="2026-12-30T11:17:35" time="0.031">
Verified using v2 scheme (APK Signature Scheme v2): true
launchable-activity: name='ro.balajel.highwayrush.MainActivity'  label='' icon=''
~~~
