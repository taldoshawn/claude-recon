package d08;

/* JADX INFO: loaded from: classes.dex */
public final class cd extends g51.c {
    public static final String a = "com.anthropic.claude.api.mcp.McpToolMeta\nui\nui/resourceUri\nanthropic/requiresUserInteraction\ncn?#0n?#1n?#2";
    public final cf B;
    public final String C;
    public final Boolean D;

    public static Object a(int i, Object obj) {
        if (i != 0) {
            return i != 1 ? d2.G : d0.G;
        }
        return d4.G;
    }

    public final String B38() {
        String str;
        cf cfVar = this.B;
        if (cfVar == null || (str = cfVar.B) == null) {
            str = this.C;
        }
        if (str == null || !p79.b5.C5(str, "ui://", false)) {
            return null;
        }
        return str;
    }
}
