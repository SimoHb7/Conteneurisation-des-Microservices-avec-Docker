# Conteneurisation des Microservices avec Docker + Découverte de services via Consul

**images :**
<img width="956" height="470" alt="image" src="https://github.com/user-attachments/assets/c74faa1b-6393-4c1e-a5ad-d2aa2a4e9e0a" />
<img width="959" height="345" alt="image" src="https://github.com/user-attachments/assets/2d575d62-9635-44af-803f-8151f7c24419" />
<img width="958" height="250" alt="image" src="https://github.com/user-attachments/assets/f813bec5-e77f-49a0-a43e-3fe5395a9ce3" />


**Cours :** Architecture Microservices : Conception, Déploiement et Orchestration

## Objectifs du lab

À la fin de ce lab, il sera possible de :

1. Expliquer pourquoi Docker est utile en microservices.
2. Créer un Dockerfile multi-stage pour un microservice Spring Boot.
3. Orchestrer plusieurs conteneurs (MySQL, Consul, Gateway, Client, Voiture, phpMyAdmin) via Docker Compose.
4. Comprendre la différence entre localhost (machine hôte) et les noms DNS Docker (mysql, consul).
5. Vérifier l'enregistrement automatique des services dans Consul.
6. Diagnostiquer les problèmes classiques (ports, réseau, base, dépendances).

## Scénario

Une petite architecture microservices est déjà prête (Client, Voiture, Gateway). En local "classique", chaque service démarre séparément, et la configuration dépend souvent de fichiers et d'adresses fixes. Dans ce lab, tout sera démarré en un seul clic grâce à Docker Compose, et la découverte de services sera assurée par Consul.

---

## Prérequis (Check avant de démarrer)

### Outils

- Docker installé
- Docker Compose disponible
- Maven disponible (optionnel pour compiler localement)

### Vérifications (à exécuter dans un terminal)

1. **Vérifier Docker :**
```bash
docker --version
```

2. **Vérifier Docker Compose :**
```bash
docker compose version
```

3. **Vérifier Maven (si besoin) :**
```bash
mvn -version
```

### Ports à vérifier

Assurer que ces ports ne sont pas déjà utilisés :

- `8500` (Consul)
- `3306` (MySQL)
- `8081` (phpMyAdmin)
- `8888` (Gateway)
- `8088` (Client)
- `8089` (Voiture)

**Remarque :** si un port est pris, Docker Compose échouera avec un message "port is already allocated".

---

## Structure de travail recommandée

```
dossier-racine/
├── docker-compose.yml
├── clientService/
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/...
├── voitureService/
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/...
└── gatewayService/
    ├── Dockerfile
    ├── pom.xml
    └── src/...
```

---

## Étape 1 — Comprendre la logique "Docker + Microservices"

### Pourquoi Docker aide vraiment ?

En microservices, il existe souvent :

- plusieurs services à lancer
- plusieurs dépendances (base, discovery, gateway)
- plusieurs ports à gérer
- plusieurs configurations

Docker apporte :

- **isolation** : chaque service a son environnement
- **reproductibilité** : même machine, même résultat
- **démarrage global** : un seul fichier Compose

### Checkpoint

Avant d'écrire du code : être capable d'expliquer ceci en une phrase :

> "Docker permet de lancer toute l'architecture microservices de manière reproductible, sans installation manuelle service par service."

---

## Étape 2 — Créer un Dockerfile (microservice Client)

### Objectif

Créer une image Docker qui :

1. compile le projet
2. lance le JAR compilé

### Action

Dans `clientService/`, créer un fichier `Dockerfile` avec le contenu suivant :

```dockerfile
FROM maven:3.8.4-openjdk-17 AS builder
WORKDIR /app
COPY ./src ./src
COPY ./pom.xml .
RUN mvn clean package

FROM openjdk:17-jdk-alpine
VOLUME /tmp
ARG JAR_FILE=target/*.jar
COPY --from=builder /app/target/*.jar client-service.jar
ENTRYPOINT ["java","-jar","/client-service.jar"]
```

### Explication pédagogique (simple)

**Première partie ("builder") :**

- on prend une image avec Maven
- on copie le code
- on exécute `mvn clean package`
- on obtient un fichier `.jar` dans `target/`

**Deuxième partie :**

- on prend une image Java légère
- on copie le JAR
- on démarre le JAR avec `java -jar`

### Checkpoint (important)

Expliquer la différence entre :

- "builder image" (compile)
- "runtime image" (exécute)

---

## Étape 3 — Créer les Dockerfile pour Voiture et Gateway

### Action

Répéter exactement la même démarche :

1. Copier le Dockerfile dans `voitureService/`
2. Copier le Dockerfile dans `gatewayService/`

### Petite règle pro

Changer uniquement le nom du jar copié pour être cohérent, par exemple :

- `voiture-service.jar`
- `gateway-service.jar`

---

## Étape 4 — Test rapide : construire une image

### Objectif

Valider qu'un Dockerfile fonctionne avant de passer à Compose.

### Action

Depuis le dossier racine :

**Construire l'image Client :**
```bash
docker build -t client-service:1.0 ./clientService
```

### Attendu

- Pas d'erreur Maven.
- L'image se construit correctement.

### Si erreur

- "Cannot find pom.xml" → mauvais context
- "mvn not found" → mauvais stage
- "Compilation failed" → projet qui ne compile pas

---

## Étape 5 — Créer docker-compose.yml (orchestration complète)

### Objectif

Définir l'infrastructure complète :

- MySQL
- Consul
- Gateway
- Client
- Voiture
- phpMyAdmin
- un réseau commun

### Comprendre un point crucial : "localhost" n'est pas correct en Docker

Dans Compose :

- `mysql` est le nom DNS du conteneur MySQL
- `consul` est le nom DNS du conteneur Consul

Donc :

- dans un microservice, `jdbc:mysql://mysql:3306/...` est **correct**
- `jdbc:mysql://localhost:3306/...` est **faux** (localhost = conteneur lui-même)

### Checkpoint

Savoir expliquer : **pourquoi "mysql" et pas "localhost"**.

---

## Étape 6 — Lancer toute l'architecture

### Action

Depuis le dossier racine :

1. **Construire et démarrer :**
```bash
docker compose up -d --build
```

2. **Vérifier l'état :**
```bash
docker compose ps
```

3. **Vérifier les logs (si besoin) :**
```bash
docker compose logs -f consul
docker compose logs -f client-service
```

---

## Étape 7 — Vérifications (résultats attendus)

### Vérification 1 : Consul UI

Ouvrir :
```
http://localhost:8500/
```

Aller dans "Services". **Attendu :** voir apparaître :

- `gateway`
- `service-client`
- `service-voiture`

(selon les noms `spring.application.name`)

### Vérification 2 : phpMyAdmin

Ouvrir :
```
http://localhost:8081/
```

**Connexion :**

- host : `mysql`
- user : `root`
- password : `root`

**Attendu :** bases visibles :

- `Micro_ClientDB`
- `Micro_VoitureDB`

### Vérification 3 : Ports exposés

Tester au minimum :

- Gateway : `http://localhost:8888/`
- Client : `http://localhost:8088/clients`
- Voiture : `http://localhost:8089/voitures`

---

## Étape 8 — Mini défis (style Google Labs)

### Défi 1 : Redémarrer un service et observer Consul

```bash
docker compose restart client-service
```

Observer la liste des services dans Consul.

### Défi 2 : Lire les logs du Gateway

```bash
docker compose logs -f gateway-service
```

Repérer :

- démarrage Spring Boot
- connexion Consul
- enregistrement service

---

## Résumé

Dans ce lab :

- chaque microservice a été conteneurisé via Dockerfile
- l'orchestration a été simplifiée avec docker-compose
- Consul a fourni la découverte de services dans un réseau Docker
- les services ont pu communiquer sans adresses fixes

---

## Architecture du projet

### Service Client (port 8088)

- Gère les clients
- Communique avec le service Voiture via Feign
- Endpoints :
  - `GET /clients` - Liste tous les clients
  - `GET /clients/{id}` - Détails d'un client
  - `POST /clients` - Créer un client
  - `GET /clients/{id}/voitures` - Voitures d'un client

### Service Voiture (port 8089)

- Gère les voitures
- Endpoints :
  - `GET /voitures` - Liste toutes les voitures
  - `GET /voitures/{id}` - Détails d'une voiture
  - `POST /voitures` - Créer une voiture
  - `GET /voitures/client/{clientId}` - Voitures d'un client

### Service Gateway (port 8888)

- Point d'entrée unique
- Route les requêtes vers les services
- Utilise Consul pour la découverte de services

### Infrastructure

- **MySQL (port 3306)** : Base de données
- **Consul (port 8500)** : Service discovery
- **phpMyAdmin (port 8081)** : Interface web pour MySQL

---

## Commandes utiles

### Démarrer l'architecture
```bash
docker compose up -d --build
```

### Arrêter l'architecture
```bash
docker compose down
```

### Voir les logs d'un service
```bash
docker compose logs -f <service-name>
```

### Reconstruire un service spécifique
```bash
docker compose up -d --build <service-name>
```

### Nettoyer tout (volumes inclus)
```bash
docker compose down -v
```

---

## Dépannage

### Erreur "port already allocated"
Vérifier qu'aucun autre service n'utilise les ports 3306, 8081, 8088, 8089, 8500, 8888.

### Service ne démarre pas
1. Vérifier les logs : `docker compose logs -f <service-name>`
2. Vérifier que MySQL est démarré
3. Vérifier que Consul est accessible

### Base de données non créée
MySQL peut prendre quelques secondes pour démarrer. Attendre et redémarrer le service :
```bash
docker compose restart client-service
```

### Service non visible dans Consul
1. Vérifier que Consul est accessible sur http://localhost:8500
2. Vérifier les logs du service pour voir s'il se connecte à Consul
3. Vérifier les variables d'environnement dans docker-compose.yml

---

## Pour aller plus loin

1. Ajouter des tests avec REST
2. Implémenter un circuit breaker (Resilience4j)
3. Ajouter la configuration centralisée avec Consul Config
4. Implémenter le tracing distribué (Zipkin/Sleuth)
5. Ajouter des métriques (Prometheus + Grafana)
