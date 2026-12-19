package com.anthropic.claude.madewidget.appwidget;

import android.app.job.JobParameters;
import android.app.job.JobService;
import d54.ss;
import g16.p;
import h41.q;
import h82.c8;
import h82.f;

/* JADX INFO: loaded from: classes5.dex */
public final class NewColorsJob extends JobService implements p {
    public static final /* synthetic */ int CF = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        if (!(getApplication() instanceof p)) {
            return false;
        }
        ((f) ss.H(f.class, null)).K(new c8(1, null)).BM(new q(this, jobParameters, (byte) 25));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
