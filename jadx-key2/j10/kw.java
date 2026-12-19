package j10;

/* JADX INFO: loaded from: classes4.dex */
public final class kw extends g51.l implements p69.j {
    public long CF;
    public boolean CG;
    public /* synthetic */ boolean CH;
    public final /* synthetic */ p70.b6 CJ;
    public final /* synthetic */ boolean CK;
    public final /* synthetic */ p70.b2 CL;
    public final /* synthetic */ l6 CM;
    public final /* synthetic */ p90.b0 CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw(p70.b6 b6Var, boolean z, p70.b2 b2Var, l6 l6Var, p90.b0 b0Var, p58.f fVar) {
        super(2, fVar);
        this.CJ = b6Var;
        this.CK = z;
        this.CL = b2Var;
        this.CM = l6Var;
        this.CN = b0Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        kw kwVar = new kw(this.CJ, this.CK, this.CL, this.CM, this.CN, fVar);
        kwVar.CH = ((Boolean) obj).booleanValue();
        return kwVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        long jG;
        g62.c cVar = this.CM.L;
        boolean z = this.CH;
        boolean z8 = this.CG;
        p51.b2 b2Var = p51.b2.B;
        p70.b6 b6Var = this.CJ;
        if (z8) {
            jG = this.CF;
            try {
                p51.j.F(obj);
            } catch (Throwable th) {
                th = th;
                b6Var.CF -= cVar.G() - jG;
                throw th;
            }
        } else {
            p51.j.F(obj);
            if (!z) {
                return b2Var;
            }
            if (b6Var.CF < 10000) {
                boolean z10 = this.CK;
                p70.b2 b2Var2 = this.CL;
                if (z10 || !b2Var2.CF) {
                    b2Var2.CF = true;
                    b6Var.CF = 10000L;
                }
            }
            jG = cVar.G();
            try {
                long j = b6Var.CF;
                this.CH = z;
                this.CF = jG;
                this.CG = true;
                Object objV = p90.b9.V(j, this);
                p59.b bVar = p59.b.CF;
                if (objV == bVar) {
                    return bVar;
                }
            } catch (Throwable th2) {
                th = th2;
                b6Var.CF -= cVar.G() - jG;
                throw th;
            }
        }
        this.CN.C5(b2Var);
        b6Var.CF -= cVar.G() - jG;
        return b2Var;
    }
}
