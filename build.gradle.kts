plugins {
    id("fuzs.multiloader.multiloader-convention-plugins-root")
}

// fork of PuzzlesLib via JitPack; ponytail: bump the commit when the fork changes
subprojects {
    configurations.configureEach {
        resolutionStrategy.dependencySubstitution {
            for (module in listOf("common", "fabric")) {
                substitute(module("fuzs.puzzleslib:puzzleslib-$module"))
                    .using(module("com.github.Redllamaaa.puzzles-lib:puzzleslib-$module:c5a7475f"))
            }
        }
    }
}
subprojects {
    // JitPack drops the fork's -accesstransformer.cfg; ponytail: drop this if the fork ships it
    configurations.matching { it.name == "accessTransformers" }.configureEach {
        exclude(group = "com.github.Redllamaaa.puzzles-lib")
    }
}
