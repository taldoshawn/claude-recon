package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f8 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.b CG;
    public final /* synthetic */ p69.b CH;
    public final /* synthetic */ p69.b CJ;

    public /* synthetic */ f8(p69.b bVar, p69.b bVar2, p69.b bVar3, byte b) {
        this.CF = b;
        this.CG = bVar;
        this.CH = bVar2;
        this.CJ = bVar3;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p69.b bVar = this.CJ;
        p69.b bVar2 = this.CH;
        p69.b bVar3 = this.CG;
        switch (b) {
            case 0:
                if (bVar3 != null) {
                    bVar3.invoke();
                } else {
                    bVar2.invoke();
                    if (bVar != null) {
                        bVar.invoke();
                    }
                }
                return b2Var;
            case 1:
                bVar3.invoke();
                bVar2.invoke();
                bVar.invoke();
                return b2Var;
            case 2:
                if (!((Boolean) bVar3.invoke()).booleanValue() || !((Boolean) bVar2.invoke()).booleanValue()) {
                    bVar.invoke();
                }
                return b2Var;
            default:
                int iIntValue = ((Number) bVar3.invoke()).intValue() - ((Number) bVar2.invoke()).intValue();
                int iIntValue2 = iIntValue - ((Number) bVar.invoke()).intValue();
                if (iIntValue2 <= 0) {
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                    iIntValue2 = iIntValue;
                }
                return Float.valueOf(iIntValue2);
        }
    }
}
