

# Valentine Project 💖 — README 

## 1) Présentation du projet

Ce projet consiste à déployer une application **microservices complète** sur **Kubernetes puis Google Kubernetes Engine (GKE)**.

L’application permet à un utilisateur de :

* saisir son prénom
* recevoir un message Valentine interactif
* cliquer sur **YES / NO**
* enregistrer la réponse avec un **timestamp**
* stocker les données dans **PostgreSQL**

L’objectif pédagogique est de démontrer :

* Dockerisation
* architecture microservices REST
* Kubernetes
* sécurité du cluster
* persistance PostgreSQL
* déploiement cloud sur GKE

**URL cloud finale :** [http://35.244.178.177](http://35.244.178.177)

> 📸 **[SCREENSHOT 1 – Application accessible depuis l’IP cloud]**

---

## 2) Architecture globale

```text
valentine-project/
├── frontend-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/example/frontendservice/
│   │   │   │       └── FrontendServiceApplication.java
│   │   │   └── resources/
│   │   │       ├── application.properties
│   │   │       └── static/
│   │   │           ├── index.html
│   │   │           ├── style.css
│   │   │           ├── script.js
│   │   │           ├── envelope.png
│   │   │           ├── yes.png
│   │   │           ├── no.png
│   │   │           ├── cat_heart.gif
│   │   │           ├── cat_dance.gif
│   │   │           └── ...
│   ├── Dockerfile
│   ├── pom.xml
│   └── .dockerignore
│
├── message-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/example/messageservice/
│   │   │   │       ├── MessageServiceApplication.java
│   │   │   │       ├── controller/
│   │   │   │       │   └── MessageController.java
│   │   │   │       ├── model/
│   │   │   │       │   └── MessageResponse.java
│   │   │   │       └── service/
│   │   │   │           └── MessageService.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   ├── Dockerfile
│   ├── pom.xml
│   └── .dockerignore
│
├── response-service/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/example/responseservice/
│   │   │   │       ├── ResponseServiceApplication.java
│   │   │   │       ├── controller/
│   │   │   │       │   └── ResponseController.java
│   │   │   │       ├── model/
│   │   │   │       │   ├── ValentineResponse.java
│   │   │   │       │   └── ResponseRequest.java
│   │   │   │       ├── repository/
│   │   │   │       │   └── ValentineResponseRepository.java
│   │   │   │       └── service/
│   │   │   │           └── ResponseService.java
│   │   │   └── resources/
│   │   │       ├── application.properties
│   │   │       └── data.sql
│   ├── Dockerfile
│   ├── pom.xml
│   └── .dockerignore
│
├── k8s/
│   ├── namespace.yaml
│   ├── frontend-deployment.yaml
│   ├── frontend-service.yaml
│   ├── message-deployment.yaml
│   ├── message-service.yaml
│   ├── response-deployment.yaml
│   ├── response-service.yaml
│   ├── postgres-secret.yaml
│   ├── postgres-configmap.yaml
│   ├── postgres-pvc.yaml
│   ├── postgres-deployment.yaml
│   ├── postgres-service.yaml
│   ├── ingress.yaml
│   ├── serviceaccount.yaml
│   ├── role.yaml
│   ├── rolebinding.yaml
│   └── networkpolicy.yaml
│
├── README.md
└── .gitignore

```

### Frontend Service

Interface utilisateur HTML/CSS/JS servie par Spring Boot.

### Message Service

Microservice REST qui expose :

* `GET /api/message`

Il renvoie le message Valentine affiché dans le frontend.

### Response Service

Microservice REST qui expose :

* `POST /api/responses`
* `GET /api/responses`

Il sauvegarde :

* prénom
* réponse
* date/heure

### PostgreSQL

Base de données persistante dans Kubernetes.

### Ingress

Point d’entrée HTTP unique sur GKE.

> 📸 **[SCREENSHOT 2 – Schéma architecture microservices]**

---

## 3) Dockerisation

Chaque service possède son propre `Dockerfile`.

Exemple :

```dockerfile
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY build/libs/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

### Build Gradle

```bash
cd frontend-service
.\gradlew.bat clean build
```

### Build Docker

```bash
docker build -t pgassai/frontend-service:latest ./frontend-service
docker build -t pgassai/message-service:latest ./message-service
docker build -t pgassai/response-service:latest ./response-service
```

### Push Docker Hub

```bash
docker push pgassai/frontend-service:latest
docker push pgassai/message-service:latest
docker push pgassai/response-service:latest
```

> 📸 **[SCREENSHOT 3 – Docker build réussi]**
> 📸 **[SCREENSHOT 4 – Docker Hub repositories]**

---

## 4) Déploiement Kubernetes local

### Namespace

```yaml
apiVersion: v1
kind: Namespace
metadata:
  name: valentine
```

### Déploiement

* frontend-service
* message-service
* response-service
* postgres

### Services

* ClusterIP pour les microservices
* Ingress pour l’accès externe

### Persistance

* PVC PostgreSQL

### Secret

* credentials PostgreSQL

### RBAC

* service account dédié
* role
* rolebinding



---

## 5) Sécurité Kubernetes

### RBAC

Le `response-service` utilise :

* `serviceAccountName: valentine-sa`

### Secret

Les identifiants PostgreSQL sont stockés dans :

* `postgres-secret`

### NetworkPolicy

Accès PostgreSQL limité au `response-service`.


---

## 6) Déploiement cloud GKE

### Connexion

```bash
gcloud auth login
gcloud config set project my-valentine-project-492523
```

### Création du cluster

```bash
gcloud container clusters create valentine-cluster --zone europe-west9-a --num-nodes 2
```

### Credentials

```bash
gcloud container clusters get-credentials valentine-cluster --zone europe-west9-a
```

### Déploiement

```bash
kubectl apply -f k8s/
```

### Vérification

```bash
kubectl get nodes
kubectl get ingress -n valentine
```

Résultat final :

```text
http://35.244.178.177
```


---

## 7) Base de données PostgreSQL

### Connexion

```bash
kubectl exec -it deployment/postgres -n valentine -- psql -U postgres -d valentine_db
```

### Voir les tables

```sql
\dt
```

### Voir les réponses

```sql
SELECT * FROM responses;
```

Exemple :

```text
  id | answer |         created_at         |  name
----+--------+----------------------------+--------
  1 | YES    | 2026-04-07 03:09:45.543779 | precy
  2 | YES    | 2026-04-07 03:11:34.115092 | test 2
```

---

## 8) Logs et supervision

### Logs frontend

```bash
kubectl logs deployment/frontend-service -n valentine
```

### Logs message-service

```bash
kubectl logs deployment/message-service -n valentine
```

### Logs response-service

```bash
kubectl logs deployment/response-service -n valentine
```

### Logs PostgreSQL

```bash
kubectl logs deployment/postgres -n valentine
```

---

## 9) Difficultés rencontrées

* erreurs Gradle (`JpaRepository`, JPA)
* mismatch noms de classes Spring Boot
* `runAsNonRoot`
* `CrashLoopBackOff`
* probes trop agressives
* mémoire insuffisante
* Ingress GKE vs nginx
* IP publique GKE

---

## 10) Conclusion

Le projet démontre avec succès :

* microservices REST
* frontend + backend + DB
* Docker
* Kubernetes
* sécurité
* persistance
* déploiement cloud GKE

L’application est maintenant accessible publiquement et les réponses sont persistées dans PostgreSQL avec timestamp.

**Lien final :** [http://35.244.178.177](http://35.244.178.177)

