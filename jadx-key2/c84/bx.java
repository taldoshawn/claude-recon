package c84;

/* JADX INFO: loaded from: classes3.dex */
public final class bx {
    public static final k32.dt S = null;
    public static final k32.bs T = null;
    public static final String a = "com.anthropic.claude.api.chat.CreateChatRequest\nuuid\nname\nmodel\nproject_uuid\ncompass_mode\nis_temporary\ninclude_conversation_preferences\nenabled_imagine\nchat_memory_mode\nchat_started_from\ncardinal_cta_action\nstarted_as_artifact_type_id\nguided_mode\nspend_tags\nc:VÊÉ:TnVÚ?ÛnVÏ?ÐnVm>?#0zZn?Zn?ZnVm??#1n?Tn?TnVØ?Ñn?Tn?M";
    public final String B;
    public final String C;
    public final String D;
    public final String F;
    public final String G;
    public final boolean H;
    public final Boolean J;
    public final Boolean K;
    public final String L;
    public final String M;
    public final String N;
    public final String P;
    public final String Q;
    public final bz R;

    public /* synthetic */ bx(String str, String str2, String str3, String str4, boolean z, Boolean bool, Boolean bool2, String str5, String str6, String str7, String str8, bz bzVar, int i) {
        this(str, "", (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, z, bool, (i & 128) != 0 ? null : bool2, (i & 256) != 0 ? null : str5, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? null : str7, (i & 2048) != 0 ? null : str8, null, (i & 8192) != 0 ? null : bzVar);
    }

    public static bx B(bx bxVar, String str, String str2, boolean z, String str3, int i) {
        String str4 = bxVar.B;
        if ((i & 2) != 0) {
            str = bxVar.C;
        }
        if ((i & 4) != 0) {
            str2 = bxVar.D;
        }
        String str5 = bxVar.F;
        String str6 = bxVar.G;
        if ((i & 32) != 0) {
            z = bxVar.H;
        }
        Boolean bool = bxVar.J;
        Boolean bool2 = bxVar.K;
        String str7 = bxVar.L;
        String str8 = bxVar.M;
        String str9 = bxVar.N;
        String str10 = bxVar.P;
        if ((i & 4096) != 0) {
            str3 = bxVar.Q;
        }
        bz bzVar = bxVar.R;
        bxVar.getClass();
        return new bx(str4, str, str2, str5, str6, z, bool, bool2, str7, str8, str9, str10, str3, bzVar);
    }

    public static Object a(int i, Object obj) {
        return i != 0 ? k32.br.B : k32.dv.B;
    }

    public final String C() {
        return this.L;
    }

    public final String D() {
        return this.G;
    }

    public final String F() {
        return this.D;
    }

    public final String G() {
        return this.C;
    }

    public final String H() {
        return this.F;
    }

    public final boolean J() {
        return this.H;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    /* JADX WARN: Code duplicated, block: B:27:0x003f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0053  */
    /* JADX WARN: Code duplicated, block: B:54:0x0084  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ae  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        boolean zEquals2;
        boolean zEquals3;
        boolean zEquals4;
        boolean zEquals5;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bx)) {
            return false;
        }
        bx bxVar = (bx) obj;
        if (!p70.q.H(this.B, bxVar.B) || !p70.q.H(this.C, bxVar.C)) {
            return false;
        }
        String str = this.D;
        String str2 = bxVar.D;
        if (str == null) {
            zEquals = true;
            if (str2 != null) {
                zEquals = false;
            }
        } else if (str2 != null) {
            zEquals = str.equals(str2);
        } else {
            zEquals = false;
        }
        if (!zEquals) {
            return false;
        }
        String str3 = this.F;
        String str4 = bxVar.F;
        if (str3 == null) {
            zEquals2 = true;
            if (str4 != null) {
                zEquals2 = false;
            }
        } else if (str4 != null) {
            zEquals2 = str3.equals(str4);
        } else {
            zEquals2 = false;
        }
        if (!zEquals2) {
            return false;
        }
        String str5 = this.G;
        String str6 = bxVar.G;
        if (str5 == null) {
            zEquals3 = true;
            if (str6 != null) {
                zEquals3 = false;
            }
        } else if (str6 != null) {
            zEquals3 = str5.equals(str6);
        } else {
            zEquals3 = false;
        }
        if (!zEquals3 || this.H != bxVar.H || !p70.q.H(this.J, bxVar.J) || !p70.q.H(this.K, bxVar.K)) {
            return false;
        }
        String str7 = this.L;
        String str8 = bxVar.L;
        if (str7 == null) {
            zEquals4 = true;
            if (str8 != null) {
                zEquals4 = false;
            }
        } else if (str8 != null) {
            zEquals4 = str7.equals(str8);
        } else {
            zEquals4 = false;
        }
        if (!zEquals4 || !p70.q.H(this.M, bxVar.M) || !p70.q.H(this.N, bxVar.N)) {
            return false;
        }
        String str9 = this.P;
        String str10 = bxVar.P;
        if (str9 == null) {
            zEquals5 = true;
            if (str10 != null) {
                zEquals5 = false;
            }
        } else if (str10 != null) {
            zEquals5 = str9.equals(str10);
        } else {
            zEquals5 = false;
        }
        return zEquals5 && p70.q.H(this.Q, bxVar.Q) && p70.q.H(this.R, bxVar.R);
    }

    public final int hashCode() {
        int iF = e8.l.F(this.B.hashCode() * 31, 31, this.C);
        String str = this.D;
        int iHashCode = (iF + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.F;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.G;
        int iJ = d2.fn.J((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.H);
        Boolean bool = this.J;
        int iHashCode3 = (iJ + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.K;
        int iHashCode4 = (iHashCode3 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        String str4 = this.L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.M;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.N;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.P;
        int iHashCode8 = (iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.Q;
        int iHashCode9 = (iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
        bz bzVar = this.R;
        return iHashCode9 + (bzVar != null ? bzVar.hashCode() : 0);
    }

    public bx(String str, String str2, String str3, String str4, String str5, boolean z, Boolean bool, Boolean bool2, String str6, String str7, String str8, String str9, String str10, bz bzVar) {
        this.B = str;
        this.C = str2;
        this.D = str3;
        this.F = str4;
        this.G = str5;
        this.H = z;
        this.J = bool;
        this.K = bool2;
        this.L = str6;
        this.M = str7;
        this.N = str8;
        this.P = str9;
        this.Q = str10;
        this.R = bzVar;
    }
}
