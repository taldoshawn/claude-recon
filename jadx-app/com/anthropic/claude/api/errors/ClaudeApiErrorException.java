package com.anthropic.claude.api.errors;

/* JADX INFO: loaded from: classes5.dex */
public final class ClaudeApiErrorException extends RuntimeException {
    public final b CF;

    /* JADX WARN: Illegal instructions before constructor call */
    public ClaudeApiErrorException(b bVar, String str, int i) {
        String string;
        str = (i & 2) != 0 ? null : str;
        if (str != null) {
            string = str + ": " + bVar;
        } else {
            string = bVar.toString();
        }
        super(string, null);
        this.CF = bVar;
    }

    public final b B() {
        return this.CF;
    }
}
