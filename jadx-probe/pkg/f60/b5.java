package f60;

/* JADX INFO: loaded from: classes5.dex */
public final class b5 extends g51.c {
    public final f88.f1 B;
    public final Long C;
    public final Long D;
    public final boolean F;
    public final c84.k G;

    public b5(f88.f1 f1Var, Long l, Long l52, boolean z, c84.k kVar) {
        this.B = f1Var;
        this.C = l;
        this.D = l52;
        this.F = z;
        this.G = kVar;
    }

    public static b5 B38(b5 b5Var, f88.f1 f1Var) {
        return new b5(f1Var, b5Var.C, b5Var.D, b5Var.F, b5Var.G);
    }

    public final Long B39() {
        return this.C;
    }

    public final f88.f1 B40() {
        return this.B;
    }

    public final c84.k B41() {
        return this.G;
    }

    public final Long B42() {
        return this.D;
    }

    public final boolean BS() {
        return this.F;
    }
}
