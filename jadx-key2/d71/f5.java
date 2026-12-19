package d71;

import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public final class f5 extends k84.dh {
    public boolean F;
    public final /* synthetic */ String G;
    public final /* synthetic */ String H;
    public final /* synthetic */ p90.b0 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(k84.dk dkVar, k84.hn hnVar, String str, String str2, p90.b0 b0Var) {
        super(dkVar, hnVar);
        this.G = str;
        this.H = str2;
        this.J = b0Var;
    }

    @Override // k84.dh
    public final boolean D(Uri uri) {
        return p70.q.H(uri.toString(), this.G.concat("?kept")) || p70.q.H(uri.toString(), k84.r.F("text/html"));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        if (this.F) {
            return;
        }
        this.F = true;
        if (webView != null) {
            webView.evaluateJavascript(this.H, null);
        }
    }

    @Override // k84.dh, android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        this.J.C5(null);
        return true;
    }
}
