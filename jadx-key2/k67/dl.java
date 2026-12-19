package k67;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dl {
    public static final long B;
    public static final d3.d9 C;
    public static final h9.b7 D;
    public static final long F;
    public static final j3.n G;
    public static final h9.b7 H;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(250, p80.m.MILLISECONDS);
        C = d3.h.B7(400, 0, j93.cp.Q, 2);
        D = new h9.b7(new k65.c5((byte) 29), (byte) 1);
        F = p74.f.CG.M();
        G = new j3.n(new k51.dx((byte) 12), new c5((byte) 1));
        H = new h9.b7(new dk((byte) 0), (byte) 1);
    }

    public static final j6.w B(j6.w wVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-1796430361);
        boolean z = (i & 1) != 0;
        final dh dhVar = (dh) bfVar.Q(H);
        final byte b = 0;
        if (dhVar == null) {
            bfVar.Z(false);
            return wVar;
        }
        boolean zL = bfVar.L(dhVar);
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (zL || objBV == bsVar) {
            j4.l lVarB = j4.k.B();
            p69.g gVarG = lVarB != null ? lVarB.G() : null;
            j4.l lVarC = j4.k.C(lVarB);
            try {
                boolean z8 = false;
                if (dhVar.C() && !dhVar.D.J()) {
                    z8 = true;
                }
                j4.k.F(lVarB, lVarC, gVarG);
                objBV = Boolean.valueOf(z8);
                bfVar.CQ(objBV);
            } catch (Throwable th) {
                j4.k.F(lVarB, lVarC, gVarG);
                throw th;
            }
        }
        if (((Boolean) objBV).booleanValue()) {
            bfVar.Z(false);
            return wVar;
        }
        if (z) {
            bfVar.CD(207287760);
            boolean zN = bfVar.N(dhVar);
            Object objBV2 = bfVar.BV();
            if (zN || objBV2 == bsVar) {
                objBV2 = new p69.g() { // from class: k67.dj
                    @Override // p69.g
                    public final Object invoke(Object obj) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        dh dhVar2 = dhVar;
                        switch (b44) {
                            case 0:
                                k3.bx bxVar = (k3.bx) obj;
                                bxVar.D(((Number) dhVar2.D.G()).floatValue());
                                bxVar.L(2);
                                break;
                            default:
                                k6.f fVar = (k6.f) obj;
                                if (dhVar2.C()) {
                                    fVar.F1();
                                }
                                break;
                        }
                        return b2Var;
                    }
                };
                bfVar.CQ(objBV2);
            }
            wVar = k3.k.S(wVar, (p69.g) objBV2);
        } else {
            bfVar.CD(207291211);
        }
        bfVar.Z(false);
        boolean zN2 = bfVar.N(dhVar);
        Object objBV3 = bfVar.BV();
        if (zN2 || objBV3 == bsVar) {
            final byte b44 = 1;
            objBV3 = new p69.g() { // from class: k67.dj
                @Override // p69.g
                public final Object invoke(Object obj) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    dh dhVar2 = dhVar;
                    switch (b410) {
                        case 0:
                            k3.bx bxVar = (k3.bx) obj;
                            bxVar.D(((Number) dhVar2.D.G()).floatValue());
                            bxVar.L(2);
                            break;
                        default:
                            k6.f fVar = (k6.f) obj;
                            if (dhVar2.C()) {
                                fVar.F1();
                            }
                            break;
                    }
                    return b2Var;
                }
            };
            bfVar.CQ(objBV3);
        }
        j6.w wVarJ = k0.l.J(wVar, (p69.g) objBV3);
        bfVar.Z(false);
        return wVarJ;
    }
}
