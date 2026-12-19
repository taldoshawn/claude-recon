package e92;

import d98.d05;
import d98.d07;
import d98.d75;
import e32.pf;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final d37.db B = new d37.db((byte) 26);
    public static final g16.v C = new g16.v(new e81.kt((byte) 26));
    public static final g16.v D = new g16.v(new cd((byte) 0));
    public static final g16.v F = new g16.v(new cd((byte) 2));

    public static final void B(p69.b bVar, p69.g gVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2137657517);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(bVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(gVar) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            Integer num = (Integer) bVar.invoke();
            boolean zL = bfVar.L(num) | ((i24 & 112) == 32);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new f4(gVar, num, (byte) 0);
                bfVar.CQ(objBV);
            }
            h9.j.R((p69.b) objBV, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f5(bVar, gVar, i, (byte) 0);
        }
    }

    public static final void C(final dp dpVar, final p69.b bVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1495499225);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(dpVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar) ? 32 : 16;
        }
        final byte b = 1;
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            final byte b44 = 0;
            if (dpVar == null || !(((Boolean) dpVar.K.getValue()).booleanValue() || ((Boolean) dpVar.L.getValue()).booleanValue())) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j() { // from class: e92.dq
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b56 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i39 = i;
                            p69.b bVar2 = bVar;
                            dp dpVar2 = dpVar;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).intValue();
                            switch (b56) {
                                case 0:
                                    h.C(dpVar2, bVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                                default:
                                    h.C(dpVar2, bVar2, mVar2, h9.j.C2(i39 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            } else {
                Boolean bool = (Boolean) bVar.invoke();
                boolean zBooleanValue = bool.booleanValue();
                int i39 = i24 & 14;
                boolean zM = bfVar.M(zBooleanValue) | (i39 == 4);
                Object objBV = bfVar.BV();
                h9.bs bsVar = h9.l.B;
                if (zM || objBV == bsVar) {
                    objBV = new ds(zBooleanValue, dpVar, b44);
                    bfVar.CQ(objBV);
                }
                h9.j.L(bfVar, bool, (p69.j) objBV);
                boolean z = i39 == 4;
                Object objBV2 = bfVar.BV();
                if (z || objBV2 == bsVar) {
                    objBV2 = new dr(dpVar, b44);
                    bfVar.CQ(objBV2);
                }
                h9.j.J(dpVar, (p69.g) objBV2, bfVar);
                boolean z8 = false;
                if (zBooleanValue && ((Boolean) dpVar.M.getValue()).booleanValue()) {
                    z8 = true;
                }
                Boolean boolValueOf = Boolean.valueOf(z8);
                boolean zM2 = bfVar.M(z8) | (i39 == 4);
                Object objBV3 = bfVar.BV();
                if (zM2 || objBV3 == bsVar) {
                    objBV3 = new ds(z8, dpVar, b);
                    bfVar.CQ(objBV3);
                }
                h9.j.L(bfVar, boolValueOf, (p69.j) objBV3);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            jVar = new p69.j() { // from class: e92.dq
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b56 = b;
                    p51.b2 b2Var = p51.b2.B;
                    int i310 = i;
                    p69.b bVar2 = bVar;
                    dp dpVar2 = dpVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    switch (b56) {
                        case 0:
                            h.C(dpVar2, bVar2, mVar2, h9.j.C2(i310 | 1));
                            break;
                        default:
                            h.C(dpVar2, bVar2, mVar2, h9.j.C2(i310 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void D(fr frVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1188564333);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(frVar) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            if (J(bfVar)) {
                bfVar.CD(250979411);
                boolean z = (i24 & 14) == 4;
                Object objBV = bfVar.BV();
                if (z || objBV == h9.l.B) {
                    objBV = new ft(frVar, (byte) 1);
                    bfVar.CQ(objBV);
                }
                h9.j.J(frVar, (p69.g) objBV, bfVar);
            } else {
                bfVar.CD(-809511345);
            }
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d3.bm(frVar, i, (byte) 25);
        }
    }

    public static final void F(h9.c6 c6Var, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1438526443);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(c6Var) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            c6Var.setValue(Boolean.valueOf(J(bfVar)));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d3.bm(c6Var, i, (byte) 24);
        }
    }

    public static final void G(p90.b8 b8Var, c09.b6 b6Var, p69.b bVar) {
        p90.b9.BF(b8Var, null, 0, new e89.bl(bVar, b6Var, null, (byte) 2), 3);
    }

    public static final fj H(e4.cz czVar, boolean z, boolean z8, e4.f2 f2Var, int i, h9.m mVar, int i24) {
        h9.c6 c6VarBS = h9.j.BS(czVar, mVar);
        h9.c6 c6VarBS2 = h9.j.BS(Boolean.valueOf(z), mVar);
        e4.f2 f2VarB = k67.cj.B(null, mVar, 0, 1);
        ct ctVarC = k6.C(f2Var, mVar, (i24 >> 9) & 14);
        h9.bf bfVar = (h9.bf) mVar;
        o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        Object obj = objBV;
        if (objBV == bsVar) {
            boolean[] zArr = {true};
            bfVar.CQ(zArr);
            obj = zArr;
        }
        boolean[] zArr2 = (boolean[]) obj;
        if (!z8) {
            zArr2[0] = false;
        }
        boolean z10 = true;
        if ((((i24 & 896) ^ 384) <= 256 || !bfVar.M(z8)) && (i24 & 384) != 256) {
            z10 = false;
        }
        Object objBV2 = bfVar.BV();
        if (z10 || objBV2 == bsVar) {
            float fGT = Float.NaN;
            if (z8) {
                if (!zArr2[0] || i <= 0) {
                    j4.l lVarB = j4.k.B();
                    p69.g gVarG = lVarB != null ? lVarB.G() : null;
                    j4.l lVarC = j4.k.C(lVarB);
                    try {
                        fGT = (czVar.GT() - dVar.D1(k6.B(f2VarB, ctVarC, dVar))) + 0.0f;
                        if (fGT < 0.0f) {
                            fGT = 0.0f;
                        }
                        j4.k.F(lVarB, lVarC, gVarG);
                    } catch (Throwable th) {
                        j4.k.F(lVarB, lVarC, gVarG);
                        throw th;
                    }
                } else {
                    fGT = dVar.D1(i);
                }
            }
            objBV2 = new o6.h(fGT);
            bfVar.CQ(objBV2);
        }
        o6.h hVar = (o6.h) objBV2;
        float f = hVar.CF;
        h9.c6 c6VarBS3 = h9.j.BS(hVar, bfVar);
        Object objBV3 = bfVar.BV();
        if (objBV3 == bsVar) {
            objBV3 = new fj(c6VarBS, c6VarBS2, c6VarBS3);
            bfVar.CQ(objBV3);
        }
        return (fj) objBV3;
    }

    public static final boolean J(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        boolean zBooleanValue = ((Boolean) bfVar.Q(k58.b5.L)).booleanValue();
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        Object obj = objBV;
        if (objBV == bsVar) {
            boolean[] zArr = {false};
            bfVar.CQ(zArr);
            obj = zArr;
        }
        boolean[] zArr2 = (boolean[]) obj;
        boolean zM = bfVar.M(zBooleanValue) | bfVar.N(zArr2);
        Object objBV2 = bfVar.BV();
        if (zM || objBV2 == bsVar) {
            objBV2 = new fs(zBooleanValue, zArr2);
            bfVar.CQ(objBV2);
        }
        h9.j.R((p69.b) objBV2, bfVar);
        return zBooleanValue || !zArr2[0];
    }

    public static final h9.c6 K(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.j.BH(Boolean.TRUE);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        F(c6Var, bfVar, 6);
        return c6Var;
    }

    public static final fj L(pf pfVar, o6.d dVar, boolean z, h9.c6 c6Var, p69.b bVar, p69.b bVar2, h9.bf bfVar, int i) {
        if ((i & 2) != 0) {
            bVar2 = bVar;
        }
        boolean zL = bfVar.L(dVar) | bfVar.L(pfVar);
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (zL || objBV == bsVar) {
            objBV = new k67.cw(new e54.ck(dVar, bVar, (byte) 27));
            bfVar.CQ(objBV);
        }
        h9.c6 c6VarBS = h9.j.BS(k67.bc_.BC((e4.cz) objBV, bfVar, 0), bfVar);
        boolean zM = bfVar.M(z);
        Object objBV2 = bfVar.BV();
        if (zM || objBV2 == bsVar) {
            float fD1 = Float.NaN;
            if (z) {
                j4.l lVarB = j4.k.B();
                p69.g gVarG = lVarB != null ? lVarB.G() : null;
                j4.l lVarC = j4.k.C(lVarB);
                try {
                    fD1 = dVar.D1(((Number) bVar2.invoke()).intValue());
                    j4.k.F(lVarB, lVarC, gVarG);
                } catch (Throwable th) {
                    j4.k.F(lVarB, lVarC, gVarG);
                    throw th;
                }
            }
            objBV2 = new o6.h(fD1);
            bfVar.CQ(objBV2);
        }
        o6.h hVar = (o6.h) objBV2;
        float f = hVar.CF;
        h9.c6 c6VarBS2 = h9.j.BS(hVar, bfVar);
        Object objBV3 = bfVar.BV();
        if (objBV3 == bsVar) {
            objBV3 = new fj(c6VarBS, c6Var, c6VarBS2);
            bfVar.CQ(objBV3);
        }
        return (fj) objBV3;
    }

    public static final m2 M(f1 f1Var, int i, k57.b0 b0Var, fx fxVar, p69.j jVar) {
        Map mapB = fxVar.B();
        if (i != fxVar.C()) {
            mapB = null;
        }
        HashMap map = new HashMap(f1Var.B().size() + f1Var.D().size());
        int[] iArr = new int[f1Var.B().size() + f1Var.D().size() + (f1Var.C() == null ? 0 : 1)];
        int i24 = 0;
        for (d07 d07Var : f1Var.B()) {
            int iN = N(mapB, jVar, i, map, d07Var);
            int i39 = i24 + 1;
            if (d75.BN(d07Var).equals(f1Var.F()) && iN < 3) {
                iN = 3;
            }
            iArr[i24] = iN;
            i24 = i39;
        }
        f0 f0VarC = f1Var.C();
        if (f0VarC != null) {
            int i100 = i24 + 1;
            iArr[i24] = P(f0VarC.getText(), i) + 2 + (f0VarC.B38() ? 3 : 0);
            i24 = i100;
        }
        Iterator it = f1Var.D().iterator();
        while (it.hasNext()) {
            iArr[i24] = N(mapB, jVar, i, map, (d05) it.next());
            i24++;
        }
        p53.d dVarG = f1Var.G();
        if (!p70.q.H(dVarG, b0Var.B())) {
            b0Var = new k57.b0(dVarG, iArr);
        } else if (!Arrays.equals(iArr, b0Var.C())) {
            b0Var = b0Var.D(iArr);
        }
        return new m2(b0Var, new fx(i, map));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    public static final int N(Map map, p69.j jVar, int i, HashMap map2, d07 d07Var) {
        fw fwVar;
        String strBN = d75.BN(d07Var);
        if (map == null || (fwVar = (fw) map.get(strBN)) == null) {
            fwVar = new fw(d07Var, ((Number) jVar.invoke(d07Var, Integer.valueOf(i))).intValue());
        } else {
            if (!fwVar.C(d07Var)) {
                fwVar = null;
            }
            if (fwVar == null) {
                fwVar = new fw(d07Var, ((Number) jVar.invoke(d07Var, Integer.valueOf(i))).intValue());
            }
        }
        map2.put(strBN, fwVar);
        return fwVar.B();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    /* JADX WARN: Code duplicated, block: B:38:0x0059  */
    /* JADX WARN: Code duplicated, block: B:54:0x0082  */
    public static final int P(String str, int i) {
        int i24;
        int i39;
        boolean z;
        int i100;
        int i101;
        int iCW;
        int i102 = 0;
        int i103 = 0;
        int i104 = 0;
        char c = ' ';
        while (i102 <= str.length()) {
            int iCW2 = p79.x.CW(str, '\n', i102, 4);
            if (iCW2 < 0) {
                iCW2 = str.length();
            }
            int i105 = i102;
            while (i105 < iCW2 && str.charAt(i105) == ' ') {
                i105++;
            }
            char cCharAt = ' ';
            if (i105 < iCW2) {
                cCharAt = str.charAt(i105);
            }
            if (cCharAt != '`') {
                i39 = 0;
                if (cCharAt == '~') {
                    i24 = i105;
                    while (i24 < iCW2 && str.charAt(i24) == cCharAt) {
                        i24++;
                    }
                    i39 = i24 - i105;
                }
            } else {
                i24 = i105;
                while (i24 < iCW2) {
                    i24++;
                }
                i39 = i24 - i105;
            }
            boolean z8 = i104 > 0;
            if (z8 || i39 < 3) {
                z = false;
            } else {
                z = true;
                if (cCharAt == '`' && i101 <= (iCW = p79.x.CW(str, '`', (i101 = i105 + i39), 4)) && iCW < iCW2) {
                    z = false;
                }
            }
            if (!z) {
                if (z8 && cCharAt == c && i39 >= i104) {
                    int i106 = i105 + i39;
                    while (i106 < iCW2 && (str.charAt(i106) == ' ' || str.charAt(i106) == '\t' || str.charAt(i106) == '\r')) {
                        i106++;
                    }
                    cCharAt = c;
                    i39 = 0;
                    if (i106 != iCW2) {
                        cCharAt = c;
                        i39 = i104;
                    }
                } else {
                    cCharAt = c;
                    i39 = i104;
                }
            }
            int i107 = 1;
            if (!z8 && !z && (i100 = (((iCW2 - i102) + i) - 1) / i) >= 1) {
                i107 = i100;
            }
            i103 += i107;
            i102 = iCW2 + 1;
            i104 = i39;
            c = cCharAt;
        }
        return i103;
    }
}
