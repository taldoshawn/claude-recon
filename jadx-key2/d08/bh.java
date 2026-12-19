package d08;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class bh extends g51.c {
    public static final c91.c4 G = null;
    public static final String a = "com.anthropic.claude.api.mcp.McpAppToolResult\ncontent\nisError\nstructuredContent\nmeta\nc:[m4zZn?Ìn?Ì";
    public final List B;
    public final boolean C;
    public final q14.b4 D;
    public final q14.b4 F;

    public /* synthetic */ bh(List list, q14.b4 b4Var, q14.b4 b4Var2, int i) {
        this(list, false, (i & 4) != 0 ? null : b4Var, (i & 8) != 0 ? null : b4Var2);
    }

    public final boolean B38() {
        q14.b4 b4Var;
        if (!this.C) {
            return false;
        }
        q14.b4 b4Var2 = this.F;
        q14.n nVar = b4Var2 != null ? (q14.n) b4Var2.get("error_type") : null;
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        String strB = null;
        if (b9Var != null) {
            if (!b9Var.D()) {
                b9Var = null;
            }
            if (b9Var != null) {
                strB = b9Var.B();
            }
        }
        return (!p70.q.H(strB, "tool_error") || (b4Var = this.D) == null || b4Var.CF.isEmpty()) ? false : true;
    }

    public bh(List list, boolean z, q14.b4 b4Var, q14.b4 b4Var2) {
        this.B = list;
        this.C = z;
        this.D = b4Var;
        this.F = b4Var2;
    }
}
