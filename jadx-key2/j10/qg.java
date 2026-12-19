package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class qg {
    public int B;
    public int C;
    public boolean D;
    public boolean F;
    public boolean G;

    public final boolean B() {
        boolean z = this.G;
        this.G = false;
        this.B += this.C;
        this.C = 0;
        this.D = false;
        this.F = false;
        return z;
    }

    public final int C() {
        return this.B + this.C;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0041  */
    /* JADX WARN: Code duplicated, block: B:30:0x004b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cc A[RETURN] */
    public final boolean D(Integer num, Integer num2) {
        int iC = C();
        Integer numValueOf = null;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue < 0) {
                iIntValue = 0;
            }
            numValueOf = Integer.valueOf(iIntValue);
        }
        Integer numValueOf2 = null;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            if (iIntValue2 < 0) {
                iIntValue2 = 0;
            }
            numValueOf2 = Integer.valueOf(iIntValue2);
        }
        if (numValueOf2 != null && (numValueOf2.intValue() > 0 || this.F)) {
            if (this.D || numValueOf2.intValue() != 0) {
                this.D = true;
                this.G = true;
                if (numValueOf2.intValue() > 0) {
                    this.F = true;
                }
                this.C = Math.max(this.C + numValueOf2.intValue(), numValueOf != null ? numValueOf.intValue() : 0);
                if (C() != iC) {
                    return true;
                }
            } else {
                if ((numValueOf != null ? numValueOf.intValue() : 0) != 0) {
                    this.D = true;
                    this.G = true;
                    if (numValueOf2.intValue() > 0) {
                        this.F = true;
                    }
                    this.C = Math.max(this.C + numValueOf2.intValue(), numValueOf != null ? numValueOf.intValue() : 0);
                    if (C() != iC) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (numValueOf != null) {
            int iIntValue3 = numValueOf.intValue();
            boolean z = this.D;
            if (iIntValue3 > 0) {
                if (z) {
                    boolean z8 = this.F;
                    int i = this.C;
                    if (z8) {
                        this.C = Math.max(i, numValueOf.intValue());
                    } else if (numValueOf.intValue() < i) {
                        this.B += this.C;
                        this.C = 0;
                        this.F = false;
                        this.D = true;
                        this.G = true;
                        this.C = numValueOf.intValue();
                    } else {
                        this.C = numValueOf.intValue();
                    }
                } else {
                    this.D = true;
                    this.G = true;
                    this.C = numValueOf.intValue();
                }
            } else if (z && !this.F) {
                this.B += this.C;
                this.C = 0;
                this.D = false;
                this.F = false;
            }
            if (C() != iC) {
                return true;
            }
        }
        return false;
    }
}
