plugins {
    id("fuzs.multiloader.multiloader-convention-plugins-common")
}

dependencies {
    // fork of PuzzlesLib in mavenLocal shadows the upstream 26.4.0 jar; ponytail: swap for JitPack once tagged
    compileOnly(files(System.getProperty("user.home") + "/.m2/repository/fuzs/puzzleslib/puzzleslib-common/26.4.0/puzzleslib-common-26.4.0.jar"))
    modCompileOnlyApi(sharedLibs.puzzleslib.common)
    compileOnly("mezz.jei:jei-26.4-common-api:32.3.0.7")
}
