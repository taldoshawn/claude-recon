package e32;

import d54.bl5;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class bd {
    public static final long B;
    public static final long C;
    public static final long D;
    public static final long F;
    public static final /* synthetic */ int G = 0;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        B = p80.l.W(1, mVar);
        p80.m mVar2 = p80.m.MILLISECONDS;
        C = p80.l.W(500, mVar2);
        D = p80.l.W(1700, mVar2);
        F = p80.l.W(3, mVar);
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0207  */
    /* JADX WARN: Code duplicated, block: B:148:0x021e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0268  */
    /* JADX WARN: Code duplicated, block: B:172:0x0287  */
    public static final void B(boolean z, boolean z8, bf bfVar, Set set, p69.b bVar, p69.b bVar2, k61.cp cpVar, List list, h9.m mVar, int i) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        k61.cm cmVarQ;
        k61.cp cpVar2 = bfVar.B;
        h9.bf bfVar2 = (h9.bf) mVar;
        bfVar2.CG(985524053);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar2.M(z) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar2.M(z8) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= (i & 512) == 0 ? bfVar2.L(bfVar) : bfVar2.N(bfVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= (i & 4096) == 0 ? bfVar2.L(set) : bfVar2.N(set) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar2.N(bVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i24 |= bfVar2.N(bVar2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i24 |= (2097152 & i) == 0 ? bfVar2.L(cpVar) : bfVar2.N(cpVar) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i24 |= (i & 16777216) == 0 ? bfVar2.L(list) : bfVar2.N(list) ? 8388608 : 4194304;
        }
        if (bfVar2.C1((4793491 & i24) != 4793490, i24 & 1)) {
            k61.h hVarBJ = k26.h.BJ(bfVar2);
            m4.dt dtVar = (m4.dt) bfVar2.Q(m4.cm.X);
            h9.c6 c6VarBS = h9.j.BS(g35.k.B(bfVar2), bfVar2);
            h9.c6 c6VarBS2 = h9.j.BS(bVar2, bfVar2);
            h9.c6 c6VarBS3 = h9.j.BS(bVar, bfVar2);
            boolean zS = k67.bc_.S(bfVar2);
            Object objBV = bfVar2.BV();
            h9.bs bsVar = h9.l.B;
            Object obj = objBV;
            if (objBV == bsVar) {
                boolean[] zArr = {zS};
                bfVar2.CQ(zArr);
                obj = zArr;
            }
            boolean[] zArr2 = (boolean[]) obj;
            Boolean boolValueOf = Boolean.valueOf(zS);
            boolean zM = bfVar2.M(zS) | bfVar2.N(zArr2);
            Object objBV2 = bfVar2.BV();
            if (zM || objBV2 == bsVar) {
                objBV2 = new d37.f5(zS, zArr2, (p58.f) null, (byte) 6);
                bfVar2.CQ(objBV2);
            }
            h9.j.L(bfVar2, boolValueOf, (p69.j) objBV2);
            p69.b bVarC1 = k51.l.C1(bfVar2);
            h9.c6 c6VarBS4 = h9.j.BS(cpVar, bfVar2);
            Object objBV3 = bfVar2.BV();
            Object obj2 = objBV3;
            if (objBV3 == bsVar) {
                boolean z14 = false;
                if (z && !z8) {
                    z14 = true;
                }
                boolean[] zArr3 = {z14};
                bfVar2.CQ(zArr3);
                obj2 = zArr3;
            }
            boolean[] zArr4 = (boolean[]) obj2;
            Object objBV4 = bfVar2.BV();
            if (objBV4 == bsVar) {
                objBV4 = new m9[1];
                bfVar2.CQ(objBV4);
            }
            m9[] m9VarArr = (m9[]) objBV4;
            if (z != zArr4[0]) {
                zArr4[0] = z;
                j4.l lVarB = j4.k.B();
                p69.g gVarG = lVarB != null ? lVarB.G() : null;
                j4.l lVarC = j4.k.C(lVarB);
                try {
                    k61.h hVar = hVarBJ;
                    if (!hVarBJ.BD()) {
                        hVar = null;
                    }
                    m9 m9Var = null;
                    if (hVar != null) {
                        if (!z) {
                            boolean z15 = zArr2[0];
                            if (hVar.D(cpVar2)) {
                                k61.cm cmVarBK = hVar.BK();
                                if (cmVarBK != null) {
                                    m9Var = new m9(cmVarBK, false);
                                }
                            } else if (z15 && !hVar.F() && !hVar.G()) {
                                k61.cm cmVarQ2 = hVar.Q();
                                if (cmVarQ2 == null) {
                                    cmVarQ2 = hVar.B9(cpVar2);
                                }
                                if (cmVarQ2 != null) {
                                    m9Var = new m9(cmVarQ2, true);
                                }
                            }
                        } else if (hVar.F()) {
                            k61.cm cmVarBK2 = hVar.BK();
                            if (cmVarBK2 != null) {
                                m9Var = new m9(cmVarBK2, false);
                            }
                        } else if (zS && (cmVarQ = hVar.Q()) != null) {
                            m9Var = new m9(cmVarQ, true);
                        }
                    }
                    j4.k.F(lVarB, lVarC, gVarG);
                    m9VarArr[0] = m9Var;
                } catch (Throwable th) {
                    j4.k.F(lVarB, lVarC, gVarG);
                    throw th;
                }
            }
            if (hVarBJ.BD()) {
                bfVar2.CD(-2099054760);
                k61.t tVarB = bfVar.C.B();
                String strB = tVarB != null ? tVarB.B() : null;
                if ((i24 & 896) != 256) {
                    z12 = false;
                    if ((i24 & 512) != 0 && bfVar2.N(bfVar)) {
                        z12 = true;
                    }
                } else {
                    z12 = true;
                }
                boolean zL = z12 | bfVar2.L(c6VarBS3);
                if ((i24 & 7168) != 2048) {
                    z13 = false;
                    if ((i24 & 4096) != 0 && bfVar2.N(set)) {
                        z13 = true;
                    }
                } else {
                    z13 = true;
                }
                boolean z16 = z13 | zL;
                Object objBV5 = bfVar2.BV();
                if (z16 || objBV5 == bsVar) {
                    objBV5 = new c76.f(bfVar, c6VarBS3, set, (byte) 22);
                    bfVar2.CQ(objBV5);
                }
                h9.j.L(bfVar2, strB, (p69.j) objBV5);
            } else {
                bfVar2.CD(-646062227);
            }
            bfVar2.Z(false);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            boolean zL2 = bfVar2.L(hVarBJ) | bfVar2.N(m9VarArr) | ((i24 & 14) == 4);
            if ((i24 & 896) != 256) {
                z10 = false;
                if ((i24 & 512) != 0 && bfVar2.N(bfVar)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            boolean zL3 = bfVar2.L(c6VarBS2) | bfVar2.L(dtVar) | z10 | zL2;
            if ((i24 & 7168) != 2048) {
                z11 = false;
                if ((i24 & 4096) != 0 && bfVar2.N(set)) {
                    z11 = true;
                }
            } else {
                z11 = true;
            }
            boolean zL4 = ((29360128 & i24) == 8388608 || ((i24 & 16777216) != 0 && bfVar2.N(list))) | bfVar2.L(c6VarBS4) | bfVar2.L(c6VarBS) | z11 | zL3 | bfVar2.N(zArr2) | bfVar2.L(bVarC1);
            Object objBV6 = bfVar2.BV();
            if (zL4 || objBV6 == bsVar) {
                objBV6 = new b9(m9VarArr, hVarBJ, z, dtVar, bfVar, c6VarBS2, set, c6VarBS, list, c6VarBS4, zArr2, bVarC1, null);
                bfVar2.CQ(objBV6);
            }
            h9.j.L(bfVar2, boolValueOf2, (p69.j) objBV6);
        } else {
            bfVar2.C4();
        }
        h9.ct ctVarB5 = bfVar2.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b6(z, z8, bfVar, set, bVar, bVar2, cpVar, list, i);
        }
    }

    public static final Object C(boolean z, k61.h hVar, bf bfVar, m4.dt dtVar, h9.c6 c6Var, Set set, h9.c6 c6Var2, b9 b9Var) {
        Object objP;
        return (z && hVar.BD() && (objP = p93.v.P(h9.j.BX(new e19.bf(bfVar, dtVar, c6Var, (byte) 8)), new bl5(set, hVar, dtVar, bfVar, c6Var, c6Var2, (byte) 5), b9Var)) == p59.b.CF) ? objP : p51.b2.B;
    }

    public static final boolean D(k61.cc ccVar, m4.dt dtVar) {
        k2.f fVarBF = ccVar.BF();
        return fVarBF != null && Float.intBitsToFloat((int) (fVarBF.H() & 4294967295L)) < ((float) (((int) (dtVar.B() & 4294967295L)) / 4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x007c, code lost:
    
        if (p90.b9.C2(e32.bd.F, r3, r12) == r2) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object F(k61.h r4, k61.cm r5, m4.dt r6, e32.bf r7, long r8, boolean r10, c13.g r11, e32.bb r12) {
        /*
            java.lang.Object r0 = r12.CJ
            p51.j.F(r0)
            byte r0 = r12.CK
            p59.b r2 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L3c
            boolean r10 = r12.CG
            if (r0 == r1) goto L25
            java.lang.Object r11 = r12.JX
            p69.b r11 = (p69.b) r11
            java.lang.Object r7 = r12.CP
            e32.bf r7 = (e32.bf) r7
            java.lang.Object r6 = r12.CN
            m4.dt r6 = (m4.dt) r6
            java.lang.Object r5 = r12.CM
            k61.cm r5 = (k61.cm) r5
            java.lang.Object r4 = r12.CL
            k61.cc r4 = (k61.cc) r4
            goto L7f
        L25:
            long r8 = r12.CH
            java.lang.Object r11 = r12.JX
            p69.b r11 = (p69.b) r11
            java.lang.Object r7 = r12.CP
            e32.bf r7 = (e32.bf) r7
            java.lang.Object r6 = r12.CN
            m4.dt r6 = (m4.dt) r6
            java.lang.Object r5 = r12.CM
            k61.cm r5 = (k61.cm) r5
            java.lang.Object r4 = r12.CL
            k61.cc r4 = (k61.cc) r4
            goto L57
        L3c:
            e28.p r3 = new e28.p
            r3.<init>(r4, r5, r1)
            r12.CL = r4
            r12.CM = r5
            r12.CN = r6
            r12.CP = r7
            r12.JX = r11
            r12.CH = r8
            r12.CG = r10
            r12.CK = r1
            java.lang.Object r0 = p90.b9.C2(r8, r3, r12)
            if (r0 == r2) goto L7e
        L57:
            if (r10 == 0) goto L7f
            boolean r0 = r4.F()
            if (r0 != 0) goto L7f
            e32.bc_ r3 = new e32.bc_
            r0 = 0
            r3.<init>(r4, r6, r0)
            r12.CL = r4
            r12.CM = r5
            r12.CN = r6
            r12.CP = r7
            r12.JX = r11
            r12.CH = r8
            r12.CG = r10
            r0 = 2
            r12.CK = r0
            long r0 = e32.bd.F
            java.lang.Object r12 = p90.b9.C2(r0, r3, r12)
            if (r12 != r2) goto L7f
        L7e:
            return r2
        L7f:
            boolean r0 = r4.N(r5)
            if (r0 != 0) goto La2
            k61.cp r0 = r7.B
            boolean r0 = r4.D(r0)
            if (r0 != 0) goto La2
            boolean r0 = D(r4, r6)
            if (r0 == 0) goto La2
            java.lang.Object r0 = r11.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La2
            r4.L(r5)
        La2:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.bd.F(k61.h, k61.cm, m4.dt, e32.bf, long, boolean, c13.g, e32.bb):java.lang.Object");
    }
}
