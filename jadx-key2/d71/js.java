package d71;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class js implements p69.j {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ String CG;
    public final /* synthetic */ d69.g1 CH;
    public final /* synthetic */ h9.c6 CJ;
    public final /* synthetic */ k54.bc_ CK;
    public final /* synthetic */ p69.j CL;

    public /* synthetic */ js(d69.g1 g1Var, String str, h9.c6 c6Var, k54.bc_ bc_Var, p69.j jVar) {
        this.CH = g1Var;
        this.CG = str;
        this.CJ = c6Var;
        this.CK = bc_Var;
        this.CL = jVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                h9.m mVar = (h9.m) obj;
                if (!g51.d.J9(mVar, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar).C4();
                } else {
                    h9.bf bfVar = (h9.bf) mVar;
                    d69.g1 g1Var = this.CH;
                    k61.bm.B(432, 0, bfVar, i9.k.G(16616946, new js(this.CG, g1Var, this.CJ, this.CK, this.CL), bfVar), (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.L(g1Var), new j1(0, g1Var, null, "", "3635fd042571", 0, (byte) 3))), true);
                }
                break;
            default:
                h9.m mVar2 = (h9.m) obj;
                if (!g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                    ((h9.bf) mVar2).C4();
                } else {
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    d69.g1 g1Var2 = this.CH;
                    p69.b bVar = (p69.b) ((p70.m) g51.r.C(bfVar2, bfVar2.L(g1Var2), new j1(0, g1Var2, null, "", "3635fd042571", 0, (byte) 4)));
                    h9.c6 c6Var = this.CJ;
                    boolean zL = bfVar2.L(c6Var) | bfVar2.L(g1Var2);
                    k54.bc_ bc_Var = this.CK;
                    boolean zN = zL | bfVar2.N(bc_Var);
                    p69.j jVar = this.CL;
                    g90.fl.C(this.CG, bVar, (p69.g) g51.r.C(bfVar2, zN | bfVar2.L(jVar), new d55.kv(bc_Var, jVar, c6Var, g1Var2)), false, Integer.valueOf(g1Var2.K8.N()), bfVar2, 3072, 0);
                }
                break;
        }
        return b2Var;
    }

    public /* synthetic */ js(String str, d69.g1 g1Var, h9.c6 c6Var, k54.bc_ bc_Var, p69.j jVar) {
        this.CG = str;
        this.CH = g1Var;
        this.CJ = c6Var;
        this.CK = bc_Var;
        this.CL = jVar;
    }
}
