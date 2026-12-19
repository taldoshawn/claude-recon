package d37;

/* JADX INFO: loaded from: classes.dex */
public final class c6 extends g06.t {
    public final d38.cl CG;
    public final h68.b CH;
    public final n CJ;

    /* JADX WARN: Multi-variable type inference failed */
    public c6(d38.cl clVar, h68.b bVar, b7.b0 b0Var, d3.dd ddVar, d3.dd ddVar2, d3.dd ddVar3, d3.dd ddVar4, n nVar, g12.j jVar) {
        super(jVar);
        this.CG = clVar;
        this.CH = bVar;
        this.CJ = nVar;
        p90.b9.BF(this.CF, null, 0, new bz(this, null, 0 == true ? 1 : 0), 3);
        b0Var.invoke();
        byte b = 1;
        p90.b9.BF(this.CF, null, 0, new c69.c(this, 0 == true ? 1 : 0, b), 3);
        p90.b9.BF(this.CF, null, 0, new c1(this, ddVar, (p58.f) null), 3);
        k28.b.D = true;
        p90.b9.BF(this.CF, null, 0, new bz(this, 0 == true ? 1 : 0, b), 3);
        p90.b9.BF(this.CF, null, 0, new c2(this, ddVar2, (p58.f) null), 3);
        p90.b9.BF(this.CF, null, 0, new c3(this, ddVar3, (p58.f) null), 3);
        p90.b9.BF(this.CF, null, 0, new c4(this, ddVar4, (p58.f) null), 3);
    }

    public final Object NZ(long j, bh bhVar) {
        p51.j.F(bhVar.CG);
        boolean z = bhVar.CH;
        p90.b8 b8Var = this.CF;
        if (!z) {
            p90.cx cxVarBF = p90.b9.BF(b8Var, null, 0, new c5((Object) this, j, (byte) 0), 3);
            bhVar.CH = true;
            Object objC6 = cxVarBF.C6(bhVar);
            p59.b bVar = p59.b.CF;
            if (objC6 == bVar) {
                return bVar;
            }
        }
        p90.b9.Z(b8Var);
        return p51.b2.B;
    }
}
