package d71;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class qt {
    public static final List B = p52.v.T(new p4(0.2f, true, new qs((byte) 3)), new p4(0.39f, true, new qs((byte) 6)), new p4(0.29f, true, new qs((byte) 7)), new p4(0.71f, true, new fb((byte) 26)), new p4(0.29f, true, new fb((byte) 27)), new p4(0.25f, true, new fb((byte) 28)), new p4(0.21f, true, new fb((byte) 29)), new p4(0.53f, true, new qs((byte) 0)), new p4(0.18f, true, new qs((byte) 1)), new p4(0.43f, false, new qs((byte) 2)), new p4(0.12f, true, new qs((byte) 4)), new p4(0.2f, true, new qs((byte) 5)));
    public static final d3.b1 C = new d3.b1(0.2f, 0.3f, 0.3f, 1.0f);

    /* JADX WARN: Code duplicated, block: B:20:0x00a4  */
    public static final void B(g98.d dVar, boolean z, j6.w wVar, h9.m mVar, int i) {
        d3.j jVarC;
        boolean zBooleanValue;
        boolean z8;
        j6.w wVarH;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1696141068);
        int iBN = g51.d.BN(bfVar, wVar, i, 0, g51.d.W(bfVar, z, i, g51.d.F(bfVar, dVar, i, i)));
        if (g51.d.JF(bfVar, iBN)) {
            j93.b3 b3Var = j93.b4.B;
            j93.x xVarB = j93.b4.B(bfVar);
            if (((Boolean) ((p69.b) bfVar.Q(j93.br.C)).invoke()).booleanValue()) {
                bfVar.CD(-2096000416);
                jVarC = d3.k.C(z ? 1.0f : 0.0f, d3.h.B7(250, 0, j93.cp.Q, 2), 0.0f, null, bfVar, 0, 28);
                bfVar.Z(false);
            } else {
                bfVar.CD(-551385903);
                bfVar.Z(false);
                jVarC = null;
            }
            if (jVarC != null) {
                bfVar.CD(-2095993551);
                Object objBV = bfVar.BV();
                if (objBV == h9.l.B) {
                    objBV = h9.dl.C(new qr(jVarC, (byte) 0));
                    bfVar.CQ(objBV);
                }
                zBooleanValue = ((Boolean) ((h9.dq) objBV).getValue()).booleanValue();
                bfVar.Z(false);
            } else {
                bfVar.CD(-551289404);
                bfVar.Z(false);
                zBooleanValue = false;
            }
            if (!z) {
                z8 = zBooleanValue;
            }
            k68.bb bbVarL = k68.b8.L(9000, z8, bfVar, 0);
            j93.s sVar = xVarB.B;
            long jP = sVar.P();
            j6.m mVar2 = j6.c.CK;
            j6.w wVarTS = wVar.TS(bbVarL.C);
            boolean z10 = bbVarL.D;
            j6.s sVar2 = j6.s.CF;
            if (z10) {
                bfVar.CD(-550926389);
                wVarH = k0.l.H(sVar2, (p69.g) g51.r.C(bfVar, bfVar.K(jP) | bfVar.L(bbVarL) | bfVar.L(jVarC), new d39.b7(jP, bbVarL, jVarC, (byte) 3)));
                bfVar.Z(false);
            } else {
                bfVar.CD(-551018738);
                bfVar.Z(false);
                wVarH = sVar2;
            }
            g51.h.B(bfVar, wVarTS.TS(wVarH), e4.z.D(mVar2, false));
            j93.b4.B.getClass();
            f3.l lVar = j93.b3.L;
            g51.h.B(bfVar, d5.t.K(d5.t.M(k3.k.S(e4.dn.W(sVar2, 60.0f), (p69.g) g51.r.C(bfVar, bfVar.L(bbVarL) | bfVar.L(jVarC), new hq(bbVarL, jVarC, (byte) 15))), 0.0f, g3.BD(bfVar), lVar), xVarB.C ? k3.k.N(sVar.CX(), sVar.BK()) : sVar.BK(), lVar), e4.z.D(mVar2, false));
            g98.j.D(dVar, null, k3.k.S(sVar2, (p69.g) g51.r.C(bfVar, bfVar.L(bbVarL), new ml(bbVarL, (byte) 2))), g98.l.CL, sVar.DR(), bfVar, (iBN & 14) | 3120, 0);
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d52.r(dVar, z, wVar, i, (byte) 5);
        }
    }

    public static ArrayList C(int i, float f, float f22, float f59, float f83, int i24) {
        if ((i24 & 4) != 0) {
            f22 = f;
        }
        if ((i24 & 8) != 0) {
            f59 = 0.0f;
        }
        if ((i24 & 16) != 0) {
            f83 = 0.0f;
        }
        ArrayList arrayList = new ArrayList(i);
        for (int i39 = 0; i39 < i; i39++) {
            double d = (((i39 * 2) * 3.1415927f) / i) + f59;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((float) Math.sin(d))) << 32) | (((long) Float.floatToRawIntBits(-((float) Math.cos(d)))) & 4294967295L);
            float f100 = f22;
            if (i39 % 2 == 0) {
                f100 = f;
            }
            arrayList.add(new k2.d(k2.d.M(k2.d.N(jFloatToRawIntBits, f100), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f83)) & 4294967295L))));
        }
        return arrayList;
    }

    public static final void D(k3.l lVar, ArrayList arrayList) {
        lVar.M(Float.intBitsToFloat((int) (((k2.d) p52.b2.CC(arrayList)).B >> 32)), Float.intBitsToFloat((int) (((k2.d) p52.b2.CC(arrayList)).B & 4294967295L)));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long j = ((k2.d) obj).B;
            lVar.L(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        }
        lVar.H();
    }

    public static final void F(k3.l lVar, ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long j = ((k2.d) obj).B;
            lVar.M(0.0f, 0.0f);
            lVar.L(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
        }
    }
}
