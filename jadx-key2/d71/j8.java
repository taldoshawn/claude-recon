package d71;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class j8 implements p93.q {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d69.g1 CG;

    public /* synthetic */ j8(d69.g1 g1Var, byte b) {
        this.CF = b;
        this.CG = g1Var;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        d69.g1 g1Var = this.CG;
        switch (b) {
            case 0:
                p51.k kVar = (p51.k) obj;
                int iIntValue = ((Number) kVar.CF).intValue();
                List list = (List) kVar.CG;
                if (iIntValue > 0) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        g1Var.C0((q14.b4) it.next());
                    }
                }
                break;
            case 1:
                g1Var.LQ = (d68.f) ((p51.k) obj).CF;
                g1Var.BN();
                break;
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                g1Var.MF.setValue(bool);
                break;
        }
        return b2Var;
    }
}
