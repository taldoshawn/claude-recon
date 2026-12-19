package p93;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.g CG;

    public /* synthetic */ x(p69.g gVar, byte b) {
        this.CF = b;
        this.CG = gVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p69.g gVar = this.CG;
        switch (b) {
            case 0:
                return Long.valueOf(p90.b9.BT(((p80.j) gVar.invoke(obj)).CF));
            default:
                Long l = (Long) obj;
                l.getClass();
                if (k28.b.N()) {
                    return null;
                }
                return new p51.m(gVar.invoke(l));
        }
    }
}
