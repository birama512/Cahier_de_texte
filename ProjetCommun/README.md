# Cahier de Texte Numérique
## Description:
Application pour la gestion peadagogique du l'université.
## Fonctionnalités
-Authentification par rôle (chef de departement, enseignant, responsable)  
-Gestion des utilisateurs, cours et affectations  
-Ajout, consultation et validation de seances  
-Exportation de fiche pedagogique en pdf
#Rôles utilisateurs
#####<u>Chef de departement:</u>
-Ajouter des enseignants et responsables  
-Ajouter des cours  
-Assigner des cours aux enseignants  
-Generer fiche de suivi pedagogique
#####<u>Enseignant:</u>
-Voir la liste des cours assignés  
-Ajouter des seances et leurs contenus 
#####<u>Responsable:</u>
-Consulter le cahier de texte  
-Valider les seances ajoutées par les enseignants
##Technologies utilisées
- Language: Java  
- Interface: JavaFx  
- Base de donnée: Mysql  
- IDE: Eclipse IDE

##Auteurs:
-<b>Birama Lamine Sow</b>  
Gestion des classes, des controleurs et des interractions avec la base de données   
-<b>Alioune Ndiaye</b>  
Gestion des interfaces (fxml) et création de la base de données
##Pour l'ajouter:
- Copier le projet et l'ouvrir avec eclipse  
- Allumer votre xammp et dans le terminal entrer la commande "mysql -u root -p"  
- Créer votre base de données nommée " ma_base "
- Dans "ma_base" executer le script sql qui se trouve dans "src/ressource/tables.sql" pour créer les tables de la base 
- Ajouter les jars qui se trouvent dans le dossier lib dans le module path  
- Definissez le dossier ressource comme source folder 
- Sur eclipse, lancer le main qui se trouve dans: "src/ProjetCommun/Main.java"  
- Un utilisateur par défaut a été prédefini comme étant un chef de département avec les identifiants:  
mail: abdoulaye.diallo@univ-thies.sn  
mot de passe: abdoulaye2025 