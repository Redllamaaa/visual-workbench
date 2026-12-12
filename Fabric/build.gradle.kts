import fuzs.multiloader.extension.commonProject
import fuzs.multiloader.extension.packageName

plugins {
    id("fuzs.multiloader.multiloader-convention-plugins-fabric")
}

dependencies {
    modApi(sharedLibs.fabricapi.fabric)
    modApi(sharedLibs.puzzleslib.fabric)
    compileOnly("mezz.jei:jei-26.4-common-api:32.3.0.7")
    localRuntime("mezz.jei:jei-26.4-fabric:32.3.0.7")
}

multiloader {
    modFile {
        json {
            entrypoint(
                "jei_mod_plugin",
                "${project.group}.${project.commonProject.packageName}.integration.jei.VisualWorkbenchJEIPlugin"
            )
        }
    }
}
