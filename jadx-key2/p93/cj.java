package p93;

/* JADX INFO: loaded from: classes2.dex */
public final class cj implements p90.bp {
    public final cl CF;
    public final long CG;
    public final Object CH;
    public final p90.s CJ;

    public cj(cl clVar, long j, Object obj, p58.f fVar) {
        this.CF = clVar;
        this.CG = j;
        this.CH = obj;
        this.CJ = (p90.s) fVar;
    }

    @Override // p90.bp
    public final void B() {
        cl clVar = this.CF;
        synchronized (clVar) {
            if (this.CG >= clVar.W()) {
                Object[] objArr = clVar.CN;
                objArr.getClass();
                long j = this.CG;
                if (objArr[((int) j) & (objArr.length - 1)] == this) {
                    v.BJ(objArr, j, v.D);
                    clVar.Q();
                }
            }
        }
    }
}
