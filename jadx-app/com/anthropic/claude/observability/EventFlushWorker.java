package com.anthropic.claude.observability;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import b70.j;
import c08.v;
import c08.w;
import f78.l;
import g19.z;
import h81.b1;
import i36.bc_;
import i36.bs;
import i36.p;
import p58.f;
import p59.b;

/* JADX INFO: loaded from: classes2.dex */
public final class EventFlushWorker extends CoroutineWorker {
    public final bc_ CM;

    public EventFlushWorker(Context context, WorkerParameters workerParameters, bc_ bc_Var) {
        super(context, workerParameters);
        this.CM = bc_Var;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(f fVar) {
        return L(new p(this, (j) fVar, (byte) 2));
    }

    public final Object L(p pVar) {
        int i = this.CG.F;
        Object objG = pVar.CG;
        p51.j.F(objG);
        if (!pVar.CH) {
            b1 b1Var = new b1(this, (byte) 22);
            pVar.CH = true;
            bc_ bc_Var = this.CM;
            bc_Var.getClass();
            objG = bc_Var.G(bs.CF, i, b1Var, new l(bc_Var, pVar, (byte) 1));
            b bVar = b.CF;
            if (objG == bVar) {
                return bVar;
            }
        }
        if (((z) objG).C) {
            return i < 2 ? new w() : new v();
        }
        return c08.z.C();
    }
}
