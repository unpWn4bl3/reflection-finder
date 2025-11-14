import burp.api.montoya.BurpExtension;
import burp.api.montoya.MontoyaApi;

public class Extension implements BurpExtension {
    @Override
    public void initialize(MontoyaApi montoyaApi) {
        montoyaApi.extension().setName("Decoded Params Reflex");
        // 在响应查看器中注册标签页工厂
        montoyaApi.userInterface().registerHttpResponseEditorProvider(new ResponseEditor(montoyaApi));
    }
}