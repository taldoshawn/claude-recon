package com.anthropic.claude.personalfinance.plaidscreens;

import android.app.ActivityManager;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import c00.h;
import com.anthropic.claude.ui.composeactivity.b;
import g16.p;
import g16.q;
import g28.c;
import i05.cl;
import i9.d;
import j93.bd;
import java.util.List;
import java.util.NoSuchElementException;
import k3.k;
import k56.c2;
import k56.n4;
import p51.l;

/* JADX INFO: loaded from: classes2.dex */
public final class PlaidScreensLockActivity extends b implements p {
    public static final /* synthetic */ int K5 = 0;

    @Override // com.anthropic.claude.ui.composeactivity.b
    public final void K() {
    }

    @Override // com.anthropic.claude.ui.composeactivity.b, b6.s, p4.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object lVar;
        if (q.C != null) {
            super.onCreate(bundle);
            c2 c2Var = n4.P;
            c2.K(this);
            h.F(getOnBackPressedDispatcher(), this, new cl((Object) this, (byte) 18), 2);
            getWindow().setBackgroundDrawable(new ColorDrawable(k.B7(((getResources().getConfiguration().uiMode & 48) == 32 ? bd.K() : bd.L()).D3)));
            k30.b.B9(this, (k62.b) p.J().J().G(k62.b.class, null), new d(-1824444550, new h40.c2(this, (byte) 25), true));
            return;
        }
        super.onCreate(null);
        try {
            int taskId = getTaskId();
            List<ActivityManager.AppTask> appTasks = ((ActivityManager) getSystemService(ActivityManager.class)).getAppTasks();
            appTasks.getClass();
            for (Object obj : appTasks) {
                try {
                    lVar = ((ActivityManager.AppTask) obj).getTaskInfo();
                } catch (Throwable th) {
                    lVar = new l(th);
                }
                if (lVar instanceof l) {
                    lVar = null;
                }
                ActivityManager.RecentTaskInfo recentTaskInfo = (ActivityManager.RecentTaskInfo) lVar;
                if (recentTaskInfo != null && c.G(recentTaskInfo) == taskId) {
                    ((ActivityManager.AppTask) obj).finishAndRemoveTask();
                    finish();
                    return;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        } catch (RuntimeException unused) {
            finishAffinity();
        }
    }
}
