package f4;

import android.text.Spanned;
import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d09.pd;
import d71.hk;
import d71.hl;
import d71.jl;
import d72.jp;
import d72.ln;
import d98.x1;
import e0.ds;
import e4.dn;
import f04.fh;
import f36.b48;
import f36.b83;
import f36.bb5;
import f36.bg6;
import f36.fp;
import f36.g2;
import f36.k6;
import f36.qz;
import f36.tq;
import f36.wt;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import m4.dh;
import m4.dl;
import m4.dt;
import m90.jm;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c6 {
    public static final f34.g B;

    static {
        c5 c5Var = new c5();
        f34.g gVar = new f34.g();
        gVar.CF = c5Var;
        B = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0144  */
    /* JADX WARN: Code duplicated, block: B:124:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:190:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:191:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:193:0x03de  */
    /* JADX WARN: Code duplicated, block: B:195:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:198:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:201:0x040d  */
    /* JADX WARN: Code duplicated, block: B:204:0x0416  */
    /* JADX WARN: Code duplicated, block: B:207:0x0428  */
    /* JADX WARN: Code duplicated, block: B:209:0x042c  */
    /* JADX WARN: Code duplicated, block: B:210:0x042f  */
    /* JADX WARN: Code duplicated, block: B:213:0x043b  */
    /* JADX WARN: Code duplicated, block: B:216:0x044a  */
    /* JADX WARN: Code duplicated, block: B:219:0x045b  */
    /* JADX WARN: Code duplicated, block: B:222:0x0467  */
    /* JADX WARN: Code duplicated, block: B:225:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:227:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:228:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:230:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:233:0x0516  */
    /* JADX WARN: Code duplicated, block: B:236:0x051f  */
    /* JADX WARN: Code duplicated, block: B:239:0x052e  */
    /* JADX WARN: Code duplicated, block: B:244:0x053e  */
    /* JADX WARN: Code duplicated, block: B:246:0x0543  */
    /* JADX WARN: Code duplicated, block: B:250:0x056d  */
    /* JADX WARN: Code duplicated, block: B:262:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:265:0x0610  */
    /* JADX WARN: Code duplicated, block: B:268:0x064f  */
    /* JADX WARN: Code duplicated, block: B:271:0x0663  */
    /* JADX WARN: Code duplicated, block: B:275:0x0674  */
    /* JADX WARN: Code duplicated, block: B:284:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:287:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:291:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:294:0x0712  */
    /* JADX WARN: Code duplicated, block: B:305:0x072d  */
    /* JADX WARN: Code duplicated, block: B:308:0x074f  */
    /* JADX WARN: Code duplicated, block: B:311:0x0771  */
    /* JADX WARN: Code duplicated, block: B:313:0x0776  */
    /* JADX WARN: Code duplicated, block: B:317:0x0796  */
    /* JADX WARN: Code duplicated, block: B:321:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:324:0x0838  */
    /* JADX WARN: Code duplicated, block: B:332:0x0861  */
    /* JADX WARN: Instruction removed from duplicated block: B:244:0x053e, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:311:0x0771, please report this as an issue */
    public static final void B(final n9.b4 b4Var, p69.g gVar, j6.w wVar, final n4.bs bsVar, final n9.bd bdVar, final p69.g gVar2, e2.s sVar, k3.x xVar, final boolean z, final int i, final int i24, n9.n nVar, cc ccVar, boolean z8, p69.k kVar, h9.m mVar, int i39, int i100) {
        boolean z10;
        final boolean z11;
        boolean z12;
        boolean z13;
        long j;
        n9.b4 b4VarB;
        n9.b4 b4Var2;
        Object objBV;
        dd ddVar;
        long jCurrentTimeMillis;
        Object objBV2;
        final p90.b8 b8Var;
        Object objBV3;
        final f1.d dVar;
        Object objBV4;
        final g8.cq cqVar;
        int i101;
        boolean z14;
        boolean zN;
        Object objBV5;
        j6.w wVarB;
        h9.c6 c6VarBS;
        boolean zN2;
        Object objBV6;
        j6.w wVarC;
        pd pdVar;
        boolean zN3;
        Object objBV7;
        boolean z15;
        final j6.w wVarB2;
        boolean zN4;
        Object objBV8;
        boolean z16;
        Object objBV9;
        int i102;
        boolean z17;
        boolean zM;
        Object objBV10;
        byte b;
        k3.x xVarD;
        boolean zN5;
        Object objBV11;
        byte b44;
        j6.w wVarR;
        final boolean z18;
        o1.c cVar;
        Long l;
        long jLongValue;
        long j30 = b4Var.C;
        n4.br brVar = b4Var.D;
        n4.l lVar = b4Var.B;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(31062401);
        int i103 = i39;
        if ((i39 & 6) == 0) {
            i103 = i39 | (bfVar.L(b4Var) ? 4 : 2);
        }
        if ((i39 & 48) == 0) {
            i103 |= bfVar.N(gVar) ? 32 : 16;
        }
        if ((i39 & 384) == 0) {
            i103 |= bfVar.L(wVar) ? 256 : 128;
        }
        if ((i39 & 3072) == 0) {
            i103 |= bfVar.L(bsVar) ? 2048 : 1024;
        }
        if ((i39 & 24576) == 0) {
            i103 |= bfVar.L(bdVar) ? 16384 : 8192;
        }
        if ((i39 & 196608) == 0) {
            i103 |= bfVar.N(gVar2) ? 131072 : 65536;
        }
        if ((i39 & 1572864) == 0) {
            i103 |= bfVar.L(sVar) ? 1048576 : 524288;
        }
        if ((12582912 & i39) == 0) {
            i103 |= bfVar.L(xVar) ? 8388608 : 4194304;
        }
        if ((100663296 & i39) == 0) {
            i103 |= bfVar.M(z) ? 67108864 : 33554432;
        }
        if ((805306368 & i39) == 0) {
            i103 |= bfVar.J(i) ? 536870912 : 268435456;
        }
        int i104 = i100;
        if ((i100 & 6) == 0) {
            i104 = i100 | (bfVar.J(i24) ? 4 : 2);
        }
        if ((i100 & 48) == 0) {
            i104 |= bfVar.L(nVar) ? 32 : 16;
        }
        if ((i100 & 384) == 0) {
            i104 |= bfVar.L(ccVar) ? 256 : 128;
        }
        if ((i100 & 3072) == 0) {
            i104 |= bfVar.M(z8) ? 2048 : 1024;
        }
        if ((i100 & 24576) == 0) {
            i104 |= bfVar.M(false) ? 16384 : 8192;
        }
        if ((i100 & 196608) == 0) {
            i104 |= bfVar.N(kVar) ? 131072 : 65536;
        }
        int i105 = i104 | 1572864;
        if ((306783379 & i103) == 306783378) {
            z10 = (599187 & i105) != 599186;
        }
        if (bfVar.C1(z10, i103 & 1)) {
            bfVar.C6();
            if ((i39 & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
            }
            bfVar.B0();
            Object objBV12 = bfVar.BV();
            h9.bs bsVar2 = h9.l.B;
            if (objBV12 == bsVar2) {
                objBV12 = e8.l.B0(bfVar);
            }
            k1.b2 b2Var = (k1.b2) objBV12;
            Object objBV13 = bfVar.BV();
            if (objBV13 == bsVar2) {
                g4.bn bnVar = g4.bp.B;
                objBV13 = new g4.b();
                bfVar.CQ(objBV13);
            }
            g4.b bVar = (g4.b) objBV13;
            Object objBV14 = bfVar.BV();
            if (objBV14 == bsVar2) {
                objBV14 = new n9.b5(bVar);
                bfVar.CQ(objBV14);
            }
            n9.b5 b5Var = (n9.b5) objBV14;
            final o6.d dVar2 = (o6.d) bfVar.Q(m4.cm.H);
            n8.n nVar2 = (n8.n) bfVar.Q(m4.cm.K);
            h9.b0 b0Var = m4.cm.P;
            o1.c cVar2 = (o1.c) bfVar.Q(b0Var);
            long j60 = ((g8.cv) bfVar.Q(g8.cw.B)).C;
            k1.p pVar = (k1.p) bfVar.Q(m4.cm.J);
            final dt dtVar = (dt) bfVar.Q(m4.cm.X);
            dh dhVar = (dh) bfVar.Q(m4.cm.S);
            if (i == 1 && !z) {
                z11 = nVar.B;
            }
            ds dsVar = ds.CF;
            ds dsVar2 = dsVar;
            if (z11) {
                dsVar2 = ds.CG;
            }
            bfVar.CD(-213743186);
            Object[] objArr = {dsVar2};
            j3.n nVar3 = d3.J;
            boolean zJ = bfVar.J(dsVar2.ordinal());
            Object objBV15 = bfVar.BV();
            if (zJ || objBV15 == bsVar2) {
                objBV15 = new bb5(dsVar2, (byte) 5);
                bfVar.CQ(objBV15);
            }
            final d3 d3Var = (d3) j3.b.G(objArr, nVar3, (p69.b) objBV15, bfVar, 0);
            bfVar.Z(false);
            if (((ds) d3Var.H.getValue()) != dsVar2) {
                throw new IllegalArgumentException("Mismatching scroller orientation; ".concat(dsVar2 == dsVar ? "only single-line, non-wrap text fields can scroll horizontally" : "single-line, non-wrap text fields can only scroll horizontally"));
            }
            int i106 = i103 & 14;
            boolean z19 = (i106 == 4) | ((i103 & 57344) == 16384);
            Object objBV16 = bfVar.BV();
            Object obj = objBV16;
            if (z19 || objBV16 == bsVar2) {
                n9.bb bbVarB = df.B(bdVar, lVar);
                n9.w wVar2 = bbVarB.C;
                n9.bb bbVar = bbVarB;
                if (brVar != null) {
                    long j68 = brVar.B;
                    int i107 = n4.br.D;
                    int iS = wVar2.S((int) (j68 >> 32));
                    int iS2 = wVar2.S((int) (j68 & 4294967295L));
                    int iMin = Math.min(iS, iS2);
                    int iMax = Math.max(iS, iS2);
                    n4.h hVar = new n4.h(bbVarB.B);
                    hVar.F(new n4.bh(0L, 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, o5.n.D, (k3.c0) null, 61439), iMin, iMax);
                    bbVar = new n9.bb(hVar.T(), wVar2);
                }
                bfVar.CQ(bbVar);
                obj = bbVar;
            }
            n9.bb bbVar2 = (n9.bb) obj;
            n4.l lVar2 = bbVar2.B;
            final n9.w wVar3 = bbVar2.C;
            h9.ct ctVarB5 = h9.j.B5(bfVar);
            boolean zL = bfVar.L(dhVar);
            Object objBV17 = bfVar.BV();
            p52.b9 b9Var = p52.b9.CF;
            if (zL || objBV17 == bsVar2) {
                objBV17 = new cf(new cr(b9Var, lVar2, bsVar, nVar2, cVar2, dVar2, z), ctVarB5, dhVar);
                bfVar.CQ(objBV17);
            }
            final cf cfVar = (cf) objBV17;
            cfVar.B0 = gVar;
            cfVar.B5 = j60;
            c9 c9Var = cfVar.W;
            c9Var.C = ccVar;
            c9Var.D = pVar;
            cfVar.M = lVar;
            cr crVar = cfVar.B;
            if (!p70.q.H((n4.l) crVar.G, lVar2) || !p70.q.H((n4.bs) crVar.H, bsVar) || crVar.D != z || !crVar.F || crVar.C != Integer.MAX_VALUE || !crVar.B || !p70.q.H((o6.d) crVar.J, dVar2) || !p70.q.H((List) crVar.M, b9Var) || ((n8.n) crVar.K) != nVar2 || !p70.q.H((o1.c) crVar.L, cVar2)) {
                crVar = new cr(b9Var, lVar2, bsVar, nVar2, cVar2, dVar2, z);
            }
            if (cfVar.B != crVar) {
                cfVar.T = true;
            }
            cfVar.B = crVar;
            m71.c cVar3 = cfVar.F;
            n9.b9 b9Var2 = cfVar.G;
            boolean zH = p70.q.H(brVar, ((b08.b4) cVar3.CG).L());
            if (p70.q.H(((n9.b4) cVar3.CF).B.CG, lVar.CG)) {
                z12 = false;
                if (!n4.br.D(((n9.b4) cVar3.CF).C, j30)) {
                    ((b08.b4) cVar3.CG).B2(n4.br.J(j30), n4.br.H(j30));
                    z13 = true;
                }
                if (brVar == null) {
                    b08.b4 b4Var3 = (b08.b4) cVar3.CG;
                    b4Var3.F = -1;
                    b4Var3.G = -1;
                } else {
                    j = brVar.B;
                    if (!n4.br.F(j)) {
                        ((b08.b4) cVar3.CG).B1(n4.br.J(j), n4.br.H(j));
                    }
                }
                if (z12) {
                    b08.b4 b4Var4 = (b08.b4) cVar3.CG;
                    b4Var4.F = -1;
                    b4Var4.G = -1;
                    b4VarB = n9.b4.B(b4Var, null, 0L, 3);
                } else {
                    b4VarB = b4Var;
                    if (!z13 && !zH) {
                        b08.b4 b4Var5 = (b08.b4) cVar3.CG;
                        b4Var5.F = -1;
                        b4Var5.G = -1;
                        b4VarB = n9.b4.B(b4Var, null, 0L, 3);
                    }
                }
                b4Var2 = (n9.b4) cVar3.CF;
                cVar3.CF = b4VarB;
                if (b9Var2 != null) {
                    b9Var2.B(b4Var2, b4VarB);
                }
                objBV = bfVar.BV();
                if (objBV == bsVar2) {
                    objBV = new dd();
                    bfVar.CQ(objBV);
                }
                ddVar = (dd) objBV;
                jCurrentTimeMillis = System.currentTimeMillis();
                if (ddVar.G) {
                    ddVar.F = Long.valueOf(jCurrentTimeMillis);
                    ddVar.B(b4Var);
                } else {
                    l = ddVar.F;
                    if (l == null) {
                        jLongValue = 0;
                    } else {
                        jLongValue = l.longValue();
                    }
                    if (jCurrentTimeMillis > jLongValue + 5000) {
                        ddVar.F = Long.valueOf(jCurrentTimeMillis);
                        ddVar.B(b4Var);
                    }
                }
                objBV2 = bfVar.BV();
                if (objBV2 == bsVar2) {
                    objBV2 = h9.j.B0(bfVar);
                    bfVar.CQ(objBV2);
                }
                b8Var = (p90.b8) objBV2;
                objBV3 = bfVar.BV();
                if (objBV3 == bsVar2) {
                    objBV3 = e8.l.K(bfVar);
                }
                dVar = (f1.d) objBV3;
                objBV4 = bfVar.BV();
                if (objBV4 == bsVar2) {
                    objBV4 = new g8.cq(ddVar);
                    bfVar.CQ(objBV4);
                }
                cqVar = (g8.cq) objBV4;
                cqVar.C = wVar3;
                cqVar.H = bdVar;
                cqVar.D = cfVar.B1;
                cqVar.F = cfVar;
                cqVar.G.setValue(b4Var);
                cqVar.B3 = new n4.br(j30);
                cqVar.K = (m4.cg) bfVar.Q(m4.cm.F);
                cqVar.L = b8Var;
                cqVar.N = (dl) bfVar.Q(m4.cm.T);
                cqVar.P = (l3.b) bfVar.Q(m4.cm.L);
                cqVar.Q = b2Var;
                cqVar.R.setValue(true);
                cqVar.S.setValue(Boolean.valueOf(z8));
                if (d5.t.D) {
                    bfVar.CD(1966874463);
                    cVar = bsVar.B.P;
                    if (cVar == null) {
                        bfVar.CD(-213640984);
                        cVar = (o1.c) bfVar.Q(b0Var);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(-213642224);
                        bfVar.Z(false);
                    }
                    cqVar.M = g8.x.C(g8.b1.CF, cVar, bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(1967091649);
                    bfVar.Z(false);
                }
                cfVar.D();
                int i108 = i105 & 7168;
                boolean zN6 = (i106 == 4) | bfVar.N(cfVar) | (i108 == 2048) | ((i105 & 57344) == 16384) | bfVar.N(b5Var);
                i101 = (i105 & 112) ^ 48;
                if (i101 > 32 || !bfVar.L(nVar)) {
                    z14 = (i105 & 48) == 32;
                }
                zN = bfVar.N(cqVar) | bfVar.N(wVar3) | z14 | zN6 | bfVar.N(b8Var) | bfVar.N(dVar);
                objBV5 = bfVar.BV();
                if (zN || objBV5 == bsVar2) {
                    objBV5 = new jl((Object) cfVar, z8, (Object) b5Var, (Object) b4Var, (Object) nVar, (Object) wVar3, (Object) cqVar, (Object) b8Var, (Object) dVar, (byte) 3);
                    bfVar.CQ(objBV5);
                }
                wVarB = j6.s.CF;
                j6.w wVarS = d5.t.S(k1.d.N(k1.d.H(wVarB, b2Var), (p69.g) objBV5), z8, sVar);
                c6VarBS = h9.j.BS(Boolean.valueOf(z8), bfVar);
                zN2 = bfVar.N(b5Var) | bfVar.L(c6VarBS) | bfVar.N(cfVar) | bfVar.N(cqVar) | ((i101 <= 32 && bfVar.L(nVar)) || (i105 & 48) == 32);
                objBV6 = bfVar.BV();
                if (zN2 || objBV6 == bsVar2) {
                    objBV6 = new c26.b3(cfVar, c6VarBS, b5Var, cqVar, nVar, (p58.f) null);
                    bfVar.CQ(objBV6);
                }
                h9.j.L(bfVar, p51.b2.B, (p69.j) objBV6);
                wVarC = l8.bd.C(wVarB, 8675309, new g2(new bm(cfVar, (byte) 4), (byte) 1));
                pdVar = new pd((Object) cfVar, (Object) b2Var, z8, (Object) cqVar, (Object) wVar3, (byte) 16);
                if (z8) {
                    wVarC = j6.b.B(wVarC, new qz(pdVar, sVar, (byte) 13));
                }
                j6.w wVarD = l8.bd.D(wVarC, cqVar.B7, cqVar.B6, new d81.bg(cqVar, (byte) 11));
                l8.t.B.getClass();
                j6.w wVarB3 = l8.v.B(wVarD, l8.v.C, false);
                final j6.w wVarG = k0.l.G(wVarB, new bg6((Object) cfVar, (Object) b4Var, (Object) wVar3, (byte) 3));
                zN3 = bfVar.N(cfVar) | (i108 == 2048) | bfVar.L(dtVar) | bfVar.N(cqVar) | (i106 == 4) | bfVar.N(wVar3);
                objBV7 = bfVar.BV();
                if (zN3 || objBV7 == bsVar2) {
                    objBV7 = new hk((Object) cfVar, z8, (Object) dtVar, (Object) cqVar, (Object) b4Var, (Object) wVar3, (byte) 10);
                    bfVar.CQ(objBV7);
                }
                final j6.w wVarR2 = m1.x.R(wVarB, (p69.g) objBV7);
                g4.s sVar2 = new g4.s(bbVar2, b4Var, cfVar, z8, bdVar instanceof n9.x, wVar3, cqVar, nVar, b2Var);
                if (!z8 && dtVar.C() && n4.br.F(((n4.br) cfVar.B6.getValue()).B)) {
                    z15 = n4.br.F(((n4.br) cfVar.B7.getValue()).B);
                }
                wVarB2 = wVarB;
                if (z15) {
                    wVarB2 = j6.b.B(wVarB, new ct(xVar, (Object) cfVar, (Object) b4Var, (Object) wVar3, (byte) 0));
                }
                zN4 = bfVar.N(cqVar);
                objBV8 = bfVar.BV();
                if (zN4 || objBV8 == bsVar2) {
                    objBV8 = new bk(cqVar, (byte) 0);
                    bfVar.CQ(objBV8);
                }
                h9.j.J(cqVar, (p69.g) objBV8, bfVar);
                boolean zN7 = (i106 == 4) | bfVar.N(cfVar) | bfVar.N(b5Var);
                boolean z20 = true;
                if ((i101 > 32 || !bfVar.L(nVar)) && (i105 & 48) != 32) {
                }
                z16 = z20 | zN7;
                objBV9 = bfVar.BV();
                if (z16 || objBV9 == bsVar2) {
                    objBV9 = new k6((Object) cfVar, (Object) b5Var, (Object) b4Var, (Object) nVar, (byte) 9);
                    bfVar.CQ(objBV9);
                }
                h9.j.J(nVar, (p69.g) objBV9, bfVar);
                j6.w wVarB4 = j6.b.B(wVarB, new jp(cfVar, cqVar, b4Var, true, i == 1, wVar3, ddVar, (p69.g) cfVar.B1, nVar.G));
                i102 = nVar.F;
                if (i102 != 7) {
                    z17 = i102 != 8;
                }
                boolean zBooleanValue = ((Boolean) c6VarBS.getValue()).booleanValue();
                zM = bfVar.M(z17) | bfVar.N(bVar);
                objBV10 = bfVar.BV();
                b = 23;
                if (zM || objBV10 == bsVar2) {
                    objBV10 = new e77.bh(z17, bVar, b);
                    bfVar.CQ(objBV10);
                }
                j6.w wVarB5 = g2.c.B(wVarB, zBooleanValue, z17, (p69.b) objBV10);
                xVarD = g.D((k3.x) bfVar.Q(g.B), ((k3.b1) bfVar.Q(g.C)).B);
                zN5 = bfVar.N(cfVar) | bfVar.L(xVarD);
                objBV11 = bfVar.BV();
                if (zN5 || objBV11 == bsVar2) {
                    objBV11 = new tq(cfVar, xVarD, (byte) 29);
                    bfVar.CQ(objBV11);
                }
                j6.w wVarTS = l6.j.F(l6.j.F(g4.bl.BG(wVar.TS(k0.l.J(wVarB, (p69.g) objBV11)), bVar, cfVar, cqVar).TS(wVarB5).TS(wVarS), new f23.b7(pVar, cfVar, b)), new f23.b7(cfVar, cqVar, (byte) 22)).TS(wVarB4);
                b44 = 27;
                wVarR = m1.x.R(wVarTS.TS(new j6.q(new d71.d7(d3Var, z8, sVar, b44))).TS(wVarB3).TS(sVar2), new bm(cfVar, (byte) 0));
                if (d5.t.C) {
                    wVarR = g0.m.B(wVarR, new b83(cqVar, b8Var, (byte) 29));
                }
                if (!z8 && cfVar.D() && ((Boolean) cfVar.V.getValue()).booleanValue()) {
                    z18 = dtVar.C();
                }
                if (z18 && d5.cj.B()) {
                    wVarB = j6.b.B(wVarB, new fp(cqVar, b44));
                }
                final i9.d dVar3 = (i9.d) kVar;
                final j6.w wVar4 = wVarB;
                C(wVarR, cqVar, i9.k.G(-814563849, new p69.j() { // from class: f4.bn
                    @Override // p69.j
                    public final Object invoke(Object obj2, Object obj3) {
                        h9.m mVar2 = (h9.m) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        h9.bf bfVar2 = (h9.bf) mVar2;
                        if (bfVar2.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                            dVar3.invoke(i9.k.G(-44346382, new p69.j(cfVar, i24 ? 1 : 0, i, z11, z, d3Var, b4Var, bdVar, wVarB2, wVarG, wVarR2, wVar4, dVar, cqVar, z18, dtVar, b8Var, gVar2, wVar3, dVar2) { // from class: f4.bl
                                public final /* synthetic */ cf CG;
                                public final /* synthetic */ boolean CH;
                                public final /* synthetic */ int CJ;
                                public final /* synthetic */ boolean CK;
                                public final /* synthetic */ d3 CL;
                                public final /* synthetic */ n9.b4 CM;
                                public final /* synthetic */ n9.bd CN;
                                public final /* synthetic */ j6.w CP;
                                public final /* synthetic */ j6.w JX;
                                public final /* synthetic */ j6.w JZ;
                                public final /* synthetic */ j6.w K0;
                                public final /* synthetic */ f1.d K1;
                                public final /* synthetic */ g8.cq K2;
                                public final /* synthetic */ boolean K3;
                                public final /* synthetic */ dt K4;
                                public final /* synthetic */ p90.b8 K5;
                                public final /* synthetic */ p69.g K6;
                                public final /* synthetic */ n9.w K7;
                                public final /* synthetic */ o6.d K8;

                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    this.CL = d3Var;
                                    this.CM = b4Var;
                                    this.CN = bdVar;
                                    this.CP = wVar;
                                    this.JX = wVar;
                                    this.JZ = wVar;
                                    this.K0 = wVar;
                                    this.K1 = dVar;
                                    this.K2 = cqVar;
                                    this.K3 = z;
                                    this.K4 = dtVar;
                                    this.K5 = b8Var;
                                    this.K6 = gVar;
                                    this.K7 = wVar;
                                    this.K8 = dVar;
                                }

                                /* JADX WARN: Code duplicated, block: B:14:0x004a  */
                                @Override // p69.j
                                public final Object invoke(Object obj4, Object obj5) {
                                    Object obj6;
                                    j6.w dgVar;
                                    n9.b4 b4Var6 = this.CM;
                                    long j90 = b4Var6.C;
                                    h9.m mVar3 = (h9.m) obj4;
                                    int iIntValue2 = ((Integer) obj5).intValue();
                                    h9.bf bfVar3 = (h9.bf) mVar3;
                                    if (bfVar3.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                                        int i109 = this.CJ;
                                        boolean z21 = i109 == 1;
                                        boolean z22 = this.CH;
                                        c8.B1(z22 ? 1 : 0, i109);
                                        n4.bs bsVar3 = this.CF;
                                        boolean z23 = this.CK;
                                        cf cfVar2 = this.CG;
                                        d4 d4Var = new d4(bsVar3, z22 ? 1 : 0, i109, z21, z23, cfVar2);
                                        boolean zN8 = bfVar3.N(cfVar2);
                                        Object objBV18 = bfVar3.BV();
                                        if (zN8) {
                                            bb5 bb5Var = new bb5(cfVar2, (byte) 4);
                                            bfVar3.CQ(bb5Var);
                                            obj6 = bb5Var;
                                        } else {
                                            obj6 = objBV18;
                                            if (objBV18 == h9.l.B) {
                                                bb5 bb5Var2 = new bb5(cfVar2, (byte) 4);
                                                bfVar3.CQ(bb5Var2);
                                                obj6 = bb5Var2;
                                            }
                                        }
                                        p69.b bVar2 = (p69.b) obj6;
                                        d3 d3Var2 = this.CL;
                                        ds dsVar3 = (ds) d3Var2.H.getValue();
                                        int i110 = n4.br.D;
                                        int iJ = (int) (j90 >> 32);
                                        long j100 = d3Var2.G;
                                        if (iJ == ((int) (j100 >> 32)) && (iJ = (int) (j90 & 4294967295L)) == ((int) (4294967295L & j100))) {
                                            iJ = n4.br.J(j90);
                                        }
                                        d3Var2.G = j90;
                                        n9.bb bbVarB2 = df.B(this.CN, b4Var6.B);
                                        int iOrdinal = dsVar3.ordinal();
                                        if (iOrdinal == 0) {
                                            dgVar = new dg(d3Var2, iJ, bbVarB2, bVar2);
                                        } else {
                                            if (iOrdinal != 1) {
                                                o80.k.X();
                                                return null;
                                            }
                                            dgVar = new c1(d3Var2, iJ, bbVarB2, bVar2);
                                        }
                                        j6.w wVarTS2 = k0.l.F(d5.d0.B(d4Var, null)).TS(dgVar).TS(this.CP).TS(this.JX).TS(j6.s.CF).TS(this.JZ).TS(this.K0);
                                        f1.d dVar4 = this.K1;
                                        f07.b5.M(48, bfVar3, f1.f.C(wVarTS2, dVar4), i9.k.G(1412697320, new x1((Object) this.K2, (Object) cfVar2, this.K3, (Object) this.K4, (Object) this.K5, (p51.d) this.K6, (Object) b4Var6, (Object) this.K7, (Object) this.K8, (Object) dVar4, i109, (byte) 15), bfVar3));
                                    } else {
                                        bfVar3.C4();
                                    }
                                    return p51.b2.B;
                                }
                            }, bfVar2), bfVar2, 6);
                        } else {
                            bfVar2.C4();
                        }
                        return p51.b2.B;
                    }
                }, bfVar), bfVar, 448);
            } else {
                cVar3.CG = new b08.b4(lVar, j30);
                z12 = true;
            }
            z13 = false;
            if (brVar == null) {
                b08.b4 b4Var6 = (b08.b4) cVar3.CG;
                b4Var6.F = -1;
                b4Var6.G = -1;
            } else {
                j = brVar.B;
                if (!n4.br.F(j)) {
                    ((b08.b4) cVar3.CG).B1(n4.br.J(j), n4.br.H(j));
                }
            }
            if (z12) {
                b4VarB = b4Var;
                if (!z13) {
                    b08.b4 b4Var7 = (b08.b4) cVar3.CG;
                    b4Var7.F = -1;
                    b4Var7.G = -1;
                    b4VarB = n9.b4.B(b4Var, null, 0L, 3);
                }
            } else {
                b08.b4 b4Var8 = (b08.b4) cVar3.CG;
                b4Var8.F = -1;
                b4Var8.G = -1;
                b4VarB = n9.b4.B(b4Var, null, 0L, 3);
            }
            b4Var2 = (n9.b4) cVar3.CF;
            cVar3.CF = b4VarB;
            if (b9Var2 != null) {
                b9Var2.B(b4Var2, b4VarB);
            }
            objBV = bfVar.BV();
            if (objBV == bsVar2) {
                objBV = new dd();
                bfVar.CQ(objBV);
            }
            ddVar = (dd) objBV;
            jCurrentTimeMillis = System.currentTimeMillis();
            if (ddVar.G) {
                ddVar.F = Long.valueOf(jCurrentTimeMillis);
                ddVar.B(b4Var);
            } else {
                l = ddVar.F;
                if (l == null) {
                    jLongValue = 0;
                } else {
                    jLongValue = l.longValue();
                }
                if (jCurrentTimeMillis > jLongValue + 5000) {
                    ddVar.F = Long.valueOf(jCurrentTimeMillis);
                    ddVar.B(b4Var);
                }
            }
            objBV2 = bfVar.BV();
            if (objBV2 == bsVar2) {
                objBV2 = h9.j.B0(bfVar);
                bfVar.CQ(objBV2);
            }
            b8Var = (p90.b8) objBV2;
            objBV3 = bfVar.BV();
            if (objBV3 == bsVar2) {
                objBV3 = e8.l.K(bfVar);
            }
            dVar = (f1.d) objBV3;
            objBV4 = bfVar.BV();
            if (objBV4 == bsVar2) {
                objBV4 = new g8.cq(ddVar);
                bfVar.CQ(objBV4);
            }
            cqVar = (g8.cq) objBV4;
            cqVar.C = wVar3;
            cqVar.H = bdVar;
            cqVar.D = cfVar.B1;
            cqVar.F = cfVar;
            cqVar.G.setValue(b4Var);
            cqVar.B3 = new n4.br(j30);
            cqVar.K = (m4.cg) bfVar.Q(m4.cm.F);
            cqVar.L = b8Var;
            cqVar.N = (dl) bfVar.Q(m4.cm.T);
            cqVar.P = (l3.b) bfVar.Q(m4.cm.L);
            cqVar.Q = b2Var;
            cqVar.R.setValue(true);
            cqVar.S.setValue(Boolean.valueOf(z8));
            if (d5.t.D) {
                bfVar.CD(1966874463);
                cVar = bsVar.B.P;
                if (cVar == null) {
                    bfVar.CD(-213640984);
                    cVar = (o1.c) bfVar.Q(b0Var);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-213642224);
                    bfVar.Z(false);
                }
                cqVar.M = g8.x.C(g8.b1.CF, cVar, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(1967091649);
                bfVar.Z(false);
            }
            cfVar.D();
            int i109 = i105 & 7168;
            boolean zN8 = (i106 == 4) | bfVar.N(cfVar) | (i109 == 2048) | ((i105 & 57344) == 16384) | bfVar.N(b5Var);
            i101 = (i105 & 112) ^ 48;
            if (i101 > 32) {
                if ((i105 & 48) == 32) {
                }
            } else {
                if ((i105 & 48) == 32) {
                }
            }
            zN = bfVar.N(cqVar) | bfVar.N(wVar3) | z14 | zN8 | bfVar.N(b8Var) | bfVar.N(dVar);
            objBV5 = bfVar.BV();
            if (zN) {
                objBV5 = new jl((Object) cfVar, z8, (Object) b5Var, (Object) b4Var, (Object) nVar, (Object) wVar3, (Object) cqVar, (Object) b8Var, (Object) dVar, (byte) 3);
                bfVar.CQ(objBV5);
            } else {
                objBV5 = new jl((Object) cfVar, z8, (Object) b5Var, (Object) b4Var, (Object) nVar, (Object) wVar3, (Object) cqVar, (Object) b8Var, (Object) dVar, (byte) 3);
                bfVar.CQ(objBV5);
            }
            wVarB = j6.s.CF;
            j6.w wVarS2 = d5.t.S(k1.d.N(k1.d.H(wVarB, b2Var), (p69.g) objBV5), z8, sVar);
            c6VarBS = h9.j.BS(Boolean.valueOf(z8), bfVar);
            zN2 = bfVar.N(b5Var) | bfVar.L(c6VarBS) | bfVar.N(cfVar) | bfVar.N(cqVar) | ((i101 <= 32 && bfVar.L(nVar)) || (i105 & 48) == 32);
            objBV6 = bfVar.BV();
            if (zN2) {
                objBV6 = new c26.b3(cfVar, c6VarBS, b5Var, cqVar, nVar, (p58.f) null);
                bfVar.CQ(objBV6);
            } else {
                objBV6 = new c26.b3(cfVar, c6VarBS, b5Var, cqVar, nVar, (p58.f) null);
                bfVar.CQ(objBV6);
            }
            h9.j.L(bfVar, p51.b2.B, (p69.j) objBV6);
            wVarC = l8.bd.C(wVarB, 8675309, new g2(new bm(cfVar, (byte) 4), (byte) 1));
            pdVar = new pd((Object) cfVar, (Object) b2Var, z8, (Object) cqVar, (Object) wVar3, (byte) 16);
            if (z8) {
                wVarC = j6.b.B(wVarC, new qz(pdVar, sVar, (byte) 13));
            }
            j6.w wVarD2 = l8.bd.D(wVarC, cqVar.B7, cqVar.B6, new d81.bg(cqVar, (byte) 11));
            l8.t.B.getClass();
            j6.w wVarB6 = l8.v.B(wVarD2, l8.v.C, false);
            final j6.w wVarG2 = k0.l.G(wVarB, new bg6((Object) cfVar, (Object) b4Var, (Object) wVar3, (byte) 3));
            zN3 = bfVar.N(cfVar) | (i109 == 2048) | bfVar.L(dtVar) | bfVar.N(cqVar) | (i106 == 4) | bfVar.N(wVar3);
            objBV7 = bfVar.BV();
            if (zN3) {
                objBV7 = new hk((Object) cfVar, z8, (Object) dtVar, (Object) cqVar, (Object) b4Var, (Object) wVar3, (byte) 10);
                bfVar.CQ(objBV7);
            } else {
                objBV7 = new hk((Object) cfVar, z8, (Object) dtVar, (Object) cqVar, (Object) b4Var, (Object) wVar3, (byte) 10);
                bfVar.CQ(objBV7);
            }
            final j6.w wVarR3 = m1.x.R(wVarB, (p69.g) objBV7);
            g4.s sVar3 = new g4.s(bbVar2, b4Var, cfVar, z8, bdVar instanceof n9.x, wVar3, cqVar, nVar, b2Var);
            if (!z8) {
            }
            wVarB2 = wVarB;
            if (z15) {
                wVarB2 = j6.b.B(wVarB, new ct(xVar, (Object) cfVar, (Object) b4Var, (Object) wVar3, (byte) 0));
            }
            zN4 = bfVar.N(cqVar);
            objBV8 = bfVar.BV();
            if (zN4) {
                objBV8 = new bk(cqVar, (byte) 0);
                bfVar.CQ(objBV8);
            } else {
                objBV8 = new bk(cqVar, (byte) 0);
                bfVar.CQ(objBV8);
            }
            h9.j.J(cqVar, (p69.g) objBV8, bfVar);
            boolean zN9 = (i106 == 4) | bfVar.N(cfVar) | bfVar.N(b5Var);
            boolean z21 = true;
            z21 = i101 > 32 ? false : false;
            z16 = z21 | zN9;
            objBV9 = bfVar.BV();
            if (z16) {
                objBV9 = new k6((Object) cfVar, (Object) b5Var, (Object) b4Var, (Object) nVar, (byte) 9);
                bfVar.CQ(objBV9);
            } else {
                objBV9 = new k6((Object) cfVar, (Object) b5Var, (Object) b4Var, (Object) nVar, (byte) 9);
                bfVar.CQ(objBV9);
            }
            h9.j.J(nVar, (p69.g) objBV9, bfVar);
            j6.w wVarB7 = j6.b.B(wVarB, new jp(cfVar, cqVar, b4Var, true, i == 1, wVar3, ddVar, (p69.g) cfVar.B1, nVar.G));
            i102 = nVar.F;
            if (i102 != 7) {
                if (i102 != 8) {
                }
            }
            boolean zBooleanValue2 = ((Boolean) c6VarBS.getValue()).booleanValue();
            zM = bfVar.M(z17) | bfVar.N(bVar);
            objBV10 = bfVar.BV();
            b = 23;
            if (zM) {
                objBV10 = new e77.bh(z17, bVar, b);
                bfVar.CQ(objBV10);
            } else {
                objBV10 = new e77.bh(z17, bVar, b);
                bfVar.CQ(objBV10);
            }
            j6.w wVarB8 = g2.c.B(wVarB, zBooleanValue2, z17, (p69.b) objBV10);
            xVarD = g.D((k3.x) bfVar.Q(g.B), ((k3.b1) bfVar.Q(g.C)).B);
            zN5 = bfVar.N(cfVar) | bfVar.L(xVarD);
            objBV11 = bfVar.BV();
            if (zN5) {
                objBV11 = new tq(cfVar, xVarD, (byte) 29);
                bfVar.CQ(objBV11);
            } else {
                objBV11 = new tq(cfVar, xVarD, (byte) 29);
                bfVar.CQ(objBV11);
            }
            j6.w wVarTS2 = l6.j.F(l6.j.F(g4.bl.BG(wVar.TS(k0.l.J(wVarB, (p69.g) objBV11)), bVar, cfVar, cqVar).TS(wVarB8).TS(wVarS2), new f23.b7(pVar, cfVar, b)), new f23.b7(cfVar, cqVar, (byte) 22)).TS(wVarB7);
            b44 = 27;
            wVarR = m1.x.R(wVarTS2.TS(new j6.q(new d71.d7(d3Var, z8, sVar, b44))).TS(wVarB6).TS(sVar3), new bm(cfVar, (byte) 0));
            if (d5.t.C) {
                wVarR = g0.m.B(wVarR, new b83(cqVar, b8Var, (byte) 29));
            }
            if (!z8) {
            }
            if (z18) {
                wVarB = j6.b.B(wVarB, new fp(cqVar, b44));
            }
            final i9.d dVar4 = (i9.d) kVar;
            final j6.w wVar5 = wVarB;
            C(wVarR, cqVar, i9.k.G(-814563849, new p69.j() { // from class: f4.bn
                @Override // p69.j
                public final Object invoke(Object obj2, Object obj3) {
                    h9.m mVar2 = (h9.m) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    h9.bf bfVar2 = (h9.bf) mVar2;
                    if (bfVar2.C1((iIntValue & 3) != 2, iIntValue & 1)) {
                        dVar4.invoke(i9.k.G(-44346382, new p69.j(cfVar, i24 ? 1 : 0, i, z11, z, d3Var, b4Var, bdVar, wVarB2, wVarG2, wVarR3, wVar5, dVar, cqVar, z18, dtVar, b8Var, gVar2, wVar3, dVar2) { // from class: f4.bl
                            public final /* synthetic */ cf CG;
                            public final /* synthetic */ boolean CH;
                            public final /* synthetic */ int CJ;
                            public final /* synthetic */ boolean CK;
                            public final /* synthetic */ d3 CL;
                            public final /* synthetic */ n9.b4 CM;
                            public final /* synthetic */ n9.bd CN;
                            public final /* synthetic */ j6.w CP;
                            public final /* synthetic */ j6.w JX;
                            public final /* synthetic */ j6.w JZ;
                            public final /* synthetic */ j6.w K0;
                            public final /* synthetic */ f1.d K1;
                            public final /* synthetic */ g8.cq K2;
                            public final /* synthetic */ boolean K3;
                            public final /* synthetic */ dt K4;
                            public final /* synthetic */ p90.b8 K5;
                            public final /* synthetic */ p69.g K6;
                            public final /* synthetic */ n9.w K7;
                            public final /* synthetic */ o6.d K8;

                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                this.CL = d3Var;
                                this.CM = b4Var;
                                this.CN = bdVar;
                                this.CP = wVar;
                                this.JX = wVar;
                                this.JZ = wVar;
                                this.K0 = wVar;
                                this.K1 = dVar;
                                this.K2 = cqVar;
                                this.K3 = z;
                                this.K4 = dtVar;
                                this.K5 = b8Var;
                                this.K6 = gVar;
                                this.K7 = wVar;
                                this.K8 = dVar;
                            }

                            /* JADX WARN: Code duplicated, block: B:14:0x004a  */
                            @Override // p69.j
                            public final Object invoke(Object obj4, Object obj5) {
                                Object obj6;
                                j6.w dgVar;
                                n9.b4 b4Var9 = this.CM;
                                long j90 = b4Var9.C;
                                h9.m mVar3 = (h9.m) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                h9.bf bfVar3 = (h9.bf) mVar3;
                                if (bfVar3.C1((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                                    int i1010 = this.CJ;
                                    boolean z22 = i1010 == 1;
                                    boolean z23 = this.CH;
                                    c8.B1(z23 ? 1 : 0, i1010);
                                    n4.bs bsVar3 = this.CF;
                                    boolean z24 = this.CK;
                                    cf cfVar2 = this.CG;
                                    d4 d4Var = new d4(bsVar3, z23 ? 1 : 0, i1010, z22, z24, cfVar2);
                                    boolean zN10 = bfVar3.N(cfVar2);
                                    Object objBV18 = bfVar3.BV();
                                    if (zN10) {
                                        bb5 bb5Var2 = new bb5(cfVar2, (byte) 4);
                                        bfVar3.CQ(bb5Var2);
                                        obj6 = bb5Var2;
                                    } else {
                                        obj6 = objBV18;
                                        if (objBV18 == h9.l.B) {
                                            bb5 bb5Var3 = new bb5(cfVar2, (byte) 4);
                                            bfVar3.CQ(bb5Var3);
                                            obj6 = bb5Var3;
                                        }
                                    }
                                    p69.b bVar2 = (p69.b) obj6;
                                    d3 d3Var2 = this.CL;
                                    ds dsVar3 = (ds) d3Var2.H.getValue();
                                    int i110 = n4.br.D;
                                    int iJ = (int) (j90 >> 32);
                                    long j100 = d3Var2.G;
                                    if (iJ == ((int) (j100 >> 32)) && (iJ = (int) (j90 & 4294967295L)) == ((int) (4294967295L & j100))) {
                                        iJ = n4.br.J(j90);
                                    }
                                    d3Var2.G = j90;
                                    n9.bb bbVarB2 = df.B(this.CN, b4Var9.B);
                                    int iOrdinal = dsVar3.ordinal();
                                    if (iOrdinal == 0) {
                                        dgVar = new dg(d3Var2, iJ, bbVarB2, bVar2);
                                    } else {
                                        if (iOrdinal != 1) {
                                            o80.k.X();
                                            return null;
                                        }
                                        dgVar = new c1(d3Var2, iJ, bbVarB2, bVar2);
                                    }
                                    j6.w wVarTS3 = k0.l.F(d5.d0.B(d4Var, null)).TS(dgVar).TS(this.CP).TS(this.JX).TS(j6.s.CF).TS(this.JZ).TS(this.K0);
                                    f1.d dVar5 = this.K1;
                                    f07.b5.M(48, bfVar3, f1.f.C(wVarTS3, dVar5), i9.k.G(1412697320, new x1((Object) this.K2, (Object) cfVar2, this.K3, (Object) this.K4, (Object) this.K5, (p51.d) this.K6, (Object) b4Var9, (Object) this.K7, (Object) this.K8, (Object) dVar5, i1010, (byte) 15), bfVar3));
                                } else {
                                    bfVar3.C4();
                                }
                                return p51.b2.B;
                            }
                        }, bfVar2), bfVar2, 6);
                    } else {
                        bfVar2.C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, 448);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            ctVarB6.F = new l(b4Var, gVar, wVar, bsVar, bdVar, gVar2, sVar, (k3.c3) xVar, z, i, i24, nVar, ccVar, z8, (i9.d) kVar, i39, i100);
        }
    }

    public static final boolean B0(KeyEvent keyEvent, int i) {
        return ((int) (l6.g.Q(keyEvent) >> 32)) == i;
    }

    public static final boolean B1(KeyEvent keyEvent) {
        return keyEvent.getAction() == 0 && !Character.isISOControl(keyEvent.getUnicodeChar());
    }

    public static final void B2(cf cfVar, n9.b4 b4Var, n9.w wVar) {
        j4.l lVarB = j4.k.B();
        p69.g gVarG = lVarB != null ? lVarB.G() : null;
        j4.l lVarC = j4.k.C(lVarB);
        try {
            d6 d6VarG = cfVar.G();
            if (d6VarG == null) {
                return;
            }
            n9.b9 b9Var = cfVar.G;
            if (b9Var == null) {
                return;
            }
            m1.bh bhVarF = cfVar.F();
            if (bhVarF == null) {
                return;
            }
            B3(b4Var, cfVar.B, d6VarG.B, bhVarF, b9Var, cfVar.D(), wVar);
        } finally {
            j4.k.F(lVarB, lVarC, gVarG);
        }
    }

    public static void B3(n9.b4 b4Var, cr crVar, n4.bn bnVar, m1.bh bhVar, n9.b9 b9Var, boolean z, n9.w wVar) {
        k2.f fVarC;
        if (z) {
            int iS = wVar.S(n4.br.H(b4Var.C));
            String str = cv.B;
            if (iS < bnVar.B.B.CG.length()) {
                fVarC = bnVar.C(iS);
            } else {
                fVarC = iS != 0 ? bnVar.C(iS - 1) : new k2.f(0.0f, 0.0f, 1.0f, (int) (cv.B((n4.bs) crVar.H, (o6.d) crVar.J, (n8.n) crVar.K, (o1.c) crVar.L) & 4294967295L));
            }
            float f = fVarC.C;
            float f22 = fVarC.B;
            long jBT = bhVar.BT((((long) Float.floatToRawIntBits(f22)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L));
            k2.f fVarQ = i3.b.Q((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jBT & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jBT >> 32)))) << 32), (((long) Float.floatToRawIntBits(fVarC.F - f)) & 4294967295L) | (((long) Float.floatToRawIntBits(fVarC.D - f22)) << 32));
            if (p70.q.H((n9.b9) b9Var.B.C.get(), b9Var)) {
                b9Var.C.G(fVarQ);
            }
        }
    }

    public static final void B4(n9.b5 b5Var, cf cfVar, n9.b4 b4Var, n9.n nVar, n9.w wVar) {
        m71.c cVar = cfVar.F;
        bm bmVar = cfVar.B1;
        bm bmVar2 = cfVar.B2;
        p70.b7 b7Var = new p70.b7();
        bg6 bg6Var = new bg6((Object) cVar, (Object) bmVar, (Object) b7Var, (byte) 4);
        n9.z zVar = b5Var.B;
        zVar.K(b4Var, nVar, bg6Var, bmVar2);
        n9.b9 b9Var = new n9.b9(b5Var, zVar);
        b5Var.C.set(b9Var);
        b7Var.CF = b9Var;
        cfVar.G = b9Var;
        B2(cfVar, b4Var, wVar);
    }

    public static final long B5() {
        return System.currentTimeMillis();
    }

    public static final void C(j6.w wVar, g8.cq cqVar, p69.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2036174316);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(wVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(cqVar) : bfVar.N(cqVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(jVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            m1.c7 c7VarD = e4.z.D(j6.c.CF, true);
            int iHashCode = Long.hashCode(bfVar.BV);
            i9.j jVarS = bfVar.S();
            j6.w wVarD = j6.b.D(bfVar, wVar);
            m3.h.JN.getClass();
            bfVar.CJ();
            if (bfVar.BT) {
                bfVar.R(m3.b9.L4);
            } else {
                bfVar.CT();
            }
            h9.j.BW(bfVar, c7VarD, m3.g.G);
            h9.j.BW(bfVar, jVarS, m3.g.F);
            h9.j.BW(bfVar, Integer.valueOf(iHashCode), m3.g.H);
            h9.j.BR(bfVar);
            h9.j.BW(bfVar, wVarD, m3.g.D);
            int i39 = i24 >> 3;
            c8.N(cqVar, jVar, bfVar, (i39 & 112) | (i39 & 14) | 8);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new wt(wVar, cqVar, (i9.d) jVar, i, (byte) 23);
        }
    }

    public static final void D(g8.p pVar, j6.w wVar, long j, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1776202187);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = ((i & 8) == 0 ? bfVar.L(pVar) : bfVar.N(pVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.L(wVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            int i100 = 128;
            if ((i24 & 4) == 0 && bfVar.K(j)) {
                i100 = 256;
            }
            i39 |= i100;
        }
        if (bfVar.C1((i39 & 147) != 146, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) != 0 && !bfVar.BC()) {
                bfVar.C4();
                if ((i24 & 4) != 0) {
                    i39 &= -897;
                }
            } else if ((i24 & 4) != 0) {
                i39 &= -897;
                j = 9205357640488583168L;
            }
            bfVar.B0();
            int i101 = i39 & 14;
            boolean z = true;
            byte b = 4;
            if (i101 != 4 && ((i39 & 8) == 0 || !bfVar.N(pVar))) {
                z = false;
            }
            Object objBV = bfVar.BV();
            if (z || objBV == h9.l.B) {
                objBV = new b48(pVar, (byte) 8);
                bfVar.CQ(objBV);
            }
            fh.J(pVar, j6.c.CG, i9.k.G(-1653527038, new e05.j(j, n1.x.C(wVar, false, (p69.g) objBV), b), bfVar), bfVar, i101 | 432);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ln((Object) pVar, (Object) wVar, j, i, i24, (byte) 3);
        }
    }

    public static final void F(j6.w wVar, int i, h9.m mVar, int i24) {
        int i39;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(694251107);
        int i100 = i24 & 1;
        if (i100 != 0) {
            i39 = i | 6;
        } else {
            i39 = i;
            if ((i & 6) == 0) {
                i39 = (bfVar.L(wVar) ? 4 : 2) | i;
            }
        }
        if (bfVar.C1((i39 & 3) != 2, i39 & 1)) {
            if (i100 != 0) {
                wVar = j6.s.CF;
            }
            e4.q.F(k0.l.H(dn.Z(wVar, 20.710678f, 25.0f), new c17.bc_(((g8.cv) bfVar.Q(g8.cw.B)).B, (byte) 16)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d45.bt((byte) 12, i, i24, wVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    public static final void G(g8.cq cqVar, boolean z, h9.m mVar, int i) {
        n4.bn bnVar;
        d6 d6VarG;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(626339208);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(cqVar) : bfVar.N(cqVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.M(z) ? 32 : 16;
        }
        if (!bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            bfVar.C4();
        } else if (z) {
            bfVar.CD(1530097388);
            cf cfVar = cqVar.F;
            if (cfVar == null || (d6VarG = cfVar.G()) == null) {
                bnVar = null;
            } else {
                bnVar = d6VarG.B;
                cf cfVar2 = cqVar.F;
                if (cfVar2 != null ? cfVar2.T : true) {
                    bnVar = null;
                }
            }
            if (bnVar == null) {
                bfVar.CD(1530097387);
                bfVar.Z(false);
            } else {
                bfVar.CD(1530097388);
                if (n4.br.F(cqVar.X().C)) {
                    bfVar.CD(2110860558);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(2109807302);
                    int iS = cqVar.C.S((int) (cqVar.X().C >> 32));
                    int iS2 = cqVar.C.S((int) (cqVar.X().C & 4294967295L));
                    int iB = bnVar.B(iS);
                    int iB2 = bnVar.B(Math.max(iS2 - 1, 0));
                    cf cfVar3 = cqVar.F;
                    if (cfVar3 == null || !((Boolean) cfVar3.Q.getValue()).booleanValue()) {
                        bfVar.CD(2110490542);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(2110225306);
                        f07.bb.BB(true, iB, cqVar, bfVar, ((i24 << 6) & 896) | 518);
                        bfVar.Z(false);
                    }
                    cf cfVar4 = cqVar.F;
                    if (cfVar4 == null || !((Boolean) cfVar4.R.getValue()).booleanValue()) {
                        bfVar.CD(2110838734);
                        bfVar.Z(false);
                    } else {
                        bfVar.CD(2110574459);
                        f07.bb.BB(false, iB2, cqVar, bfVar, ((i24 << 6) & 896) | 518);
                        bfVar.Z(false);
                    }
                    bfVar.Z(false);
                }
                cf cfVar5 = cqVar.F;
                if (cfVar5 != null) {
                    h9.cj cjVar = cfVar5.P;
                    if (!p70.q.H(cqVar.B1.B.CG, cqVar.X().B.CG)) {
                        cjVar.setValue(Boolean.FALSE);
                    }
                    if (cfVar5.D()) {
                        if (((Boolean) cjVar.getValue()).booleanValue()) {
                            cqVar.B6();
                        } else {
                            cqVar.Z();
                        }
                    }
                }
                bfVar.Z(false);
            }
            bfVar.Z(false);
        } else {
            bfVar.CD(1989076778);
            bfVar.Z(false);
            cqVar.Z();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new hl((Object) cqVar, z, i, (byte) 17);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    public static final void H(g8.cq cqVar, h9.m mVar, int i) {
        n4.l lVarW;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1436003720);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(cqVar) : bfVar.N(cqVar) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            cf cfVar = cqVar.F;
            if (cfVar == null || !((Boolean) cfVar.S.getValue()).booleanValue() || (lVarW = cqVar.W()) == null || lVarW.CG.length() <= 0) {
                bfVar.CD(-2111042550);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2112351432);
                int i39 = i24 & 14;
                if (i39 != 4) {
                    z = false;
                    if ((i24 & 8) != 0 && bfVar.L(cqVar)) {
                        z = true;
                    }
                } else {
                    z = true;
                }
                Object objBV = bfVar.BV();
                h9.bs bsVar = h9.l.B;
                if (z || objBV == bsVar) {
                    objBV = new g8.cg(cqVar);
                    bfVar.CQ(objBV);
                }
                cs csVar = (cs) objBV;
                o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
                n9.w wVar = cqVar.C;
                long j = cqVar.X().C;
                int i100 = n4.br.D;
                int iS = wVar.S((int) (j >> 32));
                cf cfVar2 = cqVar.F;
                d6 d6VarG = cfVar2 != null ? cfVar2.G() : null;
                d6VarG.getClass();
                n4.bn bnVar = d6VarG.B;
                k2.f fVarD = bnVar.D(p76.v.K(iS, 0, bnVar.B.B.CG.length()));
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fVarD.F)) & 4294967295L) | (((long) Float.floatToRawIntBits(fVarD.B + (dVar.D9(2.0f) / 2.0f))) << 32);
                boolean zK = bfVar.K(jFloatToRawIntBits);
                Object objBV2 = bfVar.BV();
                if (zK || objBV2 == bsVar) {
                    objBV2 = new bs(jFloatToRawIntBits);
                    bfVar.CQ(objBV2);
                }
                g8.p pVar = (g8.p) objBV2;
                boolean zN = bfVar.N(csVar);
                boolean z8 = true;
                byte b = 4;
                if (i39 != 4 && ((i24 & 8) == 0 || !bfVar.N(cqVar))) {
                    z8 = false;
                }
                boolean z10 = z8 | zN;
                Object objBV3 = bfVar.BV();
                if (z10 || objBV3 == bsVar) {
                    objBV3 = new e19.bk(csVar, cqVar, b);
                    bfVar.CQ(objBV3);
                }
                j6.w wVarC = l8.bd.C(j6.s.CF, csVar, (PointerInputEventHandler) objBV3);
                boolean zK2 = bfVar.K(jFloatToRawIntBits);
                Object objBV4 = bfVar.BV();
                if (zK2 || objBV4 == bsVar) {
                    objBV4 = new c17.bc_(jFloatToRawIntBits, (byte) 17);
                    bfVar.CQ(objBV4);
                }
                D(pVar, n1.x.C(wVarC, false, (p69.g) objBV4), 0L, bfVar, 0, 4);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f19.ck(cqVar, i, (byte) 26);
        }
    }

    public static final StringBuilder J(StringBuilder sb, int i) {
        return sb.appendCodePoint(i);
    }

    public static final void K(n4.h hVar, String str, String str2) {
        if (!(str2.length() > 0)) {
            e3.c.B("alternateText can't be an empty string.");
        }
        hVar.R("androidx.compose.foundation.text.inlineContent", str);
        hVar.K(str2);
        hVar.N();
    }

    public static final boolean L(KeyEvent keyEvent) {
        return keyEvent.getKeyCode() == 4 && l6.g.R(keyEvent) == 1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object M(l8.b2 b2Var, cs csVar, p58.f fVar) {
        cl clVar;
        if (fVar instanceof cl) {
            clVar = (cl) fVar;
            int i = clVar.CG;
            if ((i & Integer.MIN_VALUE) != 0) {
                clVar.CG = i - Integer.MIN_VALUE;
            } else {
                clVar = new cl(fVar);
            }
        } else {
            clVar = new cl(fVar);
        }
        Object obj = clVar.CF;
        int i24 = clVar.CG;
        p58.f fVar2 = null;
        byte b = 1;
        if (i24 == 0) {
            p51.j.F(obj);
            c32.g gVar = new c32.g(b2Var, csVar, fVar2, b);
            clVar.CG = 1;
            Object objT = p90.b9.T(gVar, clVar);
            p59.b bVar = p59.b.CF;
            if (objT == bVar) {
                return bVar;
            }
        } else {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            p51.j.F(obj);
        }
        return p51.b2.B;
    }

    public static final void N(cf cfVar) {
        n9.b9 b9Var = cfVar.G;
        if (b9Var != null) {
            cfVar.B1.invoke(n9.b4.B((n9.b4) cfVar.F.CF, null, 0L, 3));
            n9.b5 b5Var = b9Var.B;
            AtomicReference atomicReference = b5Var.C;
            while (!atomicReference.compareAndSet(b9Var, null)) {
                if (atomicReference.get() != b9Var) {
                }
            }
            b5Var.B.C();
        }
        cfVar.G = null;
    }

    public static final boolean P(int i, int i24) {
        return i == i24;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:18:0x0066  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final int Q(String str, int i) {
        int spanEnd;
        t9.n nVar;
        t9.k kVarW = W();
        Integer num = null;
        if (kVarW != null) {
            jm.G("Not initialized yet", kVarW.G());
            jm.F(str, "charSequence cannot be null");
            t9.f fVar = kVarW.F;
            if (fVar.F) {
                spanEnd = -1;
            } else {
                o57.q qVar = fVar.B;
                qVar.getClass();
                if (i < 0 || i >= str.length()) {
                    spanEnd = -1;
                } else if (str instanceof Spanned) {
                    Spanned spanned = (Spanned) str;
                    t9.z[] zVarArr = (t9.z[]) spanned.getSpans(i, i + 1, t9.z.class);
                    if (zVarArr.length > 0) {
                        spanEnd = spanned.getSpanEnd(zVarArr[0]);
                    } else {
                        nVar = (t9.n) qVar.B2(str, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, 1, i, null, null);
                        if (nVar != null) {
                            spanEnd = nVar.C;
                        } else {
                            spanEnd = -1;
                        }
                    }
                } else {
                    nVar = (t9.n) qVar.B2(str, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, 1, i, null, null);
                    if (nVar != null) {
                        spanEnd = nVar.C;
                    } else {
                        spanEnd = -1;
                    }
                }
            }
            Integer numValueOf = Integer.valueOf(spanEnd);
            if (spanEnd != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.following(i);
    }

    public static final int R(CharSequence charSequence, int i) {
        int length = charSequence.length();
        while (i < length) {
            if (charSequence.charAt(i) == '\n') {
                return i;
            }
            i++;
        }
        return charSequence.length();
    }

    public static final int S(CharSequence charSequence, int i) {
        while (i > 0) {
            if (charSequence.charAt(i - 1) == '\n') {
                return i;
            }
            i--;
        }
        return 0;
    }

    public static final int T(String str, int i) {
        t9.k kVarW = W();
        Integer num = null;
        if (kVarW != null) {
            Integer numValueOf = Integer.valueOf(kVarW.C(str, Math.max(0, i - 1)));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }

    public static final k2.f V(o6.d dVar, int i, n9.bb bbVar, n4.bn bnVar, boolean z, int i24) {
        k2.f fVarD = bnVar != null ? bnVar.D(bbVar.C.S(i)) : k2.f.G;
        int iBX = dVar.BX(2.0f);
        float f = fVarD.B;
        float f22 = f;
        if (z) {
            f22 = (i24 - f) - iBX;
        }
        return k2.f.C(fVarD, f22, 0.0f, z ? i24 - f : f + iBX, 0.0f, 10);
    }

    public static final t9.k W() {
        if (!t9.k.F()) {
            return null;
        }
        t9.k kVarB = t9.k.B();
        if (kVarB.D() == 1) {
            return kVarB;
        }
        return null;
    }

    public static final float X(n4.bn bnVar, int i) {
        if (i >= 0) {
            n4.bm bmVar = bnVar.B;
            n4.w wVar = bnVar.C;
            if (bmVar.B.CG.length() != 0) {
                int iMin = Math.min(wVar.F(i), Math.min(wVar.C - 1, wVar.H - 1));
                if (i <= wVar.D(iMin, false)) {
                    wVar.R(iMin);
                    ArrayList arrayList = wVar.K;
                    n4.z zVar = (n4.z) arrayList.get(n4.bg.G(arrayList, iMin));
                    return zVar.B.G(iMin - zVar.F);
                }
            }
        }
        return 0.0f;
    }

    public static final int Z(KeyEvent keyEvent) {
        boolean zIsAltPressed = keyEvent.isAltPressed();
        boolean zIsCtrlPressed = keyEvent.isCtrlPressed();
        return (keyEvent.isMetaPressed() ? 4 : 0) | (zIsCtrlPressed ? 2 : 0) | (zIsAltPressed ? 1 : 0) | (keyEvent.isShiftPressed() ? 8 : 0);
    }
}
