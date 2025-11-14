import burp.api.montoya.MontoyaApi
import burp.api.montoya.http.message.HttpRequestResponse
import burp.api.montoya.http.message.responses.HttpResponse
import burp.api.montoya.ui.Selection
import burp.api.montoya.ui.editor.extension.EditorCreationContext
import burp.api.montoya.ui.editor.extension.ExtensionProvidedHttpResponseEditor
import burp.api.montoya.ui.editor.extension.HttpResponseEditorProvider

import javax.swing.*
import java.awt.*

class ResponseEditor(val montoyaApi:MontoyaApi): HttpResponseEditorProvider {
    private val api: MontoyaApi = montoyaApi

    override fun provideHttpResponseEditor(creationContext: EditorCreationContext?): ExtensionProvidedHttpResponseEditor? {
        return Editor(api)
    }

    private class Editor(val montoyaApi: MontoyaApi):ExtensionProvidedHttpResponseEditor {
        private val api: MontoyaApi = montoyaApi
        private var requestResponse: HttpRequestResponse? = null
        private var jTabbedPane: JTabbedPane? = JTabbedPane()

        override fun getResponse(): HttpResponse? {
            return requestResponse?.response()
        }

        override fun setRequestResponse(requestResponse: HttpRequestResponse?) {
            this.requestResponse = requestResponse
        }

        override fun isEnabledFor(requestResponse: HttpRequestResponse?): Boolean {
            return true
        }

        override fun caption(): String? {
            return "Reflection"
        }

        override fun uiComponent(): Component? {
            return jTabbedPane
        }

        override fun selectedData(): Selection? {
            return null
        }

        override fun isModified(): Boolean {
            return false
        }

    }
}