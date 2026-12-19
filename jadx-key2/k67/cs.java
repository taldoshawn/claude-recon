package k67;

/* JADX INFO: loaded from: classes2.dex */
public abstract class cs {
    public static final h9.b7 B = new h9.b7(new k65.c5((byte) 11), (byte) 1);
    public static final h9.b7 C = new h9.b7(new k65.c5((byte) 12), (byte) 1);
    public static final h9.b7 D = new h9.b7(new k65.c5((byte) 13), (byte) 1);
    public static final h9.b7 F = new h9.b7(new k65.c5((byte) 14), (byte) 0);
    public static final h9.b7 G = new h9.b7(new k65.c5((byte) 15), (byte) 1);

    public static final h9.cs B(p69.j jVar, h9.m mVar) {
        h9.c6 c6VarBS = h9.j.BS(jVar, mVar);
        b bVarB8 = bc_.B8(mVar);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(bVarB8);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new g1(new e32.d1(c6VarBS, (byte) 5), bVarB8);
            bfVar.CQ(objBV);
        }
        return F.B((g1) objBV);
    }
}
