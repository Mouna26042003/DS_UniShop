# UniShop : configuration réalisée


Ce document récapitule la configuration que j'ai mise en place pour exécuter UniShop sur ma machine. Ces éléments ne sont pas visibles dans le dossier du projet.

## 1. Environnement de travail

| Élément | Valeur |
|---|---|
| Système | Windows 11 (64 bits) |
| JDK | Oracle JDK 17.0.12 |
| Serveur d'applications | Apache Tomcat 11.0.27 (`C:\Program Files\Apache Software Foundation\Tomcat 11.0`) |
| Port HTTP de Tomcat | 8081 (défini dans `conf/server.xml`) |
| Base de données | MySQL, administrée avec phpMyAdmin |
| Port MySQL | 3306 |
| Déploiement | `UniShop.war` copié dans `webapps`, décompressé automatiquement par Tomcat |

J'ai utilisé Tomcat 11 parce que l'application repose sur les packages `jakarta.servlet.*` (Jakarta Servlet 6.1) : les versions de Tomcat antérieures à la 10.1, qui utilisent encore `javax.*`, ne l'auraient pas chargée.

## 2. Base de données

J'ai importé le script `database/unishop_db.sql` avec l'onglet **Importer** de phpMyAdmin. Il a créé la base `unishop_db` et ses produits de démonstration. J'ai vérifié que les tables existaient et que la table des produits contenait des lignes.

### Utilisateur dédié

Plutôt que d'utiliser le compte administrateur `root`, j'ai créé un utilisateur limité à cette seule base, selon le principe du moindre privilège :

```sql
CREATE USER 'unishop_user'@'localhost' IDENTIFIED BY 'unishop123';
GRANT ALL PRIVILEGES ON unishop_db.* TO 'unishop_user'@'localhost';
FLUSH PRIVILEGES;
```

| Paramètre | Valeur |
|---|---|
| Utilisateur | `unishop_user` |
| Hôte | `localhost` |
| Mot de passe | `unishop123` |

J'ai contrôlé l'existence du compte avec `SELECT user, host FROM mysql.user WHERE user = 'unishop_user';`, puis je me suis connectée à phpMyAdmin avec lui pour confirmer ses droits sur `unishop_db`.

## 3. Connexion de l'application à la base

L'application lit ses paramètres dans `WEB-INF/classes/db.properties` (`src/main/resources/db.properties` dans le projet). Valeurs configurées :

```properties
db.url=jdbc:mysql://localhost:3306/unishop_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
db.user=unishop_user
db.password=unishop123
```

Ce fichier n'est lu qu'au démarrage de Tomcat : chaque modification demande donc un redémarrage du serveur (`shutdown.bat` puis `startup.bat`).

## 4. Incident rencontré et diagnostic

Au premier accès à `http://localhost:8081/UniShop/produits`, la page a renvoyé une erreur HTTP 500 « Impossible de charger le catalogue ».

**Diagnostic.** La cause racine dans la trace était `Access denied for user 'unishop_user'@'localhost' (using password: YES)`. Ce message prouve que la connexion réseau vers MySQL fonctionnait (URL et port corrects) et que seule l'authentification échouait : le mot de passe de `db.properties` ne correspondait pas à celui du compte. La trace suivait le chemin `CatalogueServlet` → `ProduitDAO.lister` → `DBUtil.getConnection`.

**Correction.** J'ai réinitialisé le mot de passe du compte dans phpMyAdmin, aligné `db.password` sur cette valeur, puis redémarré Tomcat. Le catalogue s'est alors affiché.

## 5. Vérifications fonctionnelles effectuées

Sur le port 8081, j'ai testé les fonctionnalités de l'application :

- Catalogue : `/UniShop/produits`
- Recherche par nom ou catégorie : `/UniShop/recherche?q=portable`
- Détail d'un produit : `/UniShop/produit?id=1`
- Formulaire et soumission de commande : `/UniShop/commande?id=1`

Pour la commande, j'ai comparé le stock dans phpMyAdmin avant et après : il a diminué de la quantité commandée, et les nouvelles lignes sont apparues dans les tables des commandes. J'ai aussi essayé une quantité supérieure au stock : la commande est refusée et la base reste inchangée, ce qui confirme le fonctionnement de la transaction (`commit` / `rollback`).
