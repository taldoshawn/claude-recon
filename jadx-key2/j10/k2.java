package j10;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class k2 {
    public static final /* synthetic */ k2 B = new k2();
    public static final long C;

    static {
        Iterator it = new p76.n(1, 5, 1).iterator();
        long jMin = 0;
        while (((p76.m) it).CH) {
            jMin += Math.min(((1 << ((p52.bh) it).nextInt()) - 1) * 1000, 31000L);
        }
        C = jMin;
    }
}
