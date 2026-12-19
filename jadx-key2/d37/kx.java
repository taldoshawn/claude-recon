package d37;

import com.anthropic.router.model.Overlay;

/* JADX INFO: loaded from: classes.dex */
public final class kx {
    public final Overlay B;
    public final boolean C;
    public final boolean D;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public final boolean J;

    public kx(Overlay overlay, boolean z, boolean z8, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.B = overlay;
        this.C = z;
        this.D = z8;
        this.F = z10;
        this.G = z11;
        this.H = z12;
        this.J = z13;
    }

    public static kx B(kx kxVar, boolean z, int i) {
        Overlay overlay = kxVar.B;
        boolean z8 = (i & 2) != 0 ? kxVar.C : true;
        boolean z10 = kxVar.D;
        if ((i & 8) != 0) {
            z = kxVar.F;
        }
        boolean z11 = kxVar.G;
        boolean z12 = kxVar.H;
        boolean z13 = kxVar.J;
        kxVar.getClass();
        return new kx(overlay, z8, z10, z, z11, z12, z13);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kx)) {
            return false;
        }
        kx kxVar = (kx) obj;
        return p70.q.H(this.B, kxVar.B) && this.C == kxVar.C && this.D == kxVar.D && this.F == kxVar.F && this.G == kxVar.G && this.H == kxVar.H && this.J == kxVar.J;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.J) + d2.fn.J(d2.fn.J(d2.fn.J(d2.fn.J(d2.fn.J(this.B.hashCode() * 31, 31, this.C), 31, this.D), 31, this.F), 31, this.G), 31, this.H);
    }
}
