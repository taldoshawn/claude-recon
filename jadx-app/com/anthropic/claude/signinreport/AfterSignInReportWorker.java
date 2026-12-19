package com.anthropic.claude.signinreport;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import b70.j;
import d54.ll;
import g16.v;
import g53.m;
import j65.h;
import p58.f;

/* JADX INFO: loaded from: classes2.dex */
public final class AfterSignInReportWorker extends CoroutineWorker {
    public static final v CN = new v(new h(11));
    public final m CM;

    public AfterSignInReportWorker(Context context, WorkerParameters workerParameters, m mVar) {
        super(context, workerParameters);
        this.CM = mVar;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(f fVar) {
        return L(new ll(this, (j) fVar, (byte) 4));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x011e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0124  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009c, code lost:
    
        if (r5 == r11) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00db, code lost:
    
        if (r5 == r11) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(d54.ll r15) {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.signinreport.AfterSignInReportWorker.L(d54.ll):java.lang.Object");
    }
}
