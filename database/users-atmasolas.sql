-- Csak akkor futtasd, ha a regi felhasznalo tabla letezik.
-- Az utkozo felhasznalonevek hibat okoznak; elobb ellenorizd mindket tablat.
INSERT INTO users (username, password, role)
SELECT username, jelszo_hash, szerepkor FROM felhasznalo;
