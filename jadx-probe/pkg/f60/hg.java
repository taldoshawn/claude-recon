package f60;

/* JADX INFO: loaded from: classes.dex */
public final class hg {
    public static final hg H;
    public final boolean B;
    public final p83.f C;
    public final p83.f D;
    public final p83.f F;
    public final f88.c8 G;

    static {
        p84.k kVar = p84.k.CG;
        H = new hg(false, kVar, kVar, kVar, null);
    }

    public hg(boolean z, p83.f fVar, p83.f fVar2, p83.f fVar3, f88.c8 c8Var) {
        this.B = z;
        this.C = fVar;
        this.D = fVar2;
        this.F = fVar3;
        this.G = c8Var;
    }

    public static hg B(hg hgVar, p83.f fVar, int i) {
        boolean z = (i & 1) != 0 ? hgVar.B : false;
        p83.f fVar2 = hgVar.D;
        p83.f fVar3 = hgVar.F;
        f88.c8 c8Var = (i & 16) != 0 ? hgVar.G : null;
        hgVar.getClass();
        return new hg(z, fVar, fVar2, fVar3, c8Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hg)) {
            return false;
        }
        hg hgVar = (hg) obj;
        return this.B == hgVar.B && p70.q.H(this.C, hgVar.C) && p70.q.H(this.D, hgVar.D) && p70.q.H(this.F, hgVar.F) && p70.q.H(this.G, hgVar.G);
    }

    public final int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.B) * 31) + this.C.hashCode()) * 31) + this.D.hashCode()) * 31) + this.F.hashCode()) * 31;
        f88.c8 c8Var = this.G;
        return iHashCode + (c8Var != null ? c8Var.hashCode() : 0);
    }
}
