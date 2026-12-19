package com.anthropic.claude.api.errors;

import c98.d;
import c98.f;
import c98.h;
import c98.n;
import d2.fn;
import p70.q;
import p79.b5;
import p79.x;

/* JADX INFO: loaded from: classes5.dex */
public final class ClaudeApiError$InvalidRequestError extends b {
    public final boolean B0;
    public final Integer B1;
    public final d D;
    public final String F;
    public final String G;
    public final String H;
    public final Integer J;
    public final String K;
    public final Boolean L;
    public final String M;
    public final Long N;
    public final String P;
    public final String Q;
    public final String R;
    public final String S;
    public final Boolean T;
    public final f V;
    public final boolean W;
    public final h X;
    public final String Z;

    public /* synthetic */ ClaudeApiError$InvalidRequestError(d dVar, String str, String str2, String str3, Integer num, String str4, Boolean bool, String str5, Long l, String str6, String str7, String str8, String str9, Boolean bool2, int i) {
        this(dVar, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, num, (i & 32) != 0 ? null : str4, (i & 64) != 0 ? null : bool, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : l, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? null : str7, (i & 2048) != 0 ? null : str8, (i & 4096) != 0 ? null : str9, (i & 8192) != 0 ? null : bool2, null, false, null, null, false, null);
    }

    public static ClaudeApiError$InvalidRequestError BF(ClaudeApiError$InvalidRequestError claudeApiError$InvalidRequestError, String str, String str2, Boolean bool, String str3, f fVar, boolean z, h hVar, String str4, boolean z8, Integer num, int i) {
        d dVar = d.PROMPT_TOO_LONG;
        if ((i & 1) != 0) {
            dVar = claudeApiError$InvalidRequestError.D;
        }
        String str5 = claudeApiError$InvalidRequestError.F;
        String str6 = claudeApiError$InvalidRequestError.G;
        if ((i & 8) != 0) {
            str = claudeApiError$InvalidRequestError.H;
        }
        Integer num2 = claudeApiError$InvalidRequestError.J;
        if ((i & 32) != 0) {
            str2 = claudeApiError$InvalidRequestError.K;
        }
        if ((i & 64) != 0) {
            bool = claudeApiError$InvalidRequestError.L;
        }
        String str7 = (i & 128) != 0 ? claudeApiError$InvalidRequestError.M : null;
        Long l = claudeApiError$InvalidRequestError.N;
        String str8 = claudeApiError$InvalidRequestError.P;
        if ((i & 1024) != 0) {
            str3 = claudeApiError$InvalidRequestError.Q;
        }
        String str9 = claudeApiError$InvalidRequestError.R;
        String str10 = claudeApiError$InvalidRequestError.S;
        Boolean bool2 = claudeApiError$InvalidRequestError.T;
        if ((i & 16384) != 0) {
            fVar = claudeApiError$InvalidRequestError.V;
        }
        if ((32768 & i) != 0) {
            z = claudeApiError$InvalidRequestError.W;
        }
        if ((65536 & i) != 0) {
            hVar = claudeApiError$InvalidRequestError.X;
        }
        if ((131072 & i) != 0) {
            str4 = claudeApiError$InvalidRequestError.Z;
        }
        if ((262144 & i) != 0) {
            z8 = claudeApiError$InvalidRequestError.B0;
        }
        if ((524288 & i) != 0) {
            num = claudeApiError$InvalidRequestError.B1;
        }
        return new ClaudeApiError$InvalidRequestError(dVar, str5, str6, str, num2, str2, bool, str7, l, str8, str3, str9, str10, bool2, fVar, z, hVar, str4, z8, num);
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
    public final h B4() {
        return this.X;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final boolean B5() {
        return this.B0;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final void BD(StringBuilder sb) {
        n.B(sb, "type", this.D);
        n.B(sb, "message", n.P(this.F));
        boolean z = this.W;
        Boolean boolValueOf = Boolean.valueOf(z);
        if (!z) {
            boolValueOf = null;
        }
        n.B(sb, "isMissingRequiredHeader", boolValueOf);
        boolean z8 = this.B0;
        Boolean boolValueOf2 = Boolean.valueOf(z8);
        if (!z8) {
            boolValueOf2 = null;
        }
        n.B(sb, "takesOnlyANewMessage", boolValueOf2);
        n.B(sb, "originalMaxChars", this.B1);
    }

    public final Integer BG() {
        return this.B1;
    }

    public final d BH() {
        return this.D;
    }

    public final boolean BJ() {
        return this.W;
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
        return this.M;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final Boolean G() {
        return this.T;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final Boolean H() {
        return this.L;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final f K() {
        return this.V;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final Long L() {
        return this.N;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String M() {
        return this.H;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String N() {
        return this.R;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String P() {
        return this.Z;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String Q() {
        return this.S;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String R() {
        return this.P;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String S() {
        return this.Q;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClaudeApiError$InvalidRequestError)) {
            return false;
        }
        ClaudeApiError$InvalidRequestError claudeApiError$InvalidRequestError = (ClaudeApiError$InvalidRequestError) obj;
        if (this.D != claudeApiError$InvalidRequestError.D || !q.H(this.F, claudeApiError$InvalidRequestError.F) || !q.H(this.G, claudeApiError$InvalidRequestError.G) || !q.H(this.H, claudeApiError$InvalidRequestError.H) || !q.H(this.J, claudeApiError$InvalidRequestError.J) || !q.H(this.K, claudeApiError$InvalidRequestError.K) || !q.H(this.L, claudeApiError$InvalidRequestError.L) || !q.H(this.M, claudeApiError$InvalidRequestError.M) || !q.H(this.N, claudeApiError$InvalidRequestError.N) || !q.H(this.P, claudeApiError$InvalidRequestError.P) || !q.H(this.Q, claudeApiError$InvalidRequestError.Q) || !q.H(this.R, claudeApiError$InvalidRequestError.R)) {
            return false;
        }
        String str = claudeApiError$InvalidRequestError.S;
        String str2 = this.S;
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
        return zEquals && q.H(this.T, claudeApiError$InvalidRequestError.T) && q.H(this.V, claudeApiError$InvalidRequestError.V) && this.W == claudeApiError$InvalidRequestError.W && q.H(this.X, claudeApiError$InvalidRequestError.X) && q.H(this.Z, claudeApiError$InvalidRequestError.Z) && this.B0 == claudeApiError$InvalidRequestError.B0 && q.H(this.B1, claudeApiError$InvalidRequestError.B1);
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
        Boolean bool = this.L;
        int iHashCode7 = (iHashCode6 + (bool != null ? bool.hashCode() : 0)) * 31;
        String str5 = this.M;
        int iHashCode8 = (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        Long l = this.N;
        int iHashCode9 = (iHashCode8 + (l != null ? l.hashCode() : 0)) * 31;
        String str6 = this.P;
        int iHashCode10 = (iHashCode9 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.Q;
        int iHashCode11 = (iHashCode10 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.R;
        int iHashCode12 = (iHashCode11 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.S;
        int iHashCode13 = (iHashCode12 + (str9 != null ? str9.hashCode() : 0)) * 31;
        Boolean bool2 = this.T;
        int iHashCode14 = (iHashCode13 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        f fVar = this.V;
        int iJ = fn.J((iHashCode14 + (fVar != null ? fVar.hashCode() : 0)) * 31, 31, this.W);
        h hVar = this.X;
        int iHashCode15 = (iJ + (hVar != null ? hVar.hashCode() : 0)) * 31;
        String str10 = this.Z;
        int iJ2 = fn.J((iHashCode15 + (str10 != null ? str10.hashCode() : 0)) * 31, 31, this.B0);
        Integer num2 = this.B1;
        return iJ2 + (num2 != null ? num2.hashCode() : 0);
    }

    public ClaudeApiError$InvalidRequestError(d dVar, String str, String str2, String str3, Integer num, String str4, Boolean bool, String str5, Long l, String str6, String str7, String str8, String str9, Boolean bool2, f fVar, boolean z, h hVar, String str10, boolean z8, Integer num2) {
        this.D = dVar;
        this.F = str;
        this.G = str2;
        this.H = str3;
        this.J = num;
        this.K = str4;
        this.L = bool;
        this.M = str5;
        this.N = l;
        this.P = str6;
        this.Q = str7;
        this.R = str8;
        this.S = str9;
        this.T = bool2;
        this.V = fVar;
        this.W = z;
        this.X = hVar;
        this.Z = str10;
        this.B0 = z8;
        this.B1 = num2;
    }
}
