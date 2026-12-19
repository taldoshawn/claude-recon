package f92;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dd implements f60.b6, p70.k {
    public final /* synthetic */ bb CF;

    public dd(bb bbVar) {
        this.CF = bbVar;
    }

    @Override // f60.b6
    public final Object B(boolean z, p58.f fVar) {
        bb bbVar = this.CF;
        return p90.b9.BX(bbVar.B.S.M, new b8(bbVar, z), fVar);
    }

    @Override // p70.k
    public final p51.d F() {
        return new p70.n(2, this.CF, null, "", "dc08cd3d2240", 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof f60.b6) && (obj instanceof p70.k)) {
            return p70.q.H(F(), ((p70.k) obj).F());
        }
        return false;
    }

    public final int hashCode() {
        return F().hashCode();
    }
}
