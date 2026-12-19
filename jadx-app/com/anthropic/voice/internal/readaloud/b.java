package com.anthropic.voice.internal.readaloud;

import l25.r;
import p69.j;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends g51.f implements j {
    public boolean CH;
    public final /* synthetic */ r CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(r rVar) {
        super(2, null);
        this.CJ = rVar;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    /* JADX WARN: Code duplicated, block: B:14:0x0029  */
    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:21:0x0018 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x0014 A[RETURN] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x0018
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p60.b
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            p59.b r4 = p59.b.CF
            p51.j.F(r6)
            boolean r0 = r5.CH
            if (r0 != 0) goto L15
        L9:
            r0 = 1
            r5.CH = r0
            r0 = 100
            java.lang.Object r0 = p90.b9.V(r0, r5)
            if (r0 != r4) goto L15
            return r4
        L15:
            l25.r r3 = r5.CJ
            monitor-enter(r3)
            l25.z r0 = r3.CP     // Catch: java.lang.Throwable -> L45
            boolean r1 = r3.K1     // Catch: java.lang.Throwable -> L45
            l25.x r2 = r0.H2(r1)     // Catch: java.lang.Throwable -> L45
            monitor-exit(r3)
            if (r2 == 0) goto L2e
            boolean r0 = r2 instanceof l25.w
            l25.r r1 = r5.CJ
            if (r0 == 0) goto L34
            l25.dh r0 = r1.CL
            r0.invoke(r2)
        L2e:
            l25.r r0 = r5.CJ
            r0.H2()
            goto L9
        L34:
            l25.dh r0 = r1.CN
            r0.invoke(r2)
            com.anthropic.voice.internal.readaloud.DecodeAheadGaveUp r0 = new com.anthropic.voice.internal.readaloud.DecodeAheadGaveUp
            l25.v r2 = (l25.v) r2
            java.lang.String r1 = j77.f7.B8(r2)
            r0.<init>(r1)
            throw r0
        L45:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.readaloud.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
