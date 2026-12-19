package h29;

import android.app.Activity;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.view.View;
import com.plaid.internal.link.LinkActivity;
import com.plaid.link.event.LinkEvent;
import com.plaid.link.event.LinkEventListener;
import com.plaid.link.event.LinkEventName;
import d54.ss;
import e92.d5;
import f04.dp;
import h34.h6;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.FeedbackShakeIntegration;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.SentryPerformanceProvider;
import io.sentry.android.core.cl;
import io.sentry.cm;
import io.sentry.fl;
import io.sentry.fq;
import io.sentry.fw;
import io.sentry.gx;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import k67.dc;
import l19.bd6;
import l19.nr;
import l19.p5;
import o51.d2;
import o51.d6;
import o51.db;
import q8.c9;
import q8.cd;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c8 implements o09.j, o09.g, o09.d, LinkEventListener, h6, fw, io.sentry.util.h, cl, fq, q8.m, p5, n47.b, d6, p34.b6, o09.h {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ c8(ActivityLifecycleIntegration activityLifecycleIntegration, cm cmVar) {
        this.CF = (byte) 5;
        this.CG = cmVar;
    }

    @Override // h34.h6
    public boolean B() {
        i79.q qVar = (i79.q) this.CG;
        return ((Boolean) qVar.F.getValue()).booleanValue() && qVar.D.B.B();
    }

    @Override // io.sentry.fq
    public void C(fl flVar) {
        ((io.sentry.c7) this.CG).CC(new fl());
    }

    @Override // o09.j
    public void D(Object obj) {
        byte b = this.CF;
        Object obj2 = this.CG;
        switch (b) {
            case 0:
                ((h02.j) obj2).invoke(obj);
                break;
            case 27:
                ((r8.f) obj2).invoke(obj);
                break;
            case 28:
                ((r8.h) obj2).invoke(obj);
                break;
            default:
                ((r8.k) obj2).invoke(obj);
                break;
        }
    }

    @Override // p34.b6
    public float F(p34.r rVar, p37.b5 b5Var, k2.f fVar) {
        float f = ((b14.z) this.CG).CG;
        float F = b5Var.C + b5Var.D + (b5Var.B * ((float) (rVar.Q().F() / rVar.Q().D())));
        return Math.max(f, F == 0.0f ? 1.0f : ((fVar.D - fVar.B) - (b5Var.F + b5Var.G)) / F);
    }

    @Override // l19.p5
    public l20.k G(l20.k kVar) {
        return bd6.BQ(kVar, (nr) this.CG);
    }

    @Override // q8.m
    public cd H(View view, cd cdVar) {
        q8.c0 bsVar;
        byte b = this.CF;
        p8.c cVar = p8.c.G;
        Object obj = this.CG;
        switch (b) {
            case 12:
                d5 d5Var = (d5) obj;
                View view2 = (View) d5Var.G;
                c9 c9Var = cdVar.B;
                boolean z = c9Var.B0(1) || c9Var.B0(2);
                if (!z || view2.hasWindowFocus()) {
                    if (z && d5Var.D) {
                        ((p69.b) d5Var.B).invoke();
                    }
                    d5Var.D = !z;
                }
                if (d5Var.C && d5Var.F == 0) {
                    List listT = p52.v.T(1, 2);
                    if (!listT.isEmpty()) {
                        Iterator it = listT.iterator();
                        while (it.hasNext()) {
                            int iIntValue = ((Number) it.next()).intValue();
                            if (c9Var.B0(iIntValue) || p70.q.H(c9Var.M(iIntValue), cVar)) {
                            }
                        }
                    }
                    Field field = q8.bc_.B;
                    q8.b2.C(view2, null);
                    q8.bq.B(view2, null);
                    return q8.bc_.K(view, cdVar);
                }
                return q8.bc_.K(view, d5Var.M(cdVar));
            case 13:
                dc dcVar = (dc) obj;
                dcVar.G = cdVar;
                boolean zG = dcVar.B.G();
                dcVar.F = zG;
                if (zG) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 36) {
                        bsVar = new q8.bz(cdVar);
                    } else if (i >= 35) {
                        bsVar = new q8.bx(cdVar);
                    } else if (i >= 34) {
                        bsVar = new q8.bw(cdVar);
                    } else if (i >= 31) {
                        bsVar = new q8.bv(cdVar);
                    } else if (i >= 30) {
                        bsVar = new q8.bt(cdVar);
                    } else {
                        bsVar = i >= 29 ? new q8.bs(cdVar) : new q8.br(cdVar);
                    }
                    bsVar.F(8, cVar);
                    bsVar.M(8, false);
                    cdVar = bsVar.C();
                    cdVar.getClass();
                }
                return q8.bc_.K(view, cdVar);
            default:
                r1.j jVar = (r1.j) obj;
                ArrayList arrayList = jVar.C;
                c9 c9Var2 = cdVar.B;
                p8.c cVarC = p8.c.C(c9Var2.L(519), c9Var2.L(64));
                p8.c cVarC2 = p8.c.C(c9Var2.M(519), c9Var2.M(64));
                if (!cVarC.equals(jVar.D) || !cVarC2.equals(jVar.F)) {
                    jVar.D = cVarC;
                    jVar.F = cVarC2;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        r1.d dVar = (r1.d) arrayList.get(size);
                        dVar.D = cVarC;
                        dVar.F = cVarC2;
                        dVar.D();
                    }
                }
                return cdVar;
        }
    }

    @Override // n47.b
    public Object J() {
        byte b = this.CF;
        Object obj = this.CG;
        switch (b) {
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                n46.g gVar = (n46.g) ((d47.b2) obj).L;
                SQLiteDatabase sQLiteDatabaseB = gVar.B();
                sQLiteDatabaseB.beginTransaction();
                try {
                    sQLiteDatabaseB.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseB.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + gVar.CG.V()).execute();
                    sQLiteDatabaseB.setTransactionSuccessful();
                    return null;
                } finally {
                    sQLiteDatabaseB.endTransaction();
                }
            default:
                g12.s sVar = (g12.s) obj;
                Iterator it = ((Iterable) ((n46.g) sVar.CH).J(new m00.d((byte) 19))).iterator();
                while (it.hasNext()) {
                    ((j7.c) sVar.CJ).B2((n38.l) it.next(), 1, false);
                }
                return null;
        }
    }

    @Override // o51.d6
    public Object K(Object obj, Object obj2) {
        return o51.b5.BG((List) ((Collection) obj2), new d2(((db) this.CG).CL, obj));
    }

    @Override // o09.h
    public void L(Exception exc) {
        LinkActivity.a((LinkActivity) this.CG, exc);
    }

    @Override // io.sentry.android.core.cl
    public void M() {
        FeedbackShakeIntegration feedbackShakeIntegration = (FeedbackShakeIntegration) this.CG;
        WeakReference weakReference = feedbackShakeIntegration.CK;
        Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
        Boolean bool = io.sentry.android.core.b9.CK.CJ;
        if (activity == null || feedbackShakeIntegration.CH == null || !feedbackShakeIntegration.CJ || feedbackShakeIntegration.B(activity) || Boolean.TRUE.equals(bool)) {
            return;
        }
        activity.runOnUiThread(new h94.bv(feedbackShakeIntegration, activity, (byte) 14));
    }

    @Override // io.sentry.util.h
    public Object N() {
        byte b = this.CF;
        Object obj = this.CG;
        switch (b) {
            case 6:
                return ((SentryAndroidOptions) obj).getExecutorService();
            default:
                gx gxVar = (gx) obj;
                int i = SentryPerformanceProvider.CL;
                return gxVar;
        }
    }

    @Override // o09.d
    public Object P(o09.m mVar) {
        i92.k kVar = (i92.k) this.CG;
        Void r6 = (Void) mVar.Q();
        p90.b9.BN(new h14.c0((Object) kVar, (byte) 21));
        return r6;
    }

    @Override // io.sentry.fw
    public void R(io.sentry.c7 c7Var) {
        byte b = this.CF;
        Object obj = this.CG;
        switch (b) {
            case 5:
                c7Var.C7(new i06.j((cm) obj, c7Var, (byte) 3));
                break;
            case 9:
                c7Var.C7(new i06.j((io.sentry.android.core.internal.gestures.j) obj, c7Var, (byte) 7));
                break;
            default:
                ((cm[]) obj)[0] = c7Var.BC();
                break;
        }
    }

    @Override // o09.g
    public void S(o09.m mVar) {
        byte b = this.CF;
        Object obj = this.CG;
        switch (b) {
            case 1:
                h45.s sVar = (h45.s) obj;
                if (!mVar.V()) {
                    sVar.C(mVar.P());
                }
                break;
            case 21:
                o96.b1.C((Intent) obj);
                break;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((o96.b3) obj).C.G(null);
                break;
            default:
                ((ScheduledFuture) obj).cancel(false);
                break;
        }
    }

    @Override // com.plaid.link.event.LinkEventListener
    public void onEvent(LinkEvent linkEvent) {
        try {
            ((b05.bv) this.CG).F(linkEvent.getMetadata().getLinkSessionId(), p70.q.H(linkEvent.getEventName(), LinkEventName.OPEN.INSTANCE));
        } catch (Throwable th) {
            String strB4 = i3.b.B4(th);
            dp.C8(p52.v.T("native_link", "restored_screens", "event_not_heard", strB4), g59.z.CH, ss.N("Part of the app's count of Plaid's bank-link screens that Android restores in a new process failed with ", strB4, " (step: event_not_heard). Only the count is affected: the link goes on. If many phones send this, stop the count: serve false for the flag claudeai_section_k_restored_count with production switched on. A phone stops once it opens Plaid's screens with flags that serve false."), th, false, null, null, 232);
        }
    }

    public /* synthetic */ c8(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }
}
