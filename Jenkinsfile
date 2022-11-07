pipeline {
  agent any
  stages {
    stage('Git Clone') {
      steps {
        checkout([
          $class: 'GitSCM',
          branches: [[name: env.GIT_BUILD_REF]],
          userRemoteConfigs: [[
            url: env.GIT_REPO_URL,
            credentialsId: env.CREDENTIALS_ID
          ]]])
        }
      }

      stage('阶段 2-1') {
        steps {
          useCustomStepPlugin(key: 'SYSTEM:artifact_maven_push', version: 'latest', params: [:])
        }
      }

    }
  }