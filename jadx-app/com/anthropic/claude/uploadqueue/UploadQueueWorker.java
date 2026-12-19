package com.anthropic.claude.uploadqueue;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import c08.h;
import c08.w;
import c08.z;
import c09.b0;
import c68.b1;
import c68.m;
import c72.f;
import g12.j;
import g36.s;
import g53.q;
import g62.c;
import j78.bj;
import j97.bd;
import java.util.LinkedHashMap;
import k58.bf;
import k70.g;
import p52.bl;
import p59.b;
import p90.b9;

/* JADX INFO: loaded from: classes6.dex */
public final class UploadQueueWorker extends CoroutineWorker {
    public final g CM;
    public final j CN;
    public final c CP;
    public final f JX;
    public final b1 JZ;
    public final long K0;

    public UploadQueueWorker(Context context, WorkerParameters workerParameters, g gVar, j jVar, c cVar, f fVar, b1 b1Var) {
        super(context, workerParameters);
        this.CM = gVar;
        this.CN = jVar;
        this.CP = cVar;
        this.JX = fVar;
        this.JZ = b1Var;
        this.K0 = cVar.B();
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(p58.f fVar) {
        return L(new bd(this, (b70.j) fVar, (byte) 3));
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
    
        if (r5 == r6) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(j97.bd r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.uploadqueue.UploadQueueWorker.L(j97.bd):java.lang.Object");
    }

    public final void M(q qVar, z zVar) {
        String str;
        WorkerParameters workerParameters = this.CG;
        h hVar = workerParameters.C;
        if (m.B(this.JZ, qVar.CF, qVar.CG)) {
            if (!this.CM.D(qVar)) {
                str = "finished";
            } else if (F()) {
                str = "stopped";
            } else {
                str = p70.q.H(zVar, new w()) ? "retry" : "gave_up";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("reason", str);
            if (F() && Build.VERSION.SDK_INT >= 31) {
                linkedHashMap.put("stop_reason", Integer.valueOf(this.CH.get()));
            }
            linkedHashMap.put("run_ms", Long.valueOf(this.CP.B() - this.K0));
            linkedHashMap.put("attempt", Integer.valueOf(workerParameters.F));
            linkedHashMap.put("fresh_starts", Integer.valueOf(hVar.D("fresh_starts", 0)));
            linkedHashMap.put("network_losses", Integer.valueOf(hVar.D("network_losses", 0)));
            this.JX.B("upload_queue_worker.run_ended", bl.B5(linkedHashMap));
        }
    }

    public final Object N(q qVar, bf bfVar) throws Throwable {
        h hVar = this.CG.C;
        Object objJ = bfVar.CG;
        boolean z = true;
        try {
            if (bfVar.CH) {
                p51.j.F(objJ);
            } else {
                p51.j.F(objJ);
                int iD = hVar.D("fresh_starts", 0);
                if (hVar.F("enqueuing_process_start", -1L) == Process.getStartElapsedRealtime() || iD >= 3) {
                    return Boolean.FALSE;
                }
                b0 b0VarJ = b0.J(this.CF);
                b0VarJ.getClass();
                p1.m mVar = b0VarJ.H(g65.f.BC(qVar), 1, g65.f.B7(qVar, iD + 1, hVar.D("network_losses", 0))).B;
                bfVar.CH = true;
                objJ = l46.f.J(mVar, bfVar);
                b bVar = b.CF;
                if (objJ == bVar) {
                    return bVar;
                }
            }
            objJ.getClass();
        } catch (Exception e) {
            b9.X(bfVar.getContext());
            bj.CD("could not start over as fresh work, so this worker uploads the files and may stall (" + i3.b.B4(e) + ")", g59.z.CG);
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final void P(q qVar, z zVar) {
        h hVar = this.CG.C;
        boolean zF = F();
        g gVar = this.CM;
        boolean z = false;
        if (zF ? !(Build.VERSION.SDK_INT < 31 || this.CH.get() != 7 || gVar.B.B1(qVar) == null || !gVar.D(qVar)) : !(!p70.q.H(zVar, new w()) || !s.C(gVar.F))) {
            z = true;
        }
        int iD = hVar.D("network_losses", 0);
        if (!z || iD >= 10) {
            return;
        }
        b0 b0VarJ = b0.J(this.CF);
        b0VarJ.getClass();
        b0VarJ.H(g65.f.BC(qVar), 1, g65.f.B7(qVar, hVar.D("fresh_starts", 0), iD + 1));
    }
}
