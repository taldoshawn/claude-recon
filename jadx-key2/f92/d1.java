package f92;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d1 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d6 CG;

    public /* synthetic */ d1(d6 d6Var, byte b) {
        this.CF = b;
        this.CG = d6Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        d6 d6Var = this.CG;
        switch (b) {
            case 0:
                Collection collectionValues = d6Var.CH.values();
                collectionValues.getClass();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    ((d2) it.next()).B.J(null);
                }
                return p51.b2.B;
            default:
                return (Boolean) ((cj) d6Var.CF).H.BC.invoke(Boolean.TRUE);
        }
    }
}
