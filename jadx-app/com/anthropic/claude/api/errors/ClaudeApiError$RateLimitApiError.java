package com.anthropic.claude.api.errors;

import c92.b9;
import c98.g;
import o88.f;
import p70.q;
import p79.b5;
import p79.x;
import p80.n;

/* JADX INFO: loaded from: classes.dex */
public final class ClaudeApiError$RateLimitApiError extends b {
    public final String D;
    public final b9 F;
    public final g G;
    public final Integer H;
    public final n J;
    public final Boolean K;
    public final String L;
    public final String M;
    public final Integer N;
    public final String P;
    public final Boolean Q;
    public final String R;
    public final String S;

    public /* synthetic */ ClaudeApiError$RateLimitApiError(String str, b9 b9Var, g gVar, String str2, String str3, Integer num, String str4, Boolean bool, String str5, String str6, int i) {
        this(str, b9Var, (i & 4) != 0 ? null : gVar, null, null, null, str2, str3, (i & 256) != 0 ? null : num, str4, (i & 1024) != 0 ? null : bool, str5, (i & 4096) != 0 ? null : str6);
    }

    public static ClaudeApiError$RateLimitApiError BF(ClaudeApiError$RateLimitApiError claudeApiError$RateLimitApiError, g gVar, Integer num, n nVar, Boolean bool, int i) {
        String str = claudeApiError$RateLimitApiError.D;
        b9 b9Var = claudeApiError$RateLimitApiError.F;
        if ((i & 8) != 0) {
            num = claudeApiError$RateLimitApiError.H;
        }
        if ((i & 16) != 0) {
            nVar = claudeApiError$RateLimitApiError.J;
        }
        if ((i & 32) != 0) {
            bool = claudeApiError$RateLimitApiError.K;
        }
        return new ClaudeApiError$RateLimitApiError(str, b9Var, gVar, num, nVar, bool, claudeApiError$RateLimitApiError.L, claudeApiError$RateLimitApiError.M, claudeApiError$RateLimitApiError.N, claudeApiError$RateLimitApiError.P, claudeApiError$RateLimitApiError.Q, claudeApiError$RateLimitApiError.R, claudeApiError$RateLimitApiError.S);
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String B1() {
        return this.L;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final Boolean B2() {
        return this.K;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String B3() {
        String string;
        String str = this.D;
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
    public final String B7() {
        return f.S(this.D, this.R);
    }

    @Override // com.anthropic.claude.api.errors.b
    public final void BD(StringBuilder sb) {
        c98.n.B(sb, "message", c98.n.P(this.D));
        c98.n.B(sb, "rateLimit", this.F != null ? "(withheld)" : null);
        c98.n.B(sb, "creditsRequired", this.G == null ? null : "(withheld)");
        c98.n.B(sb, "originalRetryAfterSeconds", this.H);
        c98.n.B(sb, "originalFreshAfter", this.J);
    }

    @Override // com.anthropic.claude.api.errors.b
    public final Integer C() {
        return this.N;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String D() {
        return this.P;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String F() {
        return this.R;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final Boolean H() {
        return this.Q;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String M() {
        return this.M;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String N() {
        return this.S;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClaudeApiError$RateLimitApiError)) {
            return false;
        }
        ClaudeApiError$RateLimitApiError claudeApiError$RateLimitApiError = (ClaudeApiError$RateLimitApiError) obj;
        return q.H(this.D, claudeApiError$RateLimitApiError.D) && q.H(this.F, claudeApiError$RateLimitApiError.F) && q.H(this.G, claudeApiError$RateLimitApiError.G) && q.H(this.H, claudeApiError$RateLimitApiError.H) && q.H(this.J, claudeApiError$RateLimitApiError.J) && q.H(this.K, claudeApiError$RateLimitApiError.K) && q.H(this.L, claudeApiError$RateLimitApiError.L) && q.H(this.M, claudeApiError$RateLimitApiError.M) && q.H(this.N, claudeApiError$RateLimitApiError.N) && q.H(this.P, claudeApiError$RateLimitApiError.P) && q.H(this.Q, claudeApiError$RateLimitApiError.Q) && q.H(this.R, claudeApiError$RateLimitApiError.R) && q.H(this.S, claudeApiError$RateLimitApiError.S);
    }

    public final int hashCode() {
        String str = this.D;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        b9 b9Var = this.F;
        int iHashCode2 = (iHashCode + (b9Var != null ? b9Var.hashCode() : 0)) * 31;
        g gVar = this.G;
        int iHashCode3 = (iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31;
        Integer num = this.H;
        int iHashCode4 = (iHashCode3 + (num != null ? num.hashCode() : 0)) * 31;
        n nVar = this.J;
        int iHashCode5 = (iHashCode4 + (nVar != null ? nVar.hashCode() : 0)) * 31;
        Boolean bool = this.K;
        int iHashCode6 = (iHashCode5 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str2 = this.L;
        int iHashCode7 = (iHashCode6 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.M;
        int iHashCode8 = (iHashCode7 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Integer num2 = this.N;
        int iHashCode9 = (iHashCode8 + (num2 != null ? num2.hashCode() : 0)) * 31;
        String str4 = this.P;
        int iHashCode10 = (iHashCode9 + (str4 != null ? str4.hashCode() : 0)) * 31;
        Boolean bool2 = this.Q;
        int iHashCode11 = (iHashCode10 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        String str5 = this.R;
        int iHashCode12 = (iHashCode11 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.S;
        return iHashCode12 + (str6 != null ? str6.hashCode() : 0);
    }

    public ClaudeApiError$RateLimitApiError(String str, b9 b9Var, g gVar, Integer num, n nVar, Boolean bool, String str2, String str3, Integer num2, String str4, Boolean bool2, String str5, String str6) {
        this.D = str;
        this.F = b9Var;
        this.G = gVar;
        this.H = num;
        this.J = nVar;
        this.K = bool;
        this.L = str2;
        this.M = str3;
        this.N = num2;
        this.P = str4;
        this.Q = bool2;
        this.R = str5;
        this.S = str6;
    }
}
