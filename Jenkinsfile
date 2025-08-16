pipeline {
  agent any
  environment {
    DOCKER_USER = "your-dockerhub-username"
    USER_IMG = "${DOCKER_USER}/user-service"
    TODO_IMG = "${DOCKER_USER}/todo-service"
    FRONT_IMG = "${DOCKER_USER}/frontend"
    K8S_NS = "micro"
  }
  stages {
    stage('Checkout') { steps { checkout scm } }
    stage('Build Backends') {
      parallel {
        stage('Build User') { steps { dir('user-service'){ sh 'mvn -q -DskipTests clean package'; sh 'docker build -t ${USER_IMG}:${BUILD_NUMBER} .' } } 
        stage('Build Todo') { steps { dir('todo-service'){ sh 'mvn -q -DskipTests clean package'; sh 'docker build -t ${TODO_IMG}:${BUILD_NUMBER} .' } } 
      }
    }
    stage('Build Frontend') { steps { dir('frontend'){ sh 'npm ci'; sh 'docker build -t ${FRONT_IMG}:${BUILD_NUMBER} .' } } }
    stage('Push Images') {
      steps {
        withCredentials([usernamePassword(credentialsId: 'dockerhub-creds', usernameVariable: 'U', passwordVariable: 'P')]) {
          sh '''
            echo "$P" | docker login -u "$U" --password-stdin
            docker push ${USER_IMG}:${BUILD_NUMBER}
            docker tag ${USER_IMG}:${BUILD_NUMBER} ${USER_IMG}:latest
            docker push ${USER_IMG}:latest
            docker push ${TODO_IMG}:${BUILD_NUMBER}
            docker tag ${TODO_IMG}:${BUILD_NUMBER} ${TODO_IMG}:latest
            docker push ${TODO_IMG}:latest
            docker push ${FRONT_IMG}:${BUILD_NUMBER}
            docker tag ${FRONT_IMG}:${BUILD_NUMBER} ${FRONT_IMG}:latest
            docker push ${FRONT_IMG}:latest
          '''
        }
      }
    }
    stage('Deploy to K8s') {
      steps {
        withCredentials([file(credentialsId: 'kubeconfig', variable: 'KCFG')]) {
          sh '''
            export KUBECONFIG="$KCFG"
            kubectl apply -f k8s/manifests/00-namespace.yaml
            kubectl -n ${K8S_NS} apply -f k8s/manifests/
            kubectl -n ${K8S_NS} set image deploy/user-service user-service=${USER_IMG}:${BUILD_NUMBER} --record || true
            kubectl -n ${K8S_NS} set image deploy/todo-service todo-service=${TODO_IMG}:${BUILD_NUMBER} --record || true
            kubectl -n ${K8S_NS} set image deploy/frontend frontend=${FRONT_IMG}:${BUILD_NUMBER} --record || true
          '''
        }
      }
    }
  }
}