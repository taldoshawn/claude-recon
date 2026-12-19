package d71;

import android.os.Handler;
import android.webkit.ValueCallback;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements ValueCallback {
    public final /* synthetic */ byte B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object F;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, byte b) {
        this.B = b;
        this.C = obj;
        this.D = obj2;
        this.F = obj3;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        byte b = this.B;
        Object obj2 = this.F;
        Object obj3 = this.D;
        Object obj4 = this.C;
        switch (b) {
            case 0:
                Handler handler = (Handler) obj4;
                q qVar = (q) obj3;
                WebView webView = (WebView) obj2;
                if (p70.q.H((String) obj, "true")) {
                    handler.removeCallbacksAndMessages(null);
                    qVar.J(webView);
                    b0.c.Z(webView);
                }
                break;
            default:
                k84.h8 h8Var = (k84.h8) obj4;
                String str = (String) obj2;
                if (h8Var.B0 == ((b09.b) obj3)) {
                    h8Var.B0(str);
                }
                break;
        }
    }
}
