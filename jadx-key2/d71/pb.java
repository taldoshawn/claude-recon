package d71;

import android.view.View;
import android.webkit.WebChromeClient;

/* JADX INFO: loaded from: classes3.dex */
public final class pb extends hz {
    public final hz H;
    public final i05.cj J;
    public final kj K;

    public pb(hz hzVar, i05.cj cjVar, kj kjVar) {
        super(hzVar.B, hzVar.C, hzVar.D, hzVar.F, hzVar.G);
        this.H = hzVar;
        this.J = cjVar;
        this.K = kjVar;
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        this.J.B();
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        this.K.invoke();
        this.J.C(new n5(0, customViewCallback, null, "", "36b076a07d0b", 0, (byte) 3), view);
    }
}
