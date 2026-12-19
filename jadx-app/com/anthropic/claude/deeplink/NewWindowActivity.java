package com.anthropic.claude.deeplink;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import f07.bv;
import g28.c;
import g59.b1;
import g59.b2;
import j77.w;
import k56.c2;
import k56.n4;
import p51.k;
import p51.l;
import p51.m;
import p70.q;

/* JADX INFO: loaded from: classes5.dex */
public final class NewWindowActivity extends Activity {
    /* JADX WARN: Code duplicated, block: B:42:0x00d7  */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object lVar;
        Object lVar2;
        super.onCreate(bundle);
        c2 c2Var = n4.P;
        c2.K(this);
        Intent intentPutExtra = bv.R(this).addFlags(134217728).putExtra("com.anthropic.claude.intent.extra.NEW_WINDOW", true);
        intentPutExtra.getClass();
        Intent intent = getIntent();
        intent.getClass();
        Bundle bundle2 = (Bundle) c.M(intent, "com.anthropic.claude.intent.extra.NEW_WINDOW_OPENS_ON", Bundle.class);
        if (bundle2 != null) {
            intentPutExtra.setComponent(new ComponentName(getPackageName(), "com.anthropic.claude.mainactivity.AppOnlyMainActivity")).putExtras(bundle2);
        }
        try {
            k kVarB2 = c.B2(c.B(this), getTaskId());
            lVar = null;
            if (kVarB2 != null) {
                if (((ActivityManager.RecentTaskInfo) kVarB2.CG).numActivities > 1) {
                    kVarB2 = null;
                }
                if (kVarB2 != null) {
                    lVar = (ActivityManager.AppTask) kVarB2.CF;
                }
            }
        } catch (Throwable th) {
            lVar = new l(th);
        }
        Throwable thB = m.B(lVar);
        if (thB != null) {
            b1 b1Var = b1.B;
            b1.C("NewWindow: a step failed", new b2[]{new b2("step", "list the app's tasks"), g04.b.BH("error", thB)}, "Log");
        }
        if (lVar instanceof l) {
            lVar = null;
        }
        ActivityManager.AppTask appTask = (ActivityManager.AppTask) lVar;
        Object lVar3 = null;
        if (appTask != null) {
            try {
                appTask.startActivity(this, intentPutExtra, null);
                lVar3 = p51.b2.B;
            } catch (Throwable th2) {
                lVar3 = new l(th2);
            }
        }
        Throwable thB2 = m.B(lVar3);
        if (thB2 != null) {
            b1 b1Var2 = b1.B;
            b1.C("NewWindow: a step failed", new b2[]{new b2("step", "start MainActivity in its own task"), g04.b.BH("error", thB2)}, "Log");
        }
        if (appTask != null) {
            try {
                ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
                if (taskInfo != null) {
                    lVar2 = Boolean.valueOf(taskInfo.numActivities > 1);
                } else {
                    lVar2 = null;
                }
            } catch (Throwable th3) {
                lVar2 = new l(th3);
            }
        } else {
            lVar2 = null;
        }
        Throwable thB3 = m.B(lVar2);
        if (thB3 != null) {
            b1 b1Var3 = b1.B;
            b1.C("NewWindow: a step failed", new b2[]{new b2("step", "read whether its own task took the start"), g04.b.BH("error", thB3)}, "Log");
        }
        if (lVar2 instanceof l) {
            lVar2 = null;
        }
        if (!q.H((Boolean) lVar2, Boolean.TRUE)) {
            w.BS(this, intentPutExtra);
        }
        finish();
    }
}
