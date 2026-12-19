package k67;

import android.app.Activity;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.credentials.exceptions.GetCredentialUnknownException;
import com.datadog.android.rum.internal.monitor.DatadogRumMonitor;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.firebase.messaging.FirebaseMessaging;
import com.plaid.internal.bc;
import com.plaid.internal.k5;
import com.plaid.internal.link.LinkActivity;
import com.plaid.internal.s9;
import com.plaid.internal.u8;
import com.plaid.internal.v8;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class fr implements Runnable {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ fr(p69.b bVar, Runnable runnable, String str) {
        this.CF = (byte) 5;
        this.CG = bVar;
        this.CH = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object lVar;
        o09.m mVarG;
        boolean z = false;
        String str = null;
        m57.f fVarB = null;
        str = null;
        str = null;
        switch (this.CF) {
            case 0:
                Context context = (Context) this.CG;
                b08.b8 b8Var = (b08.b8) this.CH;
                try {
                    IntentFilter intentFilter = new IntentFilter("android.intent.action.CONFIGURATION_CHANGED");
                    if (Build.VERSION.SDK_INT >= 33) {
                        context.registerReceiver(b8Var, intentFilter, 4);
                    } else {
                        context.registerReceiver(b8Var, intentFilter);
                    }
                    lVar = p51.b2.B;
                    break;
                } catch (Throwable th) {
                    lVar = new p51.l(th);
                }
                Throwable thB = p51.m.B(lVar);
                if (thB != null) {
                    g59.b1 b1Var = g59.b1.B;
                    g59.b1.L(thB, "The keyboard watcher could not register for system configuration changes", null, 12);
                    return;
                }
                return;
            case 1:
                k84.b6 b6Var = (k84.b6) this.CG;
                View view = (View) this.CH;
                k84.cg cgVar = b6Var.CF;
                View viewFindFocus = cgVar.getRootView().findFocus();
                Context context2 = cgVar.getContext();
                context2.getClass();
                AccessibilityManager accessibilityManager = (AccessibilityManager) context2.getSystemService(AccessibilityManager.class);
                if (accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled()) {
                    z = true;
                }
                if (cgVar.isShown()) {
                    if ((viewFindFocus == null || viewFindFocus == view) && b6Var.CK && !z && ((Boolean) b6Var.CG.invoke()).booleanValue()) {
                        cgVar.CH = true;
                        cgVar.requestFocus();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                k84.bd bdVar = (k84.bd) this.CG;
                View view2 = (View) this.CH;
                if (!bdVar.G && view2.isAttachedToWindow() && view2.isShown() && ((Boolean) bdVar.T.invoke()).booleanValue() && view2.getRootView().findFocus() == null) {
                    bdVar.V.invoke(view2);
                    return;
                }
                return;
            case 3:
                k86.bc_ bc_Var = (k86.bc_) this.CG;
                String str2 = (String) this.CH;
                p69.k kVar = bc_Var.LN;
                if (kVar != null) {
                    kVar.invoke(Boolean.FALSE, 0, "page not loaded: could not ".concat(str2));
                    return;
                }
                return;
            case 4:
                ((l01.p) this.CG).B.F(l01.p.B((b6.b) this.CH));
                return;
            case 5:
                p69.b bVar = (p69.b) this.CG;
                Runnable runnable = (Runnable) this.CH;
                try {
                    bVar.invoke();
                    break;
                } catch (RuntimeException unused) {
                }
                runnable.run();
                return;
            case 6:
                ((l17.l) this.CG).B4((AudioTrack) this.CH);
                return;
            case 7:
                l18.bq.D((l18.bs) this.CG, (l18.bq) this.CH);
                return;
            case 8:
                ((m60.j) this.CG).H((m81.f) this.CH);
                return;
            case 9:
                DatadogRumMonitor datadogRumMonitor = (DatadogRumMonitor) this.CG;
                p69.g gVar = (p69.g) this.CH;
                com.datadog.android.rum.internal.domain.scope.f fVarG = datadogRumMonitor.J.G();
                if (fVarG != null) {
                    m38.b bVarF = fVarG.F();
                    String str3 = bVarF.C;
                    if (bVarF.K != 1 && !p70.q.H(str3, "00000000-0000-0000-0000-000000000000")) {
                        str = str3;
                    }
                }
                gVar.invoke(str);
                return;
            case 10:
                ((m81.g) this.CG).C((View) this.CH);
                return;
            case 11:
                m91.g gVar2 = (m91.g) this.CG;
                Activity activity = (Activity) this.CH;
                l90.f fVarB2 = gVar2.B();
                try {
                    l96.b bVar2 = gVar2.CF;
                    if (bVar2 != null) {
                        fVarB = m57.b.B(bVar2);
                    } else {
                        l90.f.JM.getClass();
                        l90.c.C(l90.b.C, 3, l90.d.CF, new m71.g((byte) 14), null, false, null, 56);
                    }
                    if (fVarB != null) {
                        fVarB.J(p52.bb.CF, activity);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    l90.c.B(fVarB2, 5, p52.v.T(l90.d.CG, l90.d.CH), m85.b.CF, e, null, 48);
                    return;
                }
            case 12:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.CG;
                JobParameters jobParameters = (JobParameters) this.CH;
                int i = JobInfoSchedulerService.CF;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 13:
                ((o56.b1) this.CG).B7((o51.bt) this.CH);
                return;
            case 14:
                Callable callable = (Callable) this.CG;
                o64.m mVar = (o64.m) this.CH;
                try {
                    mVar.BN(callable.call());
                    return;
                } catch (Exception e14) {
                    mVar.BP(e14);
                    return;
                }
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.CG;
                o09.n nVar = (o09.n) this.CH;
                try {
                    m06.d dVar = firebaseMessaging.D;
                    dVar.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putString("delete", "1");
                    try {
                        dVar.CN(o96.p.C((o76.h) dVar.CF), bundle, false);
                        mVarG = ((n60.j) dVar.CH).D(bundle);
                    } catch (InterruptedException e97) {
                        e = e97;
                        mVarG = o09.q.G(e);
                    } catch (ExecutionException e100) {
                        e = e100;
                        mVarG = o09.q.G(e);
                    }
                    o09.q.B(mVarG.K(new b67.d((byte) 0), new o80.k(dVar)));
                    d59.q qVarD = FirebaseMessaging.D(firebaseMessaging.C);
                    String strF = firebaseMessaging.F();
                    String strC = o96.p.C(firebaseMessaging.B);
                    synchronized (qVarD) {
                        String strB = d59.q.B(strF, strC);
                        SharedPreferences.Editor editorEdit = qVarD.B.edit();
                        editorEdit.remove(strB);
                        editorEdit.commit();
                    }
                    nVar.D(null);
                    return;
                } catch (Exception e101) {
                    nVar.C(e101);
                    return;
                }
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                o96.n nVar2 = (o96.n) this.CG;
                o09.n nVar3 = (o09.n) this.CH;
                try {
                    nVar3.D(nVar2.B());
                    return;
                } catch (Exception e102) {
                    nVar3.C(e102);
                    return;
                }
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                k5.a((LinkActivity) this.CG, (String) this.CH);
                return;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                s9.a((s9) this.CG, (bc) this.CH);
                return;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                u8.a((v8) this.CG, (String) this.CH);
                return;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((b08.bs) this.CG).BF((Typeface) this.CH);
                return;
            case 21:
                o64.m mVar2 = (o64.m) this.CG;
                h94.c3 c3Var = (h94.c3) this.CH;
                ((p34.g) mVar2.CG).F().bringToFront();
                c3Var.B(mVar2);
                return;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((r4.m) this.CG).B(this.CH);
                return;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((r4.m) this.CG).onResult((r4.f) this.CH);
                return;
            case 24:
                ((s2.c) this.CG).F().onResult((r4.w) this.CH);
                return;
            case 25:
                ((s2.c) this.CG).F().B(((p70.b7) this.CH).CF);
                return;
            case 26:
                ((s2.c) this.CG).F().B((GetCredentialUnknownException) this.CH);
                return;
            case 27:
                s3.g gVar3 = (s3.g) this.CG;
                r4.h hVar = (r4.h) this.CH;
                r4.m mVar3 = gVar3.G;
                if (mVar3 != null) {
                    mVar3.onResult(hVar);
                    return;
                } else {
                    p70.q.M("callback");
                    throw null;
                }
            case 28:
                ((s4.d) this.CG).G().B(((p70.b7) this.CH).CF);
                return;
            default:
                ((s4.d) this.CG).G().onResult((r4.w) this.CH);
                return;
        }
    }

    public /* synthetic */ fr(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }
}
