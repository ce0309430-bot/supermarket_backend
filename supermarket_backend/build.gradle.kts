plugins {
    java
    war
}

group = "com.supermarket"
version = "1.0-SNAPSHOT"

repositories {
    maven { url = uri("https://maven.aliyun.com/repository/public") }
    mavenCentral()
}

dependencies {
    implementation("javax.servlet:javax.servlet-api:3.1.0")
    implementation("mysql:mysql-connector-java:8.0.28")
    implementation("com.google.code.gson:gson:2.8.9")
    implementation("org.apache.tomcat.embed:tomcat-embed-core:8.5.82")
    implementation("org.apache.tomcat.embed:tomcat-embed-jasper:8.5.82")
    implementation("org.apache.tomcat.embed:tomcat-embed-el:8.5.82")
}
tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}
