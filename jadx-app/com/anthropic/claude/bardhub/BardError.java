package com.anthropic.claude.bardhub;

/* JADX INFO: loaded from: classes.dex */
public abstract class BardError extends Exception {
    public static final /* synthetic */ int CF = 0;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Retryable extends BardError {
        public Retryable(Throwable th) {
            super(th.getMessage(), th);
        }
    }

    public static final class Terminal extends BardError {
        public Terminal(Throwable th) {
            super(th.getMessage(), th);
        }
    }
}
