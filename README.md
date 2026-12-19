# TP 30 : Pipeline CI/CD avec Jenkins, GitHub, Docker et ngrok

## Configuration
1. **Jenkins (`http://localhost:8080`) :**
   - `Manage Jenkins -> Tools` : ajouter Maven nommé `maven`.
   - `Manage Jenkins -> Plugins` : installer `GitHub Integration Plugin for Jenkins`.
   - `Manage Jenkins -> System` : renseigner `Published Jenkins URL` = `https://<ngrok-url>`.
2. **Ngrok & Webhook GitHub :**
   - `ngrok config add-authtoken <TOKEN>` puis `ngrok http 8080`.
   - Webhook GitHub (`Settings -> Webhooks -> Add webhook`) : `https://<ngrok-url>/github-webhook/` (`application/json`, push events).
3. **Déploiement :**
   - Pipeline `Jenkinsfile` : Clone → Build (`mvn clean install`) → `docker build` → `docker run -d -p 8585:8282`.
   - Vérification sur `http://localhost:8585/`.


## Captures d'écran d'exécution

### 1. Application `POV-JAVA` active sur le port `8282`
![Application `POV-JAVA` active sur le port `8282`](screenshots/01-pos-app-live.png)

### 2. Pipeline `Jenkinsfile` & `Dockerfile` `POV-JAVA`
![Pipeline `Jenkinsfile` & `Dockerfile` `POV-JAVA`](screenshots/02-jenkinsfile-et-dockerfile.png)

### 3. Tests d'intégration de tous les microservices (`mvnw test`)
![Tests d'intégration de tous les microservices (`mvnw test`)](screenshots/03-tests-maven.png)
