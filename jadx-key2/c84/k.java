package c84;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static final k32.dt L = null;
    public static final k32.fh M = null;
    public static final k32.ff N = null;
    public static final k32.bs P = null;
    public static final String a = "com.anthropic.claude.api.chat.ChatConversationSettings\nenabled_mcp_tools\nenabled_web_search\nenabled_monkeys_in_a_barrel\ncompass_mode\nthinking_mode\neffort_level\npreview_feature_uses_artifacts\nchat_memory_mode\ncn?{#0Zn?Zn?ZnVm8?#1nVm9?#2nVm:?#3n?ZnVm;?#4";
    public final Map B;
    public final Boolean C;
    public final Boolean D;
    public final String F;
    public final String G;
    public final String H;
    public final Boolean J;
    public final String K;

    public /* synthetic */ k(int i, String str, String str2, String str3, String str4) {
        this(null, null, null, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, null, (i & 128) != 0 ? null : str4);
    }

    public static k B(k kVar, Map map, Boolean bool, String str, String str2, String str3, int i) {
        if ((i & 1) != 0) {
            map = kVar.B;
        }
        if ((i & 2) != 0) {
            bool = kVar.C;
        }
        Boolean bool2 = kVar.D;
        if ((i & 8) != 0) {
            str = kVar.F;
        }
        if ((i & 16) != 0) {
            str2 = kVar.G;
        }
        if ((i & 32) != 0) {
            str3 = kVar.H;
        }
        Boolean bool3 = kVar.J;
        String str4 = kVar.K;
        kVar.getClass();
        return new k(map, bool, bool2, str, str2, str3, bool3, str4);
    }

    public static Object a(int i, Object obj) {
        if (i == 0) {
            return k32.d2.B;
        }
        if (i == 1) {
            return k32.dv.B;
        }
        if (i != 2) {
            return i != 3 ? k32.br.B : k32.fd.B;
        }
        return k32.fg.B;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:31:0x0055  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072  */
    public final boolean equals(Object obj) {
        boolean zC;
        boolean zEquals;
        boolean zEquals2;
        boolean zC2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (!p70.q.H(this.B, kVar.B) || !p70.q.H(this.C, kVar.C) || !p70.q.H(this.D, kVar.D)) {
            return false;
        }
        String str = this.F;
        String str2 = kVar.F;
        if (str == null) {
            zC = true;
            if (str2 != null) {
                zC = false;
            }
        } else if (str2 != null) {
            zC = k32.dt.C(str, str2);
        } else {
            zC = false;
        }
        if (!zC) {
            return false;
        }
        String str3 = this.G;
        String str4 = kVar.G;
        if (str3 == null) {
            zEquals = true;
            if (str4 != null) {
                zEquals = false;
            }
        } else if (str4 != null) {
            zEquals = str3.equals(str4);
        } else {
            zEquals = false;
        }
        if (!zEquals) {
            return false;
        }
        String str5 = this.H;
        String str6 = kVar.H;
        if (str5 == null) {
            zEquals2 = true;
            if (str6 != null) {
                zEquals2 = false;
            }
        } else if (str6 != null) {
            zEquals2 = str5.equals(str6);
        } else {
            zEquals2 = false;
        }
        if (!zEquals2 || !p70.q.H(this.J, kVar.J)) {
            return false;
        }
        String str7 = this.K;
        String str8 = kVar.K;
        if (str7 == null) {
            zC2 = true;
            if (str8 != null) {
                zC2 = false;
            }
        } else if (str8 != null) {
            zC2 = k32.bs.C(str7, str8);
        } else {
            zC2 = false;
        }
        return zC2;
    }

    public final int hashCode() {
        Map map = this.B;
        int iHashCode = (map != null ? map.hashCode() : 0) * 31;
        Boolean bool = this.C;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.D;
        int iHashCode3 = (iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        String str = this.F;
        int iD = (iHashCode3 + (str != null ? k32.dt.D(str) : 0)) * 31;
        String str2 = this.G;
        int iHashCode4 = (iD + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.H;
        int iHashCode5 = (iHashCode4 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Boolean bool3 = this.J;
        int iHashCode6 = (iHashCode5 + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        String str4 = this.K;
        return iHashCode6 + (str4 != null ? k32.bs.D(str4) : 0);
    }

    public k(Map map, Boolean bool, Boolean bool2, String str, String str2, String str3, Boolean bool3, String str4) {
        this.B = map;
        this.C = bool;
        this.D = bool2;
        this.F = str;
        this.G = str2;
        this.H = str3;
        this.J = bool3;
        this.K = str4;
    }
}
