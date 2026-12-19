package d37;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class gq {
    public static final HashSet B;

    static {
        HashSet hashSet = new HashSet();
        p52.d dVar = new p52.d(i67.m.CH, (byte) 0);
        while (dVar.hasNext()) {
            hashSet.add(((i67.m) dVar.next()).CF);
        }
        B = hashSet;
    }

    public static final void B(h9.m mVar, int i) {
        h9.ct ctVarB5;
        b7.b7 b7Var;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-429543400);
        if (bfVar.C1(i != 0, i & 1)) {
            g16.b2 b2VarB = g17.b.B(bfVar);
            boolean zL = bfVar.L(b2VarB);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = (i67.x) b2VarB.J(i67.x.class, null);
                bfVar.CQ(objBV);
            }
            i67.x xVar = (i67.x) objBV;
            if (xVar == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    b7Var = new b7.b7(i, (byte) 3);
                }
            } else {
                Set set = i67.x.B5;
                C(xVar, null, null, bfVar, 8);
            }
            ctVarB5.F = b7Var;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            b7Var = new b7.b7(i, (byte) 4);
            ctVarB5.F = b7Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0091  */
    public static final void C(i67.x xVar, g29.d dVar, g74.n nVar, h9.m mVar, int i) {
        int i24;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1414071376);
        int i39 = i;
        if ((i & 6) == 0) {
            i39 = ((i & 8) == 0 ? bfVar.L(xVar) : bfVar.N(xVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i39 |= 16;
        }
        if ((i & 384) == 0) {
            i39 |= 128;
        }
        if (bfVar.C1((i39 & 147) != 146, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                dVar = (g29.d) g17.b.C(g29.d.class, bfVar);
                nVar = (g74.n) g17.b.C(g74.n.class, bfVar);
                i24 = i39 & (-1009);
            } else {
                bfVar.C4();
                i24 = i39 & (-1009);
            }
            bfVar.B0();
            g74.b1 b1Var = (g74.b1) bfVar.Q(g74.p.B);
            h9.c6 c6VarBS = h9.j.BS(i62.bl.B(bfVar), bfVar);
            boolean zN = bfVar.N(nVar) | bfVar.L(c6VarBS) | bfVar.L(b1Var);
            int i100 = i24 & 14;
            if (i100 != 4) {
                z = false;
                if ((i24 & 8) != 0 && bfVar.N(xVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z8 = z | zN;
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (z8 || objBV == bsVar) {
                objBV = new d2.c3((Object) xVar, (Object) c6VarBS, (Object) b1Var, (Object) nVar, (byte) 6);
                bfVar.CQ(objBV);
            }
            Set set = i67.x.B5;
            h9.j.G(xVar, nVar, b1Var, (p69.g) objBV, bfVar);
            boolean zN2 = bfVar.N(dVar);
            boolean z10 = true;
            if (i100 != 4 && ((i24 & 8) == 0 || !bfVar.N(xVar))) {
                z10 = false;
            }
            boolean z11 = z10 | zN2;
            Object objBV2 = bfVar.BV();
            if (z11 || objBV2 == bsVar) {
                objBV2 = new c62.b9(dVar, xVar, null, (byte) 2);
                bfVar.CQ(objBV2);
            }
            h9.j.P(xVar, dVar, (p69.j) objBV2, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.k((Object) xVar, (Object) dVar, (Object) nVar, i, (byte) 4);
        }
    }

    public static Object D(h29.b7 b7Var, c67.bq bqVar) {
        Object objBT = bqVar.CG;
        p51.j.F(objBT);
        if (!bqVar.CH) {
            bqVar.CH = true;
            b7Var.getClass();
            objBT = b7Var.BT(new h29.b1(b7Var, bqVar, (byte) 1));
            Object obj = p59.b.CF;
            if (objBT == obj) {
                return obj;
            }
        }
        Set set = (Set) objBT;
        p52.d dVar = new p52.d(i67.m.CH, (byte) 0);
        while (dVar.hasNext()) {
            Object next = dVar.next();
            if (set.contains(((i67.m) next).CF)) {
                return next;
            }
        }
        return null;
    }
}
