package com.anthropic.claude.conversation.cache;

import g51.g;
import java.io.Serializable;
import p51.p;
import p69.j;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends g implements j {
    public Serializable CJ;
    public byte CK;
    public final /* synthetic */ p CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(p pVar) {
        super(2, null);
        this.CL = pVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (r9 != r4) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0058, code lost:
    
        if (r9 == r4) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        return r4;
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws com.anthropic.claude.conversation.cache.WriteAheadLogNotEmptied {
        /*
            r8 = this;
            java.lang.Object r3 = r8.CH
            b76.bq r3 = (b76.bq) r3
            byte r0 = r8.CK
            p59.b r4 = p59.b.CF
            r1 = 2
            r2 = 0
            r7 = 1
            if (r0 == 0) goto L1d
            java.io.Serializable r3 = r8.CJ
            if (r0 == r7) goto L15
            p51.j.F(r9)
            goto L5b
        L15:
            f81.p r3 = (f81.p) r3
            p51.j.F(r9)     // Catch: java.lang.Throwable -> L1b
            goto L35
        L1b:
            r0 = move-exception
            goto L3c
        L1d:
            p51.j.F(r9)
            java.lang.String r6 = "VACUUM"
            e99.q r5 = new e99.q     // Catch: java.lang.Throwable -> L1b
            r0 = 23
            r5.<init>(r0, r1, r2)     // Catch: java.lang.Throwable -> L1b
            r8.CH = r2     // Catch: java.lang.Throwable -> L1b
            r8.CJ = r2     // Catch: java.lang.Throwable -> L1b
            r8.CK = r7     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r9 = r3.D(r6, r5, r8)     // Catch: java.lang.Throwable -> L1b
            if (r9 == r4) goto L5a
        L35:
            r3 = r9
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Throwable -> L1b
            r3.getClass()     // Catch: java.lang.Throwable -> L1b
            goto L41
        L3c:
            p51.l r3 = new p51.l
            r3.<init>(r0)
        L41:
            p51.p r0 = r8.CL
            java.lang.Object r5 = r0.getValue()
            b76.bf r5 = (b76.bf) r5
            r8.CH = r2
            r8.CJ = r3
            r8.CK = r1
            g80.bc_ r0 = new g80.bc_
            r0.<init>(r2, r1, r2)
            java.lang.Object r9 = q33.k.C2(r5, r0, r8)
            if (r9 != r4) goto L5b
        L5a:
            return r4
        L5b:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r0 = r9.booleanValue()
            p51.j.F(r3)
            if (r0 == 0) goto L69
            p51.b2 r0 = p51.b2.B
            return r0
        L69:
            com.anthropic.claude.conversation.cache.WriteAheadLogNotEmptied r0 = new com.anthropic.claude.conversation.cache.WriteAheadLogNotEmptied
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.conversation.cache.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
