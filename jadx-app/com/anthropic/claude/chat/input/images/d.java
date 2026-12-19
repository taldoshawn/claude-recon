package com.anthropic.claude.chat.input.images;

import e38.d7;
import e38.f9;
import e39.b3;
import e39.bf;
import e39.r;
import p51.b2;
import p60.l;
import p69.g;
import p69.k;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends l implements k {
    public r CF;
    public byte CG;
    public /* synthetic */ f9 CH;
    public final /* synthetic */ f CJ;
    public final /* synthetic */ d7 CK;
    public final /* synthetic */ bf CL;
    public final /* synthetic */ b3 CM;
    public final /* synthetic */ g CN;
    public final /* synthetic */ boolean CP;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, d7 d7Var, bf bfVar, b3 b3Var, g gVar, boolean z, p58.f fVar2) {
        super(3, fVar2);
        this.CJ = fVar;
        this.CK = d7Var;
        this.CL = bfVar;
        this.CM = b3Var;
        this.CN = gVar;
        this.CP = z;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        g gVar = this.CN;
        boolean z = this.CP;
        d dVar = new d(this.CJ, this.CK, this.CL, this.CM, gVar, z, (p58.f) obj3);
        dVar.CH = (f9) obj2;
        return dVar.invokeSuspend(b2.B);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0086  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a9  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
    
        if (r12 != r7) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
    
        if (r12 != r7) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ab, code lost:
    
        if (r12 == r7) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ad, code lost:
    
        return r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            e38.f9 r4 = r11.CH
            byte r1 = r11.CG
            com.anthropic.claude.chat.input.images.f r0 = r11.CJ
            p59.b r7 = p59.b.CF
            r6 = 1
            r8 = 0
            r9 = 12
            r10 = 2
            if (r1 == 0) goto L26
            if (r1 == r6) goto L20
            e39.r r3 = r11.CF
            if (r1 == r10) goto L1a
            p51.j.F(r12)
            goto Lae
        L1a:
            com.anthropic.claude.chat.input.images.WebPImageCompressor$StagedWriteFailed r3 = (com.anthropic.claude.chat.input.images.WebPImageCompressor$StagedWriteFailed) r3
            p51.j.F(r12)
            goto L81
        L20:
            p51.j.F(r12)     // Catch: com.anthropic.claude.chat.input.images.WebPImageCompressor$StagedWriteFailed -> L24
            goto L45
        L24:
            r1 = move-exception
            goto L49
        L26:
            p51.j.F(r12)
            boolean r1 = r11.CP
            if (r1 != 0) goto L2e
            r4 = 0
        L2e:
            e38.d7 r1 = r11.CK     // Catch: com.anthropic.claude.chat.input.images.WebPImageCompressor$StagedWriteFailed -> L24
            e39.bf r2 = r11.CL     // Catch: com.anthropic.claude.chat.input.images.WebPImageCompressor$StagedWriteFailed -> L24
            e39.b3 r3 = r11.CM     // Catch: com.anthropic.claude.chat.input.images.WebPImageCompressor$StagedWriteFailed -> L24
            p69.g r5 = r11.CN     // Catch: com.anthropic.claude.chat.input.images.WebPImageCompressor$StagedWriteFailed -> L24
            r11.CH = r8     // Catch: com.anthropic.claude.chat.input.images.WebPImageCompressor$StagedWriteFailed -> L24
            r11.CG = r6     // Catch: com.anthropic.claude.chat.input.images.WebPImageCompressor$StagedWriteFailed -> L24
            d51.bb r6 = new d51.bb     // Catch: com.anthropic.claude.chat.input.images.WebPImageCompressor$StagedWriteFailed -> L24
            r6.<init>(r0, r11, r9)     // Catch: com.anthropic.claude.chat.input.images.WebPImageCompressor$StagedWriteFailed -> L24
            java.lang.Object r12 = r0.B(r1, r2, r3, r4, r5, r6)     // Catch: com.anthropic.claude.chat.input.images.WebPImageCompressor$StagedWriteFailed -> L24
            if (r12 == r7) goto Lad
        L45:
            r3 = r12
            e39.r r3 = (e39.r) r3     // Catch: com.anthropic.claude.chat.input.images.WebPImageCompressor$StagedWriteFailed -> L24
            goto L84
        L49:
            com.anthropic.claude.core.telemetry.SilentException r3 = new com.anthropic.claude.core.telemetry.SilentException
            java.lang.Throwable r1 = r1.getCause()
            r2 = 0
            if (r1 == 0) goto L56
            java.lang.String r2 = i3.b.B4(r1)
        L56:
            java.lang.String r1 = "Staged encode write failed ("
            java.lang.String r4 = "); re-encoding into memory"
            java.lang.String r1 = d54.ss.N(r1, r2, r4)
            r3.<init>(r1)
            g59.z r1 = g59.z.CG
            r2 = 6
            com.anthropic.claude.core.telemetry.SilentException.B(r3, r1, r8, r2)
            r11.CH = r8
            r11.CF = r8
            r11.CG = r10
            d51.bb r6 = new d51.bb
            r6.<init>(r0, r11, r9)
            e38.d7 r1 = r11.CK
            e39.bf r2 = r11.CL
            e39.b3 r3 = r11.CM
            p69.g r5 = r11.CN
            r4 = 0
            java.lang.Object r12 = r0.B(r1, r2, r3, r4, r5, r6)
            if (r12 == r7) goto Lad
        L81:
            r3 = r12
            e39.r r3 = (e39.r) r3
        L84:
            if (r3 == 0) goto Lb6
            e38.fk r4 = r0.C
            r11.CH = r8
            r11.CF = r3
            r0 = 3
            r11.CG = r0
            e38.d7 r0 = r11.CK
            java.lang.Object r1 = r0.B41()
            if (r1 == 0) goto La9
            g12.j r1 = r4.G
            p90.b4 r1 = r1.C()
            e32.c8 r2 = new e32.c8
            r5 = 10
            r2.<init>(r4, r0, r5)
            java.lang.Object r12 = p90.b9.BX(r1, r2, r11)
            goto Lab
        La9:
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
        Lab:
            if (r12 != r7) goto Lae
        Lad:
            return r7
        Lae:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r0 = r12.booleanValue()
            if (r0 != 0) goto Lb7
        Lb6:
            r3 = 0
        Lb7:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.chat.input.images.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
