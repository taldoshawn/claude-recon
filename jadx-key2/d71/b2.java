package d71;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class b2 {
    public static final b2 F = new b2(new d68.dn(16), new d68.dn(17), new d68.dn(18));
    public final Object B;
    public final Object C;
    public Object D;

    public /* synthetic */ b2(Object obj, Object obj2, Object obj3) {
        this.B = obj;
        this.C = obj2;
        this.D = obj3;
    }

    public boolean B(String str) {
        if (!p70.q.H((String) this.B, "https")) {
            return false;
        }
        String str2 = (String) this.C;
        String lowerCase = null;
        if (str2 != null) {
            lowerCase = str2.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        if (!p70.q.H(lowerCase, str)) {
            return false;
        }
        Integer num = (Integer) this.D;
        if (num != null) {
            return num != null && num.intValue() == 443;
        }
        return true;
    }
}
