package com.anthropic.claude.api.errors;

/* JADX INFO: loaded from: classes.dex */
public final class ResponseJsonParseException extends RuntimeException {
    public final String CF;
    public final Integer CG;

    public ResponseJsonParseException(Integer num, String str, Throwable th) {
        super("Failed to parse json " + ((Object) ("http code: " + num)), th);
        this.CF = str;
        this.CG = num;
    }
}
