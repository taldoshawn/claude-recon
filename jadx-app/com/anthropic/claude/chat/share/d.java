package com.anthropic.claude.chat.share;

import d2.fn;
import d52.p;
import d54.bl1;
import d68.gc;
import d72.bb;
import d89.l7;
import d98.bf4;
import d99.bc_;
import d99.bd;
import e19.c4;
import e4.cz;
import e52.cn;
import e86.b3;
import e86.b5;
import e86.b6;
import e86.b7;
import e86.b9;
import f07.bs;
import g51.r;
import h0.ct;
import h0.jh;
import h14.b4;
import h14.dq;
import h14.dv;
import h14.g1;
import h14.g6;
import h14.gz;
import h14.h3;
import h14.h9;
import h9.bf;
import h9.c6;
import h9.cf;
import h9.m;
import i36.bj;
import j6.s;
import j6.w;
import j77.fg;
import k42.t;
import m4.cg;
import m4.cm;
import n4.l;
import org.chromium.net.R;
import p51.b2;
import p70.b8;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static final void B(b3 b3Var, i10.d dVar, p69.b bVar, w wVar, m mVar, int i) {
        l lVarBB;
        bf bfVar = (bf) mVar;
        bfVar.CG(-74655180);
        int iC5 = g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, bVar, i, g51.d.H7(bfVar, dVar, i, g51.d.F(bfVar, b3Var, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            e87.j jVar = b3Var.KF;
            boolean z = b3Var.P4() != null;
            cg cgVar = (cg) bfVar.Q(cm.F);
            ChatShareDestination.Closed closed = ChatShareDestination.Closed.INSTANCE;
            p69.b bVar2 = (p69.b) r.C(bfVar, bfVar.L(jVar), new b5(jVar, (byte) 0));
            int i24 = iC5 >> 6;
            String strL = l01.b.L(b8.B(ChatShareDestination.class));
            h9 h9Var = g1.G;
            Object objBV = bfVar.BV();
            Object obj = h9.l.B;
            if (objBV == obj) {
                objBV = e86.b8.CG;
                bfVar.CQ(objBV);
            }
            p69.g gVar = (p69.g) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == obj) {
                objBV2 = b9.CF;
                bfVar.CQ(objBV2);
            }
            Object objBV3 = bfVar.BV();
            if (objBV3 == obj) {
                objBV3 = new bf4(closed, (byte) 12);
                bfVar.CQ(objBV3);
            }
            l08.j jVarBK = k28.b.BK(strL, true, null, null, closed, (p69.b) objBV3, bfVar);
            bfVar.CD(1910909638);
            bj.F(jVarBK, null, bfVar, 8, 2);
            bfVar.Z(false);
            b4 b4VarBM = g04.b.BM(strL, bfVar);
            boolean zN = bfVar.N(b4VarBM) | bfVar.N(jVarBK);
            Object objBV4 = bfVar.BV();
            if (zN || objBV4 == obj) {
                objBV4 = new bc_(b4VarBM, jVarBK, closed, (byte) 9);
                bfVar.CQ(objBV4);
            }
            p69.b bVar3 = (p69.b) objBV4;
            Object objM = e8.l.M(-685644005, false, bfVar);
            if (objM == obj) {
                objM = ct.M(0, bfVar);
            }
            cf cfVar = (cf) objM;
            Object objBV5 = bfVar.BV();
            if (objBV5 == obj) {
                objBV5 = h9.j.BH(null);
                bfVar.CQ(objBV5);
            }
            c6 c6Var = (c6) objBV5;
            boolean zL = bfVar.L(bVar3) | bfVar.L(null);
            Object objBV6 = bfVar.BV();
            if (zL || objBV6 == obj) {
                objBV6 = new d37.b8(bVar3, (byte) 12);
                bfVar.CQ(objBV6);
            }
            g04.b.J(c6Var, strL, jVarBK, cfVar, h9Var, null, gz.CG, gVar, false, bVar2, null, b4VarBM, (p69.b) objBV6, new bd(bVar3, bVar, (byte) 5), bfVar, 3590, 0);
            boolean zL2 = bfVar.L(jVarBK);
            Object objBV7 = bfVar.BV();
            if (zL2 || objBV7 == obj) {
                objBV7 = new h3(jVarBK, c6Var, cfVar, b4VarBM, bVar3);
                bfVar.CQ(objBV7);
            }
            h3 h3Var = (h3) objBV7;
            h9.j.L(bfVar, b2.B, (p69.j) r.C(bfVar, bfVar.N(h3Var), new b(h3Var)));
            t tVar = (t) b3Var.K8.getValue();
            if (tVar == null) {
                bfVar.CD(741353495);
                bfVar.Z(false);
                lVarBB = null;
            } else {
                bfVar.CD(1270840618);
                lVarBB = fg.BB(tVar, bfVar, 0);
                bfVar.Z(false);
            }
            dq.G(h3Var, wVar, null, false, false, 0.0f, null, b3Var.K1, null, null, false, new bb(z, b3Var, jVar, h3Var, lVarBB != null ? lVarBB.CG : null, cgVar, (c6) j3.b.H(new Object[0], (p69.b) r.C(bfVar, false, new e85.h((byte) 2)), bfVar, 48), (c6) j3.b.H(new Object[0], (p69.b) r.C(bfVar, false, new e85.h((byte) 3)), bfVar, 48), dVar), bfVar, i24 & 112, 0, 1916);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b6(b3Var, dVar, bVar, wVar, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005c  */
    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    public static final void C(String str, int i, p69.b bVar, w wVar, b3 b3Var, i10.d dVar, m mVar, int i24) {
        boolean z;
        boolean z8;
        int i39;
        bf bfVar = (bf) mVar;
        bfVar.CG(1619497294);
        int iHN = g51.d.HN(bfVar, dVar, i24, 56, g51.d.CH(bfVar, b3Var, i24, 56, g51.d.C5(bfVar, wVar, i24, 56, g51.d.GB(bfVar, bVar, i24, g51.d.S(bfVar, i, i24, g51.d.F(bfVar, str, i24, i24))))));
        if (g51.d.J5(bfVar, iHN)) {
            bfVar.C6();
            if ((i24 & 1) == 0 || bfVar.BC()) {
                g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
                boolean zN = bfVar.N(b2Var);
                if (((iHN & 14) ^ 6) <= 4 || !bfVar.L(str)) {
                    z = (iHN & 6) == 4;
                }
                boolean z10 = zN | z;
                if (((iHN & 112) ^ 48) <= 32 || !bfVar.J(i)) {
                    z8 = (iHN & 48) == 32;
                }
                b3Var = (b3) l01.b.Q(b8.B(b3.class), l01.b.L(b8.B(b3.class)), null, (p69.g) r.C(bfVar, z8 | z10, new d44.d(b2Var, str, i, (byte) 13)), bfVar, 4);
                dVar = (i10.d) g17.b.C(i10.d.class, bfVar);
                i39 = iHN & (-516097);
                wVar = s.CF;
            } else {
                bfVar.C4();
                i39 = iHN & (-516097);
            }
            bfVar.B0();
            h9.j.L(bfVar, dVar, (p69.j) r.C(bfVar, bfVar.N(dVar), new p(dVar, (byte) 1)));
            l01.b.D((p69.g) r.C(bfVar, bfVar.L(b3Var), new e86.bb(b3Var, (byte) 0)), bfVar, 0);
            if (b3Var.P4() != null) {
                bfVar.CD(1076741310);
                bs.F((p69.g) r.C(bfVar, bfVar.L(b3Var), new e86.bb(b3Var, (byte) 1)), bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(1076793204);
                bfVar.Z(false);
            }
            b3 b3Var2 = b3Var;
            i10.d dVar2 = dVar;
            w wVar2 = wVar;
            if (b3Var.K3) {
                bfVar.CD(1076828606);
                B(b3Var2, dVar2, bVar, wVar2, bfVar, (i39 & 896) | 64 | (i39 & 7168));
                bfVar.Z(false);
            } else {
                bfVar.CD(1076951676);
                F(b3Var2, dVar2, bVar, wVar2, bfVar, (i39 & 896) | 64 | (i39 & 7168));
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new l7(str, i, bVar, wVar, b3Var, dVar, i24, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00bf  */
    public static final void D(final int i, final j65.j jVar, final boolean z, final boolean z8, final boolean z10, final String str, final String str2, final p69.g gVar, final p69.b bVar, final cz czVar, final g94.t tVar, final p69.b bVar2, final String str3, final String str4, final String str5, final String str6, final String str7, m mVar, final int i24, final int i39) {
        boolean z11;
        bf bfVar = (bf) mVar;
        bfVar.CG(-56460680);
        int i100 = i24;
        if ((i24 & 6) == 0) {
            i100 = (bfVar.J(fn.X(i)) ? 4 : 2) | i24;
        }
        if ((i24 & 48) == 0) {
            i100 |= bfVar.J(jVar != null ? jVar.ordinal() : -1) ? 32 : 16;
        }
        int iFS = g51.d.FS(bfVar, czVar, i24, g51.d.GX(bfVar, bVar, i24, g51.d.GT(bfVar, gVar, i24, g51.d.DB(bfVar, str2, i24, g51.d.CT(bfVar, str, i24, g51.d.CC(bfVar, z10, i24, g51.d.BV(bfVar, z8, i24, g51.d.BC(bfVar, z, i24, i100))))))));
        int iCB = g51.d.CB(bfVar, str5, i39, g51.d.BT(bfVar, str4, i39, g51.d.BB(bfVar, str3, i39, g51.d.G7(bfVar, bVar2, i39, g51.d.H4(bfVar, tVar, i39, i39)))));
        if ((i39 & 196608) == 0) {
            iCB |= bfVar.L(str6) ? 131072 : 65536;
        }
        if ((i39 & 1572864) == 0) {
            iCB |= bfVar.L(str7) ? 1048576 : 524288;
        }
        if ((306783379 & iFS) == 306783378) {
            z11 = (599187 & iCB) != 599186;
        }
        if (bfVar.C1(z11, iFS & 1)) {
            int i101 = iFS >> 3;
            int i102 = iFS >> 6;
            int i103 = iCB << 9;
            i90.h.V(i, jVar, str3, z10, gVar, i9.k.G(-1577341111, new b7(str, str2, str6, (byte) 0), bfVar), bVar, czVar, null, z8, 0, z, str7, tVar, bVar2, str4, false, i9.k.G(689372688, new cn(i, jVar, str4, str5), bfVar), bfVar, (iFS & 14) | 196608 | (iFS & 112) | (iCB & 896) | (i101 & 7168) | ((iFS >> 9) & 57344) | (3670016 & i102) | (i102 & 29360128) | ((iFS << 18) & 1879048192), (i101 & 112) | 12582912 | ((iCB >> 12) & 896) | 4096 | (i103 & 7168) | (i103 & 57344) | ((iCB << 6) & 458752), 66816);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: e86.b4
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i24 | 1);
                    int iC3 = h9.j.C2(i39);
                    com.anthropic.claude.chat.share.d.D(i, jVar, z, z8, z10, str, str2, gVar, bVar, czVar, tVar, bVar2, str3, str4, str5, str6, str7, (h9.m) obj, iC2, iC3);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void F(b3 b3Var, i10.d dVar, p69.b bVar, w wVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-1081769596);
        int iC5 = g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, bVar, i, g51.d.H7(bfVar, dVar, i, g51.d.F(bfVar, b3Var, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            g6 g6VarC4 = f93.h.C4(h9.CG, null, null, false, null, false, null, null, null, null, null, bVar, bfVar, 6, iC5 & 896, 4094);
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = d37.b5.F(bfVar);
            }
            jh jhVar = (jh) objBV;
            c6 c6Var = (c6) j3.b.H(new Object[0], (p69.b) r.C(bfVar, false, new e85.h((byte) 4)), bfVar, 48);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f140cc0, bfVar);
            g1 g1Var = g1.B;
            dv.B(g6VarC4, strS, wVar, g1.B0(bfVar), false, null, null, 0, null, null, null, null, null, null, jhVar, null, false, false, false, false, 0.0f, i9.k.G(-1021339582, new gc(b3Var, c6Var, dVar, (byte) 12), bfVar), bfVar, ((iC5 >> 3) & 896) | 8, 24576, 48, 2080752);
            f89.p.D(b3Var.K1, jhVar, bfVar, 48);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b6(b3Var, dVar, bVar, wVar, i, (byte) 1);
        }
    }

    public static final void G(String str, c6 c6Var, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(622110777);
        int iV = g51.d.V(bfVar, c6Var, i, g51.d.F(bfVar, str, i, i));
        if (g51.d.J6(bfVar, iV)) {
            k61.h hVarBJ = k26.h.BJ(bfVar);
            h9.j.P(str, hVarBJ, (p69.j) r.C(bfVar, r.D(iV, 36) | bfVar.L(hVarBJ), new bl1(str, c6Var, hVarBJ)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new c4(str, c6Var, i, (byte) 2);
        }
    }
}
