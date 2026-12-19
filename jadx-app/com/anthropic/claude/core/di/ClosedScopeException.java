package com.anthropic.claude.core.di;

import d98.fq;
import g16.b2;
import g16.b4;

/* JADX INFO: loaded from: classes.dex */
public final class ClosedScopeException extends DiException {
    public final b2 CF;

    public ClosedScopeException(b2 b2Var, String str) {
        super(fq.B5("Cannot provide ", str, " from ", ((b4) b2Var).M.C, ": the scope is closed (ancestor scopes still resolve through it)"), null);
        this.CF = b2Var;
    }
}
