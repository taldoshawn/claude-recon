package e32;

import d54.bb8;
import d98.bz3;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class s4 {
    public static final d3.b1 B = new d3.b1(0.3f, 0.1f, 0.55f, 1.0f);
    public static final float C = 120.0f;
    public static final List D = p52.v.T(new k2.d((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(-1.0f)) & 4294967295L)), new k2.d((((long) Float.floatToRawIntBits(1.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)), new k2.d((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(1.0f)) & 4294967295L)), new k2.d((((long) Float.floatToRawIntBits(-1.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L)));

    public static final j6.w B(boolean z, boolean z8, f3.c cVar, h9.m mVar, int i) {
        j6.w wVarQ;
        j6.s sVar = j6.s.CF;
        j6.w wVarT = null;
        if (z8) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(1435191548);
            int i24 = (i & 14) | ((i >> 3) & 112);
            float f = z ? 1.0f : 0.0f;
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = d3.h.B(f);
                bfVar.CQ(objBV);
            }
            d3.g gVar = (d3.g) objBV;
            Float fValueOf = Float.valueOf(f);
            boolean zN = bfVar.N(gVar) | bfVar.H(f);
            boolean z10 = true;
            if ((((i24 & 14) ^ 6) <= 4 || !bfVar.M(z)) && (i24 & 6) != 4) {
                z10 = false;
            }
            boolean z11 = z10 | zN;
            Object objBV2 = bfVar.BV();
            if (z11 || objBV2 == bsVar) {
                objBV2 = new s3(gVar, f, z, null);
                bfVar.CQ(objBV2);
            }
            h9.j.L(bfVar, fValueOf, (p69.j) objBV2);
            boolean zH = bfVar.H(f);
            Object objBV3 = bfVar.BV();
            if (zH || objBV3 == bsVar) {
                objBV3 = h9.dl.C(new e00.cn(gVar, f, (byte) 1));
                bfVar.CQ(objBV3);
            }
            if (((Boolean) ((h9.dq) objBV3).getValue()).booleanValue()) {
                bfVar.CD(1655086124);
                boolean zN2 = bfVar.N(gVar);
                Object objBV4 = bfVar.BV();
                if (zN2 || objBV4 == bsVar) {
                    objBV4 = new bz3(gVar, (byte) 3);
                    bfVar.CQ(objBV4);
                }
                p69.b bVar = (p69.b) objBV4;
                int i39 = (i24 & 112) | 6;
                d5.b5 b5VarB = g87.h.B(bfVar);
                long j = ((k3.c3) b5VarB.C).CF;
                long j30 = j93.b4.B(bfVar).DH;
                j93.b3 b3Var = j93.b4.B;
                long jX = k3.k.X(j30, j93.b4.B(bfVar).B.BQ(), 0.8f);
                j6.w wVarT2 = k3.k.T(sVar, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, 1048575);
                boolean z12 = true;
                if ((((i39 & 112) ^ 48) <= 32 || !bfVar.L(cVar)) && (i39 & 48) != 32) {
                    z12 = false;
                }
                wVarT = k3.k.T(k0.l.H(wVarT2, (p69.g) g51.r.C(bfVar, bfVar.L(b5VarB) | z12 | bfVar.K(j) | bfVar.K(jX) | bfVar.K(j30) | bfVar.L(bVar), new bb8(cVar, b5VarB, j, jX, j30, bVar))), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, 1048575);
                bfVar.Z(false);
            } else {
                bfVar.CD(-231884542);
                bfVar.Z(false);
            }
            bfVar.Z(false);
        } else {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(1541308584);
            bfVar2.Z(false);
        }
        if (z) {
            h9.bf bfVar3 = (h9.bf) mVar;
            bfVar3.CD(1435199041);
            wVarQ = k56.q.Q(sVar, 1.0f, j93.b4.B(bfVar3).DH, cVar, 5.0f, 5.0f);
            bfVar3.Z(false);
        } else {
            h9.bf bfVar4 = (h9.bf) mVar;
            bfVar4.CD(1541576424);
            bfVar4.Z(false);
            wVarQ = null;
        }
        return wVarT == null ? wVarQ : wVarT;
    }
}
