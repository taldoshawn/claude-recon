package f92;

import f88.ks;
import f88.kt;
import f88.kw;
import f88.m0;
import f88.tp;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes5.dex */
public final class gl implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ gm CG;

    public /* synthetic */ gl(gm gmVar, byte b) {
        this.CF = b;
        this.CG = gmVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.g
    public final Object invoke(Object obj) {
        Object objPrevious;
        byte b = this.CF;
        gm gmVar = this.CG;
        switch (b) {
            case 0:
                tp tpVar = (tp) obj;
                String str = tpVar.C;
                String strCJ = ((gf) gmVar.CG).B.CJ();
                String strB3 = strCJ != null ? p70.q.H(str, strCJ) : false ? null : gmVar.B3(tpVar);
                if (strB3 != null) {
                    return new k32.d5(strB3);
                }
                return null;
            default:
                String str2 = ((k32.d5) obj).B;
                p83.j jVarC9 = ((gf) gmVar.CG).B.C9();
                ListIterator listIterator = jVarC9.listIterator(((p52.b) jVarC9).B());
                while (true) {
                    objPrevious = null;
                    if (listIterator.hasPrevious()) {
                        objPrevious = listIterator.previous();
                        kw kwVar = (kw) objPrevious;
                        if (kwVar instanceof kt) {
                            kt ktVar = (kt) kwVar;
                            m0 m0Var = ktVar.KB;
                            m0Var.getClass();
                            if ((m0Var instanceof ks) || !p70.q.H(ktVar.CG.B, str2) || !m0Var.XP()) {
                            }
                        }
                    }
                }
                return Boolean.valueOf(((kt) objPrevious) != null);
        }
    }
}
