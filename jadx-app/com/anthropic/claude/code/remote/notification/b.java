package com.anthropic.claude.code.remote.notification;

import android.content.Context;
import androidx.work.WorkerParameters;
import c08.b0;
import c08.bj;
import c08.h;
import c68.b1;
import c70.p5;
import f07.b3;
import f24.q;
import g16.m;
import g59.b2;
import g59.z;

/* JADX INFO: loaded from: classes.dex */
public final class b extends bj {
    public final m B;

    public b(m mVar) {
        this.B = mVar;
    }

    @Override // c08.bj
    public final b0 B(Context context, String str, WorkerParameters workerParameters) {
        h hVar = workerParameters.C;
        if (!str.equals(SessionAnswerActionWorker.class.getName())) {
            return null;
        }
        hVar.getClass();
        q qVarQ = b3.Q(hVar);
        m mVar = this.B;
        if (qVarQ != null) {
            return new SessionAnswerActionWorker(context, workerParameters, qVarQ, (g53.m) mVar.J().G(g53.m.class, null), (b1) mVar.J().G(b1.class, null));
        }
        try {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.K(z.CG, "SessionAnswerActionWorker args failed to parse", new b2[0], null, null, 56);
            c68.m.H((b1) mVar.J().G(b1.class, null), new p5(128));
        } catch (Throwable unused) {
        }
        g59.m mVar2 = new g59.m("malformed answer args");
        int iD = hVar.D("notificationId", 0);
        Integer numValueOf = Integer.valueOf(iD);
        if (iD == 0) {
            numValueOf = null;
        }
        return new SessionReplyActionWorker.DroppedEntryWorker(context, workerParameters, mVar2, numValueOf);
    }
}
