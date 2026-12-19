package d71;

import android.net.Uri;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public class hz extends k84.df {
    public final p69.b B;
    public final p69.b C;
    public final b2 D;
    public final p69.g F;
    public final p69.g G;

    public hz(p69.b bVar, p69.b bVar2, b2 b2Var, p69.g gVar, p69.g gVar2) {
        this.B = bVar;
        this.C = bVar2;
        this.D = b2Var;
        this.F = gVar;
        this.G = gVar2;
    }

    @Override // k84.df, android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        if (((Boolean) this.F.invoke(permissionRequest)).booleanValue()) {
            return;
        }
        b2 b2Var = this.D;
        if (b2Var == null) {
            permissionRequest.deny();
            return;
        }
        d69.g1 g1Var = (d69.g1) b2Var.D;
        Uri origin = permissionRequest.getOrigin();
        origin.getClass();
        if (d4.B(origin).B(((d68.bm) b2Var.C).K0)) {
            String[] resources = permissionRequest.getResources();
            resources.getClass();
            if (p70.q.H(resources.length == 1 ? resources[0] : null, "android.webkit.resource.AUDIO_CAPTURE") && g1Var.B8((k84.b9) b2Var.B)) {
                rj rjVar = new rj(permissionRequest, (byte) 0);
                g1Var.C(false);
                if (g1Var.MJ.C()) {
                    g1Var.MK.setValue(rjVar);
                    return;
                } else {
                    rjVar.invoke(Boolean.FALSE);
                    return;
                }
            }
        }
        permissionRequest.deny();
    }

    @Override // k84.df, android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        p69.j jVar = (p69.j) this.C.invoke();
        if (jVar == null || !((Boolean) this.B.invoke()).booleanValue()) {
            jVar = null;
        }
        if (jVar == null || fileChooserParams == null) {
            valueCallback.onReceiveValue(null);
            return true;
        }
        this.G.invoke(Boolean.TRUE);
        jVar.invoke(new k35.d(new hx(this, valueCallback, (byte) 0), new d64.dx(this, (byte) 11)), fileChooserParams);
        return true;
    }
}
