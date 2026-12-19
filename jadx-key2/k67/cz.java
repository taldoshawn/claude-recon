package k67;

/* JADX INFO: loaded from: classes4.dex */
public final class cz extends g51.c implements e4.cz {
    public final e4.cz B;
    public final boolean C;

    public cz(e4.cz czVar, boolean z) {
        this.B = czVar;
        this.C = z;
    }

    @Override // e4.cz
    public final float G3(o6.r rVar) {
        return 0.0f;
    }

    @Override // e4.cz
    public final float GT() {
        if (this.C) {
            return 0.0f;
        }
        return this.B.GT();
    }

    @Override // e4.cz
    public final float JP(o6.r rVar) {
        return 0.0f;
    }

    @Override // e4.cz
    public final float X6() {
        if (this.C) {
            return this.B.X6();
        }
        return 0.0f;
    }
}
