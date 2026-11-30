# FitGear — Mini-Boutique Sport & Fitness (Android Native)

Application mobile Android native développée en **Kotlin** permettant la consultation d'équipements sportifs, la recherche dynamique, la gestion d'un panier persistant et la validation de commande.

## Fonctionnalités principales
* **Accueil & Authentification (`MainActivity`, `LoginActivity`) :** Gestion de session utilisateur avec persistance locale via `SharedPreferences`.
* **Catalogue & Recherche en temps réel (`CatalogActivity`, `EquipementAdapter`) :** Chargement des articles depuis un fichier local `equipements.json`, affichage personnalisé avec icônes vectorielles et filtrage dynamique par nom ou catégorie.
* **Panier persistant (`ProfileActivity`, `DBHelper`) :** Stockage local des articles ajoutés dans une base de données **SQLite** (`fitgear.db`) avec calcul automatique du total en DT.
* **Tunnel de paiement (`PaymentActivity`) :** Saisie des informations de livraison, choix du mode de paiement (Espèces à la livraison ou Carte Bancaire / e-Dinar), génération d'une référence de commande (`FG-XXXXX`) et réinitialisation automatique du panier.

## Stack Technique
* **Langage :** Kotlin
* **UI / Layouts :** XML (`LinearLayout`, `ScrollView`, `ListView`, `ArrayAdapter` personnalisé, Drawables vectoriels)
* **Persistance :** SQLite (`SQLiteOpenHelper`), `SharedPreferences`, JSON local (`assets/equipements.json`)
* **IDE & Versioning :** Android Studio, Git & GitHub
