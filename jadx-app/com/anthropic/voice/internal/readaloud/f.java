package com.anthropic.voice.internal.readaloud;

import j84.cf1;
import k63.cl;
import l25.dk;
import p69.j;
import p70.b2;
import p70.b5;
import p70.b6;
import p70.b7;
import p90.b8;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends g51.f implements j {
    public byte CH;
    public final /* synthetic */ l14.d CJ;
    public final /* synthetic */ b7 CK;
    public final /* synthetic */ cl CL;
    public final /* synthetic */ h CM;
    public final /* synthetic */ b8 CN;
    public final /* synthetic */ dk CP;
    public final /* synthetic */ b5 JX;
    public final /* synthetic */ b6 JZ;
    public final /* synthetic */ b2 K0;
    public final /* synthetic */ d57.g K1;
    public final /* synthetic */ cf1 K2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(l14.d dVar, b7 b7Var, cl clVar, h hVar, b8 b8Var, dk dkVar, b5 b5Var, b6 b6Var, b2 b2Var, d57.g gVar, cf1 cf1Var) {
        super(2, null);
        this.CJ = dVar;
        this.CK = b7Var;
        this.CL = clVar;
        this.CM = hVar;
        this.CN = b8Var;
        this.CP = dkVar;
        this.JX = b5Var;
        this.JZ = b6Var;
        this.K0 = b2Var;
        this.K1 = gVar;
        this.K2 = cf1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0058, code lost:
    
        if (com.anthropic.voice.internal.readaloud.g.L(r4, r1, r10, r5, r7, r9, r8, r6, r2, r3, new l25.f5(r14, (byte) 0)) == r13) goto L13;
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws com.anthropic.voice.internal.readaloud.AudioDecoderException, com.anthropic.voice.internal.readaloud.AudioPlaybackException {
        /*
            r14 = this;
            byte r10 = r14.CH
            j84.cf1 r3 = r14.K2
            d57.g r2 = r14.K1
            p70.b2 r6 = r14.K0
            p70.b6 r8 = r14.JZ
            p70.b5 r7 = r14.JX
            l25.dk r5 = r14.CP
            com.anthropic.voice.internal.readaloud.h r1 = r14.CM
            k63.cl r4 = r14.CL
            p70.b7 r9 = r14.CK
            p59.b r13 = p59.b.CF
            r12 = 1
            if (r10 == 0) goto L23
            if (r10 == r12) goto L1f
            p51.j.F(r15)     // Catch: java.lang.Exception -> L5e com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L65 java.util.concurrent.CancellationException -> L67
            goto L5b
        L1f:
            p51.j.F(r15)     // Catch: java.lang.Exception -> L5e com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L65 java.util.concurrent.CancellationException -> L67
            goto L3f
        L23:
            p51.j.F(r15)
            l14.d r0 = r14.CJ     // Catch: java.lang.Exception -> L5e com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L65 java.util.concurrent.CancellationException -> L67
            p93.p r0 = r0.FT()     // Catch: java.lang.Exception -> L5e com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L65 java.util.concurrent.CancellationException -> L67
            p93.f r11 = p93.v.K(r0)     // Catch: java.lang.Exception -> L5e com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L65 java.util.concurrent.CancellationException -> L67
            l25.f3 r0 = new l25.f3     // Catch: java.lang.Exception -> L5e com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L65 java.util.concurrent.CancellationException -> L67
            p90.b8 r10 = r14.CN     // Catch: java.lang.Exception -> L5e com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L65 java.util.concurrent.CancellationException -> L67
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L5e com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L65 java.util.concurrent.CancellationException -> L67
            r14.CH = r12     // Catch: java.lang.Exception -> L5e com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L65 java.util.concurrent.CancellationException -> L67
            java.lang.Object r0 = r11.B(r0, r14)     // Catch: java.lang.Exception -> L5e com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L65 java.util.concurrent.CancellationException -> L67
            if (r0 == r13) goto L5a
        L3f:
            p90.b8 r10 = r14.CN     // Catch: java.lang.Exception -> L5e com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L65 java.util.concurrent.CancellationException -> L67
            r0 = 2
            r14.CH = r0     // Catch: java.lang.Exception -> L5e com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L65 java.util.concurrent.CancellationException -> L67
            l25.f5 r12 = new l25.f5     // Catch: java.lang.Exception -> L5e com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L65 java.util.concurrent.CancellationException -> L67
            r0 = 0
            r12.<init>(r14, r0)     // Catch: java.lang.Exception -> L5e com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L65 java.util.concurrent.CancellationException -> L67
            r11 = r3
            r3 = r1
            r0 = r2
            r2 = r4
            r4 = r10
            r10 = r0
            r0 = r6
            r6 = r7
            r7 = r9
            r9 = r0
            java.lang.Object r0 = com.anthropic.voice.internal.readaloud.g.L(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L5e com.anthropic.voice.internal.readaloud.AudioPlaybackException -> L65 java.util.concurrent.CancellationException -> L67
            if (r0 != r13) goto L5b
        L5a:
            return r13
        L5b:
            p51.b2 r0 = p51.b2.B
            return r0
        L5e:
            r0 = move-exception
            com.anthropic.voice.internal.readaloud.AudioDecoderException r1 = new com.anthropic.voice.internal.readaloud.AudioDecoderException
            r1.<init>(r0)
            throw r1
        L65:
            r0 = move-exception
            throw r0
        L67:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.readaloud.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
