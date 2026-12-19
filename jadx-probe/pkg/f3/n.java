package f3;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final l B = B(50);

    public static final l B(int i) {
        j jVar = new j(i);
        return new l(jVar, jVar, jVar, jVar);
    }

    public static final l C(float f) {
        g gVar = new g(f);
        return new l(gVar, gVar, gVar, gVar);
    }

    public static final l D(float f, float f22, float f59, float f83) {
        return new l(new g(f), new g(f22), new g(f59), new g(f83));
    }

    public static l F(float f, float f22, float f59, float f83, int i) {
        if ((i & 1) != 0) {
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            f22 = 0.0f;
        }
        if ((i & 4) != 0) {
            f59 = 0.0f;
        }
        if ((i & 8) != 0) {
            f83 = 0.0f;
        }
        return D(f, f22, f59, f83);
    }
}
