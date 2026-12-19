package d08;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class v extends g51.c {
    public static final bw H = null;
    public static final k32.cd J = null;
    public static final String a = "com.anthropic.claude.api.mcp.CreateMcpRemoteServerRequest\nname\nurl\nattestations\nmcp_directory_server_uuid\nadditional_install\nc:T:Tl[m5nVm6?#0n?Z";
    public final String B;
    public final String C;
    public final List D;
    public final String F;
    public final Boolean G;

    public v(String str, String str2, String str3, Boolean bool, int i) {
        str3 = (i & 8) != 0 ? null : str3;
        bool = (i & 16) != 0 ? null : bool;
        this.B = str;
        this.C = str2;
        this.D = p52.b9.CF;
        this.F = str3;
        this.G = bool;
    }

    public static Object a(int i, Object obj) {
        return k32.cc.B;
    }

    public final String toString() {
        int length = this.B.length();
        String strB = ck.B(this.C);
        String str = this.F;
        if (str == null) {
            str = null;
        }
        return "CreateMcpRemoteServerRequest(name=[" + length + " chars], url=" + strB + ", mcp_directory_server_uuid=" + str + ", additional_install=" + this.G + ")";
    }
}
