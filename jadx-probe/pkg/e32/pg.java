package e32;

import d54.ss;

/* JADX INFO: loaded from: classes4.dex */
public abstract class pg {
    public static final h9.b7 B = new h9.b7(new bq((byte) 13), (byte) 1);
    public static final long C;

    static {
        p80.h hVar = p80.j.CG;
        C = p80.l.W(3, p80.m.SECONDS);
    }

    public static final h9.b7 B() {
        return B;
    }

    public static final j6.w C(j6.w wVar, h9.m mVar, int i) {
        j6.w wVarG;
        h9.bf bfVar = (h9.bf) mVar;
        k51.bz bzVar = (k51.bz) bfVar.Q(B);
        if (bzVar == null) {
            bfVar.CD(-1783202209);
            bfVar.Z(false);
            wVarG = null;
        } else {
            bfVar.CD(-1783202208);
            wVarG = k51.c0.G(wVar, bzVar, bfVar, i & 14);
            bfVar.Z(false);
        }
        return wVarG == null ? wVar : wVarG;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003c  */
    public static final j6.w D(j6.w wVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-2044447206);
        k51.bz bzVar = (k51.bz) bfVar.Q(B);
        if (bzVar == null) {
            bfVar.Z(false);
            return wVar;
        }
        boolean zL = bfVar.L(bzVar);
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (zL || objBV == bsVar) {
            if (!bzVar.G.isEmpty()) {
                z = p80.j.J(p80.v.K(bzVar.H), C) >= 0;
            }
            objBV = Boolean.valueOf(z);
            bfVar.CQ(objBV);
        }
        boolean zBooleanValue = ((Boolean) objBV).booleanValue();
        k61.h hVarBJ = k26.h.BJ(bfVar);
        m4.dt dtVar = (m4.dt) bfVar.Q(m4.cm.X);
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = ss.R(bfVar);
        }
        k61.cp cpVar = (k61.cp) objBV2;
        h9.j.L(bfVar, bzVar, (p69.j) g51.r.C(bfVar, bfVar.M(zBooleanValue) | bfVar.L(hVarBJ) | bfVar.L(dtVar) | bfVar.N(cpVar), new d37.hw(zBooleanValue, (Object) hVarBJ, (Object) dtVar, (Object) cpVar, (byte) 9)));
        j6.w wVarB = k61.cn.B(k51.c0.P(wVar, bzVar, bfVar, i & 14), cpVar);
        bfVar.Z(false);
        return wVarB;
    }
}
