package e32;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class gm implements p93.q {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k0 CG;

    public /* synthetic */ gm(k0 k0Var, byte b) {
        this.CF = b;
        this.CG = k0Var;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        k0 k0Var = this.CG;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                c9 c9VarRN = k0Var.RN();
                String strTQ = k0Var.TQ();
                e00.dz dzVar = new e00.dz(k0Var.KM, false, (byte) 9);
                Iterator it = p52.b2.DT(((e38.cm) c9VarRN.B).C1.CJ).iterator();
                while (it.hasNext()) {
                    ((p90.b0) ((p90.z) it.next())).C5(new e38.c1(strTQ, dzVar));
                }
                break;
            default:
                k32.dn dnVar = (k32.dn) obj;
                String str = dnVar != null ? dnVar.B : null;
                if (((Boolean) k0Var.KX.getValue()).booleanValue()) {
                    k0Var.Q4.BN(new d98.lf((Object) k0Var, (Object) str, (byte) 16));
                }
                break;
        }
        return b2Var;
    }
}
