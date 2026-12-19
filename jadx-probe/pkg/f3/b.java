package f3;

import p70.q;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {
    @Override // k3.bh
    public final Object B(Object obj, float f) {
        if (q.H(obj, k3.k.C) || obj == null) {
            k kVar = new k(0.0f);
            obj = new b(kVar, kVar, kVar, kVar);
        }
        if (!(obj instanceof b)) {
            return null;
        }
        b bVar = (b) obj;
        d dVar = bVar.CF;
        l lVar = n.B;
        return new b(new m(this.CF, dVar, f), new m(this.CG, bVar.CG, f), new m(this.CH, bVar.CH, f), new m(this.CJ, bVar.CJ, f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return q.H(this.CF, bVar.CF) && q.H(this.CG, bVar.CG) && q.H(this.CH, bVar.CH) && q.H(this.CJ, bVar.CJ);
    }

    public final int hashCode() {
        return (((((this.CF.hashCode() * 31) + this.CG.hashCode()) * 31) + this.CH.hashCode()) * 31) + this.CJ.hashCode();
    }

    public final String toString() {
        return "AbsoluteRoundedCornerShape(topLeft = " + this.CF + ", topRight = " + this.CG + ", bottomRight = " + this.CH + ", bottomLeft = " + this.CJ + ")";
    }
}
