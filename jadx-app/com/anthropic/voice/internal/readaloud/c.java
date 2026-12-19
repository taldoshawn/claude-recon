package com.anthropic.voice.internal.readaloud;

import f15.dz;
import h34.kj;
import p69.j;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends g51.f implements j {
    public byte CH;
    public final /* synthetic */ l14.d CJ;
    public final /* synthetic */ kj CK;
    public final /* synthetic */ dz CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(l14.d dVar, kj kjVar, dz dzVar) {
        super(2, null);
        this.CJ = dVar;
        this.CK = kjVar;
        this.CL = dzVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0037, code lost:
    
        if (r0.invoke(r6) == r3) goto L13;
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws com.anthropic.voice.internal.readaloud.AudioDecoderException, com.anthropic.voice.internal.readaloud.AudioPlaybackException {
        /*
            r6 = this;
            byte r0 = r6.CH
            p59.b r3 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L11
            if (r0 == r1) goto Ld
            p51.j.F(r7)     // Catch: java.lang.Exception -> L3d com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L44 java.util.concurrent.CancellationException -> L46
            goto L3a
        Ld:
            p51.j.F(r7)     // Catch: java.lang.Exception -> L3d com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L44 java.util.concurrent.CancellationException -> L46
            goto L2e
        L11:
            p51.j.F(r7)
            l14.d r0 = r6.CJ     // Catch: java.lang.Exception -> L3d com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L44 java.util.concurrent.CancellationException -> L46
            p93.p r0 = r0.FT()     // Catch: java.lang.Exception -> L3d com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L44 java.util.concurrent.CancellationException -> L46
            p93.f r5 = p93.v.K(r0)     // Catch: java.lang.Exception -> L3d com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L44 java.util.concurrent.CancellationException -> L46
            k92.c9 r4 = new k92.c9     // Catch: java.lang.Exception -> L3d com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L44 java.util.concurrent.CancellationException -> L46
            f15.dz r0 = r6.CL     // Catch: java.lang.Exception -> L3d com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L44 java.util.concurrent.CancellationException -> L46
            r2 = 5
            r4.<init>(r0, r2)     // Catch: java.lang.Exception -> L3d com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L44 java.util.concurrent.CancellationException -> L46
            r6.CH = r1     // Catch: java.lang.Exception -> L3d com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L44 java.util.concurrent.CancellationException -> L46
            java.lang.Object r0 = r5.B(r4, r6)     // Catch: java.lang.Exception -> L3d com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L44 java.util.concurrent.CancellationException -> L46
            if (r0 == r3) goto L39
        L2e:
            h34.kj r0 = r6.CK     // Catch: java.lang.Exception -> L3d com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L44 java.util.concurrent.CancellationException -> L46
            r1 = 2
            r6.CH = r1     // Catch: java.lang.Exception -> L3d com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L44 java.util.concurrent.CancellationException -> L46
            java.lang.Object r6 = r0.invoke(r6)     // Catch: java.lang.Exception -> L3d com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L44 java.util.concurrent.CancellationException -> L46
            if (r6 != r3) goto L3a
        L39:
            return r3
        L3a:
            p51.b2 r0 = p51.b2.B
            return r0
        L3d:
            r0 = move-exception
            com.anthropic.voice.internal.readaloud.AudioDecoderException r1 = new com.anthropic.voice.internal.readaloud.AudioDecoderException
            r1.<init>(r0)
            throw r1
        L44:
            r0 = move-exception
            throw r0
        L46:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.readaloud.c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
