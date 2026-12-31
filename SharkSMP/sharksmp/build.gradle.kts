dependencies {
    compileOnly("io.papermc.paper:paper-api:1.21.11-R0.1-SNAPSHOT")
}

tasks.jar {
    archiveBaseName.set("SharkSMP")
    manifest {
        attributes["Implementation-Version"] = project.version
    }
}
