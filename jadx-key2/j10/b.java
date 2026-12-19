package j10;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends g51.c {
    public static final Set JX = p52.t.D9(new String[]{"txt", "csv", "log"});
    public final String B;
    public final Long C;
    public final boolean D;
    public final String F;
    public final String G;
    public final boolean H;
    public final boolean J;
    public final Integer K;
    public final Integer L;
    public final boolean M;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ b(String str, Long l, boolean z, String str2, String str3, boolean z8, Integer num, Integer num2, boolean z10, int i) {
        l = (i & 2) != 0 ? null : l;
        str2 = (i & 8) != 0 ? null : str2;
        boolean z11 = true;
        if ((i & 32) != 0 && l == null) {
            z11 = false;
        }
        this(str, l, z, str2, str3, z11, (i & 64) != 0 ? false : z8, (i & 128) != 0 ? null : num, (i & 256) != 0 ? null : num2, (i & 512) != 0 ? false : z10);
    }

    public final String B38() {
        String strF0 = p79.x.F0(getFileName(), '.', "");
        if (strF0.length() == 0) {
            return null;
        }
        return strF0;
    }

    public final boolean B39() {
        Set set = g25.b4.B;
        String strB38 = B38();
        String lowerCase = null;
        if (strB38 != null) {
            lowerCase = strB38.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        }
        return p52.b2.BQ(set, lowerCase);
    }

    public final String getFileName() {
        String str = this.B;
        String strF0 = p79.x.F0(str, '/', str);
        String strF1 = p79.x.F0(strF0, '\\', strF0);
        return strF1.length() == 0 ? this.B : strF1;
    }

    public b(String str, Long l, boolean z, String str2, String str3, boolean z8, boolean z10, Integer num, Integer num2, boolean z11) {
        this.B = str;
        this.C = l;
        this.D = z;
        this.F = str2;
        this.G = str3;
        this.H = z8;
        this.J = z10;
        this.K = num;
        this.L = num2;
        this.M = z11;
    }
}
