package com.anthropic.claude.code.remote.notification;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import c92.bb;
import com.anthropic.claude.core.telemetry.SilentException;
import d59.m;
import e71.d8;
import f07.b3;
import f15.fc;
import f16.c69;
import f20.dp;
import f24.d;
import f24.s;
import f24.w;
import g14.g;
import g16.p;
import g42.bd;
import g42.v;
import p4.bv;
import p51.h;
import p51.j;
import p51.l;
import p70.b5;
import p70.q;
import q14.f;

/* JADX INFO: loaded from: classes4.dex */
public final class SessionReplyActionReceiver extends BroadcastReceiver implements p {
    public static final /* synthetic */ int CN = 0;
    public final h CF = j.C(1, new d(this, 7));
    public final h CG = j.C(1, new d(this, 8));
    public final h CH = j.C(1, new d(this, 9));
    public final h CJ = j.C(1, new d(this, 10));
    public final h CK = j.C(1, new d(this, 11));
    public final h CL = j.C(1, new d(this, 12));
    public final h CM = j.C(1, new d(this, 13));

    public static final void C(Context context, b5 b5Var, Handler handler, SessionReplyActionReceiver sessionReplyActionReceiver, Intent intent, w wVar, boolean z, m mVar, BroadcastReceiver.PendingResult pendingResult) {
        if (g.C(context)) {
            int i = b5Var.CF + 1;
            b5Var.CF = i;
            if (i < 15) {
                handler.postDelayed(new s(context, b5Var, handler, sessionReplyActionReceiver, intent, wVar, z, mVar, pendingResult, (byte) 1), 100L);
                return;
            }
        }
        sessionReplyActionReceiver.D(context, intent, wVar, z, mVar, pendingResult);
    }

    public final void B(Context context, Intent intent, m mVar) {
        Object lVar;
        Object lVar2;
        if (q.H(intent.getAction(), "com.anthropic.claude.action.SESSION_REPLY") || q.H(intent.getAction(), "com.anthropic.claude.action.SESSION_QUESTION_REPLY")) {
            int iH = g28.c.H(intent, "com.anthropic.claude.intent.extra.NOTIFICATION_ID", 0);
            String strQ = g28.c.Q(intent, "com.anthropic.claude.intent.extra.SESSION_ID");
            if (strQ == null) {
                strQ = null;
            }
            String strQ2 = g28.c.Q(intent, "com.anthropic.claude.intent.extra.ACCOUNT_ID");
            if (strQ2 == null) {
                strQ2 = null;
            }
            String strQ3 = g28.c.Q(intent, "com.anthropic.claude.intent.extra.ORGANIZATION_ID");
            if (strQ3 == null) {
                strQ3 = null;
            }
            String strQ4 = g28.c.Q(intent, "com.anthropic.claude.intent.extra.FEATURE_CATEGORY");
            String strK = g28.c.K(intent, "com.anthropic.claude.intent.extra.CCR_NOTIF_TRACE_ID");
            v vVarB6 = null;
            if (q.H(intent.getAction(), "com.anthropic.claude.action.SESSION_QUESTION_REPLY")) {
                q14.w wVar = v.JX;
                String strK2 = g28.c.K(intent, "com.anthropic.claude.intent.extra.CCR_REQUEST_ID");
                String strK3 = g28.c.K(intent, "com.anthropic.claude.intent.extra.CCR_TOOL_USE_ID");
                String strK4 = g28.c.K(intent, "com.anthropic.claude.intent.extra.CCR_QUESTIONS");
                f fVar = null;
                if (strK4 != null) {
                    if (bb.K(strK4, 64)) {
                        lVar2 = null;
                    } else {
                        try {
                            q14.w wVar2 = v.JX;
                            b64.q qVar = wVar2.C;
                            lVar2 = wVar2.B(f.Companion.serializer(), strK4);
                        } catch (Throwable th) {
                            lVar2 = new l(th);
                        }
                        if (lVar2 instanceof l) {
                            lVar2 = null;
                        }
                    }
                    fVar = (f) lVar2;
                }
                vVarB6 = b3.B6(strK2, strK3, fVar);
            }
            w wVar3 = new w(iH, strQ, strQ2, strQ3, strQ4, strK, vVarB6, g28.c.D(intent, "com.anthropic.claude.intent.extra.COWORK_SESSION", false), q.H(intent.getAction(), "com.anthropic.claude.action.SESSION_QUESTION_REPLY"));
            try {
                lVar = Boolean.valueOf(bv.D(intent) == 1);
            } catch (Throwable th2) {
                lVar = new l(th2);
            }
            Object obj = Boolean.FALSE;
            if (lVar instanceof l) {
                lVar = obj;
            }
            boolean zBooleanValue = ((Boolean) lVar).booleanValue();
            BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
            if (Build.VERSION.SDK_INT < 31 || wVar3.J == null || !zBooleanValue || !g.C(context)) {
                D(context, intent, wVar3, zBooleanValue, mVar, pendingResultGoAsync);
            } else {
                Handler handler = new Handler(Looper.getMainLooper());
                handler.postDelayed(new s(context, new b5(), handler, this, intent, wVar3, zBooleanValue, mVar, pendingResultGoAsync, (byte) 0), 100L);
            }
        }
    }

    public final void D(Context context, Intent intent, w wVar, boolean z, m mVar, BroadcastReceiver.PendingResult pendingResult) throws Throwable {
        c69 c69Var;
        fc fcVar = new fc(this, context, wVar);
        try {
            try {
                try {
                    try {
                        new fc(this.CF, this.CJ, this.CH, this.CG).C(wVar, z, mVar, new dp(0, context, null, "", "30bafcf6a06b", 1, (byte) 5), new c69(intent, (byte) 20), fcVar, new d8(context, (byte) 3), new d8(context, (byte) 4));
                        c69Var = new c69(pendingResult, (byte) 21);
                    } catch (Exception e) {
                        e = e;
                        try {
                            Object obj = bd.B;
                            bd.N(context, wVar.B);
                        } catch (Throwable unused) {
                        }
                        try {
                            SilentException.B(new SilentException("SessionReplyReceiver: unhandled", e), null, null, 7);
                        } catch (Throwable unused2) {
                        }
                        c69Var = new c69(pendingResult, (byte) 21);
                    } catch (Throwable th) {
                        th = th;
                        fcVar.CP(new c69(pendingResult, (byte) 21));
                        throw th;
                    }
                } catch (Exception e14) {
                    e = e14;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e97) {
            e = e97;
        }
        fcVar.CP(c69Var);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        B(context, intent, m.CF);
    }
}
