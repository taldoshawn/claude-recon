package com.anthropic.voice.internal.wire;

import java.net.ProtocolException;
import l33.b3;

/* JADX INFO: loaded from: classes6.dex */
public final class RefusedUpgrade extends ProtocolException {
    public final transient b3 CF;

    public RefusedUpgrade(b3 b3Var, Throwable th) {
        super(th.getMessage());
        this.CF = b3Var;
        setStackTrace(th.getStackTrace());
    }
}
