package e32;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ rp CG;

    public /* synthetic */ h(rp rpVar, byte b) {
        this.CF = b;
        this.CG = rpVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        rp rpVar = this.CG;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) rpVar.J.getValue();
                bool.getClass();
                return bool;
            default:
                if (rpVar != null) {
                    rpVar.J.setValue(Boolean.TRUE);
                }
                return p51.b2.B;
        }
    }
}
