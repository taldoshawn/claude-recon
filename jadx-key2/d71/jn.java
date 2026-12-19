package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class jn implements h9.b5 {
    public final /* synthetic */ byte B = 0;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ Object H;
    public final /* synthetic */ Object J;
    public final /* synthetic */ Object K;

    public jn(jd jdVar, p69.g gVar, p69.g gVar2, p69.j jVar, jj jjVar, p69.g gVar3, Object obj) {
        this.C = jdVar;
        this.D = gVar;
        this.F = gVar2;
        this.H = jVar;
        this.J = jjVar;
        this.G = gVar3;
        this.K = obj;
    }

    @Override // h9.b5
    public final void B() {
        i03.b6 b6Var;
        switch (this.B) {
            case 0:
                jd jdVar = (jd) this.C;
                if (jdVar.G == ((p69.g) this.D)) {
                    jdVar.G = null;
                }
                if (jdVar.J == ((p69.g) this.F)) {
                    jdVar.J = null;
                }
                if (jdVar.K == ((p69.j) this.H)) {
                    jdVar.K = null;
                }
                jj jjVar = (jj) this.J;
                d69.f0 f0Var = jjVar.H.F;
                if (f0Var.L3 == ((p69.g) this.G)) {
                    f0Var.L3 = null;
                }
                jg jgVar = jjVar.B;
                if (jgVar.P == this.K) {
                    jgVar.P = null;
                    jj jjVar2 = jgVar.J;
                    if (jjVar2 != null) {
                        jgVar.K(jjVar2);
                    }
                }
                break;
            default:
                ((z9.b4) this.C).getLifecycle().F((d79.d) this.D);
                g31.d dVar = g31.d.CG;
                c48.m mVar = g31.l.B;
                if (mVar != null && mVar.H(dVar)) {
                    mVar.J(dVar, "McpAppViewHost", "Exiting fullscreen for " + ((String) this.H));
                }
                i02.ft ftVar = (i02.ft) this.F;
                ftVar.B3.P(ftVar.B3.N() - 1);
                if (!((i02.ft) this.F).J() && !((i02.ft) this.F).B0() && !((i02.ft) this.F).B.isAttachedToWindow()) {
                    i02.ft ftVar2 = (i02.ft) this.F;
                    i03.f fVar = ftVar2.BN;
                    q14.c cVar = (q14.c) this.K;
                    i03.f fVar2 = (i03.f) ((h9.c6) this.J).getValue();
                    i03.b bVar = fVar != null ? fVar.H : null;
                    if (fVar == null || (b6Var = fVar.K) == null) {
                        b6Var = new i03.b6(0, 0, 0, 0);
                    }
                    i02.fd.D(ftVar2, cVar, new i03.f(fVar2.B, fVar2.C, fVar2.D, "inline", fVar2.G, bVar, fVar2.J, b6Var));
                    i02.ft ftVar3 = (i02.ft) this.F;
                    ftVar3.B.MS.F = false;
                    i02.fd.V((i02.fq) this.G, (String) this.H, ftVar3, ftVar3.B4 > 0);
                    break;
                }
                break;
        }
    }

    public jn(z9.b4 b4Var, d79.d dVar, i02.ft ftVar, i02.fq fqVar, String str, h9.c6 c6Var, q14.c cVar) {
        this.C = b4Var;
        this.D = dVar;
        this.F = ftVar;
        this.G = fqVar;
        this.H = str;
        this.J = c6Var;
        this.K = cVar;
    }
}
