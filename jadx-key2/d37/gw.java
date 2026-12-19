package d37;

/* JADX INFO: loaded from: classes.dex */
public final class gw extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public final /* synthetic */ gx CH;
    public final /* synthetic */ String CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gw(gx gxVar, String str, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = gxVar;
        this.CJ = str;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        String str = this.CJ;
        gx gxVar = this.CH;
        switch (b) {
            case 0:
                return new gw(gxVar, str, fVar, (byte) 0);
            default:
                return new gw(gxVar, str, fVar, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        String str = this.CJ;
        gx gxVar = this.CH;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CG) {
                    return obj;
                }
                this.CG = true;
                Object objB = gxVar.B(str, new c62.bf(gxVar, this, (byte) 5));
                return objB == bVar ? bVar : objB;
            default:
                p51.j.F(obj);
                if (!this.CG) {
                    p80.h hVar = p80.j.CG;
                    long jW = p80.l.W(1, p80.m.SECONDS);
                    gw gwVar = new gw(gxVar, str, null, 0 == true ? 1 : 0);
                    this.CG = true;
                    obj = p90.b9.C2(jW, gwVar, this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                return Boolean.valueOf(!p70.q.H(obj, Boolean.TRUE));
        }
    }
}
