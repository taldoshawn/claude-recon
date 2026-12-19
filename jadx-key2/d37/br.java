package d37;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class br implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ n CG;
    public final /* synthetic */ p69.b CH;

    public /* synthetic */ br(n nVar, p69.b bVar, byte b) {
        this.CF = b;
        this.CG = nVar;
        this.CH = bVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p69.b bVar = this.CH;
        n nVar = this.CG;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) bVar.invoke()).booleanValue();
                nVar.getClass();
                k.C.getClass();
                g21.n nVarDM = k.DM();
                g21.k kVar = nVar.B;
                return Boolean.valueOf(zBooleanValue ? g21.p.N(kVar, nVarDM) : g21.p.C(kVar, nVarDM));
            case 1:
                boolean zBooleanValue2 = ((Boolean) bVar.invoke()).booleanValue();
                k.C.getClass();
                g21.n nVarCR = k.CR();
                g21.k kVar2 = nVar.B;
                return Boolean.valueOf(zBooleanValue2 ? g21.p.N(kVar2, nVarCR) : g21.p.C(kVar2, nVarCR));
            case 2:
                boolean zBooleanValue3 = ((Boolean) bVar.invoke()).booleanValue();
                k.C.getClass();
                g21.n nVarB2 = k.B2();
                g21.k kVar3 = nVar.B;
                return Boolean.valueOf(zBooleanValue3 ? g21.p.N(kVar3, nVarB2) : g21.p.C(kVar3, nVarB2));
            case 3:
                boolean zBooleanValue4 = ((Boolean) bVar.invoke()).booleanValue();
                k.C.getClass();
                g21.n nVarBK = k.BK();
                g21.k kVar4 = nVar.B;
                return Boolean.valueOf(zBooleanValue4 ? g21.p.N(kVar4, nVarBK) : g21.p.C(kVar4, nVarBK));
            default:
                boolean zBooleanValue5 = ((Boolean) bVar.invoke()).booleanValue();
                k.C.getClass();
                g21.n nVarDW = k.DW();
                g21.k kVar5 = nVar.B;
                return Boolean.valueOf(zBooleanValue5 ? g21.p.N(kVar5, nVarDW) : g21.p.C(kVar5, nVarDW));
        }
    }
}
