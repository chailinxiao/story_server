def remoteConfig = [:]
remoteConfig.name = "my-server"
remoteConfig.host = "${REMOTE_HOST}"
remoteConfig.user = "${REMOTE_USER}"
remoteConfig.allowAnyHosts = true

node {
  withCredentials([
      sshUserPrivateKey(credentialsId: "${REMOTE_CRED}",
      keyFileVariable: 'privateKeyFilePath')]
  ) {

    remoteConfig.identityFile = privateKeyFilePath

    stage("检出") {
      checkout([$class: 'GitSCM',
      branches: [[name: GIT_BUILD_REF]],
      userRemoteConfigs: [[
        url: GIT_REPO_URL,
        credentialsId: CREDENTIALS_ID
      ]]])
    }

    stage("打包") {
      sh 'mvn clean package -Dmaven.test.skip=true -Pprod'
    }

    stage("部署") {
      sshPut(remote: remoteConfig, from: 'target/story.prod.jar', into: '/web/java/')
      sshCommand(remote: remoteConfig, command: 'for i in {1..5}; do echo -n \"Loop \$i \"; date ; sleep 1; done')
    }

  }
}