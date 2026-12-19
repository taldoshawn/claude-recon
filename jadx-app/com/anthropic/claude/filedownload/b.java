package com.anthropic.claude.filedownload;

import h24.ch;
import h34.cp;
import h34.cr;
import h34.dh;
import i22.k;
import p69.j;
import p70.b7;
import p90.b0;
import p90.bf;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends g51.g implements j {
    public b0 CJ;
    public bf CK;
    public byte CL;
    public final /* synthetic */ k CM;
    public final /* synthetic */ String CN;
    public final /* synthetic */ cr CP;
    public final /* synthetic */ cp JX;
    public final /* synthetic */ boolean JZ;
    public final /* synthetic */ b7 K0;
    public final /* synthetic */ g29.j K1;
    public final /* synthetic */ dh K2;
    public final /* synthetic */ ch K3;
    public final /* synthetic */ j K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(k kVar, String str, cr crVar, cp cpVar, boolean z, b7 b7Var, g29.j jVar, dh dhVar, ch chVar, j jVar2) {
        super(2, null);
        this.CM = kVar;
        this.CN = str;
        this.CP = crVar;
        this.JX = cpVar;
        this.JZ = z;
        this.K0 = b7Var;
        this.K1 = jVar;
        this.K2 = dhVar;
        this.K3 = chVar;
        this.K4 = jVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x006b, code lost:
    
        if (r15 == r12) goto L13;
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r13 = r14.CH
            p90.b8 r13 = (p90.b8) r13
            p51.j.F(r15)
            byte r0 = r14.CL
            p59.b r12 = p59.b.CF
            if (r0 == 0) goto L15
            p90.bf r3 = r14.CK
            p90.b0 r10 = r14.CJ
            r1 = 1
            if (r0 == r1) goto L57
            goto L6e
        L15:
            p90.b0 r10 = p90.b9.C()
            h34.jj r0 = new h34.jj
            h24.ch r9 = r14.K3
            p69.j r11 = r14.K4
            i22.k r1 = r14.CM
            java.lang.String r2 = r14.CN
            h34.cr r3 = r14.CP
            h34.cp r4 = r14.JX
            boolean r5 = r14.JZ
            p70.b7 r6 = r14.K0
            g29.j r7 = r14.K1
            h34.dh r8 = r14.K2
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r1 = 0
            r2 = 3
            p90.bf r3 = p90.b9.M(r13, r1, r1, r0, r2)
            d70.c0 r0 = new d70.c0
            r4 = 5
            r0.<init>(r10, r4)
            r3.BM(r0)
            long r4 = com.anthropic.claude.filedownload.c.D
            d37.cx r0 = new d37.cx
            r0.<init>(r10, r2)
            r14.CH = r1
            r14.CJ = r10
            r14.CK = r3
            r1 = 1
            r14.CL = r1
            java.lang.Object r0 = p90.b9.C2(r4, r0, r14)
            if (r0 == r12) goto L6d
        L57:
            boolean r0 = r10.S()
            r1 = 0
            if (r0 == 0) goto L71
            r14.CH = r1
            r14.CJ = r1
            r14.CK = r1
            r0 = 2
            r14.CL = r0
            java.lang.Object r15 = r3.B(r14)
            if (r15 != r12) goto L6e
        L6d:
            return r12
        L6e:
            d27.g r15 = (d27.g) r15
            return r15
        L71:
            r3.J(r1)
            d27.c r3 = new d27.c
            com.anthropic.claude.filedownload.NoAnswerException r0 = new com.anthropic.claude.filedownload.NoAnswerException
            long r1 = com.anthropic.claude.filedownload.c.D
            java.lang.String r1 = p80.j.B7(r1)
            java.lang.String r2 = "No answer within "
            java.lang.String r1 = r2.concat(r1)
            r0.<init>(r1)
            r3.<init>(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.filedownload.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
