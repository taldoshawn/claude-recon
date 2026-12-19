package com.anthropic.claude.networking.rpc.contract;

import java.io.EOFException;

/* JADX INFO: loaded from: classes5.dex */
public final class StreamCutShortException extends EOFException {
    public StreamCutShortException() {
        super("the stream ended without its end-of-stream message");
    }
}
