package com.anthropic.claude.api.errors;

import c98.b1;
import c98.n;
import java.util.List;
import o88.f;
import p70.q;
import p79.b5;
import p79.x;

/* JADX INFO: loaded from: classes5.dex */
public final class ClaudeApiError$AuthError extends b {
    public final c98.b D;
    public final String F;
    public final String G;
    public final String H;
    public final Integer J;
    public final String K;
    public final String L;
    public final String M;
    public final Boolean N;
    public final String P;
    public final String Q;
    public final List R;
    public final String S;
    public final b1 T;
    public final String V;
    public final String W;
    public final String X;
    public final String Z;

    public /* synthetic */ ClaudeApiError$AuthError(c98.b bVar, String str, String str2, String str3, Integer num, String str4, String str5, String str6, Boolean bool, String str7, String str8, List list, String str9, b1 b1Var, String str10, int i) {
        this(bVar, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : bool, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? null : list, (i & 4096) != 0 ? null : str9, (i & 8192) != 0 ? null : b1Var, (i & 16384) != 0 ? null : str10, null, null, null);
    }

    public static ClaudeApiError$AuthError BF(ClaudeApiError$AuthError claudeApiError$AuthError, String str, String str2, Boolean bool, String str3, String str4, String str5, String str6, int i) {
        c98.b bVar = claudeApiError$AuthError.D;
        String str7 = (i & 2) != 0 ? claudeApiError$AuthError.F : null;
        String str8 = claudeApiError$AuthError.G;
        if ((i & 8) != 0) {
            str = claudeApiError$AuthError.H;
        }
        Integer num = claudeApiError$AuthError.J;
        if ((i & 32) != 0) {
            str2 = claudeApiError$AuthError.K;
        }
        String str9 = claudeApiError$AuthError.L;
        String str10 = claudeApiError$AuthError.M;
        if ((i & 256) != 0) {
            bool = claudeApiError$AuthError.N;
        }
        String str11 = claudeApiError$AuthError.P;
        String str12 = claudeApiError$AuthError.Q;
        List list = claudeApiError$AuthError.R;
        String str13 = claudeApiError$AuthError.S;
        b1 b1Var = claudeApiError$AuthError.T;
        if ((i & 16384) != 0) {
            str3 = claudeApiError$AuthError.V;
        }
        if ((i & 32768) != 0) {
            str4 = claudeApiError$AuthError.W;
        }
        if ((i & 65536) != 0) {
            str5 = claudeApiError$AuthError.X;
        }
        if ((i & 131072) != 0) {
            str6 = claudeApiError$AuthError.Z;
        }
        claudeApiError$AuthError.getClass();
        return new ClaudeApiError$AuthError(bVar, str7, str8, str, num, str2, str9, str10, bool, str11, str12, list, str13, b1Var, str3, str4, str5, str6);
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String B0() {
        return this.M;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String B1() {
        return this.G;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String B3() {
        String string;
        String str = this.F;
        if (str != null && (string = x.FG(str).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null && x.CF(string, " ", false) && !b5.C5(string, "{", false) && !b5.C5(string, "[", false) && !b5.C5(string, "<", false)) {
                return string;
            }
        }
        return null;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String B6() {
        return this.W;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String B7() {
        c98.b bVar = c98.b.ACCOUNT_SESSION_INVALID;
        c98.b bVar2 = this.D;
        if (bVar2 == bVar) {
            return null;
        }
        c98.b bVar3 = c98.b.INVALID_AUTHORIZATION;
        String str = this.H;
        if (bVar2 == bVar3 && q.H(str, "Invalid authorization")) {
            return null;
        }
        return f.S(str, this.P);
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String B8() {
        return this.X;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final void BD(StringBuilder sb) {
        n.B(sb, "type", this.D);
        n.B(sb, "message", n.P(this.F));
        n.B(sb, "upgradeLabel", n.P(this.W));
    }

    public final String BG() {
        return this.Z;
    }

    public final c98.b BH() {
        return this.D;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final Integer C() {
        return this.J;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String D() {
        return this.K;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String F() {
        return this.P;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final Boolean H() {
        return this.N;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String M() {
        return this.H;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String N() {
        return this.S;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String R() {
        return this.Q;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String S() {
        return this.V;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final List V() {
        return this.R;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String W() {
        return this.L;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final b1 Z() {
        return this.T;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClaudeApiError$AuthError)) {
            return false;
        }
        ClaudeApiError$AuthError claudeApiError$AuthError = (ClaudeApiError$AuthError) obj;
        if (this.D != claudeApiError$AuthError.D || !q.H(this.F, claudeApiError$AuthError.F) || !q.H(this.G, claudeApiError$AuthError.G) || !q.H(this.H, claudeApiError$AuthError.H) || !q.H(this.J, claudeApiError$AuthError.J) || !q.H(this.K, claudeApiError$AuthError.K) || !q.H(this.L, claudeApiError$AuthError.L) || !q.H(this.M, claudeApiError$AuthError.M) || !q.H(this.N, claudeApiError$AuthError.N) || !q.H(this.P, claudeApiError$AuthError.P) || !q.H(this.Q, claudeApiError$AuthError.Q) || !q.H(this.R, claudeApiError$AuthError.R) || !q.H(this.S, claudeApiError$AuthError.S) || this.T != claudeApiError$AuthError.T || !q.H(this.V, claudeApiError$AuthError.V) || !q.H(this.W, claudeApiError$AuthError.W) || !q.H(this.X, claudeApiError$AuthError.X)) {
            return false;
        }
        String str = claudeApiError$AuthError.Z;
        String str2 = this.Z;
        if (str2 == null) {
            zEquals = true;
            if (str != null) {
                zEquals = false;
            }
        } else if (str != null) {
            zEquals = str2.equals(str);
        } else {
            zEquals = false;
        }
        return zEquals;
    }

    public final int hashCode() {
        int iHashCode = this.D.hashCode() * 31;
        String str = this.F;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.G;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num = this.J;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        String str4 = this.K;
        int iHashCode6 = (iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.L;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.M;
        int iHashCode8 = (iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31;
        Boolean bool = this.N;
        int iHashCode9 = (iHashCode8 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str7 = this.P;
        int iHashCode10 = (iHashCode9 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.Q;
        int iHashCode11 = (iHashCode10 + (str8 != null ? str8.hashCode() : 0)) * 31;
        List list = this.R;
        int iHashCode12 = (iHashCode11 + (list != null ? list.hashCode() : 0)) * 31;
        String str9 = this.S;
        int iHashCode13 = (iHashCode12 + (str9 != null ? str9.hashCode() : 0)) * 31;
        b1 b1Var = this.T;
        int iHashCode14 = (iHashCode13 + (b1Var != null ? b1Var.hashCode() : 0)) * 31;
        String str10 = this.V;
        int iHashCode15 = (iHashCode14 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.W;
        int iHashCode16 = (iHashCode15 + (str11 != null ? str11.hashCode() : 0)) * 31;
        String str12 = this.X;
        int iHashCode17 = (iHashCode16 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.Z;
        return iHashCode17 + (str13 != null ? str13.hashCode() : 0);
    }

    public ClaudeApiError$AuthError(c98.b bVar, String str, String str2, String str3, Integer num, String str4, String str5, String str6, Boolean bool, String str7, String str8, List list, String str9, b1 b1Var, String str10, String str11, String str12, String str13) {
        this.D = bVar;
        this.F = str;
        this.G = str2;
        this.H = str3;
        this.J = num;
        this.K = str4;
        this.L = str5;
        this.M = str6;
        this.N = bool;
        this.P = str7;
        this.Q = str8;
        this.R = list;
        this.S = str9;
        this.T = b1Var;
        this.V = str10;
        this.W = str11;
        this.X = str12;
        this.Z = str13;
    }
}
