package e32;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class lc implements g3.d {
    public final /* synthetic */ byte B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;

    public /* synthetic */ lc(Object obj, Object obj2, byte b) {
        this.B = b;
        this.C = obj;
        this.D = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:56:0x0113  */
    /* JADX WARN: Code duplicated, block: B:87:0x0182  */
    @Override // g3.d
    public final void G(g3.k kVar) {
        boolean z;
        l9 l9Var;
        String strB;
        r1 r1Var;
        boolean z8;
        l9 l9Var2;
        String strB2;
        byte b = this.B;
        Object obj = this.D;
        Object obj2 = this.C;
        switch (b) {
            case 0:
                lb lbVar = (lb) obj2;
                h9.cj cjVar = lbVar.C;
                d54.n9 n9Var = (d54.n9) obj;
                h9.cj cjVar2 = n9Var.D;
                g4.bs bsVar = kVar.CH;
                g3.m mVar = kVar.CF;
                if (((i0.c) kVar.C().CG).CH != 0) {
                    n4.br brVar = new n4.br(kVar.C().V(0));
                    if (((i0.c) kVar.C().CG).CH != 1) {
                        brVar = null;
                    }
                    CharSequence charSequence = mVar.CH;
                    int length = charSequence.length();
                    long j = mVar.CJ;
                    if (p79.x.D1(bsVar)) {
                        z = true;
                    } else {
                        long jB = n4.bg.B(0, length);
                        z = false;
                        if (!n4.br.F(j) && n4.br.J(j) == n4.br.J(jB) && n4.br.H(j) == n4.br.H(jB)) {
                            if (brVar != null ? n4.br.D(brVar.B, jB) : false) {
                                z = true;
                            }
                        }
                    }
                    if (lbVar.C()) {
                        l9 l9Var3 = (l9) cjVar.getValue();
                        boolean z10 = false;
                        if (l9Var3 != null && (strB2 = l9Var3.B()) != null && strB2.contentEquals(charSequence)) {
                            z10 = true;
                        }
                        if (!z) {
                            l9Var2 = z10 ? new l9(bsVar.toString()) : null;
                        }
                        cjVar.setValue(l9Var2);
                    }
                    if (!p79.b5.BP(charSequence, bsVar)) {
                        r1 r1Var2 = (r1) cjVar2.getValue();
                        if (r1Var2 == null || !r1Var2.B.contentEquals(charSequence) || !p79.x.DT(bsVar, '!')) {
                            r1Var2 = null;
                        }
                        boolean z11 = false;
                        if (bsVar.length() < charSequence.length() + 32 && !p79.x.CG(bsVar, '\n')) {
                            z11 = true;
                        }
                        if (charSequence.length() == 0 && p79.b5.BP(bsVar, "!")) {
                            r1Var = new r1("!", false);
                        } else {
                            r1Var = null;
                            if (r1Var2 != null) {
                                boolean z12 = r1Var2.C;
                                if (d54.n9.L(bsVar) || (!z12 && z11)) {
                                    String string = bsVar.toString();
                                    if (!z12) {
                                        z8 = z11 ? false : true;
                                    }
                                    r1Var = new r1(string, z8);
                                }
                            }
                        }
                        cjVar2.setValue(r1Var);
                    }
                    if (!p70.q.H(n9Var.D(), Boolean.TRUE)) {
                        l9 l9Var4 = (l9) n9Var.F.getValue();
                        boolean z13 = false;
                        if (l9Var4 != null && (strB = l9Var4.B()) != null && strB.contentEquals(charSequence)) {
                            z13 = true;
                        }
                        if (!z) {
                            l9Var = z13 ? new l9(bsVar.toString()) : null;
                        }
                        n9Var.J(l9Var);
                    } else if (z) {
                        n9Var.K(false);
                    }
                }
                break;
            default:
                p69.b bVar = (p69.b) obj2;
                p69.j jVar = (p69.j) obj;
                g3.m mVar2 = kVar.CF;
                if (((i0.c) kVar.C().CG).CH == 1) {
                    long jV = kVar.C().V(0);
                    if (n4.br.G(jV) != 0 && n4.br.G(kVar.C().W(0)) == 0) {
                        long j30 = mVar2.CJ;
                        CharSequence charSequence2 = mVar2.CH;
                        if (n4.br.F(j30)) {
                            Set set = (Set) bVar.invoke();
                            if (!set.isEmpty()) {
                                int iJ = n4.br.J(jV);
                                int iH = n4.br.H(jV);
                                p76.n nVarF = k47.h.F(charSequence2, iJ, set);
                                if (nVarF == null || iH > nVarF.CG + 1) {
                                    nVarF = null;
                                }
                                if (nVarF != null) {
                                    if (!((Boolean) jVar.invoke(charSequence2, nVarF)).booleanValue()) {
                                        nVarF = null;
                                    }
                                    if (nVarF != null) {
                                        kVar.L();
                                        kVar.P(n4.bg.B(nVarF.CF, nVarF.CG + 1));
                                    }
                                }
                            }
                        }
                        break;
                    }
                }
                break;
        }
    }
}
