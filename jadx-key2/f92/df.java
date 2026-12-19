package f92;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class df implements f60.b9, p70.k {
    public final /* synthetic */ dk CF;

    public df(dk dkVar) {
        this.CF = dkVar;
    }

    @Override // p70.k
    public final p51.d F() {
        return new p70.n(3, this.CF, null, "", "5008d881d43c", 0);
    }

    @Override // f60.b9
    public final Object S(String str, String str2, p58.f fVar) {
        dk dkVar = this.CF;
        return dkVar.B2(str, str2, new f44.dp(dkVar, fVar, (byte) 25));
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof f60.b9) && (obj instanceof p70.k)) {
            return p70.q.H(F(), ((p70.k) obj).F());
        }
        return false;
    }

    public final int hashCode() {
        return F().hashCode();
    }
}
