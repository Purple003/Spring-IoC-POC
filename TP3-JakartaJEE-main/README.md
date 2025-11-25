##  IOC POC – Injection Dynamique de DAO avec Spring Boot

Ce projet démontre comment utiliser l’IoC (Inversion of Control) et Spring Boot pour sélectionner dynamiquement une implémentation de DAO en fonction d’une propriété externe définie dans application.properties.

##  Fonctionnalités

Plusieurs implémentations de l’interface IDao

DaoImpl

DaoImpl2

DaoFile

DaoApi

Sélection automatique du DAO sans modifier le code Java, uniquement via :
-dao.target=dao
Configuration centralisée dans PropertyDrivenConfig
Exemple typique d’injection de dépendance + IoC + configuration pilotée par propriétés.

## 📁 Structure du projet


| Dossier | Contenu |
|---------|---------|
| `dao/` | `IDao.java`, `DaoImpl.java`, `DaoImpl2.java`, `DaoFile.java`, `DaoApi.java` |
| `metier/` | `IMetier.java`, `MetierImpl.java` |
| `config/` | `PropertyDrivenConfig.java` |



##  Configuration
 Choisir l’implémentation du DAO

Dans le fichier application.properties, définir :

dao.target=dao

| Valeur  | Implémentation utilisée |
| ------- | ----------------------- |
| dao     | `DaoImpl`               |
| dao2    | `DaoImpl2`              |
| daoFile | `DaoFile`               |
| daoApi  | `DaoApi`                |

##  Exécution du projet

Lancer simplement :
mvn spring-boot:run

## Implementation du projet 
-![WhatsApp Image 2025-11-23 at 16 26 14](https://github.com/user-attachments/assets/a998477f-d3fd-4e93-9d1d-5da6623bc18f)


