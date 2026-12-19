package com.anthropic.claude.core.protobuf;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class ProtoException extends Exception {
    public final String CF;
    public final long CG;
    public final ArrayList CH = new ArrayList();

    public ProtoException(String str, long j) {
        this.CF = str;
        this.CG = j;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return "Not a valid protobuf message: " + this.CF + ", at byte " + this.CG + ", in fields " + this.CH;
    }
}
