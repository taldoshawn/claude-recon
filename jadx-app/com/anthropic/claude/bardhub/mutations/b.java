package com.anthropic.claude.bardhub.mutations;

import g51.l;
import p58.f;
import p69.j;
import p80.g;
import p90.bf;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends l implements j {
    public byte CF;
    public final /* synthetic */ d CG;
    public final /* synthetic */ int CH;
    public final /* synthetic */ bf CJ;
    public final /* synthetic */ g CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, int i, bf bfVar, g gVar, f fVar) {
        super(2, fVar);
        this.CG = dVar;
        this.CH = i;
        this.CJ = bfVar;
        this.CK = gVar;
    }

    @Override // p60.b
    public final f create(Object obj, f fVar) {
        return new b(this.CG, this.CH, this.CJ, this.CK, fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        if (r6 == r4) goto L10;
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            p51.j.F(r6)
            byte r0 = r5.CF
            com.anthropic.claude.bardhub.mutations.d r3 = r5.CG
            p59.b r4 = p59.b.CF
            r2 = 1
            if (r0 == 0) goto Lf
            if (r0 == r2) goto L1b
            goto L2c
        Lf:
            d87.b r0 = r3.B
            long r0 = r0.M
            r5.CF = r2
            java.lang.Object r0 = p90.b9.V(r0, r5)
            if (r0 == r4) goto L2b
        L1b:
            r0 = 2
            r5.CF = r0
            d87.bd r0 = new d87.bd
            r0.<init>(r3, r5, r2)
            int r1 = r5.CH
            java.lang.Enum r6 = r3.D(r1, r0)
            if (r6 != r4) goto L2c
        L2b:
            return r4
        L2c:
            d87.b5 r6 = (d87.b5) r6
            com.anthropic.claude.bardhub.mutations.HubMutationQueue$HungAttemptCancelled r0 = new com.anthropic.claude.bardhub.mutations.HubMutationQueue$HungAttemptCancelled
            p80.g r1 = r5.CK
            long r1 = r1.B()
            long r1 = p80.j.P(r1)
            r0.<init>(r6, r1)
            p90.bf r5 = r5.CJ
            r5.B1(r0)
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.bardhub.mutations.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
