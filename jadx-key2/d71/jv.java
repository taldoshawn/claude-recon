package d71;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class jv implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k65.w CG;

    public /* synthetic */ jv(k65.w wVar, p76.n nVar, p70.b5 b5Var) {
        this.CF = (byte) 3;
        this.CG = wVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        k65.w wVar = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(wVar.P());
            case 1:
                boolean z = false;
                if (wVar != null && ((Boolean) wVar.B8.getValue()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                boolean z8 = false;
                if (wVar != null && wVar.P()) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 3:
                wVar.B.getClass();
                return b2Var;
            case 4:
                if (!wVar.B2()) {
                    wVar.G();
                }
                return b2Var;
            case 5:
                return Boolean.valueOf(wVar.B1());
            case 6:
                return Boolean.valueOf(wVar.B2());
            case 7:
                return Boolean.valueOf(wVar.B1());
            default:
                Boolean bool = (Boolean) wVar.B4.getValue();
                bool.booleanValue();
                return bool;
        }
    }

    public /* synthetic */ jv(k65.w wVar, byte b) {
        this.CF = b;
        this.CG = wVar;
    }
}
