package f4;

/* JADX INFO: loaded from: classes2.dex */
public final class d6 {
    public final n4.bn B;
    public m1.bh C = null;
    public m1.bh D;

    public d6(n4.bn bnVar, m1.bh bhVar) {
        this.B = bnVar;
        this.D = bhVar;
    }

    public final long B(long j) {
        m1.bh bhVar = this.C;
        k2.f fVar = k2.f.G;
        if (bhVar != null) {
            k2.f fVarBV = fVar;
            if (bhVar.H()) {
                m1.bh bhVar2 = this.D;
                fVarBV = null;
                if (bhVar2 != null) {
                    fVarBV = bhVar2.BV(bhVar, true);
                }
            }
            if (fVarBV != null) {
                fVar = fVarBV;
            }
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        float fIntBitsToFloat2 = fVar.B;
        if (fIntBitsToFloat >= fIntBitsToFloat2) {
            float fIntBitsToFloat3 = Float.intBitsToFloat(i);
            fIntBitsToFloat2 = fVar.D;
            if (fIntBitsToFloat3 <= fIntBitsToFloat2) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i);
            }
        }
        int i24 = (int) (j & 4294967295L);
        float fIntBitsToFloat4 = Float.intBitsToFloat(i24);
        float fIntBitsToFloat5 = fVar.C;
        if (fIntBitsToFloat4 >= fIntBitsToFloat5) {
            float fIntBitsToFloat6 = Float.intBitsToFloat(i24);
            fIntBitsToFloat5 = fVar.F;
            if (fIntBitsToFloat6 <= fIntBitsToFloat5) {
                fIntBitsToFloat5 = Float.intBitsToFloat(i24);
            }
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
    }

    public final int C(long j, boolean z) {
        if (z) {
            j = B(j);
        }
        return this.B.C.K(F(j));
    }

    public final boolean D(long j) {
        long jF = F(B(j));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (4294967295L & jF));
        n4.bn bnVar = this.B;
        int iG = bnVar.C.G(fIntBitsToFloat);
        int i = (int) (jF >> 32);
        return Float.intBitsToFloat(i) >= bnVar.K(iG) && Float.intBitsToFloat(i) <= bnVar.L(iG);
    }

    public final long F(long j) {
        m1.bh bhVar;
        m1.bh bhVar2 = this.C;
        if (bhVar2 != null) {
            if (!bhVar2.H()) {
                bhVar2 = null;
            }
            if (bhVar2 != null && (bhVar = this.D) != null) {
                if (!bhVar.H()) {
                    bhVar = null;
                }
                if (bhVar != null) {
                    return bhVar2.B9(bhVar, j);
                }
            }
        }
        return j;
    }

    public final long G(long j) {
        m1.bh bhVar;
        m1.bh bhVar2 = this.C;
        if (bhVar2 != null) {
            if (!bhVar2.H()) {
                bhVar2 = null;
            }
            if (bhVar2 != null && (bhVar = this.D) != null) {
                if (!bhVar.H()) {
                    bhVar = null;
                }
                if (bhVar != null) {
                    return bhVar.B9(bhVar2, j);
                }
            }
        }
        return j;
    }
}
