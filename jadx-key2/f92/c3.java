package f92;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c3 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ cj CG;
    public final /* synthetic */ p90.z CH;

    public /* synthetic */ c3(cj cjVar, p90.z zVar, byte b) {
        this.CF = b;
        this.CG = cjVar;
        this.CH = zVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p90.z zVar = this.CH;
        cj cjVar = this.CG;
        switch (b) {
            case 0:
                cjVar.B(new b6(zVar, (f60.dj) obj, (byte) 3));
                break;
            default:
                dl dlVar = (dl) obj;
                if (dlVar != null && dlVar.D()) {
                    cjVar.C(new f60.dk(dlVar.C()));
                }
                cjVar.B(new b5(zVar, dlVar, (byte) 1));
                break;
        }
        return b2Var;
    }
}
