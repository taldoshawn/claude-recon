package d71;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h5 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d69.g1 CG;

    public /* synthetic */ h5(d69.g1 g1Var, q qVar) {
        this.CF = (byte) 1;
        this.CG = g1Var;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        d69.g1 g1Var = this.CG;
        switch (b) {
            case 0:
                return new h9(g1Var, (byte) 0);
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                Object value = g1Var.K3.getValue();
                if (value != null) {
                    WebView webView = (WebView) value;
                    k84.cg cgVar = !(webView instanceof k84.cg) ? null : (k84.cg) webView;
                    if (cgVar != null && cgVar.KJ != iIntValue) {
                        cgVar.KJ = iIntValue;
                        if (!cgVar.KL) {
                            cgVar.KL = true;
                            cgVar.post(new k84.cd(cgVar, (byte) 3));
                        }
                    }
                }
                return b2Var;
            case 2:
                WebView webView2 = (WebView) obj;
                boolean z = false;
                if (webView2 != null && webView2 == g1Var.K3.getValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                d69.cj cjVar = (d69.cj) obj;
                g1Var.G(null, cjVar.B, cjVar.C, false);
                return b2Var;
            case 4:
                return new h9(g1Var, (byte) 1);
            default:
                g1Var.MF.setValue(Boolean.TRUE);
                return new h9(g1Var, (byte) 2);
        }
    }

    public /* synthetic */ h5(d69.g1 g1Var, byte b) {
        this.CF = b;
        this.CG = g1Var;
    }
}
