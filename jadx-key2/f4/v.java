package f4;

import f36.q8;

/* JADX INFO: loaded from: classes.dex */
public final class v implements g3.n {
    public static final v B = new v();

    @Override // g3.n
    public final void B(p69.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-2101003086);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(jVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(this) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            ((i9.d) jVar).invoke(bfVar, Integer.valueOf(i24 & 14));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new q8(this, (i9.d) jVar, i, (byte) 26);
        }
    }
}
