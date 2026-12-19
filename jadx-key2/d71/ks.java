package d71;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public final class ks extends g51.g implements p69.j {
    public q CJ;
    public WebView CK;
    public int CL;
    public int CM;
    public int CN;
    public byte CP;
    public final /* synthetic */ q JX;
    public final /* synthetic */ WebView JZ;
    public final /* synthetic */ boolean K0;
    public final /* synthetic */ String K1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks(q qVar, WebView webView, boolean z, String str) {
        super(2, null);
        this.JX = qVar;
        this.JZ = webView;
        this.K0 = z;
        this.K1 = str;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0089 A[PHI: r3 r4 r5 r6 r8
      0x0089: PHI (r3v1 android.webkit.WebView) = (r3v2 android.webkit.WebView), (r3v4 android.webkit.WebView) binds: [B:26:0x0087, B:10:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0089: PHI (r4v2 d71.q) = (r4v3 d71.q), (r4v5 d71.q) binds: [B:26:0x0087, B:10:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0089: PHI (r5v3 int) = (r5v4 int), (r5v6 int) binds: [B:26:0x0087, B:10:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0089: PHI (r6v1 int) = (r6v2 int), (r6v4 int) binds: [B:26:0x0087, B:10:0x002b] A[DONT_GENERATE, DONT_INLINE]
      0x0089: PHI (r8v0 int) = (r8v2 int), (r8v4 int) binds: [B:26:0x0087, B:10:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c2  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        if (r13 != r7) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a0, code lost:
    
        if (d71.q.N(r3, "true", r12) != r7) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b7, code lost:
    
        if (r13 == r7) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a0 -> B:29:0x00a2). Please report as a decompilation issue!!! */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r5 = r12.CH
            p90.b8 r5 = (p90.b8) r5
            p51.j.F(r13)
            byte r4 = r12.CP
            android.webkit.WebView r3 = r12.JZ
            p59.b r7 = p59.b.CF
            r0 = 1
            r1 = 0
            r2 = 2
            r10 = 3
            r11 = 4
            if (r4 == 0) goto L36
            if (r4 == r0) goto L42
            if (r4 == r2) goto L5c
            if (r4 == r10) goto L2b
            if (r4 == r11) goto L22
            d71.q r0 = r12.CJ
            p90.b8 r0 = (p90.b8) r0
            goto Lba
        L22:
            int r8 = r12.CM
            int r6 = r12.CL
            android.webkit.WebView r3 = r12.CK
            d71.q r4 = r12.CJ
            goto La2
        L2b:
            int r5 = r12.CN
            int r8 = r12.CM
            int r6 = r12.CL
            android.webkit.WebView r3 = r12.CK
            d71.q r4 = r12.CJ
            goto L89
        L36:
            r12.CH = r5
            r12.CP = r0
            java.lang.String r0 = "!document.dispatchEvent(new CustomEvent(\"frame-host-before-leave\", { cancelable: true }))"
            java.lang.Object r13 = d71.q.N(r3, r0, r12)
            if (r13 == r7) goto Lb9
        L42:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r0 = r13.booleanValue()
            if (r0 != 0) goto Lc2
            boolean r0 = r12.K0
            if (r0 == 0) goto Lc3
            java.lang.String r0 = r12.K1
            if (r0 == 0) goto Lc3
            r12.CH = r5
            r12.CP = r2
            java.lang.Object r13 = d71.q.N(r3, r0, r12)
            if (r13 == r7) goto Lb9
        L5c:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r0 = r13.booleanValue()
            if (r0 == 0) goto Lc3
            d71.q r4 = r12.JX
            r5 = 0
            r6 = 2
        L68:
            if (r5 >= r6) goto La5
            p80.h r0 = p80.j.CG
            p80.m r0 = p80.m.MILLISECONDS
            r2 = 50
            long r8 = p80.l.W(r2, r0)
            r12.CH = r1
            r12.CJ = r4
            r12.CK = r3
            r12.CL = r6
            r12.CM = r5
            r12.CN = r5
            r12.CP = r10
            java.lang.Object r0 = p90.b9.W(r8, r12)
            r8 = r5
            if (r0 == r7) goto Lb9
        L89:
            r12.CH = r1
            r12.CJ = r4
            r12.CK = r3
            r12.CL = r6
            r12.CM = r8
            r12.CN = r5
            r12.CP = r11
            r4.getClass()
            java.lang.String r0 = "true"
            java.lang.Object r0 = d71.q.N(r3, r0, r12)
            if (r0 == r7) goto Lb9
        La2:
            int r5 = r8 + 1
            goto L68
        La5:
            r12.CH = r1
            r12.CJ = r1
            r12.CK = r1
            r0 = 5
            r12.CP = r0
            r4.getClass()
            java.lang.String r0 = "window.__claudeAppDraftAnswer?.()"
            java.lang.Object r13 = d71.q.N(r3, r0, r12)
            if (r13 != r7) goto Lba
        Lb9:
            return r7
        Lba:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r0 = r13.booleanValue()
            if (r0 == 0) goto Lc3
        Lc2:
            r1 = 1
        Lc3:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: d71.ks.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
