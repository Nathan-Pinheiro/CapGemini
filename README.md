# Project

# Comment lancer :

## backend 

First, copy the .env.exemple, rename the copied file to .env and change values as desired.

Then,

with maven (mvn)

```
cd backend
mvn spring-boot:run
```

or with maven daemon (mvnd)

```
cd backend
mvnd spring-boot:run
```


## frontend 

```
cd frontend
ng serve
```

# Initialisation de la base de données

link : https://gitlab.com/capgemini-polytech/databases/-/tree/main/boite%20livres

Dans les données ci-dessus, on à deux script :
- boite_structure.sql (creation des tables)
- boite_jdd.sql (insertion des données)

```mariadb
create database bookbox
```

Ensuite, ajouter dans les deux script : "use bookbox" en haut

```linux
sudo mariadb -u root -p < <pathToScriptFolder>/boite_structure.sql
sudo mariadb -u root -p < <pathToScriptFolder>/boite_jdd.sql
```