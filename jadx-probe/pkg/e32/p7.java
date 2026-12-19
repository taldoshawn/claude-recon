package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p7 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ pf CG;

    public /* synthetic */ p7(pf pfVar, byte b) {
        this.CF = b;
        this.CG = pfVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        switch (this.CF) {
            case 0:
                return new pd(this.CG, (byte) 1);
            default:
                return new pd(this.CG, (byte) 0);
        }
    }
}
