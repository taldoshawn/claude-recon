package j10;

/* JADX INFO: loaded from: classes6.dex */
public final class gl implements m7 {
    public final jv B;
    public final i23.l C;
    public final q39.b D;
    public final q14.c F;
    public final g73.b G;
    public final p69.b H;

    public gl(jv jvVar, i23.l lVar, q39.b bVar, q14.c cVar, g73.b bVar2, p69.b bVar3) {
        this.B = jvVar;
        this.C = lVar;
        this.D = bVar;
        this.F = cVar;
        this.G = bVar2;
        this.H = bVar3;
    }

    @Override // j10.m7
    public final m6 B(String str, long j, p92.k kVar, p69.b bVar, p69.b bVar2) {
        mh mhVar = new mh(this.F, kVar, this.G, bVar, bVar2);
        mhVar.G = ((q39.c) this.D).B(this.C.B(((mk) this.B).N(str, Long.valueOf(j), ((Boolean) this.H.invoke()).booleanValue())), mhVar);
        return new gk(mhVar);
    }
}
