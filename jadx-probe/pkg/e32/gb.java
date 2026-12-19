package e32;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gb implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k0 CG;
    public final /* synthetic */ hm CH;

    public /* synthetic */ gb(k0 k0Var, hm hmVar, byte b) {
        this.CF = b;
        this.CG = k0Var;
        this.CH = hmVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                k0 k0Var = this.CG;
                hm hmVar = this.CH;
                byte b44 = 1;
                if (!k0Var.B95(hmVar)) {
                    String string = p79.x.FG(hmVar.B.D).toString();
                    k0Var.KL.B(null, true, new gb(k0Var, hmVar, b44), null);
                    k0Var.B84(null);
                    k0Var.M7 = true;
                    k0Var.RX.D(new e09.d(0, k0Var, null, "", "ced328bc7720", 0, (byte) 24));
                    String strS9 = k0Var.S9();
                    g21.k kVar = k0Var.JZ.B;
                    k2.C.getClass();
                    k0Var.Q4.BN(new jw(g21.p.N(kVar, k2.K()), k0Var, strS9, hmVar, string));
                } else {
                    if (k0Var.XS()) {
                        k0Var.M9 = true;
                    } else {
                        k0Var.B91(true);
                    }
                    k0Var.PS(false);
                }
                break;
            default:
                c9 c9VarRN = this.CG.RN();
                List list = this.CH.B.F;
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    hashSet.add(new k32.cp(((c84.cq) it.next()).MB()));
                }
                c9VarRN.BD(hashSet, p52.bc_.CF);
                break;
        }
        return b2Var;
    }
}
