# Highway Rush · Curse pe 3 benzi

Proiect individual, Sisteme de Operare — Android, jocul 5. Java 17, Android Views și Canvas. Pachetul este `ro.balajel.highwayrush`.

## Pornire

1. Extrage arhiva. În Android Studio, alege File → Open și selectează folderul HighwayRush care conține settings.gradle.
2. Selectează JDK 17 pentru Gradle, instalează SDK Platform 35 și Build Tools 34.0.0. Lasă sincronizarea să se termine. Prima compilare necesită internet pentru biblioteci.
3. Pornește un emulator Android API 23 sau mai nou ori conectează un dispozitiv Android. Selectează app și apasă Run. Firebase este opțional la compilare.
4. În terminalul Windows, din rădăcina proiectului, rulează `.\gradlew.bat clean testDebugUnitTest assembleDebug`. Pe Linux sau macOS folosește `./gradlew clean testDebugUnitTest assembleDebug`.

APK-ul rezultat se găsește în `app/build/outputs/apk/debug/app-debug.apk`. Raportul JUnit este în `app/build/reports/tests/testDebugUnitTest/index.html`.

## Cum se joacă

Apasă Viteză pentru a alege Relaxat (430 ms/pas), Normal (330 ms) sau Rapid (230 ms). Start pornește cursa. Mașina ta verde ocupă celula centrală a ultimului rând. Stânga și Dreapta mută mașina cu o singură bandă. Adversarii apar aleatoriu pe primul rând la fiecare patru pași. Primești un punct când un adversar iese de pe tablă. La suprapunere pierzi imediat, inclusiv atunci când schimbi banda. Restart reface pozițiile și viteza inițială și șterge scorul și monedele rundei. Meniu abandonează o cursă activă fără să o treacă în istoric.

### Cele două variații

- La fiecare zece mașini evitate, intervalul dintre pași scade cu aproximativ 6%, până la limita de 85 ms.
- Monedele apar la fiecare opt pași, pe o bandă liberă. Sunt contorizate separat, inclusiv în istoric. Scorul oficial rămâne numărul de mașini evitate.

## Cerințe și verificări

Coloana din dreapta descrie pașii de verificare reproductibili. Rezultatele efectiv obținute sunt în VERIFICARE.md.

| Lab | Implementare | Verificare |
| --- | --- | --- |
| 2 | MainActivity, InstructionsActivity și GameActivity folosesc Intent și finish() prin Page. | Deschide instrucțiunile, revino, pornește cursa, revino la meniu. |
| 3 | BoardView desenează prin Canvas cele trei benzi și obiectele din GameState. | Verifică mașina verde jos și primul adversar sus. |
| 4 | GameActivity folosește Handler, update(), invalidate(), onPause și onResume. | Apasă repetat la ambele margini. Treci de trei ori prin Home și revino. Intervalul nu trebuie să se reducă la revenire. |
| 5 | GameEngine verifică pozițiile după deplasarea traficului și a jucătorului. | Evită o mașină, apoi intră în alta. Verifică scorul, mesajul și resetarea prin Restart. Testele acoperă ambele tipuri de impact. |
| 6 | SharedPreferences păstrează recordul și viteza. | Alege Rapid, termină o cursă cu puncte, închide și redeschide aplicația. Compară cu Relaxat. |
| 7 | History salvează data, scorul și monedele prin Room, pe un executor separat. RoundAdapter afișează RecyclerView. | Încheie două curse, inclusiv una cu zero puncte. Verifică ordinea descrescătoare și absența duplicatelor după revenire. |
| 8 | GameEngine nu depinde de Android. HistoryFragment se află în HistoryActivity. | Rulează testele JVM și redeschide istoricul după rotirea ecranului. |
| 9 | GameEngineTest conține nouă teste JUnit 4. | Rulează testDebugUnitTest. Sunt incluse 1.000 de scenarii cu intrări aleatorii reproductibile și o simulare de 10.000 de pași. |
| 10 | Discuție de performanță. | Testul longRun verifică limitele colecțiilor active. |
| 11 | Online și RankingActivity folosesc Firebase Authentication și Cloud Firestore. | Configurează serviciul conform secțiunii următoare. Compară două instalări, apoi joacă în modul avion. |
| 12–13 | Demonstrații fără cerințe suplimentare. | Nu se adaugă funcții. |

## Activarea clasamentului pentru laboratorul 11

1. În Firebase Console creează un proiect dedicat sau folosește proiectul tău de laborator. Adaugă aplicația Android cu numele exact `ro.balajel.highwayrush`.
2. Descarcă google-services.json și pune-l în `app/google-services.json`. Fișierul este ignorat de Git. Scriptul app/build.gradle extrage resursele necesare la compilare.
3. În Authentication → Sign-in method activează Anonymous. Creează baza Cloud Firestore (default). În Rules publică regulile din firestore.rules pentru baza dedicată jocului. Dacă baza este partajată, integrează doar secțiunea scores fără a șterge alte reguli.
4. Sincronizează Gradle, reconstruiește aplicația și ruleaz-o. După o rundă terminată se salvează recordul în scores/{uid}. Deschiderea clasamentului reîncearcă sincronizarea recordului local. Fără configurare apare mesajul Mod local.
5. Pe două dispozitive, verifică în consolă două identități anonime și câte un document per utilizator. Confirmă că un scor inferior nu înlocuiește recordul. Verifică ordinea descrescătoare, apoi termină o rundă offline, reconectează-te și deschide clasamentul.

Regulile limitează scrierile la propriul document și acceptă numai scoruri întregi nenegative, crescătoare. Jocul calculează scorul local, deci clasamentul nu oferă protecție împotriva unui client modificat. Dezinstalarea poate schimba identitatea anonimă.

## Predare

Verifică disponibilitatea în tabelul comun și trece alegerea acolo (maximum patru studenți pe joc). Păstrează repository-ul Snake separat. Arhiva include folderul ascuns .git cu etapele generate pentru lab-02 până la lab-11. Verifică-le cu `git log --oneline --decorate`. Dacă programul de extragere a omis .git, poți recupera istoricul din copia bundle livrată separat în arhivă.

Creează un repository GitHub privat gol, de exemplu `balajel-andrei-highwayrush`. Adaptează numele după tabelul facultății. Din folderul proiectului rulează comenzile după ce înlocuiești CONT cu utilizatorul tău GitHub.

```bash
git remote add origin https://github.com/CONT/balajel-andrei-highwayrush.git
git push -u origin main
git push origin --tags
```

Adaugă colaboratorul `alexandra-luca-professor`. Pregătește demonstrația pentru săptămâna 14. Pentru a demonstra schimbarea vitezei, arată metoda delay() și testul speedThreshold, apoi explică de ce monedele nu modifică recordul.
