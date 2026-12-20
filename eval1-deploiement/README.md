# Évaluation 1 – Déploiement de UniShop sur Apache Tomcat

Déploiement de l'application Web Java **UniShop** (Jakarta Servlets, JSP/JSTL, JDBC, MySQL) dans le serveur d'applications **Apache Tomcat 11**.

## Contenu du dossier

| Élément | Description |
| --- | --- |
| `UniShop.war` | Archive de l'application déployée |
| `UniShop_Servlets_JSP_MySQL/` | Code source initial de l'application (TP 1) |
| `captures/` | Preuves de fonctionnement (application et base de données) |
| `Compte_rendu_Eval1.pdf` | Compte rendu technique de l'évaluation |

## Environnement

- Windows 11
- JDK 17
- Apache Tomcat 11.0.27 (port HTTP 8081)
- MySQL (base `unishop_db`, utilisateur `unishop_user`)

## Étapes de déploiement

1. Créer la base : exécuter `UniShop_Servlets_JSP_MySQL/database/unishop_db.sql`.
2. Créer l'utilisateur MySQL `unishop_user` avec les droits sur `unishop_db` (mot de passe défini dans `db.properties`).
3. Vérifier que le driver `mysql-connector-j` et JSTL sont présents dans `Tomcat/lib`.
4. Copier `UniShop.war` dans `Tomcat/webapps/`.
5. Démarrer Tomcat : `Tomcat/bin/startup.bat`.
6. Ouvrir `http://localhost:8081/UniShop/`.

## Fonctionnalités vérifiées

- Consultation du catalogue
- Détail d'un produit
- Recherche par nom ou catégorie
- Passage d'une commande et mise à jour du stock
- Enregistrement en base (tables `client`, `commande`, `lignecommande`)
