package com.anthropic.claude.core.di;

import g16.b2;
import g16.b4;
import p70.b8;

/* JADX INFO: loaded from: classes.dex */
public final class CloseFailedException extends DiException {
    public CloseFailedException(b2 b2Var, Throwable th, int i) {
        super(i + " close hook(s) threw while closing " + ((b4) b2Var).M.C + "; first: " + b8.B(th.getClass()).C(), th);
    }
}
