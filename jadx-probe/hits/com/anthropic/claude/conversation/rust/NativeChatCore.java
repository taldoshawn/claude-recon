package com.anthropic.claude.conversation.rust;

/* JADX INFO: loaded from: classes2.dex */
public final class NativeChatCore {
    public static final NativeChatCore B = new NativeChatCore();

    public native byte[] call(long j, long j30, byte[] bArr);

    public native void close(long j);

    public native long open(byte[] bArr);

    public native byte[] step(long j, long j30, long j60, long j68, byte[] bArr);
}
