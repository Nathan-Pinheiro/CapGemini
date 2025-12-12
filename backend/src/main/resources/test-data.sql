-- Insert into coordonnees table
INSERT INTO `coordonnees` (id, latitude, longitude) VALUES
(1, "0.0", "0.0"),
(2, "1.0", "1.0"),
(3, "2.0", "2.0");

-- Insert into boite table
INSERT INTO `boite` (id, nom, quantite, description, coordonnees_id) VALUES
(1, "Boite de test 1", 10, "descr1", 1),
(2, "Boite de test 2", 15, "descr2", 2),
(3, "Boite de test 3", 20, "descr3", 3);

-- Insert into coordonnees table
INSERT INTO `utilisateur` (id, nom, prenom, mail, password, username) VALUES
(1, "Jean-Paul", "Perrault", "jpp@gmail.com", "jpppassword", "JP-P"),
(2, "Jacques", "Chirac", "jc@gmail.com", "jcpassword", "J-C"),
(3, "Charles", "Poujade", "cp@gmail.com", "cppassword", "C-P");

-- Insert into boite table
INSERT INTO `reservation` (utilisateur_id, boite_id, reservation) VALUES
(1, 1, 10),
(2, 2, 15),
(3, 3, 20);