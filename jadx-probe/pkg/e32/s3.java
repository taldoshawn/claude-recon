package e32;

/* JADX INFO: loaded from: classes.dex */
public final class s3 extends g51.l implements p69.j {
    public boolean CF;
    public final /* synthetic */ d3.g CG;
    public final /* synthetic */ float CH;
    public final /* synthetic */ boolean CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(d3.g gVar, float f, boolean z, p58.f fVar) {
        super(2, fVar);
        this.CG = gVar;
        this.CH = f;
        this.CJ = z;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        return new s3(this.CG, this.CH, this.CJ, fVar);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.j.F(obj);
        if (!this.CF) {
            d3.g gVar = this.CG;
            float fFloatValue = ((Number) gVar.G()).floatValue();
            float f = this.CH;
            if (fFloatValue != f) {
                Float f22 = new Float(f);
                d3.d9 d9Var = new d3.d9(this.CJ ? 560 : 340, ((Number) gVar.G()).floatValue() != 0.0f ? 0 : 140, s4.B);
                this.CF = true;
                Object objC = d3.g.C(this.CG, f22, d9Var, null, null, this, 12);
                p59.b bVar = p59.b.CF;
                if (objC == bVar) {
                    return bVar;
                }
            }
        }
        return p51.b2.B;
    }
}
