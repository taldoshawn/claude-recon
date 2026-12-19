package com.anthropic.claude.notification;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import c08.b2;
import c08.b3;
import c08.h;
import c08.z;
import c09.b0;
import d54.bp4;
import f89.t;
import g16.v;
import i22.bj;
import java.util.concurrent.TimeUnit;
import k32.c;
import p58.f;
import p69.j;

/* JADX INFO: loaded from: classes.dex */
public final class AccountCheckWorker extends CoroutineWorker {
    public static final v CN = new v(new bj(18));
    public final j CM;

    public AccountCheckWorker(Context context, WorkerParameters workerParameters, j jVar) {
        super(context, workerParameters);
        this.CM = jVar;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(f fVar) {
        return L(new bp4(this, (b70.j) fVar, (byte) 21));
    }

    public final Object L(bp4 bp4Var) {
        String strG;
        int iD;
        h hVar = this.CG.C;
        Object objInvoke = bp4Var.CH;
        p51.j.F(objInvoke);
        if (bp4Var.CJ) {
            iD = bp4Var.CG;
            strG = (String) bp4Var.CK;
        } else {
            strG = hVar.G("account");
            if (strG == null) {
                return new c08.v();
            }
            iD = hVar.D("earlier_runs", 0);
            c cVar = new c(strG);
            bp4Var.CK = strG;
            bp4Var.CG = iD;
            bp4Var.CJ = true;
            objInvoke = this.CM.invoke(cVar, bp4Var);
            p59.b bVar = p59.b.CF;
            if (objInvoke == bVar) {
                return bVar;
            }
        }
        p80.j jVar = (p80.j) objInvoke;
        if (jVar != null) {
            if (iD >= 2) {
                jVar = null;
            }
            if (jVar != null) {
                b3 b3Var = (b3) ((b2) t.BM(strG, iD + 1).L(p80.j.P(jVar.CF), TimeUnit.MILLISECONDS)).C();
                b0 b0VarJ = b0.J(this.CF);
                b0VarJ.getClass();
                b0VarJ.H("account-check-" + strG, 1, b3Var);
            }
        }
        return z.C();
    }
}
