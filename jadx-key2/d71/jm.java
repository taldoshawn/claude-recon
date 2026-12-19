package d71;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public final class jm implements p93.q {
    public static final jm CF = new jm();

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        p51.k kVar = (p51.k) obj;
        WebView webView = (WebView) kVar.CF;
        boolean zBooleanValue = ((Boolean) kVar.CG).booleanValue();
        if (webView != null) {
            webView.setVerticalScrollBarEnabled(zBooleanValue);
        }
        return p51.b2.B;
    }
}
