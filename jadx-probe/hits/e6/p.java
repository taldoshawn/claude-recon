package e6;

import e00.fs;
import e8.bn;
import h9.ct;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements bn {
    public final b8 B;
    public final m C;
    public final f D;
    public final b19.bd F;

    public p(b8 b8Var, m mVar, f fVar, b19.bd bdVar) {
        this.B = b8Var;
        this.C = mVar;
        this.D = fVar;
        this.F = bdVar;
    }

    @Override // e8.bn
    public final int B() {
        return this.C.V().CF;
    }

    @Override // e8.bn
    public final Object C(int i) {
        return this.C.T(i);
    }

    @Override // e8.bn
    public final int D(Object obj) {
        return this.F.W(obj);
    }

    @Override // e8.bn
    public final Object F(int i) {
        Object objX = this.F.X(i);
        return objX == null ? this.C.W(i) : objX;
    }

    @Override // e8.bn
    public final void G(int i, Object obj, h9.m mVar, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-462424778);
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = (bfVar.J(i) ? 4 : 2) | i24;
        }
        if ((i24 & 48) == 0) {
            i39 |= bfVar.N(obj) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i39 |= bfVar.L(this) ? 256 : 128;
        }
        if (bfVar.C1((i39 & 147) != 146, i39 & 1)) {
            e8.b1.K(obj, i, this.B.Z, i9.k.G(-824725566, new fs(this, i, (byte) 22), bfVar), bfVar, ((i39 >> 3) & 14) | 3072 | ((i39 << 3) & 112) | 512);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e08.s((Object) this, i, obj, i24, (byte) 2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        return p70.q.H(this.C, ((p) obj).C);
    }

    public final int hashCode() {
        return this.C.hashCode();
    }
}
