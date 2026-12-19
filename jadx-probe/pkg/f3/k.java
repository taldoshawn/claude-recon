package f3;

import b05.dg;

/* JADX INFO: loaded from: classes.dex */
public final class k implements d {
    public final float CF;

    public k(float f) {
        this.CF = f;
    }

    @Override // f3.d
    public final float F(long j, o6.d dVar) {
        return this.CF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Float.compare(this.CF, ((k) obj).CF) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.CF);
    }

    public final String toString() {
        return dg.H(this.CF, "CornerSize(size = ", ".px)");
    }
}
