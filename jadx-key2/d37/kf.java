package d37;

/* JADX INFO: loaded from: classes.dex */
public final class kf extends p60.d {
    public final /* synthetic */ byte CF;
    public /* synthetic */ Object CG;
    public boolean CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kf(Object obj, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                this.CG = obj;
                return gm.BK(null, null, this);
            case 1:
                this.CG = obj;
                return d44.hc.B(null, this);
            case 2:
                this.CG = obj;
                return d58.p.C(null, null, null, this);
            case 3:
                this.CG = obj;
                return e19.d8.G(null, this);
            case 4:
                this.CG = obj;
                f60.d2.B1(this);
                return bVar;
            case 5:
                this.CG = obj;
                h19.c4.C(null, null, this);
                return bVar;
            case 6:
                this.CG = obj;
                return i13.b5.C(null, null, this);
            case 7:
                this.CG = obj;
                Object objBD = b70.z.BD(null, null, null, this);
                return objBD != bVar ? new p51.m(objBD) : objBD;
            case 8:
                this.CG = obj;
                return o88.f.R(null, this);
            case 9:
                this.CG = obj;
                return j70.l.B(null, this);
            case 10:
                this.CG = obj;
                return j70.l.F(null, null, this);
            case 11:
                this.CG = obj;
                return j93.bh.B0(null, null, null, this);
            default:
                this.CG = obj;
                return k84.hg.B(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kf(p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
    }
}
