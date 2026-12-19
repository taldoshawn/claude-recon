package e32;

import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g7 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k0 CG;
    public final /* synthetic */ pp CH;

    public /* synthetic */ g7(k0 k0Var, pp ppVar, byte b) {
        this.CF = b;
        this.CG = k0Var;
        this.CH = ppVar;
    }

    @Override // p69.b
    public final Object invoke() {
        String str;
        byte b = this.CF;
        pp ppVar = this.CH;
        k0 k0Var = this.CG;
        switch (b) {
            case 0:
                ArrayList arrayListB21 = k0Var.B21(ppVar);
                boolean z = true;
                if (!arrayListB21.isEmpty()) {
                    int size = arrayListB21.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayListB21.get(i);
                        i++;
                        e38.bq bqVar = (e38.bq) obj;
                        if ((bqVar instanceof e38.bj) && ((e38.bj) bqVar).BN() == null) {
                            z = false;
                        }
                    }
                }
                return Boolean.valueOf(z);
            default:
                k0Var.B27();
                if (k0Var.VB() == ppVar) {
                    pn pnVarC = ppVar.C();
                    c84.cd cdVar = ppVar.C;
                    String str2 = ppVar.B;
                    pk pkVar = pnVarC instanceof pk ? (pk) pnVarC : null;
                    if (pkVar != null) {
                        str = pkVar.B;
                    } else {
                        hb hbVar = k0Var.M5;
                        str = null;
                        if (hbVar != null) {
                            str = hbVar.B;
                        }
                    }
                    k0.B43(k0Var, ppVar, 4, null, 12);
                    Set setF = ppVar.G() ? e38.b3.F(k0Var.B21(ppVar)) : p52.bc_.CF;
                    String string = k0Var.TX().toString();
                    if (k0Var.B96(ppVar)) {
                        string = null;
                    }
                    if (string == null) {
                        string = "";
                    }
                    if (!ppVar.H()) {
                        String string2 = k0Var.N3.G().CH.toString();
                        k0Var.RX.D(new e04.q(k0Var, ppVar, string, (byte) 22));
                        k0Var.RC(str2, string2);
                        k0Var.NK.D(str2, c00.h.R(cdVar));
                        k0Var.NL.G(str2, ppVar.H, string.length() > 0);
                    }
                    q1 q1VarBB1 = k0Var.BB1(ppVar.G);
                    if (!p70.q.H(q1VarBB1, k0Var.VD())) {
                        k0Var.B82(q1VarBB1);
                        k0Var.N9 = null;
                        k0Var.N8 = ppVar.G();
                    }
                    if (cdVar == c84.cd.CJ && string.length() == 0) {
                        k0Var.B85(str2);
                    }
                    if (ppVar.B()) {
                        k0Var.S5().D4();
                    }
                    k0Var.B44(ppVar);
                    k0Var.RN().S(setF);
                    k0Var.B83(false);
                    k0Var.ZQ(str);
                    String strF = ppVar.F();
                    if (strF == null) {
                        strF = ppVar.B0;
                    }
                    if (strF != null) {
                        k0Var.MF = new hn(k0Var.TQ(), strF, false);
                    }
                    if (!ppVar.G()) {
                        p90.b9.BF(k0Var.CF, null, 0, new d98.rr(k0Var, (byte) 7), 3);
                    }
                }
                return p51.b2.B;
        }
    }
}
