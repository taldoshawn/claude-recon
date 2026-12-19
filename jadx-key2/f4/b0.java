package f4;

import e4.f3;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ d9 CG;
    public final /* synthetic */ p69.g CH;

    public /* synthetic */ b0(d9 d9Var, p69.g gVar, byte b) {
        this.CF = b;
        this.CG = d9Var;
        this.CH = gVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p69.g gVar = this.CH;
        d9 d9Var = this.CG;
        switch (b) {
            case 0:
                n4.bn bnVar = (n4.bn) obj;
                if (d9Var != null) {
                    d9Var.B.setValue(bnVar);
                }
                if (gVar != null) {
                    gVar.invoke(bnVar);
                }
                return p51.b2.B;
            default:
                d9Var.D.add(gVar);
                return new f3(d9Var, gVar, (byte) 9);
        }
    }
}
