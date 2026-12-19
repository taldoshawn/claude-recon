package e32;

/* JADX INFO: loaded from: classes.dex */
public final class fb implements p93.q {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ h9.c6 CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;

    public fb(h9.c6 c6Var, j77.dl dlVar, e42.h hVar, h9.c6 c6Var2, k0 k0Var, k1.p pVar, l7 l7Var, h9.c6 c6Var3, h9.c6 c6Var4) {
        this.CG = c6Var;
        this.CL = dlVar;
        this.CM = hVar;
        this.CH = c6Var2;
        this.CN = k0Var;
        this.CP = pVar;
        this.JX = l7Var;
        this.CJ = c6Var3;
        this.CK = c6Var4;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        byte b = this.CF;
        h9.c6 c6Var = this.CG;
        Object obj2 = this.JX;
        Object obj3 = this.CK;
        Object obj4 = this.CL;
        Object obj5 = this.CH;
        Object obj6 = this.CJ;
        p51.b2 b2Var = p51.b2.B;
        Object obj7 = this.CP;
        Object obj8 = this.CN;
        Object obj9 = this.CM;
        switch (b) {
            case 0:
                c6Var.setValue(null);
                int iOrdinal = ((j77.bc_) obj).ordinal();
                if (iOrdinal == 0) {
                    if (((j77.dl) obj4).PH() && !((e42.h) obj9).B().equals(e42.f.CH)) {
                        ft.S((k0) obj8, (e42.h) obj9, (k1.p) obj7, (l7) obj2, (h9.c6) obj6, (h9.c6) obj3);
                    }
                } else if (iOrdinal == 1) {
                    ((p69.b) ((h9.c6) obj5).getValue()).invoke();
                }
                break;
            default:
                p90.b8 b8Var = (p90.b8) obj8;
                p51.q qVar = (p51.q) obj;
                p70.b7 b7Var = (p70.b7) obj7;
                k51.bk bkVar = (k51.bk) obj9;
                p70.b5 b5Var = (p70.b5) obj6;
                p70.b2 b2Var2 = (p70.b2) obj5;
                p70.b7 b7Var2 = (p70.b7) obj4;
                p70.b7 b7Var3 = (p70.b7) obj3;
                k51.cf cfVar = (k51.cf) qVar.CF;
                int iIntValue = ((Number) qVar.CG).intValue();
                boolean zBooleanValue = ((Boolean) qVar.CH).booleanValue();
                boolean z = false;
                if (zBooleanValue && !b2Var2.CF) {
                    z = true;
                }
                b2Var2.CF = zBooleanValue;
                if (iIntValue != b5Var.CF) {
                    p90.c7 c7Var = (p90.c7) b7Var3.CF;
                    if (c7Var != null) {
                        c7Var.J(null);
                    }
                    p90.c7 c7Var2 = (p90.c7) b7Var2.CF;
                    if (c7Var2 != null) {
                        c7Var2.J(null);
                    }
                    b5Var.CF = iIntValue;
                }
                if (cfVar != null) {
                    if (z) {
                        p90.c7 c7Var3 = (p90.c7) b7Var3.CF;
                        if (c7Var3 != null) {
                            c7Var3.J(null);
                        }
                        p90.c7 c7Var4 = (p90.c7) b7Var2.CF;
                        if (c7Var4 != null) {
                            c7Var4.J(null);
                        }
                        h9.cf cfVar2 = bkVar.F;
                        if (bkVar.C() == cfVar) {
                            bkVar.D.setValue(null);
                        }
                    } else if (!zBooleanValue) {
                        p90.c7 c7Var5 = (p90.c7) b7Var3.CF;
                        if (c7Var5 == null || !c7Var5.F() || b7Var.CF != cfVar) {
                            p90.c7 c7Var6 = (p90.c7) b7Var3.CF;
                            if (c7Var6 != null) {
                                c7Var6.J(null);
                            }
                            p90.c7 c7Var7 = (p90.c7) b7Var2.CF;
                            if (c7Var7 != null) {
                                c7Var7.J(null);
                            }
                            b7Var.CF = cfVar;
                            b7Var3.CF = p90.b9.BF(b8Var, null, 0, new k51.gq(bkVar, cfVar, (l4.c) obj2, c6Var), 3);
                        }
                    } else {
                        p90.c7 c7Var8 = (p90.c7) b7Var2.CF;
                        if (c7Var8 == null || !c7Var8.F()) {
                            b7Var2.CF = p90.b9.BF(b8Var, null, 0, new k51.b(bkVar, cfVar, (byte) 6), 3);
                        }
                    }
                }
                break;
        }
        return b2Var;
    }

    public fb(p70.b2 b2Var, p70.b5 b5Var, p70.b7 b7Var, p70.b7 b7Var2, k51.bk bkVar, p90.b8 b8Var, p70.b7 b7Var3, l4.c cVar, h9.c6 c6Var) {
        this.CH = b2Var;
        this.CJ = b5Var;
        this.CK = b7Var;
        this.CL = b7Var2;
        this.CM = bkVar;
        this.CN = b8Var;
        this.CP = b7Var3;
        this.JX = cVar;
        this.CG = c6Var;
    }
}
