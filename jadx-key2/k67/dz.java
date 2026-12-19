package k67;

import d98.c13;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dz {
    public static final dk B = new dk((byte) 8);
    public static final h9.b7 C = new h9.b7(new dk((byte) 9), (byte) 0);

    public static final h9.cs B(p69.b bVar, h9.m mVar) {
        boolean zL = ((h9.bf) mVar).L(bVar);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new b70.b0(bVar, (byte) 18);
            bfVar.CQ(objBV);
        }
        return bc_.B2(C, bVar, B, (p69.g) objBV, bfVar, 390);
    }

    public static final p69.b C(h9.m mVar) {
        return (p69.b) ((h9.bf) mVar).Q(C);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final e4.cz D(e4.cz czVar, e6.b8 b8Var, h9.m mVar, int i) {
        boolean z;
        if (((i & 112) ^ 48) <= 32 || !((h9.bf) mVar).L(b8Var)) {
            z = (i & 48) == 32;
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (z || objBV == h9.l.B) {
            objBV = new c13(b8Var, (byte) 11);
            bfVar.CQ(objBV);
        }
        return F(czVar, (p69.g) objBV, bfVar, i & 14);
    }

    public static final e4.cz F(e4.cz czVar, p69.g gVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(673207779);
        p69.b bVarC = C(bfVar);
        if (bVarC == B) {
            bfVar.Z(false);
            return czVar;
        }
        o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = h0.ct.M(0, bfVar);
        }
        h9.cf cfVar = (h9.cf) objBV;
        h9.c6 c6VarBS = h9.j.BS(gVar, bfVar);
        boolean zL = bfVar.L(c6VarBS) | bfVar.L(bVarC);
        Object objBV2 = bfVar.BV();
        if (zL || objBV2 == bsVar) {
            objBV2 = new g32.b((Object) bVarC, (Object) cfVar, (Object) c6VarBS, (p58.f) null, (byte) 26);
            bfVar.CQ(objBV2);
        }
        h9.j.L(bfVar, bVarC, (p69.j) objBV2);
        boolean z = true;
        if ((((i & 14) ^ 6) <= 4 || !bfVar.L(czVar)) && (i & 6) != 4) {
            z = false;
        }
        boolean zL2 = bfVar.L(bVarC) | z | bfVar.L(dVar);
        Object objBV3 = bfVar.BV();
        if (zL2 || objBV3 == bsVar) {
            objBV3 = new d0(czVar, new cw(new k17.p(dVar, cfVar, bVarC, (byte) 27)));
            bfVar.CQ(objBV3);
        }
        e4.cz czVar2 = (e4.cz) objBV3;
        bfVar.Z(false);
        return czVar2;
    }
}
