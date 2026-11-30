# Közös munka: tesztelési jegyzőkönyv

Ez a fájl Mészáros Márton Bence önálló dokumentációs és tesztelési munkájához
készült. A forráskódot nem kell módosítani. Az alábbi öt részt **egyenként**
töltsd ki a saját megfigyeléseiddel, és minden ténylegesen elvégzett rész után
készíts egy commitot a megadott üzenettel.

Ne töröld és illeszd vissza változatlanul a már meglévő szöveget azért, hogy
commit keletkezzen: a commitok valós hozzájárulásokat dokumentáljanak. Az
eredményeket ne állítsd sikeresnek, ha nem próbáltad ki őket.

## Előkészület

A saját gépeden, a projekt könyvtárában ellenőrizd a Git-identitásodat:

```powershell
git config --get user.name
git config --get user.email
git status --short
```

Ha nem a saját neved és GitHub-fiókodhoz kapcsolt e-mail-címed szerepel, állítsd
be őket **ebben a repositoryban**:

```powershell
git config --local user.name "Mészáros Márton Bence"
git config --local user.email "SAJAT_GITHUB_EMAIL"
```

Az e-mail-címet cseréld a saját GitHub-fiókodnál használt címre. Minden rész
végén kizárólag ezt a fájlt add hozzá a commithoz:

```powershell
git add dokumentacio\kozos-teszteles.md
git commit -m "IDE_AZ_ADOTT_RESZ_COMMITUZENETE"
```

A parancsban cseréld ki az üzenetet az adott rész alatt megadottra. A commit
előtt a `git diff --cached` paranccsal ellenőrizd, mi kerül bele. Ne adj hozzá
jelszót, tokent, személyes üzenetet vagy szerverkonfigurációt. A változtatásokat
csak a saját fiókodból, az egyeztetett GitHub-repositoryba töltsd fel.

## 1. A nyilvános oldalak áttekintése

Nyisd meg a főoldalt, az Adatbázis és a Diagram oldalt. Írd le a látottakat,
valamint hogy minden oldal betöltődött-e. Próbáld ki a mobil nézetet is, és
jegyezd fel, mi történt a navigációval.

**Eredmények – ide írd a saját megfigyeléseidet:**

<!-- KITÖLTENDŐ -->

**Commitüzenet:** `Nyilvános oldalak tesztelésének dokumentálása`

## 2. Kapcsolatűrlap és üzenetek

Próbáld ki az űrlap hibás kitöltését, majd küldj egy felismerhető tesztüzenetet.
Biztonságos HTTPS-elérés esetén bejelentkezve ellenőrizd, hogy megjelenik-e az
Üzenetek oldalon. Jegyezd fel a validáció és az üzenetlista eredményét. Ne írj
be valódi személyes adatot; ha nincs biztonságos HTTPS, a bejelentkezéses
lépést hagyd ki és ezt is rögzítsd.

**Eredmények – ide írd a saját megfigyeléseidet:**

<!-- KITÖLTENDŐ -->

**Commitüzenet:** `Kapcsolatűrlap és üzenetlista tesztelésének leírása`

## 3. Jogosultságok és adminisztráció

Írd le, melyik menüpont látható kijelentkezve, és biztonságos HTTPS esetén
ellenőrizd a USER és ADMIN jogosultságot. Ha van megfelelő hozzáférésed, az
adminfelületen egy **új tesztrekordon** próbáld ki a létrehozást, módosítást és
törlést. Eredeti rekordot ne módosíts vagy törölj. Jegyezd fel, mit próbáltál
ki, és mit nem; ha a bejelentkezés nem biztonságos, hagyd ki.

**Eredmények – ide írd a saját megfigyeléseidet:**

<!-- KITÖLTENDŐ -->

**Commitüzenet:** `Jogosultságok és adminműveletek ellenőrzésének leírása`

## 4. REST API kipróbálása

cURL-lel és Postmannel kérd le az összes tornyot, az 1-es azonosítójú tornyot
és egy nem létező azonosítót. Írd le a tényleges státuszkódokat, a válasz
formátumát és a készített képernyőképek helyét. Ha valamelyik eszközt nem tudod
használni, ne jelöld sikeresnek.

```powershell
curl.exe -i http://rivendell.nje.hu:9443/ao1dg3/api/tornyok
curl.exe -i http://rivendell.nje.hu:9443/ao1dg3/api/tornyok/1
curl.exe -i http://rivendell.nje.hu:9443/ao1dg3/api/tornyok/999999
```

**Eredmények – ide írd a saját megfigyeléseidet:**

<!-- KITÖLTENDŐ -->

**Commitüzenet:** `REST API cURL és Postman tesztelésének dokumentálása`

## 5. Dokumentáció ellenőrzése és munkamegosztás

Olvasd át a `dokumentacio\dokumentacio.md` fájlt. Jegyezd fel, mely
képernyőképek készültek el, melyek hiányoznak, és mit kell még pontosítani.
Írd le a saját tényleges feladataidat is, hogy ezek alapján a fő dokumentáció
munkamegosztási része később kitölthető legyen.

**Eredmények – ide írd a saját megfigyeléseidet:**

<!-- KITÖLTENDŐ -->

**Commitüzenet:** `Dokumentáció ellenőrzésének és munkamegosztásnak a rögzítése`
