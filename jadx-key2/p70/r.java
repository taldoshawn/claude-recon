package p70;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r implements l, Serializable {
    private final int CF;

    public r(int i) {
        this.CF = i;
    }

    @Override // p70.l
    public int getArity() {
        return this.CF;
    }

    public String toString() {
        b8.B.getClass();
        return b9.B(this);
    }
}
