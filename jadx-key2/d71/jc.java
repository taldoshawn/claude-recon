package d71;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jc implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ jd CG;

    public /* synthetic */ jc(jd jdVar, byte b) {
        this.CF = b;
        this.CG = jdVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        jd jdVar = this.CG;
        switch (b) {
            case 0:
                KeyEvent keyEvent = (KeyEvent) obj;
                p69.g gVar = jdVar.G;
                boolean z = false;
                if (gVar != null && ((Boolean) gVar.invoke(keyEvent)).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                String str = (String) obj;
                p69.g gVar2 = jdVar.J;
                boolean z8 = false;
                if (gVar2 != null && ((Boolean) gVar2.invoke(str)).booleanValue()) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
        }
    }
}
