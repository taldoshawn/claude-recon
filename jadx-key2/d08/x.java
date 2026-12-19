package d08;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class x extends g51.c {
    public static final k32.cd B6 = null;
    public static final c B7 = null;
    public static final String a = "com.anthropic.claude.api.mcp.DirectoryServer\nid\ntype\nname\ndisplay_name\none_liner\ndescription\nicon_url\ncategories\ntool_names\nprompt_names\nhas_mcp_app\npopularity_rank\ntrending\nis_new\nadded_at\nauthor\ndocumentation\nsupport\nprivacy_policy\nterms_of_service\ndirectory_url\nimage_urls\nremote\ndo_not_recommend\nverified_tier\ntaxonomy\nc:VmJ#0:#1:Tn?Tn?Ân?Tn?Tl[Tl[Tl[Tn?Zn?In?Zn?Zn?#2n?Mn?Tn?Tn?Tn?Tn?Âl[mKn?MzZn?#3n?M";
    public final String B;
    public final String B0;
    public final List B1;
    public final d B2;
    public final boolean B3;
    public final b4 B4;
    public final f B5;
    public final b2 C;
    public final String D;
    public final String F;
    public final String G;
    public final String H;
    public final String J;
    public final List K;
    public final List L;
    public final List M;
    public final Boolean N;
    public final Integer P;
    public final Boolean Q;
    public final Boolean R;
    public final q02.s S;
    public final b T;
    public final String V;
    public final String W;
    public final String X;
    public final String Z;

    public static final class b extends g51.c {
        public static final String a = "com.anthropic.claude.api.mcp.DirectoryServer.Author\nname\nurl\ncn?Tn?T";
        public final String B;
        public final String C;
    }

    public static final class c extends g51.c {
        public static final String a = "com.anthropic.claude.api.mcp.DirectoryServer.PromptImage\nprompt\nimage_url\ncn?Tn?T";
        public final String B;
        public final String C;

        public c(String str, String str2) {
            this.B = str;
            this.C = str2;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class d extends g51.c {
        public static final String a = "com.anthropic.claude.api.mcp.DirectoryServer.RemoteDetails\nurl\nis_authless\nuse_web_form\ncn?TzZzZ";
        public final String B;
        public final boolean C;
        public final boolean D;
    }

    public static final class f extends g51.c {
        public static final String a = "com.anthropic.claude.api.mcp.DirectoryServer.Taxonomy\nlife_area\ncn?T";
        public final String B;
    }

    public static Object a(int i, Object obj) {
        if (i == 0) {
            return k32.cc.B;
        }
        if (i != 1) {
            return i != 2 ? b5.G : d08.f.F;
        }
        return b3.G;
    }

    public final String B38() {
        return this.J;
    }

    public final String B39() {
        return this.G;
    }

    public final String M0() {
        return this.B;
    }

    public final String getDescription() {
        return this.H;
    }

    public final String getName() {
        return this.D;
    }
}
