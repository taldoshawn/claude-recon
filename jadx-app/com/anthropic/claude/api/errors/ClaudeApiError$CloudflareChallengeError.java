package com.anthropic.claude.api.errors;

import p79.b5;
import p79.x;

/* JADX INFO: loaded from: classes5.dex */
public final class ClaudeApiError$CloudflareChallengeError extends b {
    public final String D;
    public final int F;

    public ClaudeApiError$CloudflareChallengeError(String str, int i) {
        this.D = str;
        this.F = i;
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String B3() {
        String string = x.FG(this.D).toString();
        if (string != null) {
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
        return Integer.valueOf(this.F);
    }

    @Override // com.anthropic.claude.api.errors.b
    public final String M() {
        return this.D;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClaudeApiError$CloudflareChallengeError)) {
            return false;
        }
        ClaudeApiError$CloudflareChallengeError claudeApiError$CloudflareChallengeError = (ClaudeApiError$CloudflareChallengeError) obj;
        return this.D.equals(claudeApiError$CloudflareChallengeError.D) && this.F == claudeApiError$CloudflareChallengeError.F;
    }

    public final int hashCode() {
        return (this.D.hashCode() * 31) + Integer.hashCode(this.F);
    }
}
