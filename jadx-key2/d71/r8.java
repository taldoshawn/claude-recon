package d71;

/* JADX INFO: loaded from: classes3.dex */
public enum r8 {
    Standing(1.9047619f, 40.0f, 0.0f, 44.0f, 2, false),
    StandingTall(1.6f, 24.0f, 0.0f, 44.0f, 3, false),
    StandingNarrow(1.1f, 24.0f, 0.0f, 44.0f, 1, false),
    Floating(1.7777778f, 40.0f, 40.0f, 16.0f, 1, false),
    FullBleed(1.7777778f, 0.0f, 0.0f, 0.0f, 2, true);

    public final float CF;
    public final float CG;
    public final float CH;
    public final float CJ;
    public final int CK;
    public final boolean CL;

    r8(float f, float f22, float f59, float f83, int i, boolean z) {
        this.CF = f;
        this.CG = f22;
        this.CH = f59;
        this.CJ = f83;
        this.CK = i;
        this.CL = z;
    }

    public final float B() {
        return (!o6.h.F(this.CH, 0.0f) || this.CL) ? 0.0f : 8.0f;
    }

    public final boolean D(h9.m mVar) {
        boolean zBN;
        if (this != Floating) {
            boolean zC0 = g3.C0(mVar);
            h9.bf bfVar = (h9.bf) mVar;
            if (zC0) {
                bfVar.CD(-1157963290);
                bfVar.Z(false);
                zBN = true;
            } else {
                bfVar.CD(-868636999);
                zBN = k67.bc_.BN(false, bfVar, 1);
                bfVar.Z(false);
            }
            if (zBN) {
                return true;
            }
        }
        return false;
    }
}
