package k08;

import java.util.List;
import java.util.Set;
import k32.cc;
import k32.cd;

/* JADX INFO: loaded from: classes2.dex */
public final class bs extends g51.c {
    public static final c F = null;
    public static final String a = "com.anthropic.claude.tool.mcp.ServerListFrame\nservers\ncompletion_filter\nservers_may_be_partial\ncl[m3n?#0n?å";
    public final List B;
    public final b C;
    public final Boolean D;

    public static final class b extends g51.c {
        public static final String a = "com.anthropic.claude.tool.mcp.ServerListFrame.CompletionFilter\napplied\nroster_header\nczZn?T";
        public final boolean B;
        public final String C;
    }

    public static final class c extends g51.c {
        public static final cd Z = null;
        public static final String a = "com.anthropic.claude.tool.mcp.ServerListFrame.ServerStub\nuuid\nname\nurl\niconUrl\nframe_sites\ncai_flags\nconnectorOrigin\ndirectoryEntryName\ndisplayName\ndirectoryEntryUuid\ncreatedAt\nlabel\nadditionalInstall\nownerAccountUuid\nlabelIsAutomatic\nneedsLabel\norgPolicyBlocked\norgPolicyAllToolsBlocked\nmemberTurnedOff\nc:VÙ×:Tn?Tn?Tn?#0s(#1n?#2n?Tc3TnVmC?#4n?#5n?Tn?å@#6n?Àn?å@#7n?å@#8n?å@#9n?å@#:n?å@#;";
        public final String B;
        public final String C;
        public final String D;
        public final String F;
        public final List G;
        public final Set H;
        public final d08.s J;
        public final String K;
        public final String L;
        public final String M;
        public final p80.n N;
        public final String P;
        public final Boolean Q;
        public final q14.n R;
        public final Boolean S;
        public final Boolean T;
        public final Boolean V;
        public final Boolean W;
        public final Boolean X;

        public static Object a(int i, Object obj) {
            switch (i) {
                case 0:
                    return k08.b.F;
                case 1:
                    return d08.l.G;
                case 2:
                    return d08.t.G;
                case 3:
                    return ((c) obj).C;
                case 4:
                    return cc.B;
                case 5:
                    return k08.c.B;
                case 6:
                    return new c79.b6(new String[]{"additional_install"});
                case 7:
                    return new c79.b6(new String[]{"label_is_automatic"});
                case 8:
                    return new c79.b6(new String[]{"needs_label"});
                case 9:
                    return new c79.b6(new String[]{"org_policy_blocked"});
                case 10:
                    return new c79.b6(new String[]{"org_policy_all_tools_blocked"});
                default:
                    return new c79.b6(new String[]{"member_turned_off"});
            }
        }
    }

    public static Object a(int i, Object obj) {
        return bn.F;
    }
}
