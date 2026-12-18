plugins {
    `java-library`
}

dependencies {
    compileOnly(project(":mechanicscore-core"))
    compileOnly(libs.paper)
    compileOnly(libs.geyser)
    // Java 25 resolves type annotations on core classes; core references
    // FoliaScheduler types, so it must be on the compile classpath here too.
    compileOnly(libs.foliaScheduler)
}
