package d71;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public final class pt implements p93.q {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ d69.g1 CH;

    public pt(d69.g1 g1Var, Object obj) {
        this.CH = g1Var;
        this.CG = obj;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        d69.g1 g1Var = this.CH;
        Object obj2 = this.CG;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                j4.x xVar = g1Var.MQ;
                if (!zBooleanValue) {
                    xVar.remove(obj2);
                } else {
                    xVar.add(obj2);
                }
                break;
            default:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                if (obj2 == g1Var.K3.getValue()) {
                    ((WebView) obj2).getSettings().setMediaPlaybackRequiresUserGesture(!zBooleanValue2);
                }
                break;
        }
        return b2Var;
    }

    public pt(Object obj, d69.g1 g1Var, q qVar) {
        this.CG = obj;
        this.CH = g1Var;
    }
}
