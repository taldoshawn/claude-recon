package com.anthropic.claude.conversation.sse;

import d98.nv;

/* JADX INFO: loaded from: classes5.dex */
public final class g {
    public final long B;
    public final nv C;
    public volatile long D;
    public volatile boolean F;

    public g(long j, nv nvVar) {
        this.B = j;
        this.C = nvVar;
        this.D = ((Number) nvVar.invoke()).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0049  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:8:0x0032 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:7:0x0030 -> B:9:0x0033). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x0071
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final void B(d98.bq2 r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r11.CJ
            p59.b r9 = p59.b.CF
            p51.j.F(r0)
            boolean r0 = r11.CK
            if (r0 == 0) goto L10
            long r5 = r11.CH
            long r3 = r11.CG
            goto L33
        L10:
            long r0 = r10.B
            long r3 = p80.j.P(r0)
            r0 = 4
            long r3 = r3 / r0
            d98.nv r0 = r10.C
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            long r5 = r0.longValue()
        L25:
            r11.CG = r3
            r11.CH = r5
            r0 = 1
            r11.CK = r0
            java.lang.Object r0 = p90.b9.V(r3, r11)
            if (r0 != r9) goto L33
            return
        L33:
            d98.nv r0 = r10.C
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            long r7 = r0.longValue()
            long r0 = r7 - r5
            r5 = 2
            long r5 = r5 * r3
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            r1 = 0
            if (r0 <= 0) goto L4a
            r1 = 1
        L4a:
            long r5 = r10.D
            long r5 = r7 - r5
            boolean r0 = r10.F
            if (r0 == 0) goto L71
            if (r1 != 0) goto L71
            long r0 = r10.B
            long r0 = p80.j.P(r0)
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 <= 0) goto L71
            com.anthropic.claude.chat.parse.sse.ServerSentEventException r3 = new com.anthropic.claude.chat.parse.sse.ServerSentEventException
            com.anthropic.claude.conversation.sse.StreamStalledException r0 = new com.anthropic.claude.conversation.sse.StreamStalledException
            java.lang.String r1 = "The reply stream received nothing from the server, not even a ping, for "
            java.lang.String r2 = " ms, so it was closed and the reply is polled for."
            java.lang.String r1 = d98.fq.K(r5, r1, r2)
            r0.<init>(r1)
            r3.<init>(r0)
            throw r3
        L71:
            r5 = r7
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.sse.g.B(d98.bq2):void");
    }
}
