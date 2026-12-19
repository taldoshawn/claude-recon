package com.anthropic.claude.api.errors;

import c98.n;
import d2.fn;
import p70.q;
import p79.b5;
import p79.x;

/* JADX INFO: loaded from: classes.dex */
public final class ClaudeApiError$ServerError extends b {
    public final String D;
    public final String F;
    public final Integer G;
    public final String H;
    public final String J;
    public final boolean K;
    public final Boolean L;
    public final String M;
    public final boolean N;
    public final String P;

    public ClaudeApiError$ServerError(String str, String str2, Integer num, String str3, String str4, boolean z, Boolean bool, String str5, boolean z8, String str6, int i) {
        str3 = (i & 8) != 0 ? null : str3;
        str4 = (i & 16) != 0 ? null : str4;
        z = (i & 32) != 0 ? false : z;
        bool = (i & 64) != 0 ? null : bool;
        str5 = (i & 128) != 0 ? null : str5;
        z8 = (i & 256) != 0 ? false : z8;
        str6 = (i & 512) != 0 ? null : str6;
        this.D = str;
        this.F = str2;
        this.G = num;
        this.H = str3;
        this.J = str4;
        this.K = z;
        this.L = bool;
        this.M = str5;
        this.N = z8;
        this.P = str6;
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
    public final void BD(StringBuilder sb) {
        n.B(sb, "message", n.P(this.F));
        boolean z = this.N;
        Boolean boolValueOf = Boolean.valueOf(z);
        if (!z) {
            boolValueOf = null;
        }
        n.B(sb, "isServiceUnavailable", boolValueOf);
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
        return this.M;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final Boolean H() {
        return this.L;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final boolean J() {
        return this.K;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String M() {
        return this.J;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String N() {
        return this.P;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClaudeApiError$ServerError)) {
            return false;
        }
        ClaudeApiError$ServerError claudeApiError$ServerError = (ClaudeApiError$ServerError) obj;
        return q.H(this.D, claudeApiError$ServerError.D) && q.H(this.F, claudeApiError$ServerError.F) && q.H(this.G, claudeApiError$ServerError.G) && q.H(this.H, claudeApiError$ServerError.H) && q.H(this.J, claudeApiError$ServerError.J) && this.K == claudeApiError$ServerError.K && q.H(this.L, claudeApiError$ServerError.L) && q.H(this.M, claudeApiError$ServerError.M) && this.N == claudeApiError$ServerError.N && q.H(this.P, claudeApiError$ServerError.P);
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
        int iJ = fn.J((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.K);
        Boolean bool = this.L;
        int iHashCode5 = (iJ + (bool != null ? bool.hashCode() : 0)) * 31;
        String str5 = this.M;
        int iJ2 = fn.J((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31, 31, this.N);
        String str6 = this.P;
        return iJ2 + (str6 != null ? str6.hashCode() : 0);
    }
}
