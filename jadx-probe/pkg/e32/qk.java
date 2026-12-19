package e32;

import d98.bm0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class qk {
    public static final d2.bs B;

    static {
        d3.ck ckVar = new d3.ck(0.86f, 420.0f, new o6.m(4294967297L));
        d3.d9 d9VarB7 = d3.h.B7(150, 0, d3.bd.F, 2);
        B = new d2.bs(d2.c5.V(ckVar, new e29.v((byte) 25)).B(d2.c5.H(d9VarB7, 0.01f)), d2.c5.B0(ckVar, new e29.v((byte) 26)).B(d2.c5.K(d9VarB7, 0.0f, 2)), new d2.fg(false, new km((byte) 3)), 4);
    }

    public static final void B(String str, j6.w wVar, p69.k kVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1251479989);
        int iGB = g51.d.GB(bfVar, kVar, i, g51.d.B5(bfVar, wVar, i, i24, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            if ((i24 & 2) != 0) {
                wVar = j6.s.CF;
            }
            d2.r.B((iGB & 14) | 1597824 | (iGB & 112), 32, bfVar, bfVar.Q(m4.cm.N) == o6.r.CG ? j6.b.F : j6.b.D, wVar, str, "rolling text", (p69.g) g51.r.C(bfVar, false, new e29.v((byte) 27)), null, i9.k.G(1995583969, new bm0(kVar, (byte) 2), bfVar));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new qh(str, wVar, kVar, i, i24, (byte) 0);
        }
    }

    public static final Object C(int i, g51.l lVar) {
        float f = i;
        j6.x xVar = (j6.x) lVar.getContext().F0(j6.c.K4);
        Object objV = p90.b9.V((long) ((xVar != null ? xVar.BH() : 1.0f) * f), lVar);
        return objV == p59.b.CF ? objV : p51.b2.B;
    }

    public static final String D(String str, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.j.BH(str);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        h9.j.L(bfVar, str, (p69.j) g51.r.C(bfVar, bfVar.L(str), new qj(str, c6Var)));
        return (String) c6Var.getValue();
    }
}
