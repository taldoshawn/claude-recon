package j10;

/* JADX INFO: loaded from: classes2.dex */
public abstract class nf {
    public static final g16.b0 B = nr.B;
    public static final g16.v C = new g16.v(new j08.n((byte) 14));
    public static final g16.v D = new g16.v(new j08.n((byte) 15));
    public static final g16.v F = new g16.v(new j08.n((byte) 16));
    public static final g16.v G = new g16.v(new j08.n((byte) 17));

    public static final j19.b1 B(g16.b2 b2Var, h25.n nVar, boolean z) {
        j11.c7 c7Var = (j11.c7) b2Var.G(j11.c7.class, null);
        p51.p pVarD = p51.j.D(new f41.gz(b2Var, (byte) 29));
        g12.z zVar = (g12.z) b2Var.G(g12.z.class, null);
        g14.f fVar = (g14.f) b2Var.G(g14.f.class, null);
        g62.c cVar = (g62.c) b2Var.G(g62.c.class, null);
        p51.p pVarD2 = p51.j.D(new f10.n((Object) b2Var, z, (Object) zVar, (Object) cVar, (byte) 27));
        j03.n nVar2 = new j03.n((Object) c7Var, (Object) zVar, (byte) 6);
        f41.gc gcVar = new f41.gc(pVarD, (byte) 8);
        i79.b1 b1Var = new i79.b1(nVar, b2Var, fVar, (byte) 28);
        g73.b bVar = (g73.b) b2Var.G(g73.b.class, null);
        e77.c cVar2 = new e77.c(cVar, (byte) 6);
        p90.b4 b4VarC = ((g12.j) b2Var.G(g12.j.class, null)).C();
        if (!z) {
            pVarD = null;
        }
        return new j19.b1(pVarD2, nVar2, gcVar, b1Var, bVar, cVar2, b4VarC, pVarD);
    }

    public static fv C(g16.b2 b2Var, g73.b bVar, p69.b bVar2) {
        p51.p pVarD = p51.j.D(new i79.b1(b2Var, bVar, bVar2, (byte) 29));
        g16.b0 b0Var = nk.B;
        fv fvVar = new fv((j11.c7) b2Var.G(j11.c7.class, null), pVarD, new gl((jv) b2Var.G(jv.class, null), (i23.l) b2Var.G(i23.l.class, nk.B), (q39.b) b2Var.G(q39.b.class, nk.D), (q14.c) b2Var.G(q14.c.class, null), bVar, bVar2));
        j7.b.B1(b2Var.J(h.class, null));
        return fvVar;
    }

    public static q5 D(g16.b2 b2Var, j9 j9Var, g73.b bVar) {
        return new q5(j9Var, (jv) b2Var.G(jv.class, null), C(b2Var, bVar, new n8((j11.c7) b2Var.G(j11.c7.class, null), (byte) 0)), (q14.c) b2Var.G(q14.c.class, null), (j11.c7) b2Var.G(j11.c7.class, null), (g62.c) b2Var.G(g62.c.class, null), bVar, (g36.r) b2Var.G(g36.r.class, null), (c98.m) b2Var.G(c98.m.class, null), new h41.z(b2Var, (byte) 15));
    }
}
