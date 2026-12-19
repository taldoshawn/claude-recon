package d71;

import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class rm {
    public static final h9.b7 B = new h9.b7(new h6((byte) 16), (byte) 1);
    public static final h9.b7 C = new h9.b7(new h6((byte) 17), (byte) 1);
    public static final long D;

    static {
        p80.h hVar = p80.j.CG;
        D = p80.l.W(1, p80.m.SECONDS);
    }

    public static final void B(h9.m mVar, int i) {
        h9.ct ctVarB5;
        d37.dr drVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-848786552);
        if (bfVar.C1(i != 0, i & 1)) {
            d69.g1 g1Var = (d69.g1) bfVar.Q(C);
            if (g1Var == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    drVar = new d37.dr(i, (byte) 6);
                }
            } else {
                m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
                h9.j.J(g1Var, (p69.g) g51.r.C(bfVar, bfVar.L(g1Var), new h5(g1Var, (byte) 5)), bfVar);
                h9.j.P(g1Var, dtVar, (p69.j) g51.r.C(bfVar, bfVar.L(dtVar) | bfVar.L(g1Var), new d69.fp((Object) dtVar, (Object) g1Var, (byte) 17)), bfVar);
            }
            ctVarB5.F = drVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            drVar = new d37.dr(i, (byte) 7);
            ctVarB5.F = drVar;
        }
    }

    public static final void C(q qVar, h9.dq dqVar, h9.cj cjVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1485285181);
        int iBB = g51.d.BB(bfVar, cjVar, i, g51.d.V(bfVar, dqVar, i, g51.d.H4(bfVar, qVar, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            d69.g1 g1Var = qVar.B;
            if (g1Var.K3.getValue() == null || !g1Var.M0.contains(d68.bg.ReadAloudButton)) {
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    ctVarB5.F = new r9(qVar, dqVar, cjVar, i, (byte) 2);
                    return;
                }
                return;
            }
            m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
            boolean zL = bfVar.L(dtVar) | bfVar.L(g1Var) | g51.r.D(iBB, 32);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new rk(dtVar, g1Var, new p70.b2(), dqVar, (byte) 0);
                bfVar.CQ(objBV);
            }
            p93.p pVarF = F(qVar, cjVar, (p69.b) objBV, bfVar, (iBB & 14) | ((iBB >> 3) & 112));
            p69.j jVarD = rs.D(false, bfVar);
            h9.j.H(g1Var, pVarF, (p69.g) g51.r.C(bfVar, bfVar.L(g1Var) | bfVar.N(pVarF) | bfVar.N(jVarD), new d55.kv((Object) g1Var, (Object) pVarF, (Object) jVarD, (byte) 27)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            ctVarB6.F = new r9(qVar, dqVar, cjVar, i, (byte) 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object D(d69.g1 g1Var, p69.j jVar, d70.bg bgVar) throws Throwable {
        Object obj = bgVar.CG;
        if (bgVar.CH) {
            g1Var = (d69.g1) bgVar.CJ;
            try {
                p51.j.F(obj);
                g1Var.MD.setValue(Boolean.TRUE);
                g1Var.BJ();
                return p51.b2.B;
            } catch (Throwable th) {
                th = th;
                g1Var.MD.setValue(Boolean.TRUE);
                g1Var.BJ();
                throw th;
            }
        }
        p51.j.F(obj);
        p93.p pVarB0 = p93.v.B0(p93.br.D(h9.j.BX(new d68.ch(g1Var, (byte) 26)), new rl((byte) 0, 3, 0 == true ? 1 : 0)));
        p70.b2 b2Var = new p70.b2();
        kj kjVar = new kj(b2Var, g1Var, (byte) 18);
        try {
            p93.cg cgVarBX = h9.j.BX(new d68.ch(g1Var, (byte) 27));
            try {
                d37.fl flVar = new d37.fl(g1Var, b2Var, pVarB0, kjVar, jVar, null, (byte) 1);
                bgVar.CJ = g1Var;
                bgVar.CH = true;
                Object objP = p93.v.P(cgVarBX, flVar, bgVar);
                p59.b bVar = p59.b.CF;
                if (objP == bVar) {
                    return bVar;
                }
                g1Var.MD.setValue(Boolean.TRUE);
                g1Var.BJ();
                return p51.b2.B;
            } catch (Throwable th2) {
                th = th2;
                g1Var.MD.setValue(Boolean.TRUE);
                g1Var.BJ();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0068  */
    /* JADX WARN: Code duplicated, block: B:8:0x0054  */
    public static final p93.p F(q qVar, h9.cj cjVar, p69.b bVar, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        d69.g1 g1Var = qVar.B;
        h9.bf bfVar = (h9.bf) mVar;
        o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
        WeakHashMap weakHashMap = e4.f4.B4;
        e4.f fVar = e4.cx.F(bfVar).D;
        p69.b bVar2 = (p69.b) bfVar.Q(d68.cv.B);
        p69.b bVar3 = (p69.b) bfVar.Q(k67.gg.C);
        h9.c6 c6VarBS = h9.j.BS(bfVar.Q(d68.g3.B), bfVar);
        p93.p pVar = (p93.p) bfVar.Q(B);
        k65.w wVar = (k65.w) bfVar.Q(k65.b3.F);
        if (((i & 14) ^ 6) <= 4 || !bfVar.L(qVar)) {
            z = (i & 6) == 4;
        }
        if (((i & 896) ^ 384) <= 256 || !bfVar.L(bVar)) {
            z8 = (i & 384) == 256;
        }
        boolean zL = bfVar.L(dVar) | z8 | z | bfVar.L(fVar) | bfVar.L(bVar2) | bfVar.L(bVar3) | bfVar.L(pVar) | bfVar.L(wVar);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new d54.lp(h9.j.BX(new d44.f(bVar, g1Var, qVar, wVar, bVar2, bVar3, fVar, dVar, cjVar, c6VarBS)), pVar, new rg((byte) 1, 3, null), (byte) 3);
            bfVar.CQ(objBV);
        }
        return (p93.p) objBV;
    }
}
