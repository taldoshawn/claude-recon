package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class pj implements p93.p {
    public final /* synthetic */ p93.p CF;
    public final /* synthetic */ pk CG;
    public final /* synthetic */ f14.b2 CH;
    public final /* synthetic */ String CJ;
    public final /* synthetic */ boolean CK;

    public pj(p93.p pVar, pk pkVar, f14.b2 b2Var, String str, boolean z) {
        this.CF = pVar;
        this.CG = pkVar;
        this.CH = b2Var;
        this.CJ = str;
        this.CK = z;
    }

    @Override // p93.p
    public final Object B(p93.q qVar, p58.f fVar) {
        return J(qVar, new l7(this, fVar, (byte) 4));
    }

    public final Object J(p93.q qVar, l7 l7Var) {
        p51.j.F(l7Var.CG);
        if (!l7Var.CH) {
            h0.g9 g9Var = new h0.g9(qVar, this.CG, this.CH, this.CJ, this.CK);
            l7Var.CH = true;
            Object objB = this.CF.B(g9Var, l7Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
