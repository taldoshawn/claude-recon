package com.anthropic.claude.api.errors;

import d2.fn;
import p70.q;
import p79.b5;
import p79.x;

/* JADX INFO: loaded from: classes5.dex */
public final class ClaudeApiError$OverloadedApiError extends b {
    public final String D;
    public final String F;
    public final Integer G;
    public final String H;
    public final boolean J;
    public final Boolean K;
    public final String L;
    public final String M;
    public final Boolean N;

    public ClaudeApiError$OverloadedApiError(String str, String str2, Integer num, String str3, boolean z, Boolean bool, String str4, String str5, Boolean bool2) {
        this.D = str;
        this.F = str2;
        this.G = num;
        this.H = str3;
        this.J = z;
        this.K = bool;
        this.L = str4;
        this.M = str5;
        this.N = bool2;
    }

    public static ClaudeApiError$OverloadedApiError BF(ClaudeApiError$OverloadedApiError claudeApiError$OverloadedApiError, Boolean bool) {
        return new ClaudeApiError$OverloadedApiError(claudeApiError$OverloadedApiError.D, claudeApiError$OverloadedApiError.F, claudeApiError$OverloadedApiError.G, claudeApiError$OverloadedApiError.H, claudeApiError$OverloadedApiError.J, claudeApiError$OverloadedApiError.K, claudeApiError$OverloadedApiError.L, claudeApiError$OverloadedApiError.M, bool);
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String B1() {
        return this.D;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final Boolean B2() {
        return this.N;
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
    public final Integer C() {
        return this.G;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String D() {
        return this.H;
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
    public final boolean J() {
        return this.J;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String M() {
        return this.F;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String N() {
        return this.M;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClaudeApiError$OverloadedApiError)) {
            return false;
        }
        ClaudeApiError$OverloadedApiError claudeApiError$OverloadedApiError = (ClaudeApiError$OverloadedApiError) obj;
        return q.H(this.D, claudeApiError$OverloadedApiError.D) && q.H(this.F, claudeApiError$OverloadedApiError.F) && q.H(this.G, claudeApiError$OverloadedApiError.G) && q.H(this.H, claudeApiError$OverloadedApiError.H) && this.J == claudeApiError$OverloadedApiError.J && q.H(this.K, claudeApiError$OverloadedApiError.K) && q.H(this.L, claudeApiError$OverloadedApiError.L) && q.H(this.M, claudeApiError$OverloadedApiError.M) && q.H(this.N, claudeApiError$OverloadedApiError.N);
    }

    public final int hashCode() {
        String str = this.D;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.F;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.G;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        String str3 = this.H;
        int iJ = fn.J((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31, 31, this.J);
        Boolean bool = this.K;
        int iHashCode4 = (iJ + (bool != null ? bool.hashCode() : 0)) * 31;
        String str4 = this.L;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.M;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Boolean bool2 = this.N;
        return iHashCode6 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public /* synthetic */ ClaudeApiError$OverloadedApiError(String str, String str2, Integer num, String str3, boolean z, Boolean bool, String str4, String str5, int i) {
        this(str, str2, (i & 4) != 0 ? null : num, str3, (i & 16) != 0 ? false : z, bool, str4, (i & 128) != 0 ? null : str5, (Boolean) null);
    }
}
