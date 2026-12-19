package i22;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bq {
    public static final p79.v B = new p79.v("[a-zA-Z0-9-!#$%&'*+.^_`{|}~]+/[a-zA-Z0-9-!#$%&'*+.^_`{|}~]+");
    public static final p79.v C = new p79.v(";[\\s]*(?:[a-zA-Z0-9-!#$%&'*+.^_`{|}~]+=(?:[a-zA-Z0-9-!#$%&'*+.^_`{|}~]+|\"[^\"]*\"))?");

    public static final boolean B(String str) {
        if (!C(str)) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!b9.J(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static final boolean C(String str) {
        p79.s sVarF = B.F(str, 0);
        if (sVarF != null) {
            int i = sVarF.D().CG;
            while (true) {
                int i24 = i + 1;
                if (i24 >= str.length()) {
                    return true;
                }
                p79.s sVarF2 = C.F(str, i24);
                if (sVarF2 != null) {
                    i = sVarF2.D().CG;
                }
            }
        }
        return false;
    }
}
