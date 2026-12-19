package f92;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dj implements f60.cs, p70.k {
    public final /* synthetic */ fd CF;

    public dj(fd fdVar) {
        this.CF = fdVar;
    }

    @Override // f60.cs
    public final Object B(String str, p58.f fVar) {
        fd fdVar = this.CF;
        fdVar.getClass();
        return fdVar.T(str, new f44.dp(fdVar, fVar, (byte) 27));
    }

    @Override // p70.k
    public final p51.d F() {
        return new p70.n(2, this.CF, null, "", "a1f7ab03d644", 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof f60.cs) && (obj instanceof p70.k)) {
            return p70.q.H(F(), ((p70.k) obj).F());
        }
        return false;
    }

    public final int hashCode() {
        return F().hashCode();
    }
}
