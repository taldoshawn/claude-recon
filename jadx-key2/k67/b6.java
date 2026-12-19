package k67;

/* JADX INFO: loaded from: classes6.dex */
public final class b6 implements e4.f2 {
    public final /* synthetic */ e4.f2 B;
    public final /* synthetic */ e4.f2 C;
    public final /* synthetic */ d9 D;
    public final /* synthetic */ e4.f2 F;
    public final /* synthetic */ e4.f2 G;
    public final /* synthetic */ int H;
    public final /* synthetic */ k2.f J;
    public final /* synthetic */ p69.g K;

    public b6(e4.f2 f2Var, d9 d9Var, e4.dz dzVar, e4.dz dzVar2, int i, k2.f fVar, p69.g gVar) {
        this.C = f2Var;
        this.D = d9Var;
        this.F = dzVar;
        this.G = dzVar2;
        this.H = i;
        this.J = fVar;
        this.K = gVar;
        this.B = f2Var;
    }

    @Override // e4.f2
    public final int B(o6.d dVar) {
        int iB = this.C.B(dVar);
        if (iB != 0 && !this.D.G()) {
            int iB2 = this.F.B(dVar);
            int iMax = iB;
            if (iB != iB2) {
                iMax = Math.max(iB, Math.max(iB2, this.G.B(dVar)));
            }
            float f = this.H;
            k2.f fVar = this.J;
            float f22 = iMax;
            if ((f - fVar.F) - f22 < ((Number) this.K.invoke(dVar)).floatValue()) {
                return Math.max(iB, p72.c.D((iB * (f - fVar.C)) / f22));
            }
        }
        return iB;
    }

    @Override // e4.f2
    public final int C(o6.d dVar, o6.r rVar) {
        return this.B.C(dVar, rVar);
    }

    @Override // e4.f2
    public final int D(o6.d dVar) {
        return this.B.D(dVar);
    }

    @Override // e4.f2
    public final int F(o6.d dVar, o6.r rVar) {
        return this.B.F(dVar, rVar);
    }
}
