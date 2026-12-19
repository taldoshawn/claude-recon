package h29;

import h9.cj;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b0 {
    public final d00.c8 B;
    public final p69.g C;
    public final boolean D;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public final boolean J;
    public final Boolean K;
    public final cj L;
    public final cj M;

    public b0(d00.c8 c8Var, p69.g gVar, boolean z, Boolean bool, int i) {
        boolean z8 = (i & 4) == 0;
        boolean z10 = (i & 8) != 0;
        boolean z11 = (i & 16) == 0;
        boolean z12 = (i & 32) == 0;
        bool = (i & 128) != 0 ? Boolean.FALSE : bool;
        this.B = c8Var;
        this.C = gVar;
        this.D = z8;
        this.F = z10;
        this.G = z11;
        this.H = z12;
        this.J = z;
        this.K = bool;
        this.L = h9.j.BH(null);
        this.M = h9.j.BH(p52.b9.CF);
    }

    public final List B() {
        return (List) this.M.getValue();
    }

    public final d00.b5 C() {
        return (d00.b5) this.L.getValue();
    }

    public final void D(List list) {
        this.M.setValue(list);
    }

    public final void F(d00.b5 b5Var) {
        this.L.setValue(b5Var);
    }
}
