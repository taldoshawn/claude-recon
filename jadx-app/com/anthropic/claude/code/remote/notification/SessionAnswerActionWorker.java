package com.anthropic.claude.code.remote.notification;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import b70.j;
import c68.b1;
import f16.p2;
import f24.p;
import f24.q;
import g39.d;
import g39.s;
import g53.m;
import p58.f;

/* JADX INFO: loaded from: classes4.dex */
public final class SessionAnswerActionWorker extends CoroutineWorker {
    public final q CM;
    public final m CN;
    public final b1 CP;

    public SessionAnswerActionWorker(Context context, WorkerParameters workerParameters, q qVar, m mVar, b1 b1Var) {
        super(context, workerParameters);
        this.CM = qVar;
        this.CN = mVar;
        this.CP = b1Var;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(f fVar) {
        return L(new p2(this, (j) fVar, (byte) 7));
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0046, code lost:
    
        if (r0.C(new f19.c3(r0, r8, (byte) 11)) == r6) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(f16.p2 r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r8.CG
            p51.j.F(r0)
            byte r0 = r8.CH
            p59.b r6 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto Lf
            if (r0 == r1) goto L20
            goto L49
        Lf:
            r8.CH = r1
            d98.n9 r0 = new d98.n9
            r1 = 18
            r0.<init>(r8, r1)
            android.content.Context r1 = r7.CF
            java.lang.Object r0 = f07.l.P(r1, r0)
            if (r0 == r6) goto L48
        L20:
            f24.r r0 = new f24.r
            c6.k r4 = new c6.k
            r1 = 25
            r4.<init>(r7, r1)
            f24.p r5 = new f24.p
            r1 = 0
            r5.<init>(r7, r1)
            f24.q r1 = r7.CM
            g53.m r2 = r7.CN
            c68.b1 r3 = r7.CP
            r0.<init>(r1, r2, r3, r4, r5)
            r1 = 2
            r8.CH = r1
            f19.c3 r1 = new f19.c3
            r2 = 11
            r1.<init>(r0, r8, r2)
            java.lang.Object r0 = r0.C(r1)
            if (r0 != r6) goto L49
        L48:
            return r6
        L49:
            c08.x r0 = c08.z.C()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.code.remote.notification.SessionAnswerActionWorker.L(f16.p2):java.lang.Object");
    }

    public final void M(String str, boolean z, boolean z8, boolean z10) {
        q qVar = this.CM;
        String str2 = qVar.C;
        String str3 = qVar.D;
        d.C(this.CF, str2, str3, s.CODE_REQUIRES_ACTION, z, !this.CP.F(str3), str, z8, qVar.Q, z10, new p(this, (byte) 1));
    }
}
