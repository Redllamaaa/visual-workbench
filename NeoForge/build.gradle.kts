plugins {
    id("fuzs.multiloader.multiloader-convention-plugins-neoforge")
}

dependencies {
    modApi(sharedLibs.puzzleslib.neoforge)
    compileOnly("mezz.jei:jei-26.4-common-api:32.3.0.7")
    localRuntime("mezz.jei:jei-26.4-neoforge:32.3.0.7")
}
