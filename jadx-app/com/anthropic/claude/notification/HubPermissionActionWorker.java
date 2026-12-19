package com.anthropic.claude.notification;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import c68.b1;
import g39.g;
import g53.m;
import g56.d;
import g62.c;
import h95.c3;
import i34.j;
import i34.k;
import p58.f;

/* JADX INFO: loaded from: classes5.dex */
public final class HubPermissionActionWorker extends CoroutineWorker {
    public static final j K3 = new j();
    public final k CM;
    public final m CN;
    public final b1 CP;
    public final c JX;
    public final g JZ;
    public final g56.g K0;
    public final d K1;
    public final g33.m K2;

    public HubPermissionActionWorker(Context context, WorkerParameters workerParameters, k kVar, m mVar, b1 b1Var, c cVar, g gVar, g56.g gVar2, d dVar, g33.m mVar2) {
        super(context, workerParameters);
        this.CM = kVar;
        this.CN = mVar;
        this.CP = b1Var;
        this.JX = cVar;
        this.JZ = gVar;
        this.K0 = gVar2;
        this.K1 = dVar;
        this.K2 = mVar2;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(f fVar) {
        return L(new c3(this, (b70.j) fVar, (byte) 6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0048, code lost:
    
        if (r3 == r7) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(h95.c3 r11) {
        /*
            r10 = this;
            java.lang.Object r3 = r11.CG
            p51.j.F(r3)
            byte r0 = r11.CH
            p59.b r7 = p59.b.CF
            r8 = 1
            if (r0 == 0) goto Lf
            if (r0 == r8) goto L20
            goto L4b
        Lf:
            r11.CH = r8
            d98.n9 r0 = new d98.n9
            r1 = 18
            r0.<init>(r11, r1)
            android.content.Context r1 = r10.CF
            java.lang.Object r0 = f07.l.P(r1, r0)
            if (r0 == r7) goto L4a
        L20:
            i34.p r0 = new i34.p
            f34.g r4 = new f34.g
            r4.<init>(r10)
            androidx.work.WorkerParameters r1 = r10.CG
            int r5 = r1.F
            i34.h r6 = new i34.h
            r9 = 0
            r6.<init>(r10, r9)
            i34.k r1 = r10.CM
            g53.m r2 = r10.CN
            g62.c r3 = r10.JX
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1 = 2
            r11.CH = r1
            d71.kb r1 = new d71.kb
            r2 = 8
            r1.<init>(r0, r9, r11, r2)
            java.lang.Object r3 = r0.G(r1)
            if (r3 != r7) goto L4b
        L4a:
            return r7
        L4b:
            i34.l r3 = (i34.l) r3
            int r0 = r3.ordinal()
            if (r0 == 0) goto L61
            if (r0 == r8) goto L5b
            c08.v r0 = new c08.v
            r0.<init>()
            return r0
        L5b:
            c08.w r0 = new c08.w
            r0.<init>()
            return r0
        L61:
            c08.x r0 = c08.z.C()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.notification.HubPermissionActionWorker.L(h95.c3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x009b A[PHI: r3 r33 r34 r35 r36
      0x009b: PHI (r3v5 g39.v) = (r3v2 g39.v), (r3v6 g39.v) binds: [B:13:0x0071, B:18:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r33v3 java.lang.String) = (r33v1 java.lang.String), (r33v4 java.lang.String) binds: [B:13:0x0071, B:18:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r34v3 java.lang.String) = (r34v1 java.lang.String), (r34v4 java.lang.String) binds: [B:13:0x0071, B:18:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r35v3 g41.k) = (r35v1 g41.k), (r35v4 g41.k) binds: [B:13:0x0071, B:18:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r36v3 g39.s) = (r36v1 g39.s), (r36v4 g39.s) binds: [B:13:0x0071, B:18:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:46:0x0115  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c5 A[EDGE_INSN: B:49:0x00c5->B:27:0x00c5 BREAK  A[LOOP:0: B:23:0x00ad->B:51:?], SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x008e, code lost:
    
        if (r4 == r5) goto L16;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:30:0x00d9, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(java.lang.String r33, java.lang.String r34, g41.k r35, g39.s r36, h34.k7 r37) {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.notification.HubPermissionActionWorker.M(java.lang.String, java.lang.String, g41.k, g39.s, h34.k7):java.lang.Object");
    }
}
