# TP3 - Jakarta EE

Ce projet est une copie du TP3 sur Jakarta EE (anciennement Java EE).

## Description

Projet de démonstration des concepts Jakarta EE incluant :
- Inversion of Control (IoC)
- Dependency Injection
- Servlets et JSP
- Gestion des beans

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

## Structure du projet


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


## Prérequis

- Java JDK 11 ou supérieur
- Maven 3.6+
- Un serveur d'application Jakarta EE (Tomcat, WildFly, etc.)




## Auteur

Arroche Aya
