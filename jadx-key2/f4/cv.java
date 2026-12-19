package f4;

import f34.qb;

/* JADX INFO: loaded from: classes.dex */
public abstract class cv {
    public static final String B = p79.b5.C0("H", 10);

    public static long B(n4.bs bsVar, o6.d dVar, n8.n nVar, o1.c cVar) {
        n4.b bVarC = C(bsVar, dVar, nVar, cVar, 1, false);
        return (((long) c8.S(bVarC.H)) & 4294967295L) | (((long) c8.S(bVarC.B.H())) << 32);
    }

    public static final n4.b C(n4.bs bsVar, o6.d dVar, n8.n nVar, o1.c cVar, int i, boolean z) {
        String strC9 = p52.b2.C9(p76.v.X(0, i), "\n", null, null, new qb((byte) 18), 30);
        p52.b9 b9Var = p52.b9.CF;
        return new n4.b(new n4.c(strC9, bsVar, b9Var, b9Var, nVar, cVar, dVar, z), i, 1, o6.c.C(0, 0, 0, 0, 15));
    }
}
