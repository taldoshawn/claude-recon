package com.anthropic.claude.filedownload;

import android.app.Notification;
import android.app.job.JobParameters;
import android.app.job.JobService;
import e77.t;
import g39.k;
import g59.b1;
import g59.z;
import h34.br;
import h34.j;
import h34.x;
import java.util.Map;
import m90.jk;
import org.chromium.net.R;
import p52.bb;
import p52.bk;
import p90.b9;
import p90.bm;
import p90.c7;
import p90.cx;
import p90.d0;
import p93.d1;
import p96.q;

/* JADX INFO: loaded from: classes5.dex */
public final class DownloadJob extends JobService {
    public static final /* synthetic */ int CG = 0;
    public final p96.f CF;

    public DownloadJob() {
        d0 d0VarJ = b9.J();
        p98.f fVar = bm.B;
        this.CF = b9.D(jk.C9(d0VarJ, q.B));
    }

    public final boolean B(JobParameters jobParameters, long j, String str, int i) {
        try {
            int iJ = j.J(j);
            g39.q.K(this, k.DOWNLOADS);
            p4.q qVar = new p4.q(this, "downloads");
            qVar.BF.icon = R.drawable.notification_small_icon;
            qVar.G = p4.q.H(str);
            qVar.S(8, true);
            j.G(qVar, this, j.F(this, j));
            qVar.S = (byte) 0;
            qVar.T = 0;
            qVar.V = true;
            Notification notificationF = qVar.F();
            notificationF.getClass();
            setNotification(jobParameters, iJ, notificationF, i);
            return true;
        } catch (Exception e) {
            b1.B.J(e, "Download job: a call into Android threw", z.CG, x.CH);
            return false;
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        b9.Q(this.CF, null);
        d1 d1Var = br.C;
        d1Var.getClass();
        d1Var.R(null, bb.CF);
        super.onDestroy();
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        Object value;
        if (!br.F(jobParameters.getJobId())) {
            return false;
        }
        cx cxVarBF = b9.BF(this.CF, null, 0, new t(jobParameters, this, null, (byte) 29), 3);
        d1 d1Var = br.C;
        do {
            value = d1Var.getValue();
        } while (!d1Var.P(value, bk.BL((Map) value, new p51.k(Integer.valueOf(jobParameters.getJobId()), cxVarBF))));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        Object value;
        Map map;
        d1 d1Var = br.C;
        do {
            value = d1Var.getValue();
            map = (Map) value;
        } while (!d1Var.P(value, bk.BF(map, Integer.valueOf(jobParameters.getJobId()))));
        c7 c7Var = (c7) map.get(Integer.valueOf(jobParameters.getJobId()));
        if (c7Var != null) {
            c7Var.J(null);
        }
        return br.F(jobParameters.getJobId());
    }
}
