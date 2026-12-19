package f92;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c8 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ cj CG;

    public /* synthetic */ c8(cj cjVar, byte b) {
        this.CF = b;
        this.CG = cjVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        cj cjVar = this.CG;
        switch (b) {
            case 0:
                return cjVar.J().K();
            case 1:
                return Boolean.valueOf(g36.s.F((g36.n) cjVar.H.B.invoke()));
            default:
                boolean z = cjVar.K;
                p52.bc_ bc_Var = p52.bc_.CF;
                return z ? (Set) cj.D(bc_Var, cjVar.H.BX, "asking the app") : bc_Var;
        }
    }
}
