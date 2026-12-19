package com.anthropic.claude.code.remote.notification;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import c68.b1;
import f16.p2;
import f24.l;
import g12.j;
import g39.d;
import g39.s;
import g53.m;
import p58.f;

/* JADX INFO: loaded from: classes4.dex */
public final class CCRPermissionActionWorker extends CoroutineWorker {
    public final l CM;
    public final m CN;
    public final b1 CP;
    public final g12.b JX;
    public final j JZ;
    public boolean K0;

    public CCRPermissionActionWorker(Context context, WorkerParameters workerParameters, l lVar, m mVar, b1 b1Var, g12.b bVar, j jVar) {
        super(context, workerParameters);
        this.CM = lVar;
        this.CN = mVar;
        this.CP = b1Var;
        this.JX = bVar;
        this.JZ = jVar;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(f fVar) {
        return L(new p2(this, (b70.j) fVar, (byte) 6));
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x004b, code lost:
    
        if (r3 == r8) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(f16.p2 r11) {
        /*
            r10 = this;
            java.lang.Object r3 = r11.CG
            p51.j.F(r3)
            byte r0 = r11.CH
            p59.b r8 = p59.b.CF
            r1 = 1
            r9 = 0
            if (r0 == 0) goto L10
            if (r0 == r1) goto L21
            goto L4e
        L10:
            r11.CH = r1
            d98.n9 r0 = new d98.n9
            r1 = 18
            r0.<init>(r11, r1)
            android.content.Context r1 = r10.CF
            java.lang.Object r0 = f07.l.P(r1, r0)
            if (r0 == r8) goto L4d
        L21:
            l88.cr r0 = new l88.cr
            f24.j r4 = new f24.j
            r4.<init>(r10)
            f24.h r5 = new f24.h
            r5.<init>(r10)
            f24.f r6 = new f24.f
            r6.<init>(r10, r9)
            f24.l r1 = r10.CM
            g53.m r2 = r10.CN
            c68.b1 r3 = r10.CP
            r7 = 10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r1 = 2
            r11.CH = r1
            d70.v r1 = new d70.v
            r2 = 19
            r1.<init>(r0, r11, r2)
            java.lang.Enum r3 = r0.D7(r1)
            if (r3 != r8) goto L4e
        L4d:
            return r8
        L4e:
            f24.m r3 = (f24.m) r3
            int r0 = r3.ordinal()
            f24.l r1 = r10.CM
            if (r0 == 0) goto L69
            c08.v r3 = new c08.v
            r3.<init>()
            java.lang.Integer r0 = r1.P
            if (r0 == 0) goto L68
            boolean r0 = r10.K0
            if (r0 != 0) goto L68
            r10.M(r9)
        L68:
            return r3
        L69:
            c08.x r3 = c08.z.C()
            boolean r0 = r1.H
            if (r0 != 0) goto L7e
            d37.j7 r0 = new d37.j7
            r1 = 27
            r0.<init>(r10, r1)
            g12.b r10 = r10.JX
            r1 = 3
            p90.b9.BF(r10, r9, r9, r0, r1)
        L7e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.notification.CCRPermissionActionWorker.L(f16.p2):java.lang.Object");
    }

    public final void M(boolean z) {
        l lVar = this.CM;
        String str = lVar.F;
        String str2 = lVar.G;
        d.D(this.CF, str, str2, s.CODE_REQUIRES_ACTION, z, !this.CP.F(str2), null, false, false, false, new f24.f(this, (byte) 1), 960);
    }
}
