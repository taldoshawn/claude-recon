package h29;

import c78.g1;

/* JADX INFO: loaded from: classes2.dex */
public final class s extends g51.c {
    public final boolean JX;
    public final boolean JZ;
    public final g1 K0;
    public final String K1;

    public s(boolean z, boolean z8, g1 g1Var, String str) {
        this.JX = z;
        this.JZ = z8;
        this.K0 = g1Var;
        this.K1 = str;
    }

    @Override // g51.c
    public final Object B37() {
        return new Object[]{Boolean.valueOf(this.JX), Boolean.valueOf(this.JZ), Integer.valueOf(this.K0.ordinal() + 1), this.K1};
    }

    public final boolean B38(s sVar) {
        boolean z = sVar.JX;
        boolean z8 = this.JX;
        if (z && !z8) {
            return true;
        }
        if (!sVar.JZ || this.JZ) {
            return ((sVar.K0 == this.K0 && p70.q.H(sVar.K1, this.K1)) || z8) ? false : true;
        }
        return true;
    }
}
