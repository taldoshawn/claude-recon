package q13;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class b6 extends bs {
    public final boolean Q;

    public b6(String str, b5 b5Var) {
        super(str, b5Var, 1);
        this.Q = true;
    }

    @Override // q11.g
    public final boolean L() {
        return this.Q;
    }

    @Override // q13.bs
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b6)) {
            return false;
        }
        q11.g gVar = (q11.g) obj;
        if (!p70.q.H(this.B, gVar.DG())) {
            return false;
        }
        b6 b6Var = (b6) obj;
        if (!b6Var.Q || !Arrays.equals((q11.g[]) this.N.getValue(), (q11.g[]) b6Var.N.getValue())) {
            return false;
        }
        int iG = gVar.G();
        int i = this.D;
        if (i != iG) {
            return false;
        }
        for (int i24 = 0; i24 < i; i24++) {
            if (!p70.q.H(K(i24).DG(), gVar.K(i24).DG()) || !p70.q.H(K(i24).D(), gVar.K(i24).D())) {
                return false;
            }
        }
        return true;
    }

    @Override // q13.bs
    public final int hashCode() {
        return super.hashCode() * 31;
    }
}
