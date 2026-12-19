package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class fv implements m7 {
    public final j11.c7 B;
    public final p51.p C;
    public final gl D;

    public fv(j11.c7 c7Var, p51.p pVar, gl glVar) {
        this.B = c7Var;
        this.C = pVar;
        this.D = glVar;
    }

    @Override // j10.m7
    public final m6 B(String str, long j, p92.k kVar, p69.b bVar, p69.b bVar2) {
        g21.k kVar2 = ((j11.bk) this.B).B;
        j09.b.C.getClass();
        return (g21.p.C(kVar2, j09.b.B7()) ? (m7) this.C.getValue() : this.D).B(str, j, kVar, bVar, bVar2);
    }
}
