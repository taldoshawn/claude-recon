package f4;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bm implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ cf CG;

    public /* synthetic */ bm(cf cfVar, byte b) {
        this.CF = b;
        this.CG = cfVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        cf cfVar = this.CG;
        switch (b) {
            case 0:
                m1.bh bhVar = (m1.bh) obj;
                d6 d6VarG = cfVar.G();
                if (d6VarG != null) {
                    d6VarG.D = bhVar;
                }
                return b2Var;
            case 1:
                h9.cj cjVar = cfVar.Z;
                n9.b4 b4Var = (n9.b4) obj;
                String str = b4Var.B.CG;
                n4.l lVar = cfVar.M;
                if (!p70.q.H(str, lVar != null ? lVar.CG : null)) {
                    cfVar.N.setValue(c0.CF);
                    if (((Boolean) cjVar.getValue()).booleanValue()) {
                        cjVar.setValue(Boolean.FALSE);
                    } else {
                        cfVar.X.setValue(Boolean.FALSE);
                    }
                }
                long j = n4.br.C;
                cfVar.J(j);
                cfVar.H(j);
                cfVar.B0.invoke(b4Var);
                cfVar.C.C();
                return b2Var;
            case 2:
                cfVar.W.C(((n9.m) obj).B);
                return b2Var;
            case 3:
                return Boolean.valueOf(cfVar.W.C(((n9.m) obj).B));
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                cfVar.V.setValue(bool);
                return b2Var;
        }
    }
}
