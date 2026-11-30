-- ADMIN szerepkor kiosztasa egy mar regisztralt felhasznalonak.
-- A sajatfelhasznalo helyere a regisztralt felhasznalonevet ird.
-- A jelszo hash-e a regisztracio soran keletkezik.
UPDATE users SET role = 'ADMIN' WHERE username = 'sajatfelhasznalo';

-- Ellenorzes:
SELECT username, role FROM users WHERE username = 'sajatfelhasznalo';
