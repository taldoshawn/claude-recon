package com.anthropic.claude.madewidget.appwidget;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import b70.j;
import d37.hj;
import g36.r;
import h82.dj;
import h82.f;
import h82.fc;

/* JADX INFO: loaded from: classes5.dex */
public final class MadeWidgetWorker extends CoroutineWorker {
    public final f CM;
    public final dj CN;
    public final fc CP;
    public final r JX;

    public MadeWidgetWorker(Context context, WorkerParameters workerParameters, f fVar, dj djVar, fc fcVar, r rVar) {
        super(context, workerParameters);
        this.CM = fVar;
        this.CN = djVar;
        this.CP = fcVar;
        this.JX = rVar;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(p58.f fVar) {
        return L(new hj(this, (j) fVar, (byte) 11));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004f A[PHI: r8
      0x004f: PHI (r8v1 boolean) = (r8v0 boolean), (r8v3 boolean) binds: [B:14:0x004d, B:6:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x006d A[PHI: r8
      0x006d: PHI (r8v2 boolean) = (r8v0 boolean), (r8v1 boolean), (r8v3 boolean) binds: [B:12:0x0035, B:16:0x006b, B:7:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0084, code lost:
    
        if (r9.B(new h43.bh(r9, r14, (byte) 19)) == r10) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(d37.hj r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r14.CH
            p51.j.F(r0)
            byte r3 = r14.CJ
            h82.f r9 = r13.CM
            p59.b r10 = p59.b.CF
            r0 = 1
            r4 = 2
            r11 = 19
            r12 = 3
            if (r3 == 0) goto L1b
            if (r3 == r0) goto L2b
            boolean r8 = r14.CG
            if (r3 == r4) goto L4f
            if (r3 == r12) goto L6d
            goto L87
        L1b:
            r14.CJ = r0
            r9.getClass()
            h43.bh r0 = new h43.bh
            r0.<init>(r9, r14, r11)
            java.lang.Object r0 = r9.B(r0)
            if (r0 == r10) goto L86
        L2b:
            androidx.work.WorkerParameters r0 = r13.CG
            c08.h r0 = r0.C
            java.lang.String r1 = "is_online"
            boolean r8 = r0.B(r1)
            if (r8 == 0) goto L6d
            p80.h r0 = p80.j.CG
            p80.m r0 = p80.m.SECONDS
            r3 = 5
            long r0 = p80.l.W(r3, r0)
            h80.b7 r2 = new h80.b7
            r2.<init>(r13, r3)
            r14.CG = r8
            r14.CJ = r4
            java.lang.Object r0 = p90.b9.C2(r0, r2, r14)
            if (r0 == r10) goto L86
        L4f:
            h75.hb r0 = new h75.hb
            h82.fc r2 = r13.CP
            java.lang.String r4 = ""
            java.lang.String r5 = "a50ef98015be"
            r1 = 1
            r3 = 0
            r6 = 0
            r7 = 9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            p90.cx r0 = r9.K(r0)
            r14.CG = r8
            r14.CJ = r12
            java.lang.Object r0 = r0.C6(r14)
            if (r0 == r10) goto L86
        L6d:
            d54.bd8 r0 = new d54.bd8
            r1 = 6
            r0.<init>(r13, r8, r1)
            r9.K(r0)
            r14.CG = r8
            r0 = 4
            r14.CJ = r0
            h43.bh r0 = new h43.bh
            r0.<init>(r9, r14, r11)
            java.lang.Object r0 = r9.B(r0)
            if (r0 != r10) goto L87
        L86:
            return r10
        L87:
            c08.x r0 = c08.z.C()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.madewidget.appwidget.MadeWidgetWorker.L(d37.hj):java.lang.Object");
    }
}
