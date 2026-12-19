package k67;

/* JADX INFO: loaded from: classes2.dex */
public final class cx implements e4.cz {
    public final e4.cz CF;

    public cx(e4.cz czVar) {
        this.CF = czVar;
    }

    @Override // e4.cz
    public final float G3(o6.r rVar) {
        return this.CF.G3(rVar);
    }

    @Override // e4.cz
    public final float GT() {
        return 0.0f;
    }

    @Override // e4.cz
    public final float JP(o6.r rVar) {
        return this.CF.JP(rVar);
    }

    @Override // e4.cz
    public final float X6() {
        return 0.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cx) && p70.q.H(this.CF, ((cx) obj).CF);
    }

    public final int hashCode() {
        return this.CF.hashCode();
    }
}
