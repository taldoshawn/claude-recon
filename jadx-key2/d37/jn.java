package d37;

import d54.b09;

/* JADX INFO: loaded from: classes.dex */
public abstract class jn {
    public static final long B;
    public static final /* synthetic */ int C = 0;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(3, p80.m.SECONDS);
    }

    /* JADX WARN: Code duplicated, block: B:175:0x0289  */
    /* JADX WARN: Code duplicated, block: B:88:0x010b  */
    public static final void B(Object obj, p69.b bVar, p69.b bVar2, p69.b bVar3, p69.b bVar4, p69.b bVar5, g74.b0 b0Var, j63.bb bbVar, com.anthropic.claude.app.b5 b5Var, b09 b09Var, g66.bg bgVar, h9.m mVar, int i, int i24) {
        boolean z;
        g74.b0 b0VarD;
        boolean z8;
        h9.bs bsVar = h9.l.B;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-529365579);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = (bfVar.N(obj) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.N(bVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.N(bVar3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i39 |= bfVar.N(bVar4) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i39 |= bfVar.N(bVar5) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i39 |= (i & 2097152) == 0 ? bfVar.L(b0Var) : bfVar.N(b0Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i39 |= (16777216 & i) == 0 ? bfVar.L(bbVar) : bfVar.N(bbVar) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i39 |= (134217728 & i) == 0 ? bfVar.L(b5Var) : bfVar.N(b5Var) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i39 |= (1073741824 & i) == 0 ? bfVar.L(b09Var) : bfVar.N(b09Var) ? 536870912 : 268435456;
        }
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = i24 | (bfVar.L(bgVar) ? 4 : 2);
        }
        if ((306783379 & i39) == 306783378) {
            z = (i100 & 3) != 2;
        }
        if (bfVar.C1(z, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            int i101 = (29360128 & i39) ^ 12582912;
            boolean z10 = true;
            if ((i101 <= 8388608 || !bfVar.N(bbVar)) && (i39 & 12582912) != 8388608) {
                z10 = false;
            }
            int i102 = (1879048192 & i39) ^ 805306368;
            boolean z11 = true;
            if ((i102 <= 536870912 || !bfVar.N(b09Var)) && (i39 & 805306368) != 536870912) {
                z11 = false;
            }
            boolean z12 = z11 | z10;
            Object objBV = bfVar.BV();
            if (z12 || objBV == bsVar) {
                objBV = new c63.g((Object) bbVar, (Object) b09Var, (p58.f) null, (byte) 3);
                bfVar.CQ(objBV);
            }
            h9.j.P(bbVar, b09Var, (p69.j) objBV, bfVar);
            boolean zL = bfVar.L(obj);
            boolean z13 = true;
            if ((i101 <= 8388608 || !bfVar.L(bbVar)) && (i39 & 12582912) != 8388608) {
                z13 = false;
            }
            boolean z14 = z13 | zL;
            Object objBV2 = bfVar.BV();
            if (z14 || objBV2 == bsVar) {
                objBV2 = Integer.valueOf(bbVar.X);
                bfVar.CQ(objBV2);
            }
            int iIntValue = ((Number) objBV2).intValue();
            if (b0Var == null) {
                bfVar.CD(-1914123733);
                b0VarD = g74.q.D(bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(-1914124043);
                bfVar.Z(false);
                b0VarD = b0Var;
            }
            Object[] objArr = {bbVar, b0VarD, bgVar, b09Var, Integer.valueOf(iIntValue)};
            boolean z15 = true;
            if ((i101 <= 8388608 || !bfVar.N(bbVar)) && (i39 & 12582912) != 8388608) {
                z15 = false;
            }
            boolean zN = z15 | bfVar.N(b0VarD);
            boolean z16 = true;
            if ((((i100 & 14) ^ 6) <= 4 || !bfVar.L(bgVar)) && (i100 & 6) != 4) {
                z16 = false;
            }
            boolean zJ = zN | z16 | bfVar.J(iIntValue);
            boolean z17 = true;
            if ((i102 <= 536870912 || !bfVar.N(b09Var)) && (i39 & 805306368) != 536870912) {
                z17 = false;
            }
            boolean z18 = z17 | zJ;
            Object objBV3 = bfVar.BV();
            if (z18 || objBV3 == bsVar) {
                objBV3 = new jk(bbVar, iIntValue, bgVar, b0VarD, b09Var, null, (byte) 0);
                bfVar.CQ(objBV3);
            }
            h9.j.Q(objArr, (p69.j) objBV3, bfVar);
            z9.x lifecycle = ((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle();
            boolean zL2 = bfVar.L(lifecycle);
            Object objBV4 = bfVar.BV();
            if (zL2 || objBV4 == bsVar) {
                objBV4 = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar = (h9.cf) objBV4;
            z9.v vVar = z9.v.ON_RESUME;
            boolean zL3 = bfVar.L(cfVar);
            Object objBV5 = bfVar.BV();
            if (zL3 || objBV5 == bsVar) {
                objBV5 = new jj(cfVar, (byte) 0);
                bfVar.CQ(objBV5);
            }
            h47.d.M(vVar, null, (p69.b) objBV5, bfVar, 6, 2);
            Object[] objArr2 = {obj, b0Var, bbVar, b5Var, Integer.valueOf(iIntValue), lifecycle};
            boolean z19 = true;
            if ((i101 <= 8388608 || !bfVar.N(bbVar)) && (i39 & 12582912) != 8388608) {
                z19 = false;
            }
            if ((3670016 & i39) != 1048576) {
                z8 = false;
                if ((i39 & 2097152) != 0 && bfVar.N(b0Var)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean zN2 = ((57344 & i39) == 16384) | bfVar.N(lifecycle) | z8 | z19 | ((i39 & 896) == 256) | ((i39 & 112) == 32) | ((i39 & 7168) == 2048) | ((458752 & i39) == 131072);
            boolean z20 = true;
            if ((((234881024 & i39) ^ 100663296) <= 67108864 || !bfVar.N(b5Var)) && (i39 & 100663296) != 67108864) {
                z20 = false;
            }
            boolean zL4 = bfVar.L(cfVar) | z20 | zN2 | bfVar.J(iIntValue);
            Object objBV6 = bfVar.BV();
            if (zL4 || objBV6 == bsVar) {
                objBV6 = new jm(bbVar, b0Var, bVar2, bVar, bVar3, bVar4, bVar5, lifecycle, b5Var, cfVar, iIntValue, null);
                bfVar.CQ(objBV6);
            }
            h9.j.Q(objArr2, (p69.j) objBV6, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ct((l04.b6) obj, bVar, bVar2, bVar3, bVar4, bVar5, b0Var, bbVar, b5Var, b09Var, bgVar, i, i24);
        }
    }

    public static Object C(gd gdVar, jr jrVar, bh bhVar) {
        Object objC2 = bhVar.CG;
        p51.j.F(objC2);
        boolean z = false;
        if (!bhVar.CH) {
            if (((Boolean) gdVar.get()).booleanValue()) {
                c86.s sVar = new c86.s((p69.g) jrVar, (byte) 4);
                bhVar.CJ = gdVar;
                bhVar.CH = true;
                objC2 = p90.b9.C2(B, sVar, bhVar);
                p59.b bVar = p59.b.CF;
                if (objC2 == bVar) {
                    return bVar;
                }
            }
            return Boolean.valueOf(z);
        }
        gdVar = (gd) bhVar.CJ;
        if (p70.q.H(objC2, Boolean.TRUE) && ((Boolean) gdVar.invoke()).booleanValue()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
