package d08;

import d2.fn;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class c6 {
    public static final c7 BC = null;
    public static final bz BD = null;
    public static final c4 BF = null;
    public static final b6 BG = null;
    public static final k32.cd BH = null;
    public static final String a = "com.anthropic.claude.api.mcp.McpServer\nuuid\nname\nurl\ncustom_oauth_client_id\nconnected\nusedAuthentication\nauthStatus\niconUrl\ntools\nprompts\nresources\nallowed_link_domains\nframe_sites\ncai_flags\ncapabilities\nconnectorOrigin\ndirectoryEntryName\ndisplayName\nmcpClientSessionId\nprotocolVersion\ndirectoryEntryUuid\ncreatedAt\nlabel\nadditionalInstall\nhasOwnerAccount\nlabelIsAutomatic\nneedsLabel\nlabelEditable\nmemberTurnedOff\norgPolicyBlocked\norgPolicyAllToolsBlocked\nC:VÙ×:Tn?Tn?Tf?Zf?Zn?#0n?Tl?[mOl?[mPl?[mQn?[Tn?[mRs(#1n?Ìn?#2n?Tc3Tn?Tn?TnVmS?#4n?Än?TzZzZzZzZzZn?Zn?Zn?Z";
    public final String B;
    public final String B0;
    public final p80.n B1;
    public final String B2;
    public final boolean B3;
    public final boolean B4;
    public final boolean B5;
    public final boolean B6;
    public final boolean B7;
    public final Boolean B8;
    public final Boolean B9;
    public final Boolean BB;
    public c2 BJ;
    public boolean BK;
    public boolean BL;
    public Boolean BM;
    public final String C;
    public final String D;
    public final String F;
    public final Boolean G;
    public final Boolean H;
    public final bj J;
    public final String K;
    public final List L;
    public final List M;
    public final List N;
    public final List P;
    public final List Q;
    public final Set R;
    public final q14.b4 S;
    public final s T;
    public final String V;
    public final String W;
    public final String X;
    public final String Z;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ c6(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, bj bjVar, String str5, List list, List list2, List list3, List list4, Set set, q14.b4 b4Var, s sVar, String str6, String str7, String str8, String str9, String str10, p80.n nVar, String str11, boolean z, boolean z8, boolean z10, boolean z11, boolean z12, Boolean bool3, Boolean bool4, Boolean bool5, c2 c2Var, boolean z13, boolean z14, Boolean bool6, int i, int i24) {
        str3 = (i & 4) != 0 ? null : str3;
        str4 = (i & 8) != 0 ? null : str4;
        bool = (i & 16) != 0 ? Boolean.FALSE : bool;
        bool2 = (i & 32) != 0 ? Boolean.FALSE : bool2;
        bjVar = (i & 64) != 0 ? null : bjVar;
        str5 = (i & 128) != 0 ? null : str5;
        int i39 = i & 256;
        List list5 = p52.b9.CF;
        this(str, str2, str3, str4, bool, bool2, bjVar, str5, i39 != 0 ? list5 : list, (i & 512) != 0 ? list5 : list2, (i & 1024) == 0 ? list3 : list5, null, (i & 4096) != 0 ? null : list4, (i & 8192) != 0 ? p52.bc_.CF : set, (i & 16384) != 0 ? null : b4Var, (32768 & i) != 0 ? null : sVar, (65536 & i) != 0 ? null : str6, (131072 & i) != 0 ? str2 : str7, (262144 & i) != 0 ? null : str8, (524288 & i) != 0 ? null : str9, (1048576 & i) != 0 ? null : str10, (2097152 & i) != 0 ? null : nVar, (4194304 & i) != 0 ? null : str11, (8388608 & i) != 0 ? false : z, (16777216 & i) != 0 ? false : z8, (33554432 & i) != 0 ? false : z10, (67108864 & i) != 0 ? false : z11, (134217728 & i) != 0 ? false : z12, (268435456 & i) != 0 ? null : bool3, (536870912 & i) != 0 ? null : bool4, (1073741824 & i) != 0 ? null : bool5, (Integer.MIN_VALUE & i) != 0 ? new c2(null, null) : c2Var, (i24 & 1) != 0 ? false : z13, (i24 & 2) != 0 ? false : z14, (i24 & 4) != 0 ? null : bool6);
    }

    public static c6 B(c6 c6Var, Boolean bool, bj bjVar, List list, List list2, List list3, List list4, String str, boolean z, Boolean bool2, c2 c2Var, boolean z8, boolean z10, Boolean bool3, int i, int i24) {
        String str2 = c6Var.B;
        String str3 = c6Var.C;
        String str4 = c6Var.D;
        String str5 = c6Var.F;
        if ((i & 16) != 0) {
            bool = c6Var.G;
        }
        Boolean bool4 = c6Var.H;
        if ((i & 64) != 0) {
            bjVar = c6Var.J;
        }
        String str6 = c6Var.K;
        if ((i & 256) != 0) {
            list = c6Var.L;
        }
        if ((i & 512) != 0) {
            list2 = c6Var.M;
        }
        if ((i & 1024) != 0) {
            list3 = c6Var.N;
        }
        List list5 = c6Var.P;
        if ((i & 4096) != 0) {
            list4 = c6Var.Q;
        }
        Set set = c6Var.R;
        q14.b4 b4Var = c6Var.S;
        s sVar = c6Var.T;
        String str7 = c6Var.V;
        String str8 = c6Var.W;
        String str9 = c6Var.X;
        String str10 = c6Var.Z;
        String str11 = c6Var.B0;
        p80.n nVar = c6Var.B1;
        if ((4194304 & i) != 0) {
            str = c6Var.B2;
        }
        boolean z11 = c6Var.B3;
        boolean z12 = c6Var.B4;
        if ((33554432 & i) != 0) {
            z = c6Var.B5;
        }
        boolean z13 = (67108864 & i) != 0 ? c6Var.B6 : false;
        boolean z14 = c6Var.B7;
        Boolean bool5 = c6Var.B8;
        Boolean bool6 = c6Var.B9;
        if ((1073741824 & i) != 0) {
            bool2 = c6Var.BB;
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            c2Var = c6Var.BJ;
        }
        if ((i24 & 1) != 0) {
            z8 = c6Var.BK;
        }
        if ((i24 & 2) != 0) {
            z10 = c6Var.BL;
        }
        if ((i24 & 4) != 0) {
            bool3 = c6Var.BM;
        }
        return new c6(str2, str3, str4, str5, bool, bool4, bjVar, str6, list, list2, list3, list5, list4, set, b4Var, sVar, str7, str8, str9, str10, str11, nVar, str, z11, z12, z, z13, z14, bool5, bool6, bool2, c2Var, z8, z10, bool3);
    }

    public static Object a(int i, Object obj) {
        if (i == -1) {
            c6 c6Var = (c6) obj;
            c6Var.BJ = new c2(null, null);
            c6Var.BK = false;
            c6Var.BL = false;
            c6Var.BM = null;
            return null;
        }
        if (i == 0) {
            return bk.G;
        }
        if (i == 1) {
            return l.G;
        }
        if (i != 2) {
            return i != 3 ? k32.cc.B : ((c6) obj).C;
        }
        return t.G;
    }

    public final int C() {
        int iOrdinal;
        if (p70.q.H(this.G, Boolean.TRUE)) {
            return 1;
        }
        bj bjVar = this.J;
        if (bjVar == null || !((iOrdinal = bjVar.ordinal()) == 4 || iOrdinal == 5 || iOrdinal == 6)) {
            return this.G == null ? 4 : 3;
        }
        return 2;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00e9  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c6)) {
            return false;
        }
        c6 c6Var = (c6) obj;
        if (!p70.q.H(this.B, c6Var.B) || !p70.q.H(this.C, c6Var.C) || !p70.q.H(this.D, c6Var.D) || !p70.q.H(this.F, c6Var.F) || !p70.q.H(this.G, c6Var.G) || !p70.q.H(this.H, c6Var.H) || this.J != c6Var.J || !p70.q.H(this.K, c6Var.K) || !p70.q.H(this.L, c6Var.L) || !p70.q.H(this.M, c6Var.M) || !p70.q.H(this.N, c6Var.N) || !p70.q.H(this.P, c6Var.P) || !p70.q.H(this.Q, c6Var.Q) || !p70.q.H(this.R, c6Var.R) || !p70.q.H(this.S, c6Var.S) || this.T != c6Var.T || !p70.q.H(this.V, c6Var.V) || !p70.q.H(this.W, c6Var.W) || !p70.q.H(this.X, c6Var.X) || !p70.q.H(this.Z, c6Var.Z)) {
            return false;
        }
        String str = this.B0;
        String str2 = c6Var.B0;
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
        return zEquals && p70.q.H(this.B1, c6Var.B1) && p70.q.H(this.B2, c6Var.B2) && this.B3 == c6Var.B3 && this.B4 == c6Var.B4 && this.B5 == c6Var.B5 && this.B6 == c6Var.B6 && this.B7 == c6Var.B7 && p70.q.H(this.B8, c6Var.B8) && p70.q.H(this.B9, c6Var.B9) && p70.q.H(this.BB, c6Var.BB) && p70.q.H(this.BJ, c6Var.BJ) && this.BK == c6Var.BK && this.BL == c6Var.BL && p70.q.H(this.BM, c6Var.BM);
    }

    public final int hashCode() {
        int iF = e8.l.F(this.B.hashCode() * 31, 31, this.C);
        String str = this.D;
        int iHashCode = (iF + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.F;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.G;
        int iHashCode3 = (iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31;
        Boolean bool2 = this.H;
        int iHashCode4 = (iHashCode3 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        bj bjVar = this.J;
        int iHashCode5 = (iHashCode4 + (bjVar != null ? bjVar.hashCode() : 0)) * 31;
        String str3 = this.K;
        int iHashCode6 = (iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        List list = this.L;
        int iHashCode7 = (iHashCode6 + (list != null ? list.hashCode() : 0)) * 31;
        List list2 = this.M;
        int iHashCode8 = (iHashCode7 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List list3 = this.N;
        int iHashCode9 = (iHashCode8 + (list3 != null ? list3.hashCode() : 0)) * 31;
        List list4 = this.P;
        int iHashCode10 = (iHashCode9 + (list4 != null ? list4.hashCode() : 0)) * 31;
        List list5 = this.Q;
        int iD = t6.b8.D(this.R, (iHashCode10 + (list5 != null ? list5.hashCode() : 0)) * 31, 31);
        q14.b4 b4Var = this.S;
        int iHashCode11 = ((b4Var != null ? b4Var.CF.hashCode() : 0) + iD) * 31;
        s sVar = this.T;
        int iHashCode12 = (iHashCode11 + (sVar != null ? sVar.hashCode() : 0)) * 31;
        String str4 = this.V;
        int iF2 = e8.l.F((iHashCode12 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.W);
        String str5 = this.X;
        int iHashCode13 = (iF2 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.Z;
        int iHashCode14 = (iHashCode13 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.B0;
        int iHashCode15 = (iHashCode14 + (str7 != null ? str7.hashCode() : 0)) * 31;
        p80.n nVar = this.B1;
        int iHashCode16 = (iHashCode15 + (nVar != null ? nVar.hashCode() : 0)) * 31;
        String str8 = this.B2;
        int iJ = fn.J(fn.J(fn.J(fn.J(fn.J((iHashCode16 + (str8 != null ? str8.hashCode() : 0)) * 31, 31, this.B3), 31, this.B4), 31, this.B5), 31, this.B6), 31, this.B7);
        Boolean bool3 = this.B8;
        int iHashCode17 = (iJ + (bool3 != null ? bool3.hashCode() : 0)) * 31;
        Boolean bool4 = this.B9;
        int iHashCode18 = (iHashCode17 + (bool4 != null ? bool4.hashCode() : 0)) * 31;
        Boolean bool5 = this.BB;
        int iJ2 = fn.J(fn.J((((iHashCode18 + (bool5 != null ? bool5.hashCode() : 0)) * 31) + this.BJ.hashCode()) * 31, 31, this.BK), 31, this.BL);
        Boolean bool6 = this.BM;
        return iJ2 + (bool6 != null ? bool6.hashCode() : 0);
    }

    public c6(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, bj bjVar, String str5, List list, List list2, List list3, List list4, List list5, Set set, q14.b4 b4Var, s sVar, String str6, String str7, String str8, String str9, String str10, p80.n nVar, String str11, boolean z, boolean z8, boolean z10, boolean z11, boolean z12, Boolean bool3, Boolean bool4, Boolean bool5, c2 c2Var, boolean z13, boolean z14, Boolean bool6) {
        this.B = str;
        this.C = str2;
        this.D = str3;
        this.F = str4;
        this.G = bool;
        this.H = bool2;
        this.J = bjVar;
        this.K = str5;
        this.L = list;
        this.M = list2;
        this.N = list3;
        this.P = list4;
        this.Q = list5;
        this.R = set;
        this.S = b4Var;
        this.T = sVar;
        this.V = str6;
        this.W = str7;
        this.X = str8;
        this.Z = str9;
        this.B0 = str10;
        this.B1 = nVar;
        this.B2 = str11;
        this.B3 = z;
        this.B4 = z8;
        this.B5 = z10;
        this.B6 = z11;
        this.B7 = z12;
        this.B8 = bool3;
        this.B9 = bool4;
        this.BB = bool5;
        this.BJ = c2Var;
        this.BK = z13;
        this.BL = z14;
        this.BM = bool6;
    }
}
