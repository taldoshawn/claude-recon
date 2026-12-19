package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lp implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.k CG;
    public final /* synthetic */ h14.fw CH;

    public /* synthetic */ lp(p69.k kVar, h14.fw fwVar, byte b) {
        this.CF = b;
        this.CG = kVar;
        this.CH = fwVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        h14.fw fwVar = this.CH;
        p69.k kVar = this.CG;
        h9.m mVar = (h9.m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                if (!g51.d.J9(mVar, iIntValue)) {
                    ((h9.bf) mVar).C4();
                } else {
                    kVar.invoke(fwVar, mVar, 0);
                }
                break;
            case 1:
                if (!g51.d.J9(mVar, iIntValue)) {
                    ((h9.bf) mVar).C4();
                } else {
                    kVar.invoke(fwVar, mVar, 0);
                }
                break;
            case 2:
                h9.bf bfVar = (h9.bf) mVar;
                if (!bfVar.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                    bfVar.C4();
                } else {
                    kVar.invoke(fwVar, bfVar, 0);
                }
                break;
            default:
                if (!g51.d.J9(mVar, iIntValue)) {
                    ((h9.bf) mVar).C4();
                } else {
                    kVar.invoke(fwVar, mVar, 0);
                }
                break;
        }
        return b2Var;
    }
}
