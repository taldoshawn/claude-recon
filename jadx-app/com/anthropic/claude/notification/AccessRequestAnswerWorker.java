package com.anthropic.claude.notification;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import b70.j;
import c68.b1;
import d47.x;
import g53.m;
import g62.c;
import java.util.Set;
import p52.t;
import p58.f;

/* JADX INFO: loaded from: classes5.dex */
public final class AccessRequestAnswerWorker extends CoroutineWorker {
    public static final Set JX = t.D9(new Integer[]{408, 409, 429});
    public final m CM;
    public final b1 CN;
    public final c CP;

    public AccessRequestAnswerWorker(Context context, WorkerParameters workerParameters, m mVar, b1 b1Var, c cVar) {
        super(context, workerParameters);
        this.CM = mVar;
        this.CN = b1Var;
        this.CP = cVar;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(f fVar) {
        return L(new x(this, (j) fVar, (byte) 4));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x0119  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0096, code lost:
    
        if (r3 == r8) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(d47.x r22) {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.notification.AccessRequestAnswerWorker.L(d47.x):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0073, code lost:
    
        if (r3 == r8) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0113, code lost:
    
        if (r3 == r8) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(java.lang.String r13, java.lang.String r14, h91.f3 r15) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.notification.AccessRequestAnswerWorker.M(java.lang.String, java.lang.String, h91.f3):java.lang.Object");
    }
}
