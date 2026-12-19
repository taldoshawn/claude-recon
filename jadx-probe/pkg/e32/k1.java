package e32;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k1 {
    public static final long B;
    public static final long C;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        B = p80.l.W(10, mVar);
        C = p80.l.W(5, mVar);
    }

    public static final long C(long j, int i) {
        int i24 = n4.br.D;
        return n4.bg.B(((int) (j >> 32)) + i, ((int) (j & 4294967295L)) + i);
    }

    public static final long D() {
        return B;
    }

    public static final e37.j F(e37.j jVar) {
        if (jVar == null || jVar.P == null) {
            return null;
        }
        return jVar;
    }
}
