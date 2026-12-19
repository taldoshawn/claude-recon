package com.anthropic.claude.application;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.ProcessLifecycleInitializer;
import androidx.lifecycle.ProcessLifecycleOwner;
import b7.b5;
import b70.b4;
import b94.b;
import c48.m;
import c62.bb;
import c68.cl;
import c70.w8;
import com.anthropic.claude.ui.composeactivity.c;
import d37.cc;
import d37.dc;
import d37.gm;
import d37.j3;
import d37.j4;
import d37.j5;
import d37.kd;
import d38.bg;
import d38.dd;
import d5.t;
import d54.b32;
import d54.ss;
import d54.v4;
import d54.z9;
import d55.gp;
import d55.j7;
import d57.r;
import d57.s;
import e19.w;
import e8.l;
import f75.q;
import g16.p;
import g29.d;
import g30.g;
import g56.b0;
import g56.b9;
import g59.bd;
import h9.bs;
import h9.bt;
import h9.d5;
import h94.br;
import i36.bj;
import i36.bx;
import i36.c5;
import i36.dg;
import i36.dk;
import i36.z;
import i38.n;
import io.sentry.SentryOptions;
import io.sentry.g7;
import j07.b1;
import j07.c1;
import j07.c4;
import j07.cf;
import j07.cj;
import j07.ck;
import j07.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import k12.f;
import k68.b3;
import m4.bp;
import m4.cr;
import m4.dx;
import m4.dz;
import m4.f5;
import m90.jk;
import m90.kq;
import org.jetbrains.compose.resources.AndroidContextProvider;
import p51.h;
import p51.j;
import p52.b2;
import p52.v;
import p90.bm;
import p90.c8;
import z9.b6;

/* JADX INFO: loaded from: classes2.dex */
public class ClaudeApplication extends Application implements p {
    public static final /* synthetic */ int CP = 0;
    public d CF;
    public dd CG;
    public SharedPreferences CH;
    public final h CJ;
    public final p51.p CK;
    public final p51.p CL;
    public final h CM;
    public final h CN;

    public ClaudeApplication() {
        if (Build.VERSION.SDK_INT >= 30) {
            System.setProperty("kotlinx.coroutines.scheduler.keep.alive.sec", "31536000");
        }
        this.CJ = j.C(3, new d57.h(this, (byte) 2));
        this.CK = j.D(new d57.h(this, (byte) 3));
        this.CL = j.D(new d57.h(this, (byte) 4));
        this.CM = j.C(3, new d57.h(this, (byte) 5));
        this.CN = j.C(3, new d57.h(this, (byte) 6));
    }

    public final b9 B() {
        return (b9) this.CK.getValue();
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        br brVar;
        CompletableFuture completableFuture;
        k kVar = k.M;
        if (kVar.B == null) {
            kVar.B = Long.valueOf(SystemClock.uptimeMillis());
        }
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        applicationInfo.getClass();
        dd ddVar = dd.JZ;
        if (ddVar == null) {
            ddVar = new dd(applicationInfo);
            if (ddVar.CH != null) {
                new Thread(ddVar, "code-read-ahead").start();
            }
            dd.JZ = ddVar;
        }
        ddVar.CL = context;
        ddVar.CM.countDown();
        this.CG = ddVar;
        LocaleList localeList = LocaleList.getDefault();
        localeList.getClass();
        LocaleList locales = context.getResources().getConfiguration().getLocales();
        locales.getClass();
        if (localeList.size() >= 2 && !locales.equals(localeList)) {
            Configuration configuration = new Configuration();
            configuration.setLocales(locales);
            g.D = localeList;
            g.F = configuration;
            context = context.createConfigurationContext(configuration);
            context.getClass();
        }
        super.attachBaseContext(context);
        if (Build.VERSION.SDK_INT >= 30 && (brVar = br.K) != null && (completableFuture = brVar.D) != null) {
            completableFuture.complete(this);
        }
        String strB8 = l.B8(getPackageName(), "@1.261211.51+26121151");
        Set set = cf.B;
        q qVar = new q(this, strB8);
        s.CH = qVar;
        if (qVar.B7()) {
            return;
        }
        io.sentry.util.k.B2("io.sentry.android.ndk.SentryNdk", null, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final SharedPreferences getSharedPreferences(String str, int i) {
        if (!p70.q.H(str, "app_prefs")) {
            SharedPreferences sharedPreferences = super.getSharedPreferences(str, i);
            sharedPreferences.getClass();
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = this.CH;
        if (sharedPreferences2 != null) {
            return sharedPreferences2;
        }
        SharedPreferences sharedPreferences3 = super.getSharedPreferences(str, i);
        this.CH = sharedPreferences3;
        sharedPreferences3.getClass();
        return sharedPreferences3;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a3  */
    @Override // android.app.Application
    public final void onCreate() {
        boolean z;
        k kVar = k.M;
        if (kVar.C == null) {
            kVar.C = Long.valueOf(SystemClock.uptimeMillis());
        }
        io.sentry.android.core.performance.h hVar = io.sentry.android.core.performance.h.KG;
        long jUptimeMillis = SystemClock.uptimeMillis();
        io.sentry.android.core.performance.h hVarD = io.sentry.android.core.performance.h.D();
        io.sentry.android.core.performance.j jVar = hVarD.CL;
        if (jVar.CH == 0) {
            jVar.L(jUptimeMillis);
            hVarD.G(this);
        }
        g45.b9.F("app.onCreate");
        try {
            super.onCreate();
            int i = Build.VERSION.SDK_INT;
            if (i < 35) {
                b bVarF = b.F(this);
                bVarF.getClass();
                if (bVarF.C.contains(ProcessLifecycleInitializer.class)) {
                    bVarF.C(EmojiCompatInitializer.class);
                }
            }
            byte b = 17;
            final w wVar = new w(b);
            dz.B.set(new dx() { // from class: g49.c
                @Override // m4.dx
                public final d5 B(View view) {
                    p58.k kVar2;
                    h hVar2 = bp.K0;
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        kVar2 = (p58.k) bp.K0.getValue();
                    } else {
                        kVar2 = (p58.k) bp.K1.get();
                        if (kVar2 == null) {
                            p99.d.Q("no AndroidUiDispatcher for this thread");
                            return null;
                        }
                    }
                    p58.h hVarF0 = kVar2.F0(bs.CG);
                    if (hVarF0 == null) {
                        p99.d.Q("Required value was null.");
                        return null;
                    }
                    d5 d5VarB = f5.B(view, ((bt) wVar.invoke(view, new b3(new b((bt) hVarF0)))).BV(com.anthropic.claude.ui.utils.motion.c.C(view)), 2);
                    view.addOnAttachStateChangeListener(new d(d5VarB, (byte) 0));
                    return d5VarB;
                }
            });
            t.D = false;
            t.F = false;
            t.G = false;
            t.B = false;
            j6.b.K = false;
            o9.j.C = true;
            cr.B();
            h9.p.B = true;
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            AndroidContextProvider.CF = applicationContext;
            kq.B = new c();
            k46.q.B = new j7(this, (byte) 20);
            if (i >= 30) {
                z = h94.b.B(this, new d57.h(this, (byte) 7), new d57.h(this, (byte) 8));
            }
            if (z || (((Boolean) this.CJ.getValue()).booleanValue() && !d58.p.K())) {
                d57.c.C = new v4(this, (byte) 26);
                d57.c.G = z;
                new Handler(Looper.getMainLooper()).postDelayed(new d57.d((byte) 0), z ? 20L : 0L);
            } else {
                C();
            }
            Trace.endSection();
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            io.sentry.android.core.performance.j jVar2 = io.sentry.android.core.performance.h.D().CL;
            if (jVar2.F()) {
                jVar2.CF = getClass().getName().concat(".onCreate");
                jVar2.CJ = jUptimeMillis2;
            }
            if (kVar.D == null) {
                kVar.D = Long.valueOf(SystemClock.uptimeMillis());
                kVar.H = kVar.C();
            }
            dd ddVar = this.CG;
            if (ddVar == null) {
                p70.q.M("codeReadAhead");
                throw null;
            }
            if (ddVar.CK) {
                dd ddVar2 = this.CG;
                if (ddVar2 == null) {
                    p70.q.M("codeReadAhead");
                    throw null;
                }
                gp gpVar = new gp(kVar, (byte) 17);
                if (i >= 29) {
                    kq.BJ("system-pages", new b00.b(ddVar2, gpVar, b), 23);
                }
            }
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Application
    public final void registerActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        boolean z;
        if (activityLifecycleCallbacks instanceof m34.c) {
            f fVar = l89.b.B;
            synchronized (fVar) {
                z = ((l96.b) ((LinkedHashMap) fVar.CH).get("_dd.sdk_core.default")) != null;
            }
            if (!z) {
                return;
            }
        }
        super.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void C() {
        String strC9;
        String str;
        n nVarK;
        Object lVar;
        c1 c1Var = c1.CF;
        c5 c5Var = c5.CK;
        registerActivityLifecycleCallbacks(c5Var);
        Looper.myQueue().addIdleHandler(c5Var);
        g31.l.B = new m((getApplicationInfo().flags & 2) != 0);
        g45.b9.F("app.onCreate/startupPrefs");
        try {
            b9 b9VarB = B();
            s sVar = new s(b9VarB);
            Trace.endSection();
            boolean zBB = B().BB(g56.f.CF);
            boolean z = j93.b.B;
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            byte b = 0;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            Object[] objArr6 = 0;
            Object[] objArr7 = 0;
            Object[] objArr8 = 0;
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("app_prefs", 0);
            sharedPreferences.getClass();
            b9 b9VarB2 = B();
            boolean z8 = false;
            if (sharedPreferences.getBoolean("interface_font_next_launch", false) && i3.b.CP(b9VarB2) != null) {
                z8 = true;
            }
            j93.b.B = z8;
            boolean zBooleanValue = ((Boolean) j93.b.C.getValue()).booleanValue();
            Context applicationContext2 = getApplicationContext();
            applicationContext2.getClass();
            SharedPreferences sharedPreferences2 = applicationContext2.getSharedPreferences("app_prefs", 0);
            sharedPreferences2.getClass();
            kd kdVar = new kd(new i58.q(sharedPreferences2));
            ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.CP;
            String str2 = kdVar.F(processLifecycleOwner.CL) ? "new" : "old";
            Context applicationContext3 = getApplicationContext();
            applicationContext3.getClass();
            SharedPreferences sharedPreferences3 = applicationContext3.getSharedPreferences("app_prefs", 0);
            sharedPreferences3.getClass();
            j5 j5Var = new j5(new i58.q(sharedPreferences3));
            b6 b6Var = processLifecycleOwner.CL;
            ArrayList arrayList = j5Var.CG;
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((j4) obj).F(b6Var)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList2, 10));
            int size2 = arrayList2.size();
            int i24 = 0;
            while (i24 < size2) {
                Object obj2 = arrayList2.get(i24);
                i24++;
                arrayList3.add(((j4) obj2).CK);
            }
            Class cls = null;
            byte b44 = 1;
            if (!arrayList3.isEmpty() && Build.VERSION.SDK_INT >= 30) {
                FutureTask futureTask = new FutureTask(new j3(j5Var, this, b));
                kq.BJ("rust-last-crash", new b4(futureTask, (byte) 7), 23);
                try {
                    lVar = (Boolean) futureTask.get(300L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    lVar = new p51.l(th);
                }
                if (p51.m.B(lVar) != null) {
                    strC9 = "unknown";
                } else if (((Boolean) lVar).booleanValue()) {
                    strC9 = "crashed";
                } else {
                    int size3 = arrayList3.size();
                    int i39 = 0;
                    while (i39 < size3) {
                        Object obj3 = arrayList3.get(i39);
                        i39++;
                        g08.b bVar = (g08.b) obj3;
                        if (bVar == g08.b.JSON_READER) {
                            b6Var.B(new b83.b((Object) bVar, (byte) 2));
                        } else {
                            bVar.CG = true;
                        }
                    }
                    strC9 = b2.C9(arrayList3, ",", null, null, new d3.dd((byte) 19), 30);
                }
            } else {
                strC9 = "none";
            }
            Context applicationContext4 = getApplicationContext();
            applicationContext4.getClass();
            SharedPreferences sharedPreferences4 = applicationContext4.getSharedPreferences("app_prefs", 0);
            sharedPreferences4.getClass();
            i58.q qVar = new i58.q(sharedPreferences4);
            z zVar = z.B;
            dc dcVar = new dc(qVar, new b70.b6(2, zVar, cls, "", "33751804d2b6", 0, (byte) 17));
            ProcessLifecycleOwner processLifecycleOwner2 = ProcessLifecycleOwner.CP;
            b6 b6Var2 = processLifecycleOwner2.CL;
            gm.G = false;
            boolean z10 = false;
            if (!dcVar.F(b6Var2) && sharedPreferences4.getBoolean("compiled_art_answered", false)) {
                z10 = true;
            }
            dcVar.CM = z10;
            if (z10) {
                b6Var2.B(dcVar);
            }
            boolean z11 = getSharedPreferences("app_prefs", 0).getBoolean("session_load_in_on_create_next_launch", false);
            if (z11) {
                kq.BJ("launch-ahead", new d57.h(this, b44), 23);
            }
            Context applicationContext5 = getApplicationContext();
            applicationContext5.getClass();
            SharedPreferences sharedPreferences5 = applicationContext5.getSharedPreferences("app_prefs", 0);
            sharedPreferences5.getClass();
            i58.q qVar2 = new i58.q(sharedPreferences5);
            int i100 = sharedPreferences5.getInt("io_gate_places_next_launch", 0);
            Integer numValueOf = Integer.valueOf(i100);
            if (2 > i100 || i100 >= 9 || Build.VERSION.SDK_INT < 28) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                p90.b4 b4Var = g12.f.C;
                if (b4Var == null) {
                    p98.f fVar = bm.B;
                    b4Var = p98.d.CG;
                }
                d38.f5 f5Var = new d38.f5(b4Var, iIntValue, new d57.j(qVar2, (byte) 0));
                g12.f.C = f5Var;
                d57.c.F = f5Var;
            }
            z9 z9Var = null;
            if (sharedPreferences5.getBoolean("telemetry_awaits_first_screen_next_launch", false)) {
                z9Var = new z9((byte) 1);
                z9.CH = z9Var;
            }
            p51.k kVar = (p51.k) this.CM.getValue();
            d41.b bVar2 = (d41.b) kVar.CF;
            Boolean bool = (Boolean) kVar.CG;
            boolean zBooleanValue2 = bool.booleanValue();
            registerActivityLifecycleCallbacks(new dk(bd.K));
            c8 c8VarG = p90.b9.G();
            g45.b9.F("app.onCreate/sentryInit");
            try {
                q qVar3 = sVar.CF;
                if (qVar3 != null) {
                    Context applicationContext6 = getApplicationContext();
                    applicationContext6.getClass();
                    Set set = cf.B;
                    q qVar4 = s.CH;
                    if (qVar4 != null) {
                        Map mapB3 = qVar4.B3();
                        ((cj) qVar3.CG).CF = qVar3.Q(c8VarG);
                        ((ck) qVar3.CH).CF = v.T(((j07.br) qVar3.CF).J, new b1());
                        c1.B(applicationContext6, (cj) qVar3.CG, (ck) qVar3.CH, (j07.br) qVar3.CF, mapB3, true);
                        SentryOptions sentryOptionsN = g7.G().N();
                        sentryOptionsN.setGestureTargetLocators(v.S(d57.q.B));
                        sentryOptionsN.setEnableUserInteractionBreadcrumbs(false);
                    } else {
                        p70.q.M("own");
                        throw null;
                    }
                }
                q qVar5 = s.CH;
                if (qVar5 != null) {
                    qVar5.B3().forEach(new d57.p(new b70.b6()));
                    q qVar6 = s.CH;
                    if (qVar6 != null) {
                        qVar6.M(this, b9VarB, sVar.CG);
                        if (c4.C != null) {
                            c8VarG.BM(r.CF);
                        }
                        j07.c5 c5Var2 = j07.c5.B;
                        zVar.L("color_set", bVar2.CF);
                        zVar.L("refreshed_colors", String.valueOf(zBooleanValue2));
                        zVar.L("launch_ahead", z11 ? "on" : "off");
                        zVar.L("push_first", ((Boolean) this.CJ.getValue()).booleanValue() ? "on" : "off");
                        if (d57.c.G) {
                            zVar.L("start_up_held", "on");
                        }
                        zVar.L("io_gate", d57.c.F == null ? "off" : "on");
                        zVar.L("telemetry_hold", z9Var != null ? "on" : "off");
                        Context applicationContext7 = getApplicationContext();
                        applicationContext7.getClass();
                        c66.d dVar = new c66.d(applicationContext7, b44);
                        if (sVar.CF != null) {
                            SentryOptions sentryOptionsN2 = g7.G().N();
                            sentryOptionsN2.getClass();
                            sentryOptionsN2.getExecutorService().submit(dVar);
                            sentryOptionsN2.getTimerExecutorService().submit(d57.n.CF);
                        } else {
                            q qVar7 = s.CH;
                            if (qVar7 != null) {
                                qVar7.BP(dVar);
                            } else {
                                p70.q.M("own");
                                throw null;
                            }
                        }
                        Trace.endSection();
                        Application.ActivityLifecycleCallbacks fVar2 = new c66.f();
                        g45.b9.F("app.onCreate/contextInstalls");
                        try {
                            Context applicationContext8 = getApplicationContext();
                            applicationContext8.getClass();
                            if (f89.t.B == null) {
                                f89.t.B = applicationContext8;
                                Context applicationContext9 = getApplicationContext();
                                if (applicationContext9 != null) {
                                    g35.d.C = applicationContext9;
                                    g35.d.D = null;
                                    g30.r rVar = g30.r.CF;
                                    g30.r.C(this, processLifecycleOwner2.CL, new b32(1, fVar2, null, "", "dcf09047c0ef", 0, (byte) 11));
                                    Trace.endSection();
                                    g45.b9.F("app.onCreate/startDi");
                                    try {
                                        g16.c.L(new d57.f(this, objArr8 == true ? 1 : 0));
                                        Trace.endSection();
                                        g45.b9.F("app.onCreate/earlySingletons");
                                        try {
                                            zVar.L("event_job", ((dg) p.J().J().G(dg.class, null)).B());
                                            Trace.endSection();
                                            g45.b9.F("app.onCreate/telemetryInit");
                                            try {
                                                bj.S(p.J().J().H(g59.b6.class), (g62.c) p.J().J().G(g62.c.class, null));
                                                Trace.endSection();
                                                registerActivityLifecycleCallbacks(new i36.l(bd.J));
                                                g45.b9.F("app.onCreate/processStartSteps");
                                                try {
                                                    Iterator it = p.J().J().H(g48.m.class).iterator();
                                                    while (it.hasNext()) {
                                                        ((g48.m) it.next()).B();
                                                    }
                                                    Trace.endSection();
                                                    byte b56 = 2;
                                                    p90.b9.BF((g12.b) p.J().J().G(g12.b.class, null), ((g12.j) ss.H(g12.j.class, null)).C(), 0, new bg((Object) this, (p58.f) (objArr7 == true ? 1 : 0), b44), 2);
                                                    if (z11) {
                                                        g12.b bVar3 = (g12.b) ss.H(g12.b.class, null);
                                                        p90.b4 b4VarC = ((g12.j) ss.H(g12.j.class, null)).C();
                                                        c26.b6 b6Var3 = d58.r.B;
                                                        b4VarC.getClass();
                                                        p90.b9.BF(bVar3, jk.C9(b4VarC, b6Var3), 0, new d49.g(b56, b56, objArr6 == true ? 1 : 0), 2);
                                                        g12.b bVar4 = (g12.b) p.J().J().G(g12.b.class, null);
                                                        g16.m mVarJ = p.J();
                                                        g12.j jVar = (g12.j) ss.H(g12.j.class, null);
                                                        p90.b4 b4VarC2 = jVar.C();
                                                        b4VarC2.getClass();
                                                        p90.b9.BF(bVar4, jk.C9(b4VarC2, b6Var3), 0, new c63.g((Object) mVarJ, (Object) jVar, (p58.f) (objArr5 == true ? 1 : 0), (byte) 20), 2);
                                                    }
                                                    g12.b bVar5 = (g12.b) ss.H(g12.b.class, null);
                                                    g16.m mVarJ2 = p.J();
                                                    g12.j jVar2 = (g12.j) ss.H(g12.j.class, null);
                                                    if (p74.f.CG.K(100) == 0) {
                                                        p90.b4 b4VarFJ = jVar2.C().FJ(1, null);
                                                        c26.b6 b6Var4 = d58.r.B;
                                                        b4VarFJ.getClass();
                                                        p90.b9.BF(bVar5, jk.C9(b4VarFJ, b6Var4), 0, new d58.b1(mVarJ2, null), 2);
                                                    }
                                                    g45.b9.F("app.onCreate/sharedFileGrants");
                                                    try {
                                                        Trace.endSection();
                                                        g45.b9.F("app.onCreate/lifecycleCallbacks");
                                                        try {
                                                            j70.l.D(this, p.J());
                                                            this.CF = (d) p.J().J().G(d.class, null);
                                                            Trace.endSection();
                                                            g45.b9.F("app.onCreate/sentryCallbacks");
                                                            try {
                                                                q qVar8 = s.CH;
                                                                if (qVar8 != null) {
                                                                    qVar8.B6(j.C(1, new d57.k(sVar, (byte) 3)), j.C(1, new d57.k(sVar, (byte) 4)), j.C(1, new d57.k(sVar, (byte) 5)));
                                                                    q qVar9 = s.CH;
                                                                    if (qVar9 != null) {
                                                                        h hVarC = j.C(1, new d57.k(sVar, (byte) 6));
                                                                        try {
                                                                            i38.c cVar = (i38.c) qVar9.CG;
                                                                            if (cVar != null && (nVarK = cVar.K()) != null) {
                                                                                synchronized (nVarK.K) {
                                                                                    nVarK.J = hVarC;
                                                                                }
                                                                                Throwable th2 = nVarK.T;
                                                                                if (th2 != null) {
                                                                                    nVarK.F(th2);
                                                                                }
                                                                            }
                                                                        } catch (Throwable unused) {
                                                                        }
                                                                        q qVar10 = sVar.CF;
                                                                        if (qVar10 != null) {
                                                                            c1Var.C((cj) qVar10.CG, (ck) qVar10.CH, (j07.br) qVar10.CF);
                                                                        } else {
                                                                            sVar.CG.B((cl) p.J().J().G(cl.class, null), (b0) p.J().J().G(b0.class, null));
                                                                        }
                                                                        Trace.endSection();
                                                                        g59.b1 b1Var = g59.b1.B;
                                                                        g59.b1.B(((dg) ss.H(dg.class, null)).B(), "event_job");
                                                                        if (bVar2 == d41.b.SECOND_TOO_LATE) {
                                                                            g59.b1.K(g59.z.CH, "A color was read before ClaudeApplication chose the color set, so this process draws the first set although the second was asked for. This stack trace does not show that read: look for it in what runs before chooseColorSetAtStartUp.", new g59.b2[0], null, null, 24);
                                                                        }
                                                                        g59.b1.B(bVar2.CF, "color_set");
                                                                        g59.b1.B(bool, "refreshed_colors");
                                                                        dd ddVar = this.CG;
                                                                        if (ddVar != null) {
                                                                            String str3 = ddVar.CH;
                                                                            if (str3 != null) {
                                                                                g59.b1.B(str3, "code_read_ahead");
                                                                                z.B.L("code_read_ahead", str3);
                                                                            }
                                                                            if (zBooleanValue) {
                                                                                g59.b1.B("on", "interface_font");
                                                                                z.B.L("interface_font", "on");
                                                                            }
                                                                            String str4 = str2;
                                                                            g59.b1.B(str4, "parser");
                                                                            z zVar2 = z.B;
                                                                            zVar2.L("parser", str4);
                                                                            String str5 = strC9;
                                                                            g59.b1.B(str5, "rust");
                                                                            zVar2.L("rust", str5);
                                                                            if (f93.h.B) {
                                                                                str = "compiled";
                                                                            } else {
                                                                                str = dcVar.CM ? "control" : "old";
                                                                            }
                                                                            g59.b1.B(str, "art");
                                                                            dcVar.CL.invoke("art", str);
                                                                            w8 w8Var = k78.g.F;
                                                                            if (w8Var != null) {
                                                                                zVar2.L("voice_library", w8Var.CF);
                                                                            }
                                                                            if (z11) {
                                                                                g59.b1.B("on", "launch_ahead");
                                                                            }
                                                                            if (d57.c.G) {
                                                                                g59.b1.B("on", "start_up_held");
                                                                            }
                                                                            if (z9Var != null) {
                                                                                g59.b1.B("on", "telemetry_hold");
                                                                            }
                                                                            d38.f5 f5Var2 = d57.c.F;
                                                                            if (f5Var2 != null) {
                                                                                g59.b1.B("on", "io_gate");
                                                                                p90.b9.BF((g12.b) p.J().J().G(g12.b.class, null), ((g12.j) ss.H(g12.j.class, null)).getDefault(), 0, new bb(f5Var2, objArr4 == true ? 1 : 0, (byte) 26), 2);
                                                                            }
                                                                            registerActivityLifecycleCallbacks(new d57.b2());
                                                                            registerActivityLifecycleCallbacks(new bx(this, (g62.c) ss.H(g62.c.class, null), bd.J, (b9) ss.H(b9.class, null), j.C(1, new d57.k(this, objArr3 == true ? 1 : 0)), j.C(1, new d57.k(this, b44)), j.C(1, new d57.k(this, b56))));
                                                                            int i101 = Build.VERSION.SDK_INT;
                                                                            if (i101 >= 33) {
                                                                                registerActivityLifecycleCallbacks(d47.b0.B(p.J().J()));
                                                                            }
                                                                            d dVar2 = this.CF;
                                                                            if (dVar2 != null) {
                                                                                c66.h hVar = (c66.h) ss.H(c66.h.class, null);
                                                                                registerActivityLifecycleCallbacks(fVar2);
                                                                                dVar2.CK = new b5(1, fVar2, null, "", "dcf09047c0ef", 0, (byte) 2);
                                                                                registerActivityLifecycleCallbacks(hVar);
                                                                                hVar.CG.B(dVar2);
                                                                                p90.b9.BF((g12.b) p.J().J().G(g12.b.class, null), ((g12.j) ss.H(g12.j.class, null)).D(), 0, new d57.l(this, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0), 2);
                                                                                g45.b9.F("app.onCreate/asyncInitializerLaunch");
                                                                                try {
                                                                                    g12.b bVar6 = (g12.b) p.J().J().G(g12.b.class, null);
                                                                                    g16.m mVarJ3 = p.J();
                                                                                    g12.j jVar3 = (g12.j) p.J().J().G(g12.j.class, null);
                                                                                    p90.b4 b4Var2 = jVar3.getDefault();
                                                                                    c26.b6 b6Var5 = d58.r.B;
                                                                                    b4Var2.getClass();
                                                                                    p90.b9.BF((g12.b) p.J().J().G(g12.b.class, null), ((g12.j) p.J().J().G(g12.j.class, null)).C(), 0, new cc((Object) this, (Object) p90.b9.BF(bVar6, jk.C9(b4Var2, b6Var5), 0, new d58.b0(bVar6, mVarJ3, jVar3, zBB, null), 2), (Object) c8VarG, (p58.f) null, (byte) 11), 2);
                                                                                    Trace.endSection();
                                                                                    if (i101 < 29 || !qVar2.B.getBoolean("late_first_screen_reads_code_next_launch", false)) {
                                                                                        return;
                                                                                    }
                                                                                    g62.c cVar2 = (g62.c) ss.H(g62.c.class, null);
                                                                                    d57.c.D = new d57.g((Object) cVar2, cVar2.B() + 1000, (Object) this, (byte) 0);
                                                                                    return;
                                                                                } catch (Throwable th3) {
                                                                                    Trace.endSection();
                                                                                    throw th3;
                                                                                }
                                                                            }
                                                                            p70.q.M("foregroundDetector");
                                                                            throw null;
                                                                        }
                                                                        p70.q.M("codeReadAhead");
                                                                        throw null;
                                                                    }
                                                                    p70.q.M("own");
                                                                    throw null;
                                                                }
                                                                p70.q.M("own");
                                                                throw null;
                                                            } catch (Throwable th4) {
                                                                Trace.endSection();
                                                                throw th4;
                                                            }
                                                        } catch (Throwable th5) {
                                                            Trace.endSection();
                                                            throw th5;
                                                        }
                                                    } catch (Throwable th6) {
                                                        Trace.endSection();
                                                        throw th6;
                                                    }
                                                } catch (Throwable th7) {
                                                    Trace.endSection();
                                                    throw th7;
                                                }
                                            } catch (Throwable th8) {
                                                Trace.endSection();
                                                throw th8;
                                            }
                                        } catch (Throwable th9) {
                                            Trace.endSection();
                                            throw th9;
                                        }
                                    } catch (Throwable th10) {
                                        Trace.endSection();
                                        throw th10;
                                    }
                                }
                                throw new IllegalArgumentException("install() needs an Application-attached context");
                            }
                            throw new IllegalStateException("Context already initialized");
                        } catch (Throwable th11) {
                            Trace.endSection();
                            throw th11;
                        }
                    }
                    p70.q.M("own");
                    throw null;
                }
                p70.q.M("own");
                throw null;
            } catch (Throwable th12) {
                Trace.endSection();
                throw th12;
            }
        } catch (Throwable th13) {
            Trace.endSection();
            throw th13;
        }
    }
}
