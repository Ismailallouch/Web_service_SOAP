# 🎓 Web Service SOAP — Gestion des Étudiants

Service web SOAP développé avec **Spring Boot** et **Spring Web Services** permettant de gérer des étudiants (ajout, consultation, liste).

---

## 📋 Table des matières

- [Technologies](#-technologies)
- [Architecture du projet](#-architecture-du-projet)
- [Prérequis](#-prérequis)
- [Installation & Lancement](#-installation--lancement)
- [Opérations SOAP disponibles](#-opérations-soap-disponibles)
- [Exemples de requêtes SOAP](#-exemples-de-requêtes-soap)
- [Accès au WSDL](#-accès-au-wsdl)
- [Schéma XSD](#-schéma-xsd)

---

## 🛠 Technologies

| Technologie | Version |
|---|---|
| Java | 25 |
| Spring Boot | 4.0.3 |
| Spring Web Services | (starter) |
| JAXB2 | 3.1.0 |
| Lombok | — |
| Maven | Wrapper inclus |
| wsdl4j | — |

---

## 📁 Architecture du projet

```
src/main/java/com/example/demo/
├── DemoApplication.java              # Point d'entrée Spring Boot
├── config/
│   └── WebServiceConfig.java         # Configuration SOAP (servlet, WSDL, XSD)
├── endpoint/
│   └── EtudiantEndpoint.java         # Endpoint SOAP (traitement des requêtes)
├── model/
│   └── Etudiant.java                 # Modèle métier (id, nom, email)
└── repository/
    └── EtudiantRepository.java       # Repository en mémoire (simule une BDD)

src/main/resources/
├── application.properties            # Configuration (port 8080)
└── etudiant.xsd                      # Schéma XML des messages SOAP

target/generated-sources/jaxb/        # Classes Java générées automatiquement par JAXB
```

---

## ✅ Prérequis

- **Java 25** (ou JDK compatible)
- **Maven** (ou utiliser le wrapper `mvnw` inclus)

---

## 🚀 Installation & Lancement

### 1. Cloner le projet

```bash
git clone <url-du-repo>
cd demo
```

### 2. Compiler et générer les classes JAXB

```bash
./mvnw clean compile
```

> Sur Windows, utiliser `mvnw.cmd` :
> ```cmd
> .\mvnw.cmd clean compile
> ```

### 3. Lancer l'application

```bash
./mvnw spring-boot:run
```

L'application démarre sur **http://localhost:8080**.

---

## 📡 Opérations SOAP disponibles

Le service expose 3 opérations via le namespace `http://example.com/etudiant` :

| Opération | Description | Requête | Réponse |
|---|---|---|---|
| **Ajouter un étudiant** | Crée un nouvel étudiant | `ajouterEtudiantRequest` | `ajouterEtudiantResponse` |
| **Consulter par ID** | Récupère un étudiant par son identifiant | `getEtudiantRequest` | `getEtudiantResponse` |
| **Lister tous** | Récupère la liste complète des étudiants | `getAllEtudiantsRequest` | `getAllEtudiantsResponse` |

---

## 📝 Exemples de requêtes SOAP

L'URL de l'endpoint SOAP est : **`http://localhost:8080/ws`**

### Ajouter un étudiant

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:etu="http://example.com/etudiant">
   <soapenv:Header/>
   <soapenv:Body>
      <etu:ajouterEtudiantRequest>
         <etu:nom>Dupont</etu:nom>
         <etu:email>dupont@email.com</etu:email>
      </etu:ajouterEtudiantRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

### Consulter un étudiant par ID

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:etu="http://example.com/etudiant">
   <soapenv:Header/>
   <soapenv:Body>
      <etu:getEtudiantRequest>
         <etu:id>1</etu:id>
      </etu:getEtudiantRequest>
   </soapenv:Body>
</soapenv:Envelope>
```

### Lister tous les étudiants

```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:etu="http://example.com/etudiant">
   <soapenv:Header/>
   <soapenv:Body>
      <etu:getAllEtudiantsRequest/>
   </soapenv:Body>
</soapenv:Envelope>
```

> **Astuce** : Utilisez [SoapUI](https://www.soapui.org/) ou [Postman](https://www.postman.com/) pour tester ces requêtes.

---

## 🌐 Accès au WSDL

Une fois l'application lancée, le fichier WSDL est disponible à :

```
http://localhost:8080/ws/etudiants.wsdl
```

Vous pouvez l'importer directement dans SoapUI pour générer automatiquement les requêtes.

---

## 📐 Schéma XSD

Le schéma [`etudiant.xsd`](src/main/resources/etudiant.xsd) définit la structure des messages échangés :

- **`EtudiantType`** : type complexe avec `id` (long), `nom` (string), `email` (string)
- **`ajouterEtudiantRequest`** : nom + email
- **`ajouterEtudiantResponse`** : étudiant créé
- **`getEtudiantRequest`** : id
- **`getEtudiantResponse`** : étudiant trouvé
- **`getAllEtudiantsRequest`** : (vide)
- **`getAllEtudiantsResponse`** : liste d'étudiants

Les classes Java correspondantes sont générées automatiquement par le plugin **JAXB2** lors de la compilation dans `target/generated-sources/jaxb/`.

---

## 📦 Stockage des données

Ce projet utilise un **repository en mémoire** (`ArrayList`) pour simuler une base de données. Les données sont réinitialisées à chaque redémarrage de l'application.

Pour une utilisation en production, il est recommandé d'intégrer une base de données (ex: H2, MySQL, PostgreSQL) avec Spring Data JPA.

---

## 📄 Licence

Projet de démonstration à usage éducatif.
