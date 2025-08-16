Multi-Microservices DevOps Starter (FULL)
========================================

Contents:
- user-service (Spring Boot, Java 17)
- todo-service (Spring Boot, Java 17)
- frontend (React + Vite)
- docker-compose for local development with Postgres
- Kubernetes manifests (Namespace, StatefulSet, Deployments, Services, Ingress)
- Jenkinsfile for CI/CD (build, push, deploy)

Notes:
- Replace 'your-dockerhub-username' placeholders before pushing images.
- Jenkins credentials required: dockerhub-creds (user/pass), kubeconfig (file).