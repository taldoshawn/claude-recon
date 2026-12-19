package d71;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public final class jp extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public final /* synthetic */ jj CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jp(jj jjVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CJ = jjVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        hd hdVar;
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        jj jjVar = this.CJ;
        switch (b) {
            case 0:
                p51.j.F(obj);
                jg jgVar = jjVar.B;
                h9.cf cfVar = jgVar.R;
                jj jjVar2 = jgVar.J;
                if (jjVar2 != null) {
                    jgVar.J = null;
                    jgVar.L();
                    jg.G(jjVar2);
                    p96.f fVar = jgVar.K;
                    if (fVar != null) {
                        p90.b9.Q(fVar, null);
                    }
                    jgVar.K = null;
                    cfVar.P(cfVar.N() + 1);
                    jgVar.D.invoke();
                }
                break;
            default:
                p51.j.F(obj);
                q qVar = jjVar.H;
                WebView webView = (WebView) qVar.B.K3.getValue();
                if (webView != null) {
                    qVar.getClass();
                    k84.b9 b9Var = webView instanceof k84.b9 ? (k84.b9) webView : null;
                    if (b9Var != null && (hdVar = qVar.M) != null && hdVar.C == b9Var) {
                        b9Var.KX = null;
                        hdVar.C = null;
                        hdVar.D = null;
                    }
                    qVar.Q(null, webView);
                }
                jd jdVarC = jjVar.C();
                if (jdVarC != null) {
                    jdVarC.F.CH = null;
                }
                break;
        }
        return b2Var;
    }
}
