package k67;

/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {
    public static final long B;
    public static final h9.b7 C;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(300, p80.m.MILLISECONDS);
        C = new h9.b7(new dk((byte) 10), (byte) 1);
    }

    public static final void B(fz fzVar, p69.b bVar, i9.d dVar, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-192003842);
        int i39 = i;
        if ((i & 6) == 0) {
            int i100 = 2;
            if ((i24 & 1) == 0 && bfVar.N(fzVar)) {
                i100 = 4;
            }
            i39 = i100 | i;
        }
        int i101 = i24 & 2;
        if (i101 != 0) {
            i39 |= 48;
        } else if ((i & 48) == 0) {
            i39 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.N(dVar) ? 256 : 128;
        }
        if (bfVar.C1((i39 & 147) != 146, i39 & 1)) {
            bfVar.C6();
            if ((i & 1) == 0 || bfVar.BC()) {
                if ((i24 & 1) != 0) {
                    fzVar = (fz) bfVar.Q(C);
                    i39 &= -15;
                }
                if (i101 != 0) {
                    Object objBV = bfVar.BV();
                    if (objBV == h9.l.B) {
                        objBV = new d37.db((byte) 26);
                        bfVar.CQ(objBV);
                    }
                    bVar = (p69.b) objBV;
                }
            } else {
                bfVar.C4();
                if ((i24 & 1) != 0) {
                    i39 &= -15;
                }
            }
            bfVar.B0();
            if (fzVar == null || ((Boolean) fzVar.B.getValue()).booleanValue() || ((Boolean) bVar.invoke()).booleanValue()) {
                bfVar.CD(167908199);
                d98.fq.W((i39 >> 6) & 14, dVar, bfVar, false);
            } else {
                bfVar.CD(910195524);
                bfVar.Z(false);
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b00.m(fzVar, bVar, dVar, i, i24);
        }
    }
}
