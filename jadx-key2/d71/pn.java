package d71;

/* JADX INFO: loaded from: classes3.dex */
final class pn extends m3.bt {
    public final nn CF;

    public pn(nn nnVar) {
        this.CF = nnVar;
    }

    @Override // m3.bt
    public final j6.v create() {
        return new pp(this.CF);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pn) && p70.q.H(this.CF, ((pn) obj).CF);
    }

    public final int hashCode() {
        return this.CF.hashCode();
    }

    @Override // m3.bt
    public final void update(j6.v vVar) {
        ((pp) vVar).K3 = this.CF;
    }
}
