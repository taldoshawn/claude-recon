package com.anthropic.claude.observability;

import android.app.job.JobParameters;
import android.app.job.JobService;
import d54.ss;
import f16.dc1;
import g12.j;
import g16.p;
import i36.b3;
import java.io.File;
import p90.b9;
import p90.cx;

/* JADX INFO: loaded from: classes5.dex */
public final class EventFlushJob extends JobService implements p {
    public cx CF;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        if (!(getApplication() instanceof p)) {
            return false;
        }
        b3 b3Var = (b3) ss.H(b3.class, null);
        b3Var.D = true;
        this.CF = b9.BF(b9.D(((j) ss.H(j.class, null)).C()), null, 0, new dc1((Object) jobParameters, (Object) b3Var, (Object) this, (byte) 1), 3);
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        cx cxVar = this.CF;
        if (cxVar != null) {
            cxVar.J(null);
        }
        b3 b3Var = (b3) ss.H(b3.class, null);
        new File(b3Var.B.getNoBackupFilesDir(), "event-flush-job-run").delete();
        b3Var.D = false;
        return true;
    }
}
