package f4;

import f36.q8;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final p51.k B;

    static {
        p52.b9 b9Var = p52.b9.CF;
        B = new p51.k(b9Var, b9Var);
    }

    public static final void B(n4.l lVar, List list, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1794596951);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(lVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(list) : bfVar.N(list) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            int size = list.size();
            for (int i39 = 0; i39 < size; i39++) {
                n4.j jVar = (n4.j) list.get(i39);
                p69.k kVar = (p69.k) jVar.B;
                int i100 = jVar.C;
                int i101 = jVar.D;
                Object objBV = bfVar.BV();
                if (objBV == h9.l.B) {
                    objBV = b.B;
                    bfVar.CQ(objBV);
                }
                m1.c7 c7Var = (m1.c7) objBV;
                int iHashCode = Long.hashCode(bfVar.BV);
                i9.j jVarS = bfVar.S();
                j6.w wVarD = j6.b.D(bfVar, j6.s.CF);
                m3.h.JN.getClass();
                bfVar.CJ();
                if (bfVar.BT) {
                    bfVar.R(m3.b9.L4);
                } else {
                    bfVar.CT();
                }
                h9.j.BW(bfVar, c7Var, m3.g.G);
                h9.j.BW(bfVar, jVarS, m3.g.F);
                h9.j.BW(bfVar, Integer.valueOf(iHashCode), m3.g.H);
                h9.j.BR(bfVar);
                h9.j.BW(bfVar, wVarD, m3.g.D);
                kVar.invoke(lVar.subSequence(i100, i101).CG, bfVar, 0);
                bfVar.Z(true);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new q8(lVar, list, i, (byte) 25);
        }
    }
}
