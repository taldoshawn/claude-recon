package f4;

/* JADX INFO: loaded from: classes2.dex */
public final class bv extends p60.l implements p69.j {
    public /* synthetic */ Object CF;
    public final /* synthetic */ l8.b2 CG;
    public final /* synthetic */ cs CH;
    public final /* synthetic */ g8.cq CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv(l8.b2 b2Var, cs csVar, g8.cq cqVar, p58.f fVar) {
        super(2, fVar);
        this.CG = b2Var;
        this.CH = csVar;
        this.CJ = cqVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        bv bvVar = new bv(this.CG, this.CH, this.CJ, fVar);
        bvVar.CF = obj;
        return bvVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        bv bvVar = (bv) create((p90.b8) obj, (p58.f) obj2);
        p51.b2 b2Var = p51.b2.B;
        bvVar.invokeSuspend(b2Var);
        return b2Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p90.b8 b8Var = (p90.b8) this.CF;
        p51.j.F(obj);
        cs csVar = this.CH;
        l8.b2 b2Var = this.CG;
        p90.b9.BF(b8Var, null, 4, new bt(b2Var, csVar, null, (byte) 0), 1);
        p90.b9.BF(b8Var, null, 4, new b05.cr(b2Var, this.CJ, null, (byte) 20), 1);
        return p51.b2.B;
    }
}
