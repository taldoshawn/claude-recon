package h29;

import d00.dl;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c6 {
    public static final long B;
    public static final long C;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(15, p80.m.MINUTES);
        C = p80.l.W(2, p80.m.SECONDS);
    }

    public static final dl D(d00.b5 b5Var) {
        d00.bx bxVar = b5Var.G;
        if (bxVar instanceof dl) {
            return (dl) bxVar;
        }
        return null;
    }
}
