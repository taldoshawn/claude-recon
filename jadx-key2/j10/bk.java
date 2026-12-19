package j10;

import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public abstract class bk {
    public static final d98.pv B = new d98.pv((byte) 11, 3, null);
    public static final long C;
    public static final long D;
    public static final Set F;

    static {
        p80.h hVar = p80.j.CG;
        C = p80.l.W(150, p80.m.SECONDS);
        D = p80.l.W(2, p80.m.MINUTES);
        F = p52.t.D9(new String[]{"download", "unsupported"});
    }

    public static final long B(long j) {
        return ((j / 3) * 4) + 4;
    }

    public static final d98.pv F() {
        return B;
    }
}
