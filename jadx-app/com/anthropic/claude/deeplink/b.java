package com.anthropic.claude.deeplink;

import g51.f;
import p69.j;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends f implements j {
    public byte CH;
    public final /* synthetic */ CallWindowActivity CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(CallWindowActivity callWindowActivity) {
        super(2, null);
        this.CJ = callWindowActivity;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0078 A[Catch: all -> 0x000f, TRY_LEAVE, TryCatch #0 {all -> 0x000f, blocks: (B:5:0x000b, B:8:0x0012, B:13:0x0029, B:15:0x0042, B:17:0x004a, B:19:0x0054, B:21:0x0066, B:22:0x0071, B:23:0x0077, B:24:0x0078, B:11:0x0019), top: B:40:0x0007 }] */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        if (l58.b.BZ(r5, r6, r7, r8, r9, r10) == r3) goto L26;
     */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            byte r0 = r10.CH
            com.anthropic.claude.deeplink.CallWindowActivity r2 = r10.CJ
            p59.b r3 = p59.b.CF
            r4 = 1
            if (r0 == 0) goto L16
            if (r0 == r4) goto L12
            p51.j.F(r11)     // Catch: java.lang.Throwable -> Lf
            goto L88
        Lf:
            r3 = move-exception
            goto L9c
        L12:
            p51.j.F(r11)     // Catch: java.lang.Throwable -> Lf
            goto L29
        L16:
            p51.j.F(r11)
            r10.CH = r4     // Catch: java.lang.Throwable -> Lf
            int r0 = com.anthropic.claude.deeplink.CallWindowActivity.CH     // Catch: java.lang.Throwable -> Lf
            g36.q r0 = new g36.q     // Catch: java.lang.Throwable -> Lf
            r1 = 7
            r0.<init>(r2, r10, r1)     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r11 = r2.K(r0)     // Catch: java.lang.Throwable -> Lf
            if (r11 == r3) goto L87
        L29:
            android.app.ActivityManager$AppTask r11 = (android.app.ActivityManager.AppTask) r11     // Catch: java.lang.Throwable -> Lf
            z9.x r5 = r2.getLifecycle()     // Catch: java.lang.Throwable -> Lf
            z9.w r6 = z9.w.CK     // Catch: java.lang.Throwable -> Lf
            p98.f r0 = p90.bm.B     // Catch: java.lang.Throwable -> Lf
            p91.d r0 = p96.q.B     // Catch: java.lang.Throwable -> Lf
            p91.d r8 = r0.CK     // Catch: java.lang.Throwable -> Lf
            p58.k r0 = r10.CG     // Catch: java.lang.Throwable -> Lf
            r0.getClass()     // Catch: java.lang.Throwable -> Lf
            boolean r7 = r8.FD(r0)     // Catch: java.lang.Throwable -> Lf
            if (r7 != 0) goto L78
            z9.w r0 = r5.C()     // Catch: java.lang.Throwable -> Lf
            z9.w r1 = z9.w.CF     // Catch: java.lang.Throwable -> Lf
            if (r0 == r1) goto L71
            z9.w r0 = r5.C()     // Catch: java.lang.Throwable -> Lf
            int r0 = r0.compareTo(r6)     // Catch: java.lang.Throwable -> Lf
            if (r0 < 0) goto L78
            int r0 = com.anthropic.claude.deeplink.CallWindowActivity.CH     // Catch: java.lang.Throwable -> Lf
            z9.c7 r0 = r2.CF     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Lf
            com.anthropic.claude.deeplink.CallWindowActivity$b r0 = (com.anthropic.claude.deeplink.CallWindowActivity.b) r0     // Catch: java.lang.Throwable -> Lf
            r0.C = r4     // Catch: java.lang.Throwable -> Lf
            boolean r0 = com.anthropic.claude.deeplink.CallWindowActivity.L()     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L88
            android.content.Intent r0 = r2.getIntent()     // Catch: java.lang.Throwable -> Lf
            r0.getClass()     // Catch: java.lang.Throwable -> Lf
            r2.H(r0, r11)     // Catch: java.lang.Throwable -> Lf
            goto L88
        L71:
            androidx.lifecycle.LifecycleDestroyedException r0 = new androidx.lifecycle.LifecycleDestroyedException     // Catch: java.lang.Throwable -> Lf
            r1 = 0
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lf
            throw r0     // Catch: java.lang.Throwable -> Lf
        L78:
            f4.bg r9 = new f4.bg     // Catch: java.lang.Throwable -> Lf
            r0 = 4
            r9.<init>(r2, r11, r0)     // Catch: java.lang.Throwable -> Lf
            r0 = 2
            r10.CH = r0     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r10 = l58.b.BZ(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Lf
            if (r10 != r3) goto L88
        L87:
            return r3
        L88:
            int r0 = com.anthropic.claude.deeplink.CallWindowActivity.CH
            boolean r0 = r2.isChangingConfigurations()
            if (r0 != 0) goto L99
            boolean r0 = r2.isFinishing()
            if (r0 != 0) goto L99
            r2.finish()
        L99:
            p51.b2 r0 = p51.b2.B
            return r0
        L9c:
            int r0 = com.anthropic.claude.deeplink.CallWindowActivity.CH
            boolean r0 = r2.isChangingConfigurations()
            if (r0 != 0) goto Lad
            boolean r0 = r2.isFinishing()
            if (r0 != 0) goto Lad
            r2.finish()
        Lad:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.deeplink.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
