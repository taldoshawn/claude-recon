package com.anthropic.claude.bardhub;

import com.anthropic.claude.networking.rpc.contract.ConnectException;
import d72.p1;
import d72.pf;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static BardError B(Throwable th) {
        if (th instanceof BardError) {
            return (BardError) th;
        }
        ConnectException connectExceptionBF = pf.BF(th);
        if (connectExceptionBF != null && !p1.BV(connectExceptionBF.CF)) {
            return new BardError.Terminal(th);
        }
        return new BardError.Retryable(th);
    }
}
