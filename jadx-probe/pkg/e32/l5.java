package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l5 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ j73.f CG;

    public /* synthetic */ l5(j73.f fVar, byte b) {
        this.CF = b;
        this.CG = fVar;
    }

    @Override // p69.b
    public final Object invoke() {
        boolean zF;
        byte b = this.CF;
        j73.f fVar = this.CG;
        switch (b) {
            case 0:
                zF = fVar.F();
                break;
            default:
                zF = !fVar.L;
                break;
        }
        return Boolean.valueOf(zF);
    }
}
