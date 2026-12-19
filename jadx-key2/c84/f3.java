package c84;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f3 extends g51.c {
    public static final f4 H = null;
    public static final String a = "com.anthropic.claude.api.chat.RefusalStopDetails\ncategory\nexplanation\nretry_suggestion\nlearn_more_url\nurls\nCn?Tn?Tn?Mn?Tl[m5";
    public final String B;
    public final String C;
    public final d3 D;
    public final String F;
    public final List G;
    public c8 JX;
    public f2 JZ;

    public f3(String str, String str2, d3 d3Var, String str3, List list, c8 c8Var, f2 f2Var) {
        this.B = str;
        this.C = str2;
        this.D = d3Var;
        this.F = str3;
        this.G = list;
        this.JX = c8Var;
        this.JZ = f2Var;
    }

    public static Object a(int i, Object obj) {
        f3 f3Var = (f3) obj;
        f3Var.JX = null;
        f3Var.JZ = null;
        return null;
    }

    @Override // g51.c
    public final Object B37() {
        return new Object[]{this.B, this.C, this.D, this.F, this.G, this.JX, this.JZ};
    }
}
