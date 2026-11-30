# Szélerőművek Magyarországon – Java Spring Boot beadandó dokumentáció

> **Jelmagyarázat:** a `📷 KÉPERNYŐKÉP:` kezdetű sorok mutatják, hova és miről kell képernyőképet beszúrni.
> A `✏️ KITÖLTENDŐ:` sorokat a végleges PDF előtt ki kell tölteni. A PDF-fájl neve: `Név-NeptunKód.pdf`
> (pl. `ZabolaiCsaba-AO1DG3.pdf`), és **mindkét készítő beadja**.
>
> **Biztonság:** a jelszavakat csak a beadandó PDF-be írd be. Ezt a fájlt a repositoryban ne töltsd ki valódi jelszavakkal.

---

## 1. Címoldal és alapadatok

| Adat | Érték |
| --- | --- |
| Projekt címe | Szélerőművek Magyarországon |
| Készítők | Zabolai Csaba (AO1DG3), Mészáros Márton Bence (KUS0K8) |
| Tantárgy | Java alkalmazások – Gyakorlat – Beadandó |
| Weboldal URL | http://rivendell.nje.hu:9443/ao1dg3/ |
| GitHub URL | https://github.com/zabolaicsaba-lgtm/java-labor-beadando |
| Technológia | Java 25, Spring Boot 4.2.0, Spring Security, Spring Data JPA, Thymeleaf, MariaDB, Chart.js 4.5.1 |
| Szerver | Tomcat 11.0.7, Java 25 (Linux, rivendell.nje.hu) |

📷 **KÉPERNYŐKÉP:** a főoldal teljes képe böngészőben, látható címsorral (az URL-lel).

### Belépési adatok

> ✏️ **KITÖLTENDŐ (csak a PDF-ben):**

| Szolgáltatás | Felhasználónév | Jelszó |
| --- | --- | --- |
| FTP / SSH (WinSCP) – rivendell.nje.hu, 22-es port | `ao1dg3` | *(a saját Neptun-jelszó)* |
| MariaDB adatbázis | `ao1dg3` (adatbázis neve: `ao1dg3`) | *(az adatbázis-jelszó)* |
| Alkalmazás – ADMIN felhasználó | *(az admin felhasználónév)* | *(az admin jelszó)* |
| Alkalmazás – regisztrált látogató (teszt) | *(felhasználónév)* | *(jelszó)* |

---

## 2. Az alkalmazás bemutatása

A weboldal magyarországi szélerőművek (tornyok) adatait mutatja be megyék és települések szerint. Az oldal
Spring Boot szerveroldali alkalmazás, amely külső Tomcat szerveren, WAR-fájlként fut. Az adatok három
táblából származnak, a megjelenítés Thymeleaf sablonokkal történik.

### 2.1 Szerepkörök és menük

| Szerepkör | Látható menüpontok |
| --- | --- |
| Látogató (nem bejelentkezett) | Főoldal, Adatbázis, Kapcsolat, Diagram, REST, Bejelentkezés, Regisztráció |
| Regisztrált látogató (`USER`) | a fentiek (Login/Regisztráció helyett) + **Üzenetek** + Kijelentkezés |
| Adminisztrátor (`ADMIN`) | a regisztrált látogató menüi + **CRUD** |

📷 **KÉPERNYŐKÉP 1:** a menüsor **nem bejelentkezett** állapotban (Főoldal, Adatbázis, Kapcsolat, Diagram, REST, Bejelentkezés, Regisztráció).
📷 **KÉPERNYŐKÉP 2:** a menüsor **regisztrált USER** bejelentkezése után (megjelenik az Üzenetek és a Kijelentkezés).
📷 **KÉPERNYŐKÉP 3:** a menüsor **ADMIN** bejelentkezése után (megjelenik az Üzenetek, a CRUD és a Kijelentkezés).

---

## 3. Munkamegosztás

> ✏️ **KITÖLTENDŐ:** a tényleges Git-történet alapján írjátok be, ki melyik részt készítette.
> A feladat szerint **személyenként legalább 5 részcommit** szükséges, ezért ezt a Git-naplóból ellenőrizzétek
> (`git shortlog -sn`, illetve a GitHub *Insights → Contributors* oldala).

| Feladatrész | Készítette | Megjegyzés |
| --- | --- | --- |
| Adatbázis-import, JPA-entitások, repository-k | *(név)* | |
| Főoldal és reszponzív téma | *(név)* | |
| Adatbázis menü | *(név)* | |
| Kapcsolat űrlap + Üzenetek menü | *(név)* | |
| Autentikáció (regisztráció, belépés, kilépés) | *(név)* | |
| Diagram menü (Chart.js) | *(név)* | |
| CRUD menü (admin) | *(név)* | |
| REST API | *(név)* | |
| Linux-telepítés | *(név)* | |
| Dokumentáció | *(név)* | |

📷 **KÉPERNYŐKÉP:** a GitHub *Insights → Contributors* oldala, ahol látszik mindkét készítő.
📷 **KÉPERNYŐKÉP:** a GitHub *Commits* oldala (a commitok és a szerzők nevei).
📷 **KÉPERNYŐKÉP:** a GitHub Projects tábla (a projektmunka módszer bizonyítására), ha használtatok ilyet.

---

## 4. Választott megjelenés (reszponzív téma)

Az oldal a **HTML5 UP – Stellar** ingyenes, reszponzív sablonjára épül
(https://html5up.net/stellar, szerző: HTML5 UP, licenc: **CC BY 3.0**). A sablont magyar szélerőműves
tartalomra alakítottuk át. A szerzői megjelölés a sablon licencével együtt a projektben megtalálható.
A reszponzivitás miatt a menü kis képernyőn több sorba tör, nem rejtődik el.

- Eredeti stíluslapok: `src/main/resources/static/assets/css/main.css`
- Saját módosítások: `src/main/resources/static/css/style.css`
- Közös lábléc: `src/main/resources/templates/footer.html` (minden oldal alján a készítők neve és Neptun-kódja)

📷 **KÉPERNYŐKÉP:** a főoldal asztali nézetben.
📷 **KÉPERNYŐKÉP:** a főoldal mobil nézetben (böngésző fejlesztői eszközeivel, kb. 375 px széles nézet), látható a törő menüvel.
📷 **KÉPERNYŐKÉP:** egy oldal alja, ahol látszik a lábléc: *Zabolai Csaba (AO1DG3), Mészáros Márton Bence (KUS0K8)*.

---

## 5. Adatbázis

Az adatforrás a mellékelt, három táblából álló szélerőmű-adatbázis (`megye`, `helyszin`, `torony`).
A MariaDB adatbázis neve, felhasználója és jelszava a Linux-útmutató szerint a Neptun-kód (`ao1dg3`) volt,
ezért a jelszót érdemes volt módosítani.

| Tábla | Sorok száma | Leírás |
| --- | --- | --- |
| `megye` | 20 | megye azonosítója, neve, régiója |
| `helyszin` | 31 | település (helyszín), a megyére hivatkozik (`megyeid`) |
| `torony` | 44 | tornyok darabszáma, teljesítmény (kW), üzembe helyezés éve, helyszín (`helyszinid`) |
| `uzenet` | – | a kapcsolatűrlap üzenetei |
| `felhasznalo` | – | regisztrált felhasználók (BCrypt jelszóhash, szerepkör) |

Kapcsolatok: `torony.helyszinid → helyszin.id`, `helyszin.megyeid → megye.id`.

SQL-fájlok: `database/szeleromuvek.sql`, `database/uzenet.sql`, `database/felhasznalo.sql`.

Az importálás a szerveren:

```bash
mysql --default-character-set=utf8mb4 -u ao1dg3 -p ao1dg3 < ~/szeleromuvek.sql
mysql --default-character-set=utf8mb4 -u ao1dg3 -p ao1dg3 < ~/uzenet.sql
mysql --default-character-set=utf8mb4 -u ao1dg3 -p ao1dg3 < ~/felhasznalo.sql
```

Ellenőrzés után a táblák és a sorszámok: `megye` 20, `helyszin` 31, `torony` 44.

📷 **KÉPERNYŐKÉP:** az SSH-ablak a `SHOW TABLES;` eredményével és a három tábla sorszámaival (a jelszó ne látszódjon).
📷 **KÉPERNYŐKÉP (opcionális):** HeidiSQL / adatbázis-kezelő nézet, ahol látszik a táblák szerkezete.

Az entitások és repository-k az `org.example.javalaborbeadando` csomag alatt találhatók:
`megye.Megye` / `MegyeRepository`, `helyszin.Helyszin` / `HelyszinRepository`, `torony.Torony` / `ToronyRepository`,
`kapcsolat.Uzenet` / `UzenetRepository`, `felhasznalo.Felhasznalo` / `FelhasznaloRepository`.

---

## 6. Menüpontok megvalósítása

### 6.1 Főoldal (1 pont)

A kezdőoldal (`HomeController`, `index.html`) bemutatja az alkalmazást. A Stellar sablon fejléce,
szekciói és ikonjai adják a látványos megjelenést.

📷 **KÉPERNYŐKÉP:** a főoldal teteje (fejléc és menü).
📷 **KÉPERNYŐKÉP:** a főoldal további szekciói (bemutató szöveg, ikonok).

### 6.2 Adatbázis menü (2 pont)

Az `/adatbazis` oldal (`AdatbazisController`) mind a **három tábla** adatait megjeleníti: a tornyokat a hozzájuk
tartozó településsel, megyével és régióval. A lekérdezés a `ToronyRepository`-ban van, `@EntityGraph`
használatával, hogy a kapcsolódó adatok egy lekérdezéssel betöltődjenek.

📷 **KÉPERNYŐKÉP:** az Adatbázis oldal a táblázattal (torony, település, megye, régió oszlopok).
📷 **KÉPERNYŐKÉP:** az Adatbázis oldal alja, ha hosszabb a lista.

### 6.3 Kapcsolat menü (2 pont)

A `/kapcsolat` oldalon (`KapcsolatController`, `KapcsolatUrlap`) űrlappal lehet üzenetet küldeni. Az űrlap
**szerveroldali validációt** használ:

| Mező | Szabály |
| --- | --- |
| Név | kötelező, legfeljebb 100 karakter |
| E-mail | kötelező, érvényes formátum, legfeljebb 254 karakter |
| Üzenet | kötelező, legfeljebb 4000 karakter |

Az érvényes üzenet az `uzenet` táblába kerül (a küldés idejével). Az űrlap **nem küld e-mailt**,
és erről az oldal figyelmeztet; az üzenetet minden bejelentkezett felhasználó látja, névvel és e-mail-címmel.

📷 **KÉPERNYŐKÉP:** a Kapcsolat oldal az üres űrlappal.
📷 **KÉPERNYŐKÉP:** a Kapcsolat oldal hibás kitöltéssel (üres mező, hibás e-mail), látható a validációs hibaüzenettel.
📷 **KÉPERNYŐKÉP:** a sikeres küldés visszajelzése.
📷 **KÉPERNYŐKÉP:** az `uzenet` tábla tartalma az SSH-ablakban (`SELECT * FROM uzenet;`), bizonyítva az adatbázisba mentést.

### 6.4 Üzenetek menü (2 pont)

Az `/uzenetek` oldal (`UzenetekController`) táblázatban mutatja az elküldött üzeneteket **fordított időrendben**
(legfrissebb elöl), a küldés idejével. Csak bejelentkezett felhasználó (`USER` vagy `ADMIN`) látja.

📷 **KÉPERNYŐKÉP:** az Üzenetek oldal bejelentkezve, a legfrissebb üzenettel az elején.
📷 **KÉPERNYŐKÉP:** kijelentkezve az `/uzenetek` cím megnyitása, amely átirányít a bejelentkezésre.

### 6.5 Diagram menü (2 pont)

A `/diagram` oldal (`DiagramController`, `static/js/diagram.js`) a **Chart.js 4.5.1** könyvtárral
(helyben tárolva: `static/vendor/chartjs`) oszlopdiagramot rajzol. A megyei értékek a `torony.darab` mező összegei,
nem a sorok száma. A táblázat JavaScript nélkül is olvasható.

📷 **KÉPERNYŐKÉP:** a Diagram oldal az oszlopdiagrammal.
📷 **KÉPERNYŐKÉP:** a Diagram oldal alatti adattáblázat.

### 6.6 CRUD menü – csak ADMIN (3 pont)

Az `/admin` oldalak (`AdminToronyController`, `ToronySzolgaltatas`) a **torony** tábla rekordjait kezelik.

| Művelet | Útvonal |
| --- | --- |
| Lista (Read) | `GET /admin` |
| Létrehozás (Create) | `GET/POST /admin/uj` |
| Módosítás (Update) | `GET/POST /admin/{id}/szerkesztes` |
| Törlés (Delete) | `GET/POST /admin/{id}/torles` (külön megerősítő oldal) |

Az űrlap szerveroldali validációt használ (`ToronyAdatok`: darab, teljesítmény, kezdőév 1–9999, helyszín kötelező).
A szolgáltatás tranzakciós, a módosító kéréseket CSRF-védelem védi.

📷 **KÉPERNYŐKÉP:** a CRUD lista ADMIN bejelentkezéssel.
📷 **KÉPERNYŐKÉP:** az új rekord létrehozásának űrlapja, hibás adattal (validáció).
📷 **KÉPERNYŐKÉP:** sikeres létrehozás után a lista (az új sorral).
📷 **KÉPERNYŐKÉP:** a módosító űrlap.
📷 **KÉPERNYŐKÉP:** a törlés megerősítő oldala.
📷 **KÉPERNYŐKÉP:** `/admin` megnyitása nem-admin felhasználóval (tiltott / átirányítás).

---

## 7. Autentikáció (2 pont)

Az autentikáció az órai *Java-gyakorlatok-1.pdf* AUTENTIKÁCIÓ fejezetére épül, azt fejlesztettük tovább:

- `Felhasznalo` JPA-entitás és `FelhasznaloRepository` (`felhasznalo` tábla);
- `AdatbazisFelhasznaloService` – `UserDetailsService` megvalósítás;
- `SecurityConfig` – útvonalak és szerepkörök, bejelentkezés, kijelentkezés (POST), BCrypt jelszótárolás;
- `RegisztracioController`, `RegisztracioUrlap` – regisztráció validációval;
- `BelepesController` – bejelentkezési oldal.

A regisztráció kizárólag `USER` szerepkört ad. Az `ADMIN` jogot adatbázisban, kézzel adtuk meg:

```sql
UPDATE felhasznalo SET szerepkor = 'ADMIN' WHERE username = 'ADMIN_FELHASZNALONEV';
```

A jelszó 8–72 ASCII karakter, a felhasználónév 3–50 karakter (kisbetű, szám, pont, kötőjel, aláhúzás).
A jelszavak BCrypt hashként tárolódnak.

📷 **KÉPERNYŐKÉP:** a Regisztráció oldal (üres űrlap és egy hibaüzenet).
📷 **KÉPERNYŐKÉP:** a Bejelentkezés oldal.
📷 **KÉPERNYŐKÉP:** hibás belépés hibaüzenete.
📷 **KÉPERNYŐKÉP:** a `felhasznalo` tábla az SSH-ablakban: látszik a BCrypt hash (nem a jelszó) és a `szerepkor` (`SELECT username, szerepkor FROM felhasznalo;`).

> **Megjegyzés a HTTP-ről:** a szerver címe HTTP, ezért a jelszó nem titkosítva utazik. Éles jelszót ne használjatok.

---

## 8. REST API (2 pont)

A `ToronyApiController` nyilvános, csak olvasható végpontokat ad JSON válasszal (`ToronyValasz` DTO).

| Végpont | Leírás | Válasz |
| --- | --- | --- |
| `GET /api/tornyok` | az összes toronyrekord | `200` + JSON tömb |
| `GET /api/tornyok/{id}` | egy toronyrekord | `200` JSON; ha nincs ilyen: `404` |

A válasz mezői: `id`, `darab`, `teljesitmeny` (kW), `kezdev`, `helyszinId`, `helyszin`, `megyeId`, `megye`, `regio`.
Példa:

```json
{"id":1,"darab":1,"teljesitmeny":250,"kezdev":2000,"helyszinId":1,"helyszin":"Várpalota","megyeId":14, ...}
```

📷 **KÉPERNYŐKÉP:** a REST menü oldala (`/rest`).

### 8.1 Tesztelés cURL-lel

> ✏️ **KITÖLTENDŐ / KIEGÉSZÍTENDŐ:** futtassátok a parancsokat a saját gépen vagy a szerveren, és illesszétek be a képernyőképeket.

```bash
curl -i http://rivendell.nje.hu:9443/ao1dg3/api/tornyok
curl -i http://rivendell.nje.hu:9443/ao1dg3/api/tornyok/1
curl -i http://rivendell.nje.hu:9443/ao1dg3/api/tornyok/999999
```

📷 **KÉPERNYŐKÉP (cURL 1):** `GET /api/tornyok` – `HTTP/1.1 200`, JSON tömb.
📷 **KÉPERNYŐKÉP (cURL 2):** `GET /api/tornyok/1` – `HTTP/1.1 200`, egy rekord.
📷 **KÉPERNYŐKÉP (cURL 3):** `GET /api/tornyok/999999` – `HTTP/1.1 404`.

> ✏️ **KIEGÉSZÍTENDŐ:** a parancsok kimenetének rövid magyarázata (státuszkód, `Content-Type: application/json`).

### 8.2 Tesztelés Postmannel

> ✏️ **KITÖLTENDŐ / KIEGÉSZÍTENDŐ:** a három GET kérést hozzátok létre a Postmanben.

| Kérés | URL | Várt eredmény |
| --- | --- | --- |
| GET összes | `http://rivendell.nje.hu:9443/ao1dg3/api/tornyok` | `200 OK`, JSON tömb |
| GET egy | `http://rivendell.nje.hu:9443/ao1dg3/api/tornyok/1` | `200 OK`, egy JSON objektum |
| GET hibás | `http://rivendell.nje.hu:9443/ao1dg3/api/tornyok/999999` | `404 Not Found` |

📷 **KÉPERNYŐKÉP (Postman 1):** az összes rekord lekérése – látszik az URL, a `200 OK` státusz és a JSON törzs.
📷 **KÉPERNYŐKÉP (Postman 2):** egy rekord lekérése.
📷 **KÉPERNYŐKÉP (Postman 3):** nem létező azonosító (`404`).

---

## 9. Telepítés Linux szerverre (3 pont)

A szerver: `rivendell.nje.hu`; a Tomcat a **9443-as** porton fut (a rendszergazda csak a 22-es és 9443-as portot engedélyezte).
Ellenőrzött környezet: Java **25.0.5**, Tomcat **11.0.7**, MariaDB 11.8.

### 9.1 A WAR előkészítése

A `pom.xml`-ben `packaging=war`, a `spring-boot-starter-tomcat` `provided` hatókörű, és a `ServletInitializer` osztály
indítja az alkalmazást külső Tomcatben. A fájlnév a `war.name` paraméterrel adható meg:

```powershell
.\mvnw.cmd package "-Dwar.name=ao1dg3" -DskipTests
```

A kimenet: `target\ao1dg3.war`.

Az adatbázis-hozzáférés a gitből kizárt `application-szerver.properties` fájlban van, amely a WAR-ba épül
(a jelszó nem kerül a repositoryba). A fájl a `mysql` profilt aktiválja, és MariaDB-dialektust ad meg.

📷 **KÉPERNYŐKÉP:** a sikeres Maven `package` kimenete (`BUILD SUCCESS`), vagy a `target` mappa az `ao1dg3.war` fájllal.

### 9.2 Feltöltés és indítás

```powershell
scp .\target\ao1dg3.war ao1dg3@rivendell.nje.hu:~/
```

```bash
cp ~/ao1dg3.war /opt/tomcat/webapps/ao1dg3.war
```

A Tomcat a WAR-t automatikusan kicsomagolja és elindítja.

📷 **KÉPERNYŐKÉP:** a WinSCP vagy `scp` ablak a feltöltött WAR-ral.
📷 **KÉPERNYŐKÉP:** a `ls -l /opt/tomcat/webapps` eredménye (látszik az `ao1dg3.war` és az `ao1dg3` könyvtár).
📷 **KÉPERNYŐKÉP:** a Tomcat Manager `/manager/text/list` kimenete, ahol az `/ao1dg3` **running** állapotban van (a böngésző jelszót kérhet; azt ne mutasd).
📷 **KÉPERNYŐKÉP:** az élő oldal a böngészőben: `http://rivendell.nje.hu:9443/ao1dg3/`.

### 9.3 Hibaelhárítás

Az első próbálkozásoknál az alkalmazás indulása hibás volt:

1. A `mysql` profil nem volt aktív, ezért az adatbázisoldalak `503` választ adtak. Megoldás: a profilt az
   `application-szerver.properties` fájlban aktiváltuk.
2. A Hibernate nem tudta meghatározni az adatbázis típusát. Megoldás: a `MariaDBDialect` explicit megadása.

A hibákat a `/opt/tomcat/logs/catalina.out` fájlban kerestük az alkalmazás neve alapján.

📷 **KÉPERNYŐKÉP (opcionális):** részlet a Tomcat naplóból (jelszó nélkül).

---

## 10. GitHub használat (2 + 2 pont)

- Nyilvános repository: https://github.com/zabolaicsaba-lgtm/java-labor-beadando
- A munkát részekre bontott commitokban töltöttük fel; a commitok magyar nyelvű, leíró üzenetekkel készültek.
- A projektmunka módszert a GitHub Projects / Issues felületén lehet bemutatni.

> ✏️ **KITÖLTENDŐ:** személyenként a commitok száma és a főbb commitok (legalább 5 személyenként).

| Készítő | Commitok száma | Példák |
| --- | --- | --- |
| Zabolai Csaba | *(szám)* | *(commitüzenetek)* |
| Mészáros Márton Bence | *(szám)* | *(commitüzenetek)* |

📷 **KÉPERNYŐKÉP:** a repository főoldala (nyilvános, látszik a fájlstruktúra).
📷 **KÉPERNYŐKÉP:** a commit-lista mindkét szerzővel.
📷 **KÉPERNYŐKÉP:** a Projects tábla vagy az Issues lista a feladatok megosztásával.

---

## 11. Összefoglalás

| Követelmény | Megvalósítás | Hol látható |
| --- | --- | --- |
| Spring Boot, külső Tomcat | `ao1dg3.war`, Tomcat 11.0.7 | 9. fejezet |
| Reszponzív téma (2 p) | HTML5 UP Stellar | 4. fejezet |
| Készítők a láblécben | `footer.html` | 4. fejezet |
| Autentikáció (2 p) | Spring Security, 3 szerepkör | 7. fejezet |
| Főoldal (1 p) | `index.html` | 6.1 |
| Adatbázis menü, 3 tábla (2 p) | `AdatbazisController` | 6.2 |
| Kapcsolat űrlap, validáció, mentés (2 p) | `KapcsolatController` | 6.3 |
| Üzenetek, fordított időrend (2 p) | `UzenetekController` | 6.4 |
| Diagram, Chart.js (2 p) | `DiagramController`, `diagram.js` | 6.5 |
| CRUD, csak ADMIN (3 p) | `AdminToronyController` | 6.6 |
| REST, cURL, Postman (2 p) | `ToronyApiController` | 8. fejezet |
| Linux-tárhely (3 p) | rivendell.nje.hu:9443 | 9. fejezet |
| GitHub (2 p), projektmunka (2 p) | nyilvános repository | 3. és 10. fejezet |

## 12. Hivatkozások

- HTML5 UP – Stellar: https://html5up.net/stellar (CC BY 3.0)
- Chart.js: https://www.chartjs.org/ (MIT licenc)
- Spring Boot: https://spring.io/projects/spring-boot
- Gyakorlati anyagok: *Java-gyakorlatok-1.pdf*, *Linux használat a Java-Gyakorlat Beadandóhoz.docx*
