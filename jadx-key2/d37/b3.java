package d37;

/* JADX INFO: loaded from: classes3.dex */
public final class b3 extends g06.t {
    public final String CG;
    public final d68.bl CH;
    public final h9.cj CJ;
    public final String CK;

    public b3(String str, d68.bl blVar, g12.j jVar) {
        super(jVar);
        this.CG = str;
        this.CH = blVar;
        this.CJ = h9.j.BH(b1.CH);
        this.CK = i93.h.B5();
    }

    public final boolean NZ(boolean z) {
        b2 b2VarP0 = P0();
        x xVar = x.CH;
        if (p70.q.H(b2VarP0, xVar)) {
            return false;
        }
        P1(xVar);
        p90.b9.S(this.CF.CG());
        ((d70.x) this.CH).BV(this.CG, z);
        return true;
    }

    public final b2 P0() {
        return (b2) this.CJ.getValue();
    }

    public final void P1(b2 b2Var) {
        this.CJ.setValue(b2Var);
    }

    @Override // g06.t, l55.c
    public final void onDestroy() {
        super.onDestroy();
        NZ(false);
    }
}
