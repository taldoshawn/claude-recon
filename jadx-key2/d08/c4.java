package d08;

/* JADX INFO: loaded from: classes2.dex */
public final class c4 {
    public static final String a = "com.anthropic.claude.api.mcp.McpResource\nname\nuri\ndescription\ndisplayName\nmimeType\nhidden\nc:T:Tn?Tn?Tn?Tf?Z";
    public final String B;
    public final String C;
    public final String D;
    public final String F;
    public final String G;
    public final Boolean H;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c4)) {
            return false;
        }
        c4 c4Var = (c4) obj;
        return p70.q.H(this.B, c4Var.B) && p70.q.H(this.C, c4Var.C) && p70.q.H(this.D, c4Var.D) && p70.q.H(this.F, c4Var.F) && p70.q.H(this.G, c4Var.G) && p70.q.H(this.H, c4Var.H);
    }

    public final int hashCode() {
        int iF = e8.l.F(this.B.hashCode() * 31, 31, this.C);
        String str = this.D;
        int iHashCode = (iF + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.F;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.G;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Boolean bool = this.H;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }
}
