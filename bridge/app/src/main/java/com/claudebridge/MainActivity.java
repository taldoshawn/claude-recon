package com.claudebridge;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private void addText(LinearLayout root, String text, float size, boolean bold) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, size);
        if (bold) {
            tv.setTypeface(tv.getTypeface(), android.graphics.Typeface.BOLD);
        }
        tv.setTextIsSelectable(true);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.bottomMargin = (int) (12 * getResources().getDisplayMetrics().density);
        root.addView(tv, lp);
    }

    private String daemonCommand() {
        String dir = getApplicationInfo().nativeLibraryDir + "/libclaudebridge.so";
        return "su -c 'mkdir -p /data/local/tmp/claudebridge && cp " + dir
                + " /data/local/tmp/claudebridge/libclaudebridge.so && chmod 755 /data/local/tmp/claudebridge/libclaudebridge.so"
                + " && /data/local/tmp/claudebridge/libclaudebridge.so'";
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = (int) (20 * getResources().getDisplayMetrics().density);
        root.setPadding(pad, pad, pad, pad);

        addText(root, "Claude Bridge", 24, true);
        addText(root, "Módulo LSPosed para com.anthropic.claude.\n"
                + "Mantém o app oficial intacto e troca apenas o transporte até o opencode local (DeepSeek).", 15, false);

        addText(root, "1. Ativação no LSPosed/Vector", 18, true);
        addText(root, "• Ative o módulo Claude Bridge.\n"
                + "• Marque o escopo com.anthropic.claude.\n"
                + "• Force a parada do Claude e abra de novo.", 14, false);

        addText(root, "2. Daemon (root)", 18, true);
        addText(root, "O daemon escuta em 127.0.0.1:443, mata o mitm_observer antigo, "
                + "traduz as completions para o opencode e injeta hosts/CA no namespace do Claude.", 14, false);

        final String cmd = daemonCommand();
        addText(root, cmd, 12, false);

        Button copy = new Button(this);
        copy.setText("Copiar comando do daemon");
        copy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ClipboardManager cm = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                cm.setPrimaryClip(ClipData.newPlainText("claudebridge", cmd));
                Toast.makeText(MainActivity.this, "Comando copiado", Toast.LENGTH_SHORT).show();
            }
        });
        root.addView(copy);

        Button launch = new Button(this);
        launch.setText("Iniciar daemon como root");
        launch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startDaemon();
            }
        });
        root.addView(launch);

        addText(root, "Log: /data/local/tmp/claudebridge/daemon.log\n"
                + "Parar: /data/local/tmp/claudebridge/libclaudebridge.so --stop", 13, false);

        ScrollView sv = new ScrollView(this);
        sv.addView(root, new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        setContentView(sv);
    }

    private void startDaemon() {
        final String dir = getApplicationInfo().nativeLibraryDir + "/libclaudebridge.so";
        Thread t = new Thread(new Runnable() {
            @Override
            public void run() {
                String msg;
                try {
                    Process p = Runtime.getRuntime().exec(new String[]{
                            "su", "-c", "mkdir -p /data/local/tmp/claudebridge && cp " + dir
                            + " /data/local/tmp/claudebridge/libclaudebridge.so && chmod 755 /data/local/tmp/claudebridge/libclaudebridge.so"
                            + " && /data/local/tmp/claudebridge/libclaudebridge.so"
                    });
                    int code = p.waitFor();
                    msg = code == 0 ? "Daemon iniciado" : "Falha ao iniciar (exit " + code + ")";
                } catch (Throwable e) {
                    msg = "Erro: " + e;
                }
                final String out = msg;
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        Toast.makeText(MainActivity.this, out, Toast.LENGTH_LONG).show();
                    }
                });
            }
        }, "claudebridge-launch");
        t.start();
    }
}
