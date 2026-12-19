package q13;

import d54.gf;
import java.util.Iterator;
import m90.l2;

/* JADX INFO: loaded from: classes2.dex */
public final class b1 extends bs {
    public final q11.k Q;
    public final p51.p R;

    public b1(String str, int i) {
        super(str, null, i);
        this.Q = q11.k.C;
        this.R = p51.j.D(new gf(i, str, this));
    }

    @Override // q13.bs, q11.g
    public final l2 D() {
        return this.Q;
    }

    @Override // q13.bs, q11.g
    public final q11.g K(int i) {
        return ((q11.g[]) this.R.getValue())[i];
    }

    @Override // q13.bs
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof q11.g)) {
            return false;
        }
        q11.g gVar = (q11.g) obj;
        return gVar.D() == q11.k.C && p70.q.H(this.B, gVar.DG()) && p70.q.H(bq.C(this), bq.C(gVar));
    }

    @Override // q13.bs
    public final int hashCode() {
        int iHashCode = this.B.hashCode();
        Iterator it = new p52.z(this, (byte) 1).iterator();
        int i = 1;
        while (true) {
            k33.d dVar = (k33.d) it;
            if (!dVar.hasNext()) {
                return (iHashCode * 31) + i;
            }
            int i24 = i * 31;
            String str = (String) dVar.next();
            int iHashCode2 = 0;
            if (str != null) {
                iHashCode2 = str.hashCode();
            }
            i = i24 + iHashCode2;
        }
    }

    @Override // q13.bs
    public final String toString() {
        return p52.b2.C9(new p52.z(this, (byte) 1), ", ", q68.c.F(new StringBuilder(), this.B, '('), ")", null, 56);
    }
}
