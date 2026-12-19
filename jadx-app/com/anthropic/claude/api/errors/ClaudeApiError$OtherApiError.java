package com.anthropic.claude.api.errors;

import c98.h;
import c98.n;
import p70.q;
import p79.b5;
import p79.x;

/* JADX INFO: loaded from: classes.dex */
public final class ClaudeApiError$OtherApiError extends b {
    public final String D;
    public final String F;
    public final Integer G;
    public final String H;
    public final String J;
    public final Boolean K;
    public final String L;
    public final String M;
    public final String N;
    public final String P;
    public final String Q;
    public final Long R;
    public final h S;

    public /* synthetic */ ClaudeApiError$OtherApiError(String str, String str2, Integer num, String str3, String str4, Boolean bool, String str5, String str6, String str7, String str8, String str9, int i) {
        this(str, str2, num, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : bool, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : str8, (i & 1024) != 0 ? null : str9, null, null);
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String B1() {
        return this.H;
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
    public final h B4() {
        return this.S;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final void BD(StringBuilder sb) {
        n.B(sb, "message", n.P(this.F));
    }

    @Override // com.anthropic.claude.api.errors.b
    public final Integer C() {
        return this.G;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String D() {
        return this.D;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String F() {
        return this.L;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final Boolean H() {
        return this.K;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String M() {
        return this.J;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String N() {
        return this.Q;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String R() {
        return this.M;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String S() {
        return this.P;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final Long T() {
        return this.R;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String X() {
        return this.N;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClaudeApiError$OtherApiError)) {
            return false;
        }
        ClaudeApiError$OtherApiError claudeApiError$OtherApiError = (ClaudeApiError$OtherApiError) obj;
        return q.H(this.D, claudeApiError$OtherApiError.D) && q.H(this.F, claudeApiError$OtherApiError.F) && q.H(this.G, claudeApiError$OtherApiError.G) && q.H(this.H, claudeApiError$OtherApiError.H) && q.H(this.J, claudeApiError$OtherApiError.J) && q.H(this.K, claudeApiError$OtherApiError.K) && q.H(this.L, claudeApiError$OtherApiError.L) && q.H(this.M, claudeApiError$OtherApiError.M) && q.H(this.N, claudeApiError$OtherApiError.N) && q.H(this.P, claudeApiError$OtherApiError.P) && q.H(this.Q, claudeApiError$OtherApiError.Q) && q.H(this.R, claudeApiError$OtherApiError.R) && q.H(this.S, claudeApiError$OtherApiError.S);
    }

    public final int hashCode() {
        String str = this.D;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.F;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.G;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        String str3 = this.H;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.J;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Boolean bool = this.K;
        int iHashCode6 = (iHashCode5 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str5 = this.L;
        int iHashCode7 = (iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.M;
        int iHashCode8 = (iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.N;
        int iHashCode9 = (iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.P;
        int iHashCode10 = (iHashCode9 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.Q;
        int iHashCode11 = (iHashCode10 + (str9 != null ? str9.hashCode() : 0)) * 31;
        Long l = this.R;
        int iHashCode12 = (iHashCode11 + (l != null ? l.hashCode() : 0)) * 31;
        h hVar = this.S;
        return iHashCode12 + (hVar != null ? hVar.hashCode() : 0);
    }

    public ClaudeApiError$OtherApiError(String str, String str2, Integer num, String str3, String str4, Boolean bool, String str5, String str6, String str7, String str8, String str9, Long l, h hVar) {
        this.D = str;
        this.F = str2;
        this.G = num;
        this.H = str3;
        this.J = str4;
        this.K = bool;
        this.L = str5;
        this.M = str6;
        this.N = str7;
        this.P = str8;
        this.Q = str9;
        this.R = l;
        this.S = hVar;
    }
}
