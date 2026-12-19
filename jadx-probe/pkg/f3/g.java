package f3;

import b05.dg;

/* JADX INFO: loaded from: classes.dex */
public final class g implements d {
    public final float CF;

    public g(float f) {
        this.CF = f;
    }

    @Override // f3.d
    public final float F(long j, o6.d dVar) {
        return dVar.D9(this.CF);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof g) && o6.h.F(this.CF, ((g) obj).CF);
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(this.CF);
    }

    public final String toString() {
        return dg.H(this.CF, "CornerSize(size = ", ".dp)");
    }
}
