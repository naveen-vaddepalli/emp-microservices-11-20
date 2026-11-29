def call(String serviceDirectory) {
    dir(serviceDirectory) {
        sh 'mvn -B clean verify'
    }
}
