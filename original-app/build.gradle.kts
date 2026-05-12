// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false

    // <<< CORREÇÃO AQUI: Adicionando o plugin do Compose no nível do projeto
    // É aqui que definimos a versão dele.
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.0" apply false
}