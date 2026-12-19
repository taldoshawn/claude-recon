package e32;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class dj implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k2.d CG;

    public /* synthetic */ dj(k2.d dVar, byte b) {
        this.CF = b;
        this.CG = dVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        k2.d dVar = this.CG;
        m1.bh bhVar = (m1.bh) obj;
        switch (b) {
            case 0:
                return new k2.d(bhVar.BT(dVar.B));
            case 1:
                return dVar;
            default:
                return new k2.d(bhVar.BT(dVar.B));
        }
    }
}
