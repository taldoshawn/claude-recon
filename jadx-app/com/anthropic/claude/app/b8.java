package com.anthropic.claude.app;

import d3.dd;
import d37.c9;
import d37.l4;
import d44.h1;
import d55.fs;
import f36.bb8;
import g66.bg;
import h9.bf;
import h9.bs;
import h9.c6;
import h9.ct;
import k32.dg;
import l04.fd;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b8 {
    /* JADX WARN: Code duplicated, block: B:23:0x0096  */
    public static final void B(ClaudeAppOverlay.ZazzyCanyon zazzyCanyon, p69.b bVar, d37.n nVar, bg bgVar, h9.m mVar, int i) {
        boolean z;
        bf bfVar = (bf) mVar;
        bfVar.CG(347618121);
        byte b = 12;
        int iC0 = g51.d.C0(bfVar, bgVar, i, 12, g51.d.HC(bfVar, nVar, i, 12, g51.d.G7(bfVar, bVar, i, g51.d.H4(bfVar, zazzyCanyon, i, i))));
        if (g51.d.JC(bfVar, iC0)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                nVar = (d37.n) g17.b.C(d37.n.class, bfVar);
                bgVar = (bg) g17.b.C(bg.class, bfVar);
            } else {
                bfVar.C4();
            }
            int i24 = iC0 & (-8065);
            bfVar.B0();
            String strConcat = "/mobile/zazzy-canyon/".concat(dg.C(bgVar.F));
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = i93.h.B5();
                bfVar.CQ(objBV);
            }
            String str = (String) objBV;
            Object objBV2 = bfVar.BV();
            byte b44 = 0;
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(null);
                bfVar.CQ(objBV2);
            }
            c6 c6Var = (c6) objBV2;
            String strF = nVar.F();
            if ((i24 & 14) != 4) {
                z = false;
                if ((i24 & 8) != 0 && bfVar.N(zazzyCanyon)) {
                    z = true;
                }
            } else {
                z = true;
            }
            p69.g gVar = (p69.g) g51.r.C(bfVar, z, new b7.j(str, zazzyCanyon, b));
            boolean zL = bfVar.L(strConcat) | g51.r.D(i24, 32);
            Object objBV3 = bfVar.BV();
            if (zL || objBV3 == bsVar) {
                objBV3 = new b7(strConcat, bVar, str, c6Var);
                bfVar.CQ(objBV3);
            }
            h45.b3.M(strF, strConcat, gVar, bVar, (p69.g) objBV3, i9.k.G(-2137437141, new l4(c6Var, b44), bfVar), (p69.b) g51.r.C(bfVar, false, new c9(c6Var, (byte) 7)), false, false, null, null, false, bb8.BS((p69.g) g51.r.C(bfVar, false, new dd((byte) 26)), (p25.f) bfVar.Q(p25.g.D), bfVar, 6), null, null, null, null, bfVar, ((i24 << 6) & 7168) | 1769472, 0, 126848);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d37.bg((Object) zazzyCanyon, (Object) bVar, (Object) nVar, (Object) bgVar, i, (byte) 3);
        }
    }

    public static final String C(h58.b bVar) {
        h58.c cVar = bVar.K2;
        if (cVar == null) {
            return null;
        }
        if (!p70.q.H(cVar.H, "/mobile/zazzy-canyon") || bVar.K1) {
            cVar = null;
        }
        if (cVar != null) {
            return cVar.C;
        }
        return null;
    }

    public static final String D(fd fdVar) {
        h58.b bVar;
        h58.c cVar;
        h1 h1VarB2 = d44.ct.B2(fdVar);
        fs fsVar = h1VarB2 instanceof fs ? (fs) h1VarB2 : null;
        if (fsVar == null || (bVar = fsVar.B) == null || (cVar = bVar.K2) == null) {
            return null;
        }
        if (!p70.q.H(cVar.H, "/mobile/zazzy-canyon") || bVar.K1) {
            cVar = null;
        }
        if (cVar != null) {
            return cVar.C;
        }
        return null;
    }
}
