package f89;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static final q F;
    public final p83.j B;
    public final p83.j C;
    public final p83.g D;

    static {
        p84.k kVar = p84.k.CG;
        F = new q(kVar, kVar, p86.b.CH);
    }

    public q(p83.j jVar, p83.j jVar2, p83.g gVar) {
        this.B = jVar;
        this.C = jVar2;
        this.D = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return p70.q.H(this.B, qVar.B) && p70.q.H(this.C, qVar.C) && p70.q.H(this.D, qVar.D);
    }

    public final int hashCode() {
        return (((this.B.hashCode() * 31) + this.C.hashCode()) * 31) + this.D.hashCode();
    }
}
