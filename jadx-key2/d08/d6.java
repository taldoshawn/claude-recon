package d08;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d6 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ q41.p CG;

    public /* synthetic */ d6(q41.p pVar, byte b) {
        this.CF = b;
        this.CG = pVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        q41.p pVar = this.CG;
        switch (b) {
            case 0:
                return new i22.c6(pVar, (byte) 2);
            default:
                q41.l lVar = new q41.l();
                lVar.F0(pVar);
                return lVar;
        }
    }
}
