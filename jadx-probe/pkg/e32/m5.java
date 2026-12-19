package e32;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class m5 {
    public static final m5 CF;
    public static final m5 CG;
    public static final /* synthetic */ m5[] CH;

    static {
        m5 m5Var = new m5("Tap", 0);
        CF = m5Var;
        m5 m5Var2 = new m5("Hold", 1);
        CG = m5Var2;
        CH = new m5[]{m5Var, m5Var2};
    }

    public static m5[] values() {
        return (m5[]) CH.clone();
    }
}
