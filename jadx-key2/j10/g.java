package j10;

import d54.bl5;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements m7 {
    public final f23.b6 B;
    public final i22.c5 C;
    public final h24.ch D;
    public final g12.z F;
    public final g12.j G;

    public g(f23.b6 b6Var, i22.c5 c5Var, h24.ch chVar, g12.z zVar, g12.j jVar) {
        this.B = b6Var;
        this.C = c5Var;
        this.D = chVar;
        this.F = zVar;
        this.G = jVar;
    }

    @Override // j10.m7
    public final m6 B(String str, long j, p92.k kVar, p69.b bVar, p69.b bVar2) {
        i22.n nVar = (i22.n) this.B.invoke(new k32.f5(str), Long.valueOf(j));
        p70.b7 b7Var = new p70.b7();
        final p90.cx cxVarBF = p90.b9.BF(this.F, this.G.C(), 0, new bl5(this, nVar, bVar2, b7Var, bVar, kVar, (byte) 16), 2);
        cxVarBF.BM(new d(kVar, b7Var, (byte) 0));
        return new m6() { // from class: j10.f
            @Override // j10.m6
            public final void close() {
                cxVarBF.J(null);
            }
        };
    }
}
