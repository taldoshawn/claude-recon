package d37;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {
    public static final long B;
    public static final long C;
    public static final List D;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(250, p80.m.MILLISECONDS);
        p80.m mVar = p80.m.SECONDS;
        C = p80.l.W(2, mVar);
        D = p52.v.T(new p80.j(p80.l.W(6, mVar)), new p80.j(p80.l.W(70, mVar)), new p80.j(p80.l.W(70, mVar)), new p80.j(p80.l.W(6, mVar)));
    }

    /* JADX WARN: Code duplicated, block: B:48:0x008b  */
    public static final void B(p69.b bVar, p69.b bVar2, p69.b bVar3, g20.b bVar4, e59.h hVar, e59.j jVar, d44.bw bwVar, l04.f2 f2Var, d44.h4 h4Var, d44.fp fpVar, p69.g gVar, h9.m mVar, int i, int i24) {
        boolean z;
        int i39;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1524433356);
        int i100 = i;
        if ((i & 6) == 0) {
            i100 = (bfVar.N(bVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i100 |= bfVar.N(bVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i100 |= bfVar.N(bVar3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i100 |= 1024;
        }
        if ((i & 24576) == 0) {
            i100 |= 8192;
        }
        if ((196608 & i) == 0) {
            i100 |= 65536;
        }
        if ((1572864 & i) == 0) {
            i100 |= 524288;
        }
        if ((12582912 & i) == 0) {
            i100 |= 4194304;
        }
        if ((100663296 & i) == 0) {
            i100 |= 33554432;
        }
        if ((805306368 & i) == 0) {
            i100 |= 268435456;
        }
        int i101 = i24;
        if ((i24 & 6) == 0) {
            i101 = i24 | 2;
        }
        if ((306783379 & i100) == 306783378) {
            z = (i101 & 3) != 2;
        }
        if (bfVar.C1(z, i100 & 1)) {
            bfVar.C6();
            int i102 = i & 1;
            h9.bs bsVar = h9.l.B;
            if (i102 == 0 || bfVar.BC()) {
                bVar4 = (g20.b) g17.b.C(g20.b.class, bfVar);
                hVar = (e59.h) g17.b.C(e59.h.class, bfVar);
                jVar = (e59.j) g17.b.C(e59.j.class, bfVar);
                bwVar = (d44.bw) g17.b.C(d44.bw.class, bfVar);
                f2Var = (l04.f2) g17.b.C(l04.f2.class, bfVar);
                h4Var = (d44.h4) g17.b.C(d44.h4.class, bfVar);
                fpVar = p6.f.C8(bfVar);
                i39 = i100 & (-2147482625);
                i33.z zVar = (i33.z) g17.b.C(i33.z.class, bfVar);
                boolean zN = bfVar.N(zVar);
                Object objBV = bfVar.BV();
                if (zN || objBV == bsVar) {
                    objBV = new cs(zVar, (byte) 0);
                    bfVar.CQ(objBV);
                }
                gVar = (p69.g) objBV;
            } else {
                bfVar.C4();
                i39 = i100 & (-2147482625);
            }
            bfVar.B0();
            z9.x lifecycle = ((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle();
            boolean zL = bfVar.L(bVar4) | ((i39 & 112) == 32) | bfVar.N(hVar) | bfVar.N(jVar) | bfVar.N(bwVar) | bfVar.N(f2Var) | bfVar.N(h4Var) | bfVar.N(fpVar) | ((i39 & 14) == 4) | bfVar.N(lifecycle) | bfVar.L(gVar) | ((i39 & 896) == 256);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = new cz(lifecycle, gVar, bVar3, bVar2, bVar4, hVar, jVar, bwVar, f2Var, h4Var, fpVar, bVar, null);
                bfVar.CQ(objBV2);
            }
            h9.j.M(bVar2, bVar4, bVar, lifecycle, (p69.j) objBV2, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ct(bVar, bVar2, bVar3, bVar4, hVar, jVar, bwVar, f2Var, h4Var, fpVar, gVar, i, i24);
        }
    }
}
