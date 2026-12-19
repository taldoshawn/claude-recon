package k67;

/* JADX INFO: loaded from: classes.dex */
public abstract class d3 {
    public static final h9.b7 B = new h9.b7(new k65.c5((byte) 16), (byte) 1);
    public static final h9.b7 C = new h9.b7(new k65.c5((byte) 17), (byte) 1);
    public static final h9.b7 D = new h9.b7(new k65.c5((byte) 18), (byte) 1);
    public static final h9.b7 F = new h9.b7(new k65.c5((byte) 19), (byte) 1);
    public static final h9.b7 G = new h9.b7(new k65.c5((byte) 20), (byte) 1);

    public static final j6.w B(j6.w wVar, h9.m mVar) {
        j6.w wVarS;
        h9.bf bfVar = (h9.bf) mVar;
        p69.b bVar = (p69.b) bfVar.Q(G);
        if (bVar == null) {
            bfVar.CD(1610119574);
            bfVar.Z(false);
            wVarS = null;
        } else {
            bfVar.CD(1610119575);
            boolean zL = bfVar.L(bVar);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new b70.b0(bVar, (byte) 25);
                bfVar.CQ(objBV);
            }
            wVarS = k3.k.S(wVar, (p69.g) objBV);
            bfVar.Z(false);
        }
        return wVarS == null ? wVar : wVarS;
    }

    public static final j6.w C(j6.w wVar, h9.m mVar) {
        j6.w wVarS;
        j6.w wVarTS;
        h9.bf bfVar = (h9.bf) mVar;
        p69.g gVar = (p69.g) bfVar.Q(D);
        if (gVar == null) {
            bfVar.CD(1087550312);
            bfVar.Z(false);
        } else {
            bfVar.CD(1087550313);
            boolean zL = bfVar.L(gVar);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                objBV = new d3.cr(gVar, (byte) 28);
                bfVar.CQ(objBV);
            }
            h9.j.J(gVar, (p69.g) objBV, bfVar);
            bfVar.Z(false);
        }
        d2 d2Var = (d2) bfVar.Q(C);
        if (d2Var != null && (wVarTS = wVar.TS(d2Var.B)) != null) {
            wVar = wVarTS;
        }
        p69.g gVar2 = (p69.g) bfVar.Q(B);
        return (gVar2 == null || (wVarS = k3.k.S(wVar, gVar2)) == null) ? wVar : wVarS;
    }

    public static final e4.cz D(float f, h9.m mVar, int i) {
        p69.b bVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(1250056931);
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        d2 d2Var = (d2) bfVar.Q(C);
        if (d2Var == null || (bVar = d2Var.C) == null) {
            e4.d3 d3VarD = e4.q.D(0.0f, 0.0f, 0.0f, f, 7);
            bfVar.Z(false);
            return d3VarD;
        }
        boolean zL = bfVar.L(bVar) | bfVar.H(f);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new cw(new g82.cs(f, bVar));
            bfVar.CQ(objBV);
        }
        e4.cz czVar = (e4.cz) objBV;
        bfVar.Z(false);
        return czVar;
    }
}
