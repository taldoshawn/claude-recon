package e32;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g8 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ e37.j CG;

    public /* synthetic */ g8(e37.j jVar, byte b) {
        this.CF = b;
        this.CG = jVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean zEquals;
        byte b = this.CF;
        e37.j jVar = this.CG;
        e37.j jVar2 = (e37.j) obj;
        switch (b) {
            case 0:
                zEquals = jVar2.equals(jVar);
                break;
            default:
                zEquals = d72.rt.BF(jVar2, jVar);
                break;
        }
        return Boolean.valueOf(zEquals);
    }
}
