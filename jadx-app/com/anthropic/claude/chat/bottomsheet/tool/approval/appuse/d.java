package com.anthropic.claude.chat.bottomsheet.tool.approval.appuse;

import d08.c9;
import d47.dh;
import d55.hw;
import d68.gc;
import d71.ln;
import d72.d1;
import d72.jh;
import d72.nt;
import d72.pf;
import d79.bg;
import d92.bl;
import d98.bf4;
import d98.d99;
import d99.bc_;
import d99.bd;
import e00.fc;
import e00.fm;
import e00.h1;
import e15.b0;
import e15.b3;
import e15.g;
import e15.x;
import e4.cz;
import g35.f;
import g51.r;
import h0.ct;
import h14.b4;
import h14.d9;
import h14.dq;
import h14.gz;
import h14.h3;
import h14.h8;
import h14.h9;
import h9.bf;
import h9.c6;
import h9.cf;
import h9.l;
import h9.m;
import i36.bj;
import i9.k;
import j6.w;
import j78.c0;
import k09.b2;
import k09.m7;
import k09.n0;
import k67.fg;
import k67.fq;
import l08.j;
import m4.cm;
import m4.dt;
import org.chromium.net.R;
import p70.b7;
import p70.b8;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {
    public static final void B(p69.b bVar, p69.b bVar2, gz gzVar, p69.b bVar3, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-121400902);
        int iG7 = g51.d.G7(bfVar, bVar2, i, g51.d.G5(bfVar, bVar, i, i));
        if ((i & 384) == 0) {
            iG7 |= bfVar.J(gzVar.ordinal()) ? 256 : 128;
        }
        int iGF = g51.d.GF(bfVar, bVar3, i, iG7);
        if (g51.d.JC(bfVar, iGF)) {
            dt dtVar = (dt) bfVar.Q(cm.X);
            b3 b3VarJ = J(false, bVar3, bfVar, ((iGF >> 6) & 112) | 6);
            MobileAppUseDestination.Dismissed dismissed = MobileAppUseDestination.Dismissed.INSTANCE;
            int i24 = ((iGF >> 3) & 112) | 3078;
            String strL = l01.b.L(b8.B(MobileAppUseDestination.class));
            Object objBV = bfVar.BV();
            Object obj = l.B;
            if (objBV == obj) {
                objBV = g.CH;
                bfVar.CQ(objBV);
            }
            p69.g gVar = (p69.g) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == obj) {
                objBV2 = b0.CG;
                bfVar.CQ(objBV2);
            }
            p69.b bVar4 = (p69.b) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == obj) {
                objBV3 = b0.CH;
                bfVar.CQ(objBV3);
            }
            p69.b bVar5 = (p69.b) objBV3;
            Object objBV4 = bfVar.BV();
            if (objBV4 == obj) {
                objBV4 = new bf4(dismissed, (byte) 9);
                bfVar.CQ(objBV4);
            }
            j jVarBK = k28.b.BK(strL, true, bVar5, null, dismissed, (p69.b) objBV4, bfVar);
            bfVar.CD(-1458649615);
            if (((Boolean) bVar3.invoke()).booleanValue()) {
                bfVar.CD(-601241860);
                bj.F(jVarBK, null, bfVar, 8, 2);
            } else {
                bfVar.CD(-1458598683);
            }
            bfVar.Z(false);
            bfVar.Z(false);
            b4 b4VarBM = g04.b.BM(strL, bfVar);
            boolean zN = bfVar.N(b4VarBM) | bfVar.N(jVarBK);
            Object objBV5 = bfVar.BV();
            if (zN || objBV5 == obj) {
                objBV5 = new bc_(b4VarBM, jVarBK, dismissed, (byte) 7);
                bfVar.CQ(objBV5);
            }
            p69.b bVar6 = (p69.b) objBV5;
            Object objM = e8.l.M(-685644005, false, bfVar);
            if (objM == obj) {
                objM = ct.M(0, bfVar);
            }
            cf cfVar = (cf) objM;
            Object objBV6 = bfVar.BV();
            if (objBV6 == obj) {
                objBV6 = h9.j.BH(null);
                bfVar.CQ(objBV6);
            }
            c6 c6Var = (c6) objBV6;
            boolean zL = bfVar.L(bVar6) | bfVar.L(null);
            Object objBV7 = bfVar.BV();
            if (zL || objBV7 == obj) {
                objBV7 = new d37.b8(bVar6, (byte) 10);
                bfVar.CQ(objBV7);
            }
            g04.b.J(c6Var, strL, jVarBK, cfVar, h9.CJ, null, gzVar, gVar, false, bVar4, null, b4VarBM, (p69.b) objBV7, new bd(bVar6, bVar2, (byte) 3), bfVar, ((i24 << 15) & 3670016) | 28166, 0);
            boolean zL2 = bfVar.L(jVarBK);
            Object objBV8 = bfVar.BV();
            if (zL2 || objBV8 == obj) {
                objBV8 = new h3(jVarBK, c6Var, cfVar, b4VarBM, bVar6);
                bfVar.CQ(objBV8);
            }
            h3 h3Var = (h3) objBV8;
            l01.b.D((p69.g) r.C(bfVar, bfVar.N(h3Var), new b(h3Var)), bfVar, 0);
            h9.j.L(bfVar, b3VarJ, (p69.j) r.C(bfVar, bfVar.L(b3VarJ), new bl(b3VarJ, (byte) 6)));
            dq.G(h3Var, null, null, false, false, 0.0f, null, null, null, null, false, new e04.g(b3VarJ, dtVar, h3Var, bVar, (byte) 5), bfVar, 0, 0, 2046);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bg(bVar, bVar2, gzVar, bVar3, i);
        }
    }

    public static final void C(boolean z, dt dtVar, p69.b bVar, w wVar, m mVar, int i) {
        bf bfVar = (bf) mVar;
        bfVar.CG(-941370698);
        int iC5 = g51.d.C5(bfVar, wVar, i, 0, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, dtVar, i, g51.d.G(bfVar, z, i, i))));
        if (g51.d.JC(bfVar, iC5)) {
            fg fgVarC4 = fq.C4(dtVar, bfVar);
            p69.b bVar2 = (p69.b) bfVar.Q(h8.G);
            g86.w.C(f.S(R.string._0_resource_name_obfuscated_res_0x7f140369, bfVar), fq.BL(wVar, fgVarC4, f.S(R.string._0_resource_name_obfuscated_res_0x7f1426af, bfVar)), z, null, null, null, null, (p69.b) r.C(bfVar, bfVar.N(fgVarC4) | bfVar.L(bVar2), new fm((Object) fgVarC4, (Object) bVar2, (byte) 21)), null, 0, null, null, null, bVar, bfVar, (iC5 << 6) & 896, (iC5 << 3) & 7168, 8056);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d62.bf(z, (Object) dtVar, (Object) bVar, wVar, i, (byte) 13);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007c  */
    public static final void D(final n0 n0Var, final boolean z, final p69.g gVar, final boolean z8, final cz czVar, final boolean z10, final fg fgVar, final w wVar, final boolean z11, final boolean z12, final boolean z13, final boolean z14, m mVar, final int i, final int i24) {
        boolean z15;
        bf bfVar = (bf) mVar;
        bfVar.CG(1275287742);
        int iG4 = g51.d.G4(bfVar, z12, i, 0, g51.d.FN(bfVar, z11, i, 0, g51.d.F4(bfVar, wVar, i, 0, g51.d.HQ(bfVar, fgVar, i, g51.d.CV(bfVar, z10, i, g51.d.CB(bfVar, czVar, i, g51.d.BV(bfVar, z8, i, g51.d.GB(bfVar, gVar, i, g51.d.W(bfVar, z, i, g51.d.H4(bfVar, n0Var, i, i))))))))));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = i24 | (bfVar.M(z13) ? 4 : 2);
        }
        if ((i24 & 48) == 0) {
            i39 |= bfVar.M(z14) ? 32 : 16;
        }
        if ((306783379 & iG4) == 306783378) {
            z15 = (i39 & 19) != 18;
        }
        if (bfVar.C1(z15, iG4 & 1)) {
            int i100 = iG4 >> 6;
            int i101 = iG4 << 6;
            c0.W(j77.w.S(z, false, z14, bfVar, 2), (p69.g) r.C(bfVar, r.D(iG4, 256), new b61.f(gVar, (byte) 26)), czVar, true, wVar, z8, false, null, fgVar, false, false, false, false, 16.0f, 0.0f, null, z11, z12, null, k.G(1390407865, new hw(z13, (Object) n0Var, z10, (byte) 2), bfVar), bfVar, (i100 & 896) | 3072 | ((iG4 >> 9) & 57344) | (458752 & i101) | (i101 & 234881024), (3670016 & i100) | 805309440 | (i100 & 29360128), 319168);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: e15.v
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    com.anthropic.claude.chat.bottomsheet.tool.approval.appuse.d.D(n0Var, z, gVar, z8, czVar, z10, fgVar, wVar, z11, z12, z13, z14, (h9.m) obj, iC2, iC3);
                    return p51.b2.B;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0079  */
    /* JADX WARN: Code duplicated, block: B:25:0x0092  */
    public static final void F(m7 m7Var, g46.d dVar, p69.b bVar, p69.b bVar2, p69.b bVar3, p69.b bVar4, p69.b bVar5, gz gzVar, p69.b bVar6, boolean z, boolean z8, m mVar, int i, int i24) {
        boolean z10;
        boolean z11;
        b59.bl blVarBZ;
        bf bfVar = (bf) mVar;
        bfVar.CG(-1206556215);
        int iGQ = g51.d.GQ(bfVar, bVar5, i, g51.d.GM(bfVar, bVar4, i, g51.d.GJ(bfVar, bVar3, i, g51.d.GF(bfVar, bVar2, i, g51.d.GB(bfVar, bVar, i, g51.d.H7(bfVar, dVar, i, g51.d.F(bfVar, m7Var, i, i)))))));
        if ((12582912 & i) == 0) {
            iGQ |= bfVar.J(gzVar.ordinal()) ? 8388608 : 4194304;
        }
        int iG4 = g51.d.G4(bfVar, z, i, 0, g51.d.GX(bfVar, bVar6, i, iGQ));
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = i24 | (bfVar.M(z8) ? 4 : 2);
        }
        if ((iG4 & 306783379) == 306783378) {
            z10 = (i39 & 3) != 2;
        }
        if (bfVar.C1(z10, iG4 & 1)) {
            dt dtVar = (dt) bfVar.Q(cm.X);
            if (m7Var.G) {
                z11 = bVar5 != null;
            }
            b3 b3VarJ = J(z11, bVar6, bfVar, (iG4 >> 21) & 112);
            b7 b7Var = new b7();
            MobileAppUseDestination.Dismissed dismissed = MobileAppUseDestination.Dismissed.INSTANCE;
            d1 d1Var = new d1(b7Var, (byte) 1);
            p69.b bVar7 = (p69.b) r.C(bfVar, r.D(i39, 4), new dh((byte) 0, z8));
            int i100 = ((iG4 >> 18) & 112) | 3078;
            String strL = l01.b.L(b8.B(MobileAppUseDestination.class));
            Object objBV = bfVar.BV();
            Object obj = l.B;
            if (objBV == obj) {
                objBV = g.CJ;
                bfVar.CQ(objBV);
            }
            p69.g gVar = (p69.g) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == obj) {
                objBV2 = b0.CJ;
                bfVar.CQ(objBV2);
            }
            p69.b bVar8 = (p69.b) objBV2;
            Object objBV3 = bfVar.BV();
            if (objBV3 == obj) {
                objBV3 = new bf4(dismissed, (byte) 10);
                bfVar.CQ(objBV3);
            }
            j jVarBK = k28.b.BK(strL, true, bVar8, null, dismissed, (p69.b) objBV3, bfVar);
            bfVar.CD(1376916216);
            byte b = 8;
            if (((Boolean) bVar6.invoke()).booleanValue()) {
                bfVar.CD(-1063961323);
                bj.F(jVarBK, null, bfVar, 8, 2);
            } else {
                bfVar.CD(1376967148);
            }
            bfVar.Z(false);
            bfVar.Z(false);
            b4 b4VarBM = g04.b.BM(strL, bfVar);
            boolean zN = bfVar.N(b4VarBM) | bfVar.N(jVarBK);
            Object objBV4 = bfVar.BV();
            if (zN || objBV4 == obj) {
                objBV4 = new bc_(b4VarBM, jVarBK, dismissed, b);
                bfVar.CQ(objBV4);
            }
            p69.b bVar9 = (p69.b) objBV4;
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
            boolean zL = bfVar.L(bVar9) | bfVar.L(null);
            Object objBV6 = bfVar.BV();
            if (zL || objBV6 == obj) {
                objBV6 = new d37.b8(bVar9, (byte) 11);
                bfVar.CQ(objBV6);
            }
            g04.b.J(c6Var, strL, jVarBK, cfVar, h9.CJ, null, gzVar, gVar, false, d1Var, bVar7, b4VarBM, (p69.b) objBV6, new bd(bVar9, bVar, (byte) 4), bfVar, ((i100 << 15) & 3670016) | 28166, 0);
            boolean zL2 = bfVar.L(jVarBK);
            Object objBV7 = bfVar.BV();
            if (zL2 || objBV7 == obj) {
                objBV7 = new h3(jVarBK, c6Var, cfVar, b4VarBM, bVar9);
                bfVar.CQ(objBV7);
            }
            h3 h3Var = (h3) objBV7;
            b7Var.CF = h3Var;
            l01.b.D((p69.g) r.C(bfVar, bfVar.N(h3Var), new c(h3Var)), bfVar, 0);
            if (m7Var.F instanceof b2) {
                bfVar.CD(140743123);
                blVarBZ = nt.BZ(b3VarJ, dVar, (p69.g) r.C(bfVar, bfVar.N(h3Var), new fc(h3Var, (byte) 6)), bVar3, bfVar, (iG4 & 112) | ((iG4 >> 3) & 7168));
                bfVar.Z(false);
            } else {
                bfVar.CD(68047508);
                bfVar.Z(false);
                blVarBZ = null;
            }
            boolean zBN = c0.BN(480.0f, bfVar);
            boolean zB9 = c0.B9(j77.w.S(z11, false, false, bfVar, 6), bfVar);
            boolean zBZ = c0.BZ(false, bfVar);
            boolean z12 = true;
            if (c0.BZ(true, bfVar)) {
                bfVar.CD(68987232);
                bfVar.Z(false);
            } else {
                bfVar.CD(140774061);
                z12 = k67.bc_.P(bfVar) && !z11;
                bfVar.Z(false);
            }
            dq.G(h3Var, k51.b4.BM(), null, false, z8, 0.0f, null, null, null, null, false, new x(zBN, h3Var, b3VarJ, dtVar, m7Var, z, blVarBZ, z11, bVar2, bVar5, bVar4, zB9, zBZ, z12), bfVar, ((i39 << 12) & 57344) | 3072, 0, 2020);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d99(m7Var, dVar, bVar, bVar2, bVar3, bVar4, bVar5, gzVar, bVar6, z, z8, i, i24);
        }
    }

    public static final void G(p69.b bVar, p69.b bVar2, c9 c9Var) {
        if (c9Var.ordinal() != 1) {
            bVar2.invoke();
        } else if (bVar != null) {
            bVar.invoke();
        }
    }

    public static final d9 H(b3 b3Var, dt dtVar, boolean z, p69.b bVar, bf bfVar) {
        i9.d dVarG;
        String strS = f.S(R.string._0_resource_name_obfuscated_res_0x7f14036b, bfVar);
        if (bVar == null) {
            bfVar.CD(1035990947);
            bfVar.Z(false);
            dVarG = null;
        } else {
            bfVar.CD(1035990948);
            dVarG = k.G(1195448138, new gc((Object) b3Var, (Object) dtVar, bVar, (byte) 10), bfVar);
            bfVar.Z(false);
        }
        i9.d dVar = pf.B;
        if (dVar == null) {
            dVar = new i9.d(627671448, new h1((byte) 20), false);
            pf.B = dVar;
        }
        return new d9(strS, 0, null, null, dVar, null, dVarG, false, false, false, null, false, null, null, false, k.G(1078822364, new ln((Object) b3Var, z, (byte) 2), bfVar), 261934);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0035  */
    /* JADX WARN: Code duplicated, block: B:8:0x0021  */
    public static final b3 J(boolean z, p69.b bVar, m mVar, int i) {
        boolean z8;
        boolean z10;
        bf bfVar = (bf) mVar;
        g16.b2 b2Var = (g16.b2) bfVar.Q(g17.b.B);
        boolean zN = bfVar.N(b2Var);
        if (((i & 112) ^ 48) <= 32 || !bfVar.L(bVar)) {
            z8 = (i & 48) == 32;
        }
        boolean z11 = zN | z8;
        if (((i & 14) ^ 6) <= 4 || !bfVar.M(z)) {
            z10 = (i & 6) == 4;
        }
        return (b3) l01.b.Q(b8.B(b3.class), l01.b.L(b8.B(b3.class)), null, (p69.g) r.C(bfVar, z10 | z11, new jh(b2Var, bVar, z)), bfVar, 4);
    }
}
