package e32;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d2 implements g3.d {
    public final /* synthetic */ byte B;
    public final /* synthetic */ Object C;

    public /* synthetic */ d2(Object obj, byte b) {
        this.B = b;
        this.C = obj;
    }

    @Override // g3.d
    public final void G(g3.k kVar) {
        h2 h2VarS6;
        byte b = this.B;
        Object obj = this.C;
        byte b44 = 1;
        switch (b) {
            case 0:
                p69.g gVar = (p69.g) obj;
                if (((i0.c) kVar.C().CG).CH > 0) {
                    gVar.invoke(kVar.CH);
                }
                break;
            case 1:
                if (((Boolean) ((p69.b) obj).invoke()).booleanValue()) {
                    kVar.L();
                }
                break;
            case 2:
                ((k67.bg) obj).C(kVar.CF.CH, kVar.CH);
                break;
            case 3:
                k0 k0Var = (k0) obj;
                CharSequence charSequence = kVar.CF.CH;
                g4.bs bsVar = kVar.CH;
                if (!p79.b5.BP(charSequence, bsVar) && k0Var.XP()) {
                    String string = bsVar.toString();
                    h1 h1VarQ3 = k0Var.Q3();
                    if (!k0Var.B17()) {
                        h1VarQ3 = null;
                    }
                    j77.ff ffVarWQ = k0Var.WQ();
                    if (ffVarWQ == null) {
                        h6 h6VarTP = k0Var.TP();
                        ffVarWQ = null;
                        if (h6VarTP != null) {
                            long j = h6VarTP.C;
                            ffVarWQ = new j77.ff(k0Var.N3, h6VarTP, k0Var.CF, h6VarTP.B.substring(n4.br.J(j), n4.br.H(j)), new cg(k0Var, b44), 8);
                        }
                        if (ffVarWQ == null) {
                        }
                    }
                    k0Var.B77(null);
                    k0Var.NN.setValue(ffVarWQ);
                    ffVarWQ.Q(string, ((Boolean) k0Var.PS.invoke()).booleanValue());
                    j77.c3 c3Var = k0Var.PC;
                    boolean zBooleanValue = ((Boolean) k0Var.PT.invoke()).booleanValue();
                    c3Var.T = ffVarWQ;
                    if (zBooleanValue) {
                        c3Var.S = true;
                    }
                    if (h1VarQ3 != null && (h2VarS6 = k0Var.S6()) != null) {
                        h2VarS6.H = h1.B38(h1VarQ3, ffVarWQ.K(), 0, 6);
                        break;
                    }
                }
                break;
            case 4:
                h9.c6 c6Var = (h9.c6) obj;
                if (((i0.c) kVar.C().CG).CH == 1) {
                    long jW = kVar.C().W(0);
                    if (n4.br.G(jW) != 0) {
                        int i = (int) (jW >> 32);
                        int i24 = (int) (jW & 4294967295L);
                        if (((Boolean) ((p69.g) c6Var.getValue()).invoke(kVar.CH.subSequence(i, i24).toString())).booleanValue()) {
                            kVar.G(i, i24, "");
                        }
                    }
                }
                break;
            default:
                k47.cr crVar = (k47.cr) obj;
                if (((i0.c) kVar.C().CG).CH > 0 && crVar.G) {
                    crVar.G = false;
                    e2.j jVar = crVar.F;
                    if (jVar != null) {
                        crVar.D.B(jVar);
                    }
                    break;
                }
                break;
        }
    }
}
