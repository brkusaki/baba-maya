package com.brkusaki.babamaya;

import android.os.Bundle;
import android.webkit.WebView;
import androidx.activity.EdgeToEdge;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        registerPlugin(BabaNativePlugin.class);
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        if (getBridge() != null) {
            WebView wv = getBridge().getWebView();
            // Deixa o som da câmera tocar sem precisar tocar na tela
            wv.getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        // Mantém o JavaScript rodando em segundo plano (a câmera/monitor não pode parar)
        if (getBridge() != null) getBridge().getWebView().resumeTimers();
    }
}
