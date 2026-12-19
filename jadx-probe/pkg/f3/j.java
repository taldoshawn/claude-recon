package f3;

import b05.dg;

/* JADX INFO: loaded from: classes.dex */
public final class j implements d {
    public final float CF;

    public j(float f) {
        this.CF = f;
        if (f < 0.0f || f > 100.0f) {
            e3.c.B("The percent should be in the range of [0, 100]");
        }
    }

    @Override // f3.d
    public final float F(long j, o6.d dVar) {
        return k2.h.H(j) * (this.CF / 100.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && Float.compare(this.CF, ((j) obj).CF) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.CF);
    }

    public final String toString() {
        return dg.H(this.CF, "CornerSize(size = ", "%)");
    }
}
