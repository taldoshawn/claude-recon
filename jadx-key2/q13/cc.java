package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class cc extends bw {
    public static final cc D = new cc(cd.B);

    @Override // q13.b
    public final int G(Object obj) {
        return ((p51.v) obj).CF.length;
    }

    @Override // q13.t, q13.b
    public final void J(q12.c cVar, int i, Object obj) {
        ((cb) obj).G(cVar.V(this.C, i).G());
    }

    @Override // q13.bw
    public final bt M(int i) {
        return new cb(i);
    }

    @Override // q13.bw
    public final bt N() {
        return new cb();
    }

    @Override // q13.bw
    public final void P(q12.d dVar, Object obj, int i) {
        int[] iArr = ((p51.v) obj).CF;
        for (int i24 = 0; i24 < i; i24++) {
            dVar.B2(this.C, i24).B8(iArr[i24]);
        }
    }
}
