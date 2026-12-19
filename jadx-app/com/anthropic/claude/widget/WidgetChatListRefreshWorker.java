package com.anthropic.claude.widget;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import c08.x;
import com.anthropic.claude.core.telemetry.SilentException;
import d38.gq;
import g12.j;
import g29.d;
import g59.b1;
import g59.b2;
import g59.q;
import j15.k;
import java.util.HashSet;
import java.util.concurrent.CancellationException;
import k80.c;
import k88.c3;
import k88.dz;
import k88.fp;
import k88.fs;
import k88.ft;
import k88.fv;
import k88.jh;
import k88.jn;
import k88.k1;
import k88.kd;
import p58.f;
import p59.b;
import p69.g;
import p80.m;
import p80.w;
import p80.z;
import p90.b9;

/* JADX INFO: loaded from: classes6.dex */
public final class WidgetChatListRefreshWorker extends CoroutineWorker {
    public static final long K3;
    public static final /* synthetic */ int K4 = 0;
    public final kd CM;
    public final j CN;
    public final jh CP;
    public final fv JX;
    public final d JZ;
    public final jn K0;
    public final k1 K1;
    public final z K2;

    static {
        k.B.getClass();
        K3 = p80.j.B6(j15.j.C, m.HOURS);
    }

    public WidgetChatListRefreshWorker(Context context, WorkerParameters workerParameters, kd kdVar, j jVar, jh jhVar, fv fvVar, d dVar, jn jnVar, k1 k1Var, z zVar) {
        super(context, workerParameters);
        this.CM = kdVar;
        this.CN = jVar;
        this.CP = jhVar;
        this.JX = fvVar;
        this.JZ = dVar;
        this.K0 = jnVar;
        this.K1 = k1Var;
        this.K2 = zVar;
    }

    public static Object L(g59.m mVar, g gVar, c cVar) {
        boolean zBooleanValue;
        Object objInvoke = cVar.CG;
        try {
            if (cVar.CH) {
                mVar = (g59.m) cVar.CJ;
                p51.j.F(objInvoke);
            } else {
                p51.j.F(objInvoke);
                cVar.CJ = mVar;
                cVar.CH = true;
                objInvoke = gVar.invoke(cVar);
                b bVar = b.CF;
                if (objInvoke == bVar) {
                    return bVar;
                }
            }
            zBooleanValue = ((Boolean) objInvoke).booleanValue();
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e14) {
            T(mVar, e14);
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static void T(g59.m mVar, Exception exc) {
        if (q.J(exc)) {
            b1 b1Var = b1.B;
            b1.C("widget_refresh: failed", new b2[]{g04.b.BC("step", mVar), g04.b.BH("error", exc)}, "Log");
            return;
        }
        SilentException.B(new SilentException("widget_refresh: " + mVar + " failed: " + i3.b.B4(exc)), g59.z.CG, null, 6);
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(f fVar) {
        return M(new fp(this, (b70.j) fVar));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 37821. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object M(k88.fp r40) {
        /*
            Method dump skipped, instruction units count: 3782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.widget.WidgetChatListRefreshWorker.M(k88.fp):java.lang.Object");
    }

    public final x N(g59.m mVar) {
        b1 b1Var = b1.B;
        b1.C("widget_refresh: no session", new b2[]{g04.b.BC("trigger", Q()), new b2("attempt", Integer.valueOf(this.CG.F)), g04.b.BC("work_id", R()), g04.b.BC("session", mVar)}, "Log");
        return c08.z.C();
    }

    public final boolean P() {
        return this.CG.D.contains("widget_chat_list_refresh_tap");
    }

    public final g59.m Q() {
        HashSet hashSet = this.CG.D;
        if (hashSet.contains("widget_chat_list_refresh_tap")) {
            return new g59.m("tap");
        }
        if (hashSet.contains("widget_chat_list_refresh_seed")) {
            return new g59.m("seed");
        }
        return hashSet.contains("widget_chat_list_refresh_periodic") ? new g59.m("periodic") : new g59.m("unknown");
    }

    public final g59.m R() {
        String string = this.CG.B.toString();
        if (string != null) {
            return new g59.m(string);
        }
        return null;
    }

    public final Object S(g16.b2 b2Var, f fVar) {
        return b9.BX(this.CN.B(), new gq(b2Var, null, (byte) 3), fVar);
    }

    public final Object V(String str, fs fsVar) {
        p51.j.F(fsVar.CG);
        if (!fsVar.CJ) {
            fsVar.CJ = true;
            dz dzVar = (dz) this.K1;
            Object objBX = b9.BX(dzVar.D.C(), new k51.b(dzVar, str, (byte) 29), fsVar);
            Object obj = b.CF;
            if (objBX != obj) {
                objBX = p51.b2.B;
            }
            if (objBX == obj) {
                return obj;
            }
        }
        return N(new g59.m("sign_in_ended"));
    }

    public final Object W(g16.b2 b2Var, fs fsVar) {
        p51.j.F(fsVar.CG);
        boolean z = fsVar.CJ;
        p51.b2 b2Var2 = p51.b2.B;
        if (!z && ((c3) this.CP).D()) {
            g59.m mVar = new g59.m("saved_list");
            ft ftVar = new ft(this, b2Var, (byte) 0);
            fsVar.CJ = true;
            Object objL = L(mVar, ftVar, new c(this, fsVar));
            b bVar = b.CF;
            if (objL == bVar) {
                return bVar;
            }
        }
        return b2Var2;
    }

    public /* synthetic */ WidgetChatListRefreshWorker(Context context, WorkerParameters workerParameters, kd kdVar, j jVar, jh jhVar, fv fvVar, d dVar, jn jnVar, k1 k1Var, z zVar, int i, p70.j jVar2) {
        this(context, workerParameters, kdVar, jVar, jhVar, fvVar, dVar, jnVar, k1Var, (i & 512) != 0 ? w.B : zVar);
    }
}
