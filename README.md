# Projet JPA MILIA 2 — Guide de démarrage

Ce projet est une **API REST en lecture seule** qui consulte deux bases MySQL existantes :

- `vente` : employés, clients, magasins ;
- `production` : produits, catégories, marques, stocks.

Il expose trois endpoints et fournit une interface **Swagger** pour les tester directement dans le navigateur.

> L'application ne crée pas les tables, ne les modifie pas et ne supprime aucune donnée.
> Les tables et les données viennent du fichier `vente_velos.sql`.

---

## Vue d'ensemble en 30 secondes

| Élément | Valeur |
|---|---|
| Java | 25 |
| Spring Boot | 4.2.0 |
| Base de données | MySQL 8 |
| Port par défaut | `8080` |
| Interface Swagger | `http://localhost:8080/swagger-ui.html` |
| Documentation brute | `http://localhost:8080/v3/api-docs` |
| Endpoints | `GET /api/employes`, `GET /api/produits`, `GET /api/stocks` |
| Configuration sensible | fichier `.env` à la racine du projet |

Les trois endpoints sont en `GET` : il n'y a aucun endpoint d'écriture.

---

## 1. Prérequis

Avant de commencer, vérifiez que vous avez :

1. **Java 25** installé :

   ```powershell
   java -version
   ```

   Vous devez voir une version commençant par `25`, par exemple `openjdk version "25..."`.

2. **MySQL Server 8** installé et démarré, sur le port `3306`.

3. Le client MySQL utilisable en ligne de commande :

   ```powershell
   mysql --version
   ```

   Si cette commande échoue, utilisez le chemin complet, par exemple :

   ```powershell
   & "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe" --version
   ```

4. Le fichier SQL de départ : `vente_velos.sql`.  
   Dans cet environnement il se trouve ici :

   ```text
   C:\Users\<vous>\Downloads\vente_velos.sql
   ```

5. Le dossier du projet ouvert dans un terminal.  
   Tous les exemples ci-dessous supposent que vous êtes à la racine du projet :

   ```powershell
   cd "C:\Users\<vous>\projet-jpa-milia"
   ```

> Maven n'est pas à installer : le projet contient un **Maven Wrapper** (`mvnw.cmd`).  
> Au premier lancement, il télécharge Maven automatiquement (connexion internet nécessaire une fois).

---

## 2. Préparer les bases MySQL (une seule fois)

Le fichier `vente_velos.sql` crée lui-même les deux bases :

- `production`
- `vente`

⚠️ **Attention : ce fichier contient des `DROP TABLE IF EXISTS`.**  
Si vous l'exécutez à nouveau, les tables sont recréées et les données sont remplacées.  
Ne le faites qu'à l'installation ou si vous voulez repartir de zéro.  
L'application, elle, ne lance jamais ce script.

### Option A — avec la ligne de commande

Copiez d'abord le SQL dans le projet pour simplifier la commande :

```powershell
Copy-Item "C:\Users\<vous>\Downloads\vente_velos.sql" .
```

Puis importez-le :

```powershell
mysql -u root -p -e 'source "vente_velos.sql"'
```

MySQL vous demandera le mot de passe `root`, puis l'import se termine sans message particulier.

Si `mysql` n'est pas reconnu, utilisez le chemin complet :

```powershell
& "C:\Program Files\MySQL\MySQL Server 8.0\bin\mysql.exe" -u root -p -e 'source "vente_velos.sql"'
```

### Option B — avec MySQL Workbench

1. Ouvrez MySQL Workbench et connectez-vous à votre serveur local.
2. Menu **File → Open SQL Script**.
3. Sélectionnez `vente_velos.sql`.
4. Cliquez sur l'icône **Execute** (éclair).
5. Attendez la fin de l'exécution.

### Vérifier que l'import a réussi

```powershell
mysql -u root -p -e "SHOW DATABASES;"
```

Vous devez voir `production` et `vente` dans la liste.

Pour voir les tables :

```powershell
mysql -u root -p -e "USE production; SHOW TABLES; USE vente; SHOW TABLES;"
```

Tables attendues :

```text
production : categorie, marque, produit, stock
vente      : client, employe, magasin, commande, article_commande
```

Les tables `commande` et `article_commande` existent dans la base mais ne sont pas utilisées par cette API.

---

## 3. Configurer le mot de passe MySQL

À la racine du projet se trouve un fichier `.env`. Ouvrez-le :

```powershell
notepad .env
```

Renseignez au moins les mots de passe :

```dotenv
VENTE_DB_URL=jdbc:mysql://localhost:3306/vente?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
VENTE_DB_USERNAME=root
VENTE_DB_PASSWORD=votre_mot_de_passe

PRODUCTION_DB_URL=jdbc:mysql://localhost:3306/production?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
PRODUCTION_DB_USERNAME=root
PRODUCTION_DB_PASSWORD=votre_mot_de_passe
```

Si le mot de passe contient des caractères spéciaux (`#`, espace, etc.), mettez-le entre guillemets :

```dotenv
VENTE_DB_PASSWORD="p@ss#word"
```

Important :

- Le fichier `.env` est chargé **automatiquement** au démarrage par `DotenvLoader`.
- Vous n'avez **pas** à modifier `src/main/resources/application.yaml`.
- Une variable déjà définie dans l'environnement Windows ou en ligne de commande garde la priorité sur le `.env`.
- Le `.env` réel est ignoré par Git. Le fichier `.env.example` sert de modèle.

Si votre serveur MySQL n'est pas sur le port `3306`, changez uniquement les parties `:3306` des deux URLs.

---

## 4. Lancer l'application

Depuis la racine du projet :

```powershell
.\mvnw.cmd spring-boot:run
```

Attendez la ligne suivante dans le terminal :

```text
Started ProjetJpaMiliaApplication in ... seconds
```

Ensuite, ouvrez Swagger :

```text
http://localhost:8080/swagger-ui.html
```

### Lancer le JAR à la place

```powershell
.\mvnw.cmd -B package -DskipTests
java -jar target\projet-jpa-milia-0.0.1-SNAPSHOT.jar
```

### Changer le port

Si le port `8080` est déjà utilisé :

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--server.port=8081"
```

Ou avec le JAR :

```powershell
java -jar target\projet-jpa-milia-0.0.1-SNAPSHOT.jar --server.port=8081
```

Dans ce cas, Swagger devient `http://localhost:8081/swagger-ui.html`.

---

## 5. Tester les API

### Méthode simple : Swagger UI

1. Ouvrez `http://localhost:8080/swagger-ui.html`.
2. Choisissez un endpoint dans la liste.
3. Cliquez sur **Try it out**.
4. Cliquez sur **Execute**.
5. Lisez la réponse affichée en bas de la page.

Les endpoints sont regroupés en trois sections : **Employés**, **Produits**, **Stocks**.

### Méthode ligne de commande

Utilisez `curl.exe` (et pas `curl` sous PowerShell, qui est un alias Windows) :

```powershell
curl.exe http://localhost:8080/api/employes
curl.exe http://localhost:8080/api/produits
curl.exe http://localhost:8080/api/stocks
```

### Les trois endpoints

| Méthode | URL | Ce que vous obtenez |
|---|---|---|
| `GET` | `/api/employes` | Tous les employés de `vente.employe`, avec `magasinId`, `magasinNom` et `managerId`. |
| `GET` | `/api/produits` | Tous les produits de `production.produit`, avec marque et catégorie. |
| `GET` | `/api/stocks` | Le stock restant de chaque produit : total et détail par `magasinId`. |

Exemple de réponse `/api/employes` :

```json
[
  {
    "id": 1,
    "prenom": "Jean",
    "nom": "Dupont",
    "email": "jean.dupont@exemple.fr",
    "telephone": "0600000000",
    "actif": true,
    "magasinId": 1,
    "magasinNom": "Vélos Paris",
    "managerId": null
  }
]
```

Exemple de réponse `/api/produits` :

```json
[
  {
    "id": 1,
    "nom": "Trek 820 - 2016",
    "marque": "Trek",
    "categorie": "Mountain Bikes",
    "anneeModele": 2016,
    "prixDepart": 789.00
  }
]
```

Exemple de réponse `/api/stocks` :

```json
[
  {
    "produitId": 1,
    "produitNom": "Trek 820 - 2016",
    "quantiteTotale": 55,
    "parMagasin": [
      { "magasinId": 1, "quantite": 27 },
      { "magasinId": 2, "quantite": 14 },
      { "magasinId": 3, "quantite": 14 }
    ]
  }
]
```

Un produit sans ligne de stock apparaît quand même avec `"quantiteTotale": 0` et `"parMagasin": []`.

Contrôles rapides avec `jq` :

```powershell
curl.exe -s http://localhost:8080/api/employes | jq 'length'
curl.exe -s http://localhost:8080/api/produits | jq '.[] | {id, nom, marque}'
curl.exe -s http://localhost:8080/api/stocks | jq '.[] | select(.quantiteTotale == 0) | .produitNom'
```

---

## 6. Comprendre où est le code

```text
src/main/java/sn/edu/ept/milia/projet_jpa_milia/
├── ProjetJpaMiliaApplication.java   ← point d'entrée, charge le .env
├── config/
│   ├── VenteJpaConfig.java          ← DataSource + EMF + transaction manager de vente
│   ├── ProductionJpaConfig.java     ← DataSource + EMF + transaction manager de production
│   ├── DotenvLoader.java            ← lecture du fichier .env
│   └── OpenApiConfig.java           ← titre et description Swagger
├── vente/entity/
│   ├── Personne.java                ← @MappedSuperclass (id, prénom, nom, téléphone, email)
│   ├── Employe.java                 ← table employe
│   ├── Client.java                  ← table client
│   └── Magasin.java                 ← table magasin
├── production/entity/
│   ├── Categorie.java               ← table categorie
│   ├── Marque.java                  ← table marque
│   ├── Produit.java                 ← table produit
│   ├── Stock.java                   ← table stock
│   └── StockId.java                 ← clé composite (MAGASIN_ID, PRODUIT_ID)
├── shared/entity/
│   └── Adresse.java                 ← @Embeddable (ADRESSE, VILLE, ETAT, CODE_ZIP)
├── vente/repository/
│   ├── EmployeRepository.java
│   ├── ClientRepository.java
│   └── MagasinRepository.java
├── production/repository/
│   ├── ProduitRepository.java
│   └── StockRepository.java
├── service/
│   ├── EmployeService.java
│   ├── ProduitService.java
│   └── StockService.java            ← calcule les totaux de stock
├── controller/
│   ├── EmployeController.java
│   ├── ProduitController.java
│   └── StockController.java
└── dto/
    ├── EmployeDto.java
    ├── ProduitDto.java
    ├── StockMagasinDto.java
    └── StockProduitDto.java
```

Rôle de chaque couche :

| Couche | Rôle concret |
|---|---|
| `entity` | Reproduit exactement les tables et colonnes du SQL. |
| `repository` | Fait les requêtes JPA dans la bonne base. |
| `service` | Transforme les entités en DTO et calcule le stock total. |
| `controller` | Expose les URLs HTTP. |
| `dto` | Définit le format JSON renvoyé au client. |
| `config` | Sépare les deux bases, charge le `.env`, configure Swagger. |

Lombok est utilisé dans les entités, les embeddables, les services et les contrôleurs pour supprimer les getters, setters et constructeurs répétitifs. Le processeur d'annotations est configuré dans le `pom.xml`.

---

## 7. Vérifier que tout fonctionne

```powershell
# Tests unitaires : aucune base MySQL nécessaire
.\mvnw.cmd -B test

# Compilation du JAR
.\mvnw.cmd -B -DskipTests package
```

Résultat attendu pour les tests :

```text
Tests run: 7, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

Puis démarrez l'application et vérification finale :

```powershell
curl.exe http://localhost:8080/api/employes
curl.exe http://localhost:8080/api/produits
curl.exe http://localhost:8080/api/stocks
```

---

## 8. Problèmes fréquents

| Symptôme | Cause probable | Solution |
|---|---|---|
| `Access denied for user 'root'@'localhost'` | Mot de passe MySQL incorrect | Renseignez `VENTE_DB_PASSWORD` et `PRODUCTION_DB_PASSWORD` dans `.env`. |
| `Unknown database 'vente'` ou `'production'` | SQL non importé | Refaites l'étape 2 avec `vente_velos.sql`. |
| Les endpoints renvoient `[]` | Bases vides | Refaites l'étape 2. Le SQL contient les `INSERT`. |
| `Web server failed to start. Port 8080 was already in use.` | Un autre programme utilise le port | Changez le port avec `--server.port=8081`. |
| `required a single bean, but 2 were found` | Deux EntityManagerFactory | Vérifiez que `spring.jpa.open-in-view: false` est bien présent dans `application.yaml`. |
| `Could not resolve placeholder 'VENTE_DB_URL'` | `.env` absent ou clé manquante | Copiez `.env.example` vers `.env` et complétez-le. |
| Swagger affiche `404` | Mauvais port ou application non démarrée | Vérifiez la ligne `Started ProjetJpaMiliaApplication` et l'URL utilisée. |
| Tests : `insufficient memory` / JVM crash | Machine à mémoire limitée | `forkCount=0` est déjà configuré dans `pom.xml` ; fermez les applications inutiles. |
| L'IDE affiche « Cannot resolve symbol getPrenom() » | Annotation processing Lombok désactivé | Activez le traitement des annotations dans l'IDE ou lancez `.\mvnw.cmd -B compile`. |

---

## 9. Règles importantes du projet

Ces points font partie du cahier des charges et sont déjà respectés :

- Les deux bases ont chacune leur `DataSource`, leur `EntityManagerFactory` et leur transaction manager.
- Aucune propriété `ddl-auto` ou `hibernate.hbm2ddl.auto` n'est définie.
- L'application ne crée, ne modifie et ne supprime aucune table ni donnée.
- Les colonnes et clés primaires suivent exactement le SQL fourni.
- `Personne` utilise `@MappedSuperclass` : aucune table `personne` n'est créée.
- `Adresse` utilise `@Embeddable` et est intégrée avec `@Embedded` dans `Client` et `Magasin`.
- La FK `production.stock.MAGASIN_ID → vente.magasin.ID` reste une colonne simple : aucune association JPA ne traverse les deux bases.
- `commande` et `article_commande` ne sont pas mappées car aucun endpoint ne les utilise.
- Les réponses utilisent des DTO : pas de récursion JSON et pas de proxy Hibernate exposé.
- `spring.jpa.open-in-view: false` évite l'ambiguïté entre les deux EntityManagerFactory.

---

## 10. Récapitulatif des commandes utiles

```powershell
# 1. Aller dans le projet
cd "C:\Users\<vous>\projet-jpa-milia"

# 2. Importer les bases (une seule fois)
Copy-Item "C:\Users\<vous>\Downloads\vente_velos.sql" .
mysql -u root -p -e 'source "vente_velos.sql"'

# 3. Renseigner les mots de passe
notepad .env

# 4. Lancer l'API
.\mvnw.cmd spring-boot:run

# 5. Tester dans le navigateur
# http://localhost:8080/swagger-ui.html

# 6. Vérifier en ligne de commande
curl.exe http://localhost:8080/api/employes
curl.exe http://localhost:8080/api/produits
curl.exe http://localhost:8080/api/stocks

# 7. Tests et packaging
.\mvnw.cmd -B test
.\mvnw.cmd -B package -DskipTests
```
