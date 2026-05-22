package br.com.codex.mrdoc.presentation

import javafx.application.Application
import javafx.fxml.FXMLLoader
import javafx.scene.Scene
import javafx.stage.Stage

class MainApp : Application() {
    override fun start(stage: Stage) {
        val loader = FXMLLoader(MainApp::class.java.getResource("/br/com/codex/mrdoc/presentation/view/HomeView.fxml"))
        val scene = Scene(loader.load(), 1120.0, 720.0)
        scene.stylesheets.add(
            MainApp::class.java.getResource("/br/com/codex/mrdoc/presentation/styles/mrdoc.css")!!.toExternalForm()
        )

        stage.title = "Mr.Doc"
        stage.minWidth = 1040.0
        stage.minHeight = 680.0
        stage.scene = scene
        stage.show()
    }
}

fun main() {
    Application.launch(MainApp::class.java)
}
