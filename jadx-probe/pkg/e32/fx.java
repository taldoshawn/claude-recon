package e32;

import d98.d89;

/* JADX INFO: loaded from: classes.dex */
public final class fx implements e36.bm {
    public final /* synthetic */ int B;
    public final /* synthetic */ h9.c6 C;
    public final /* synthetic */ h9.cf D;
    public final /* synthetic */ h9.cf F;

    public fx(int i, h9.c6 c6Var, h9.cf cfVar, h9.cf cfVar2) {
        this.B = i;
        this.C = c6Var;
        this.D = cfVar;
        this.F = cfVar2;
    }

    @Override // e36.bm
    public final Object B(p58.f fVar) {
        return D(new d89(this, fVar, (byte) 12));
    }

    @Override // e36.bm
    public final boolean C() {
        return !((Boolean) this.C.getValue()).booleanValue() && this.D.N() - this.F.N() >= this.B;
    }

    public final Object D(d89 d89Var) {
        p51.j.F(d89Var.CG);
        if (!d89Var.CH) {
            d54.d1 d1VarF = g10.b.F(new e00.g6(this, (byte) 20));
            j jVar = new j((byte) 4);
            d89Var.CH = true;
            Object objB7 = p93.v.B7(d1VarF, jVar, d89Var);
            p59.b bVar = p59.b.CF;
            if (objB7 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
