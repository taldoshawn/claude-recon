package l20;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ft {
    public static final fs B(int i, String str) {
        fs.b bVar;
        int iX = d2.fn.X(i);
        if (iX == 0) {
            bVar = new fs.b(str, true, "once", null, null, 24);
        } else if (iX == 1) {
            bVar = new fs.b(str, true, "once", null, new fs.c(), 8);
        } else if (iX != 2) {
            bVar = iX != 3 ? new fs.b(str, false, null, "not_shown", null, 20) : new fs.b(str, false, null, "declined", null, 20);
        } else {
            bVar = new fs.b(str, true, "always", null, null, 24);
        }
        return new fs(bVar);
    }
}
