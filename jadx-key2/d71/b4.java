package d71;

/* JADX INFO: loaded from: classes.dex */
public final class b4 implements p69.l {
    public static final b4 CF = new b4();

    @Override // p69.l
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        j6.w wVarTS;
        g95.p pVar;
        long j = ((k3.b1) obj).B;
        f3.c cVar = (f3.c) obj2;
        int iIntValue = ((Number) obj4).intValue();
        h9.bf bfVar = (h9.bf) ((h9.m) obj3);
        bfVar.CD(229827083);
        k65.bb bbVar = (k65.bb) bfVar.Q(k65.b3.C);
        if (bbVar == null) {
            bfVar.CD(600810329);
            bfVar.Z(false);
            pVar = null;
        } else {
            bfVar.CD(600810330);
            k65.bd bdVarC9 = p6.f.C9(bbVar, j, cVar, false, bfVar, (iIntValue << 3) & 1008, 4);
            boolean zL = bfVar.L(bbVar) | bfVar.L(bdVarC9);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                if (bdVarC9 == null || (wVarTS = bdVarC9.D().TS(bdVarC9.B1())) == null) {
                    wVarTS = j6.s.CF;
                }
                objBV = new g95.p(wVarTS, bdVarC9 != null ? bdVarC9.X() : null, new d68.k5(bbVar, bdVarC9, (byte) 14));
                bfVar.CQ(objBV);
            }
            pVar = (g95.p) objBV;
            bfVar.Z(false);
        }
        bfVar.Z(false);
        return pVar;
    }
}
