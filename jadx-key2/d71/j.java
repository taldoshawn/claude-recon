package d71;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends WebView.VisualStateCallback {
    public final /* synthetic */ byte B;
    public final /* synthetic */ p90.s C;

    public /* synthetic */ j(p90.s sVar, byte b) {
        this.B = b;
        this.C = sVar;
    }

    @Override // android.webkit.WebView.VisualStateCallback
    public final void onComplete(long j) {
        byte b = this.B;
        p51.b2 b2Var = p51.b2.B;
        p90.s sVar = this.C;
        switch (b) {
            case 0:
                sVar.resumeWith(b2Var);
                break;
            default:
                if (sVar.W() instanceof p90.ct) {
                    sVar.resumeWith(b2Var);
                }
                break;
        }
    }
}
