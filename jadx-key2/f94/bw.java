package f94;

import f88.tn;

/* JADX INFO: loaded from: classes5.dex */
public final class bw implements bm {
    public final tn CF;

    public bw(tn tnVar) {
        this.CF = tnVar;
    }

    public final tn B() {
        return this.CF;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof bw) && this.CF.equals(((bw) obj).CF);
        }
        return true;
    }

    public final int hashCode() {
        return this.CF.hashCode();
    }
}
