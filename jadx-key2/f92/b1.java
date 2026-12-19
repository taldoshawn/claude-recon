package f92;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b1 {
    public static final c89.cp B(h6 h6Var, c84.d3 d3Var, c84.d3 d3Var2, String str) {
        if (d3Var == null || d3Var2 == null) {
            return null;
        }
        String str2 = h6Var.D;
        if (str2 == null || str2.length() == 0) {
            str2 = null;
        }
        String str3 = h6Var.B;
        if (str3 == null || str3.length() == 0) {
            str3 = null;
        }
        String str4 = h6Var.F;
        String str5 = null;
        if (str4 != null && str4.length() != 0) {
            str5 = str4;
        }
        return new c89.cp(d3Var, d3Var2, str, str2, str3, str5, h6Var.C);
    }
}
