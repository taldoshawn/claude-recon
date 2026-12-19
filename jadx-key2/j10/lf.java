package j10;

import j18.d59;
import j18.df4;

/* JADX INFO: loaded from: classes2.dex */
public final class lf {
    public static final long C;
    public final nl B;

    static {
        p80.h hVar = p80.j.CG;
        C = p80.l.W(3, p80.m.SECONDS);
    }

    public lf(nl nlVar) {
        this.B = nlVar;
    }

    public final Enum B(String str, ld ldVar) {
        Object objC = ldVar.CG;
        p51.j.F(objC);
        if (!ldVar.CJ) {
            ldVar.CJ = true;
            objC = C(str, new ld(this, ldVar, (byte) 1));
            p59.b bVar = p59.b.CF;
            if (objC == bVar) {
                return bVar;
            }
        }
        lc lcVar = (lc) objC;
        if (lcVar != null) {
            return lcVar.B();
        }
        return null;
    }

    public final Object C(String str, ld ldVar) {
        Object objC2 = ldVar.CG;
        p51.j.F(objC2);
        if (!ldVar.CJ) {
            i97.l1 l1Var = new i97.l1(this, str, (byte) 25);
            ldVar.CJ = true;
            objC2 = p90.b9.C2(C, l1Var, ldVar);
            p59.b bVar = p59.b.CF;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        d59 d59Var = (d59) objC2;
        if (d59Var == null) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.C("session kind unknown: read failed or timed out", new g59.b2[0], "Log");
        }
        if (d59Var != null) {
            return new lc(d59Var.B48() ? k26.bk.CF : k26.bk.CG, df4.F(d59Var));
        }
        return null;
    }
}
