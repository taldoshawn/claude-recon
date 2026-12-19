package com.anthropic.claude.code.remote.notification;

import android.content.Context;
import androidx.work.WorkerParameters;
import c08.b0;
import c08.bj;
import c08.h;
import c68.b1;
import com.anthropic.claude.core.telemetry.SilentException;
import d38.gv;
import d51.t;
import f07.b5;
import f24.x;
import g16.m;
import g59.b2;
import g59.z;
import java.util.concurrent.CancellationException;
import p69.l;

/* JADX INFO: loaded from: classes.dex */
public final class c extends bj {
    public final m B;
    public final l C;

    public c(m mVar) {
        t tVar = new t(4, gv.B, null, "", "6a6ff751def0", 0, (byte) 10);
        this.B = mVar;
        this.C = tVar;
    }

    @Override // c08.bj
    public final b0 B(Context context, String str, WorkerParameters workerParameters) {
        m mVar = this.B;
        z zVar = z.CG;
        h hVar = workerParameters.C;
        if (!str.equals(SessionReplyActionWorker.class.getName())) {
            return null;
        }
        int iD = hVar.D("notificationId", 0);
        Integer numValueOf = Integer.valueOf(iD);
        if (iD == 0) {
            numValueOf = null;
        }
        try {
            try {
                x xVarC3 = b5.C3(hVar);
                try {
                    if (xVarC3 != null) {
                        return new SessionReplyActionWorker(context, workerParameters, xVarC3, (g53.m) mVar.J().G(g53.m.class, null), (b1) mVar.J().G(b1.class, null), true, this.C);
                    }
                    g59.b1 b1Var = g59.b1.B;
                    g59.b1.K(zVar, "SessionReplyActionWorker args failed to parse", new b2[0], null, null, 56);
                    return new SessionReplyActionWorker.DroppedEntryWorker(context, workerParameters, new g59.m("malformed args"), numValueOf);
                } catch (Exception e) {
                    e = e;
                }
            } catch (CancellationException e14) {
                throw e14;
            }
        } catch (Exception e97) {
            e = e97;
        }
        try {
            SilentException.B(new SilentException("SessionReplyActionWorker factory failed", e), zVar, null, 6);
        } catch (Throwable unused) {
        }
        return new SessionReplyActionWorker.DroppedEntryWorker(context, workerParameters, new g59.m("factory failure"), numValueOf);
    }
}
