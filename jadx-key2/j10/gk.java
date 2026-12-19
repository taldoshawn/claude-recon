package j10;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class gk implements m6, p70.k {
    public final /* synthetic */ mh CF;

    public gk(mh mhVar) {
        this.CF = mhVar;
    }

    @Override // p70.k
    public final p51.d F() {
        return new p70.n(0, this.CF, null, "", "96b0e25e7f33", 0);
    }

    @Override // j10.m6
    public final void close() {
        d94.w wVar = this.CF.G;
        if (wVar != null) {
            wVar.CF = true;
            q20.l lVar = (q20.l) wVar.CJ;
            if (lVar != null) {
                lVar.cancel();
            }
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof m6) && (obj instanceof p70.k)) {
            return p70.q.H(F(), ((p70.k) obj).F());
        }
        return false;
    }

    public final int hashCode() {
        return F().hashCode();
    }
}
