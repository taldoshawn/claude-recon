package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class cm extends p94.d {
    public long B;
    public p90.s C;

    @Override // p94.d
    public final boolean B(Object obj) {
        cl clVar = (cl) obj;
        if (this.B >= 0) {
            return false;
        }
        long j = clVar.CP;
        if (j < clVar.JX) {
            clVar.JX = j;
        }
        this.B = j;
        return true;
    }

    @Override // p94.d
    public final p58.f[] C(Object obj) {
        long j = this.B;
        this.B = -1L;
        this.C = null;
        return ((cl) obj).B3(j);
    }
}
