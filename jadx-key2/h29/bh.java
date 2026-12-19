package h29;

import h9.cf;
import k67.dk;
import k67.dz;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class bh implements p69.b {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ p69.b CG;
    public final /* synthetic */ cf CH;
    public final /* synthetic */ h9.c6 CJ;

    public /* synthetic */ bh(p69.b bVar, h9.c6 c6Var, cf cfVar) {
        this.CG = bVar;
        this.CJ = c6Var;
        this.CH = cfVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        h9.c6 c6Var = this.CJ;
        cf cfVar = this.CH;
        p69.b bVar = this.CG;
        switch (b) {
            case 0:
                bVar.invoke();
                c6Var.setValue(Boolean.TRUE);
                d37.b5.X(1, cfVar);
                return p51.b2.B;
            default:
                Object objInvoke = bVar.invoke();
                boolean z = false;
                if (cfVar.N() > ((Number) bVar.invoke()).intValue()) {
                    dk dkVar = dz.B;
                    if (!((Boolean) ((p69.g) c6Var.getValue()).invoke(Integer.valueOf(cfVar.N()))).booleanValue()) {
                        z = true;
                    }
                }
                return new p51.k(objInvoke, Boolean.valueOf(z));
        }
    }

    public /* synthetic */ bh(p69.b bVar, cf cfVar, h9.c6 c6Var) {
        this.CG = bVar;
        this.CH = cfVar;
        this.CJ = c6Var;
    }
}
