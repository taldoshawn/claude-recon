package com.anthropic.claude.chat;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import b70.j;
import c08.z;
import d98.bb8;
import d98.d89;
import g59.b1;
import g59.b2;
import java.util.Set;
import p52.bc_;
import p58.f;
import p80.h;
import p80.l;
import p80.m;
import p90.b9;
import p93.d1;
import p93.v;

/* JADX INFO: loaded from: classes4.dex */
public final class SseKeepaliveWorker extends CoroutineWorker {
    public static final d1 CM = v.D(bc_.CF);

    public SseKeepaliveWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(f fVar) {
        return L(new d89(this, (j) fVar, (byte) 2));
    }

    public final Object L(d89 d89Var) {
        Object objC2 = d89Var.CG;
        p51.j.F(objC2);
        if (!d89Var.CH) {
            Set set = (Set) CM.getValue();
            WorkerParameters workerParameters = this.CG;
            if (!set.contains(workerParameters.B)) {
                b1 b1Var = b1.B;
                b1.C("SseKeepaliveWorker: turn ended or process restarted since enqueue, bailing", new b2[0], "Log");
                return z.C();
            }
            h hVar = p80.j.CG;
            int iD = workerParameters.C.D("max_hold_sec", 300);
            m mVar = m.SECONDS;
            long jW = l.W(iD, mVar);
            b1 b1Var2 = b1.B;
            b1.C("SseKeepaliveWorker: holding", new b2[]{new b2("cap_sec", new Long(p80.j.B6(jW, mVar)))}, "Log");
            bb8 bb8Var = new bb8((Object) this, (byte) 3);
            d89Var.CH = true;
            objC2 = b9.C2(jW, bb8Var, d89Var);
            p59.b bVar = p59.b.CF;
            if (objC2 == bVar) {
                return bVar;
            }
        }
        if (((Set) objC2) == null) {
            b1 b1Var3 = b1.B;
            b1.C("SseKeepaliveWorker: hit cap without being released", new b2[0], "Log");
        }
        return z.C();
    }
}
