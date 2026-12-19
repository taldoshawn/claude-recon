package k67;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f4 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ f5 CG;

    public /* synthetic */ f4(f5 f5Var, byte b) {
        this.CF = b;
        this.CG = f5Var;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        f5 f5Var = this.CG;
        switch (b) {
            case 0:
                f5Var.P = true;
                j82.fw fwVar = f5Var.K;
                if (fwVar == null) {
                    fwVar = null;
                } else if (!((List) fwVar.CG).isEmpty()) {
                    fwVar = new j82.fw(fwVar.CF, p52.b9.CF, (k2.f) fwVar.CH);
                }
                f5Var.K = fwVar;
                return p51.b2.B;
            default:
                return new k59.f0(f5Var, (byte) 8);
        }
    }
}
