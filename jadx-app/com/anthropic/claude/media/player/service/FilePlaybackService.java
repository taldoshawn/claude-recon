package com.anthropic.claude.media.player.service;

import android.app.ActivityManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.LocaleList;
import android.os.Looper;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.session.MediaSessionService;
import b05.br;
import b05.bt;
import b05.bv;
import b05.bx;
import b05.bz;
import b05.c1;
import b05.c5;
import b05.c8;
import b10.l;
import b14.bc_;
import b18.s;
import b19.bb;
import b58.cq;
import b58.cw;
import b58.cz;
import b58.d7;
import d54.ss;
import g02.cr;
import g16.p;
import g35.f;
import g39.k;
import g59.b1;
import g59.b2;
import g59.z;
import g74.n;
import h24.ch;
import h34.km;
import h35.r;
import h9.b7;
import h93.c4;
import h98.v;
import i04.b;
import i05.bg;
import i05.cl;
import i05.cp;
import i05.cs;
import i05.ct;
import i05.cv;
import i05.dm;
import i05.f0;
import i05.f2;
import i06.b0;
import i06.c;
import i06.d;
import i06.g;
import i06.h;
import j81.bf;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import l58.m;
import o51.bl;
import o51.bw;
import o51.c0;
import o51.dk;
import org.chromium.net.R;
import p4.bp;
import p51.j;
import p70.q;
import p79.x;
import p90.b8;
import p90.b9;
import p90.c7;
import p90.cx;

/* JADX INFO: loaded from: classes3.dex */
public final class FilePlaybackService extends MediaSessionService implements p {
    public static final /* synthetic */ int KF = 0;
    public bc_ JZ;
    public cz K0;
    public boolean K1;
    public int K2;
    public cr K4;
    public cx K5;
    public boolean K8;
    public boolean K9;
    public int KB;
    public g KC;
    public final p51.p K3 = j.D(new v(this));
    public final h K6 = new h(this);
    public final Handler K7 = new Handler(Looper.getMainLooper());
    public final c KD = new c(this, (byte) 0);

    public final int B0(b0 b0Var, Object obj, p69.g gVar, p69.g gVar2, p69.g gVar3, p69.j jVar) {
        dm dmVar;
        String str = b0Var.JX;
        cr crVar = this.K4;
        f0 f0Var = f0.CF;
        p51.p pVar = this.K3;
        if (crVar != null && q.H((String) crVar.C, str)) {
            bc_ bc_Var = this.JZ;
            if (bc_Var == null) {
                q.M("player");
                throw null;
            }
            if (bc_Var.C5().S() > 0) {
                bc_ bc_Var2 = this.JZ;
                if (bc_Var2 == null) {
                    q.M("player");
                    throw null;
                }
                bc_Var2.FM();
                ExoPlaybackException exoPlaybackException = bc_Var2.CH.H;
                if (exoPlaybackException != null) {
                    dm dmVar2 = (dm) crVar.L;
                    if (dmVar2 != null) {
                        bc_ bc_Var3 = this.JZ;
                        if (bc_Var3 == null) {
                            q.M("player");
                            throw null;
                        }
                        boolean zR = cs.R(bc_Var3);
                        bc_ bc_Var4 = this.JZ;
                        if (bc_Var4 == null) {
                            q.M("player");
                            throw null;
                        }
                        long jDS = bc_Var4.DS();
                        bc_ bc_Var5 = this.JZ;
                        if (bc_Var5 == null) {
                            q.M("player");
                            throw null;
                        }
                        Long lN = cs.N(bc_Var5);
                        if (!dmVar2.C) {
                            f2 f2Var = dmVar2.B;
                            ct ctVar = dmVar2.J;
                            f2Var.B(false);
                            f2Var.D(f0Var, zR, jDS, lN, ctVar);
                            dmVar2.C = true;
                        }
                    }
                    crVar.L = null;
                    crVar.H = null;
                    crVar.J = null;
                    int i = exoPlaybackException.CF;
                    if (i == 2001 || i == 2002) {
                        bc_ bc_Var6 = this.JZ;
                        if (bc_Var6 == null) {
                            q.M("player");
                            throw null;
                        }
                        bc_Var6.BR(false);
                        bc_ bc_Var7 = this.JZ;
                        if (bc_Var7 == null) {
                            q.M("player");
                            throw null;
                        }
                        bc_Var7.T();
                    } else {
                        Z(new b0(str, b0Var.JZ, b0Var.K0, null));
                    }
                    cx cxVar = this.K5;
                    if (cxVar != null) {
                        cxVar.J(null);
                    }
                    this.K5 = b9.BF((b8) pVar.getValue(), null, 0, new c4(this, crVar, (byte) 8), 3);
                }
                crVar.D = gVar2;
                crVar.F = gVar3;
                crVar.G = jVar;
                ((LinkedHashMap) crVar.K).put(obj, Boolean.FALSE);
                cx cxVarBF = b9.BF((b8) pVar.getValue(), null, 2, new km(gVar, (Object) crVar, (Object) this, (byte) 12), 1);
                ((LinkedHashSet) crVar.M).add(cxVarBF);
                cxVarBF.C4();
                cp cpVar = (cp) crVar.H;
                if (cpVar != null) {
                    gVar2.invoke(cpVar);
                } else {
                    cv cvVar = (cv) crVar.J;
                    if (cvVar != null) {
                        gVar3.invoke(cvVar);
                    }
                }
                return crVar.B;
            }
        }
        if (crVar != null && (dmVar = (dm) crVar.L) != null) {
            bc_ bc_Var8 = this.JZ;
            if (bc_Var8 == null) {
                q.M("player");
                throw null;
            }
            boolean zR2 = cs.R(bc_Var8);
            bc_ bc_Var9 = this.JZ;
            if (bc_Var9 == null) {
                q.M("player");
                throw null;
            }
            long jDS2 = bc_Var9.DS();
            bc_ bc_Var10 = this.JZ;
            if (bc_Var10 == null) {
                q.M("player");
                throw null;
            }
            Long lN2 = cs.N(bc_Var10);
            if (!dmVar.C) {
                f2 f2Var2 = dmVar.B;
                ct ctVar2 = dmVar.J;
                f2Var2.B(false);
                f2Var2.D(f0Var, zR2, jDS2, lN2, ctVar2);
                dmVar.C = true;
            }
        }
        Z(b0Var);
        if (crVar != null) {
            Iterator it = ((LinkedHashSet) crVar.M).iterator();
            while (it.hasNext()) {
                ((c7) it.next()).J(null);
            }
        }
        int i24 = this.K2;
        cr crVar2 = new cr(i24, b0Var.JX, gVar2, gVar3, jVar);
        ((LinkedHashMap) crVar2.K).put(obj, Boolean.FALSE);
        this.K4 = crVar2;
        cx cxVar2 = this.K5;
        if (cxVar2 != null) {
            cxVar2.J(null);
        }
        this.K5 = b9.BF((b8) pVar.getValue(), null, 0, new c4(this, crVar2, (byte) 8), 3);
        cx cxVarBF2 = b9.BF((b8) pVar.getValue(), null, 2, new km(gVar, (Object) crVar2, (Object) this, (byte) 12), 1);
        ((LinkedHashSet) crVar2.M).add(cxVarBF2);
        cxVarBF2.C4();
        return i24;
    }

    public final void B1() {
        int i;
        dk dkVarJ;
        cz czVar = this.K0;
        if (czVar == null) {
            q.M("session");
            throw null;
        }
        if (!G(czVar) || V()) {
            return;
        }
        Handler handler = this.K7;
        c cVar = this.KD;
        handler.removeCallbacks(cVar);
        cz czVar2 = this.K0;
        if (czVar2 == null) {
            q.M("session");
            throw null;
        }
        d7 d7Var = czVar2.B;
        d7Var.B2();
        c0 c0VarX = d7Var.J.R.X();
        c0 c0VarX2 = d7Var.K.H.X();
        bw bwVarP = c0.P(c0VarX.size() + c0VarX2.size());
        boolean z = d7Var.B7;
        int i24 = 0;
        if (z) {
            while (true) {
                if (i24 >= c0VarX.size()) {
                    break;
                }
                cw cwVar = (cw) c0VarX.get(i24);
                if (!d7.P(cwVar)) {
                    bwVarP.D(cwVar);
                }
                i24++;
            }
            for (i = 0; i < c0VarX2.size(); i++) {
                cw cwVar2 = (cw) c0VarX2.get(i);
                if (!d7.P(cwVar2)) {
                    bwVarP.D(cwVar2);
                }
            }
            dkVarJ = bwVarP.J();
        } else {
            bwVarP.G(c0VarX);
            bwVarP.G(c0VarX2);
            dkVarJ = bwVarP.J();
        }
        dkVarJ.getClass();
        cz czVar3 = this.K0;
        if (czVar3 == null) {
            q.M("session");
            throw null;
        }
        if (!dkVarJ.isEmpty()) {
            bl blVarListIterator = dkVarJ.listIterator(0);
            while (blVarListIterator.hasNext()) {
                if (czVar3.B.M((cw) blVarListIterator.next())) {
                    cz czVar4 = this.K0;
                    if (czVar4 != null) {
                        L(czVar4);
                        return;
                    } else {
                        q.M("session");
                        throw null;
                    }
                }
            }
        }
        handler.postDelayed(cVar, 50L);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0053 A[Catch: IllegalStateException -> 0x0063, TryCatch #0 {IllegalStateException -> 0x0063, blocks: (B:18:0x004a, B:20:0x0053, B:23:0x005b, B:24:0x005f), top: B:31:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0057  */
    /* JADX WARN: Code duplicated, block: B:23:0x005b A[Catch: IllegalStateException -> 0x0063, TryCatch #0 {IllegalStateException -> 0x0063, blocks: (B:18:0x004a, B:20:0x0053, B:23:0x005b, B:24:0x005f), top: B:31:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:24:0x005f A[Catch: IllegalStateException -> 0x0063, TRY_LEAVE, TryCatch #0 {IllegalStateException -> 0x0063, blocks: (B:18:0x004a, B:20:0x0053, B:23:0x005b, B:24:0x005f), top: B:31:0x004a }] */
    public final void B2(boolean z) {
        Notification notificationP;
        int i;
        if (this.K9) {
            this.K9 = false;
            if (z) {
                ComponentName componentName = new ComponentName(this, (Class<?>) FilePlaybackService.class);
                List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) getSystemService(ActivityManager.class)).getRunningServices(Integer.MAX_VALUE);
                runningServices.getClass();
                if (runningServices.isEmpty()) {
                    notificationP = P();
                    i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        s.Z(this, 7301, notificationP, 2);
                    } else if (i >= 29) {
                        s.X(this, 7301, notificationP, 2);
                    } else {
                        startForeground(7301, notificationP);
                    }
                    stopForeground(1);
                } else {
                    for (ActivityManager.RunningServiceInfo runningServiceInfo : runningServices) {
                        if (!q.H(runningServiceInfo.service, componentName) || !runningServiceInfo.foreground) {
                        }
                    }
                    notificationP = P();
                    try {
                        i = Build.VERSION.SDK_INT;
                        if (i >= 34) {
                            s.Z(this, 7301, notificationP, 2);
                        } else if (i >= 29) {
                            s.X(this, 7301, notificationP, 2);
                        } else {
                            startForeground(7301, notificationP);
                        }
                    } catch (IllegalStateException unused) {
                        b1 b1Var = b1.B;
                        b1.K(z.CG, "FilePlaybackService: Android refused the brief foreground start after a media button; none was owed", new b2[0], null, null, 56);
                    }
                    stopForeground(1);
                }
                B3();
            }
        }
    }

    public final void B3() {
        if (this.K9) {
            return;
        }
        bc_ bc_Var = this.JZ;
        if (bc_Var == null) {
            q.M("player");
            throw null;
        }
        if (bc_Var.C5().S() <= 0) {
            stopSelf(this.KB);
        }
    }

    public final void B4() {
        cz czVar = this.K0;
        if (czVar == null) {
            q.M("session");
            throw null;
        }
        boolean zG = G(czVar);
        if (V() && !zG && this.K1) {
            cz czVar2 = this.K0;
            if (czVar2 == null) {
                q.M("session");
                throw null;
            }
            B(czVar2);
        }
        if (V() || !zG) {
            return;
        }
        B1();
    }

    @Override // androidx.media3.session.MediaSessionService
    public final cz H(cw cwVar) {
        if (!X(cwVar) && !V()) {
            B2(this.K8);
            return null;
        }
        this.K1 = true;
        if (!V()) {
            this.K7.post(new c(this, (byte) 1));
        }
        cz czVar = this.K0;
        if (czVar != null) {
            return czVar;
        }
        q.M("session");
        throw null;
    }

    public final Notification P() {
        k kVar = k.VOICE_MODE;
        p4.q qVar = new p4.q(this, "file_playback");
        qVar.BF.icon = R.drawable.notification_small_icon;
        qVar.G = p4.q.H(f.F(this, R.string._0_resource_name_obfuscated_res_0x7f141283));
        Notification notificationF = qVar.F();
        notificationF.getClass();
        return notificationF;
    }

    public final void Q(int i) {
        cr crVar = this.K4;
        if (crVar == null || crVar.B != i) {
            return;
        }
        dm dmVar = (dm) crVar.L;
        if (dmVar != null) {
            bc_ bc_Var = this.JZ;
            if (bc_Var == null) {
                q.M("player");
                throw null;
            }
            boolean zR = cs.R(bc_Var);
            bc_ bc_Var2 = this.JZ;
            if (bc_Var2 == null) {
                q.M("player");
                throw null;
            }
            long jDS = bc_Var2.DS();
            bc_ bc_Var3 = this.JZ;
            if (bc_Var3 == null) {
                q.M("player");
                throw null;
            }
            Long lN = cs.N(bc_Var3);
            if (!dmVar.C) {
                f2 f2Var = dmVar.B;
                ct ctVar = dmVar.J;
                f2Var.B(false);
                f2Var.D(f0.CF, zR, jDS, lN, ctVar);
                dmVar.C = true;
            }
        }
        cr crVar2 = this.K4;
        if (crVar2 != null) {
            Iterator it = ((LinkedHashSet) crVar2.M).iterator();
            while (it.hasNext()) {
                ((c7) it.next()).J(null);
            }
        }
        this.K4 = null;
        cx cxVar = this.K5;
        if (cxVar != null) {
            cxVar.J(null);
        }
        bc_ bc_Var4 = this.JZ;
        if (bc_Var4 == null) {
            q.M("player");
            throw null;
        }
        bc_Var4.stop();
        bc_ bc_Var5 = this.JZ;
        if (bc_Var5 == null) {
            q.M("player");
            throw null;
        }
        bc_Var5.B();
        this.KC = null;
        B3();
    }

    public final void R(String str) {
        cr crVar = this.K4;
        if (crVar != null) {
            if (!q.H((String) crVar.C, str) || !((LinkedHashMap) crVar.K).isEmpty()) {
                crVar = null;
            }
            if (crVar != null) {
                Q(crVar.B);
            }
        }
    }

    public final void S() {
        dm dmVar;
        cr crVar = this.K4;
        if (crVar != null && (dmVar = (dm) crVar.L) != null) {
            dmVar.C = true;
        }
        if (crVar != null) {
            Q(crVar.B);
        }
    }

    public final void T(dm dmVar) {
        bc_ bc_Var = this.JZ;
        if (bc_Var == null) {
            q.M("player");
            throw null;
        }
        boolean zD9 = bc_Var.D9();
        bc_ bc_Var2 = this.JZ;
        if (bc_Var2 == null) {
            q.M("player");
            throw null;
        }
        boolean zR = cs.R(bc_Var2);
        bc_ bc_Var3 = this.JZ;
        if (bc_Var3 == null) {
            q.M("player");
            throw null;
        }
        boolean z = bc_Var3.Z() == 4;
        boolean zV = V();
        g gVar = this.KC;
        ct ctVar = (gVar == null || !(gVar instanceof d)) ? false : ((d) gVar).B ? ct.CG : ct.CF;
        bc_ bc_Var4 = this.JZ;
        if (bc_Var4 == null) {
            q.M("player");
            throw null;
        }
        long jDS = bc_Var4.DS();
        bc_ bc_Var5 = this.JZ;
        if (bc_Var5 == null) {
            q.M("player");
            throw null;
        }
        Long lN = cs.N(bc_Var5);
        f2 f2Var = dmVar.B;
        if (dmVar.C) {
            return;
        }
        dmVar.J = ctVar;
        if (z && !dmVar.H) {
            f2Var.F = true;
        }
        dmVar.H = z;
        boolean z8 = true;
        if (!dmVar.F && !dmVar.G) {
            z8 = false;
        }
        dmVar.F = zD9;
        f2Var.C(ctVar, lN, zD9);
        if (zD9) {
            dmVar.G = false;
            return;
        }
        if (z8) {
            dmVar.G = zR;
            if (zR || dmVar.D || !zV) {
                return;
            }
            dmVar.B.D(f0.CK, false, jDS, lN, ctVar);
        }
    }

    public final boolean V() {
        g gVar = this.KC;
        return gVar != null && gVar.LG();
    }

    public final void W(int i, Object obj, boolean z) {
        cr crVar = this.K4;
        if (crVar != null) {
            if (crVar.B != i || !((LinkedHashMap) crVar.K).containsKey(obj)) {
                crVar = null;
            }
            if (crVar != null) {
                ((LinkedHashMap) crVar.K).put(obj, Boolean.valueOf(z));
                dm dmVar = (dm) crVar.L;
                if (dmVar != null) {
                    boolean zD = crVar.D();
                    if (dmVar.C) {
                        return;
                    }
                    dmVar.D = zD;
                    dmVar.B.F(zD);
                }
            }
        }
    }

    public final boolean X(cw cwVar) {
        return q.H(cwVar.B.B.B, getPackageName()) && new Bundle(cwVar.H).getBoolean("com.anthropic.claude.media.player.service.APP_SCREEN");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0054  */
    public final void Z(b0 b0Var) {
        this.KC = i06.f.CH;
        bc_ bc_Var = this.JZ;
        if (bc_Var == null) {
            q.M("player");
            throw null;
        }
        bc_Var.BR(false);
        M(2);
        br brVar = new br();
        bv bvVar = new bv((byte) 0);
        List list = Collections.EMPTY_LIST;
        bl blVar = c0.CG;
        dk dkVar = dk.CK;
        bx bxVar = new bx();
        c1 c1Var = c1.F;
        int i = this.K2 + 1;
        this.K2 = i;
        String strR = z7.d.R("file-", i);
        String str = b0Var.JX;
        Uri uri = str != null ? Uri.parse(str) : null;
        b05.c7 c7Var = new b05.c7();
        String strF = b0Var.JZ;
        if (strF == null) {
            strF = f.F(this, R.string._0_resource_name_obfuscated_res_0x7f141283);
        } else {
            if (x.D1(strF)) {
                strF = null;
            }
            if (strF == null) {
                strF = f.F(this, R.string._0_resource_name_obfuscated_res_0x7f141283);
            }
        }
        c7Var.B = strF;
        c8 c8Var = new c8(c7Var);
        boolean z = true;
        if (((Uri) bvVar.G) != null && ((UUID) bvVar.F) == null) {
            z = false;
        }
        m.B2(z);
        b05.c0 c0Var = null;
        if (uri != null) {
            c0Var = new b05.c0(uri, null, ((UUID) bvVar.F) != null ? new b05.bw(bvVar) : null, null, list, null, dkVar, -9223372036854775807L);
        }
        c5 c5Var = new c5(strR, new bt(brVar), c0Var, new bz(bxVar), c8Var, c1Var);
        q20.k kVar = b0Var.K0;
        b7 b7Var = bg.B;
        b19.c0 c0VarB = cs.S(cs.J(this, new io.sentry.internal.debugmeta.d((q20.k) new r(kVar, (byte) 1))), cs.M()).G(c5Var);
        Long l = b0Var.K1;
        bc_ bc_Var2 = this.JZ;
        if (l == null) {
            if (bc_Var2 == null) {
                q.M("player");
                throw null;
            }
            bc_Var2.FM();
            List listSingletonList = Collections.singletonList(c0VarB);
            bc_Var2.FM();
            bc_Var2.FM();
            bc_Var2.FD(listSingletonList, -1, -9223372036854775807L, true);
        } else {
            if (bc_Var2 == null) {
                q.M("player");
                throw null;
            }
            long jLongValue = l.longValue();
            bc_Var2.FM();
            List listSingletonList2 = Collections.singletonList(c0VarB);
            bc_Var2.FM();
            bc_Var2.FD(listSingletonList2, 0, jLongValue, false);
        }
        bc_ bc_Var3 = this.JZ;
        if (bc_Var3 == null) {
            q.M("player");
            throw null;
        }
        bc_Var3.T();
        B4();
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Context contextCreateConfigurationContext;
        Configuration configuration = g30.g.F;
        if (configuration == null || !q.H(LocaleList.getDefault(), g30.g.D)) {
            configuration = null;
        }
        if (configuration != null && (contextCreateConfigurationContext = context.createConfigurationContext(configuration)) != null) {
            context = contextCreateConfigurationContext;
        }
        super.attachBaseContext(context);
    }

    @Override // androidx.media3.session.MediaSessionService, z9.b7, android.app.Service
    public final IBinder onBind(Intent intent) {
        return q.H(intent != null ? intent.getAction() : null, "com.anthropic.claude.media.player.service.OPEN_FROM_THIS_PROCESS") ? this.K6 : super.onBind(intent);
    }

    @Override // androidx.media3.session.MediaSessionService, z9.b7, android.app.Service
    public final void onCreate() {
        super.onCreate();
        h02.g.D = new WeakReference(this);
        new bp(this).B.cancel(null, 1001);
        g39.q.K(this, k.FILE_PLAYBACK);
        byte b = 1;
        b08.b9 b9Var = new b08.b9(this, (byte) 1);
        b9Var.CK = "file_playback";
        m.B2(!b9Var.CG);
        b58.r rVar = new b58.r(b9Var);
        b9Var.CG = true;
        rVar.H = R.drawable.notification_small_icon;
        b08.bx.BN(this.CH, new bb(this, new ch(this, rVar, false), (byte) 13));
        M(2);
        g65.f fVar = new g65.f((byte) 9);
        synchronized (this.CG) {
            this.CN = fVar;
        }
        bc_ bc_VarJ = bg.J(this, null);
        this.JZ = bc_VarJ;
        b08.c1 c1Var = bc_VarJ.B6;
        b08.c1 c1Var2 = bc_VarJ.B5;
        bc_VarJ.FM();
        if (!c1Var2.F) {
            c1Var2.F = true;
            c1Var2.K(true, c1Var2.G);
        }
        if (!c1Var.F) {
            c1Var.F = true;
            c1Var.L(true, c1Var.G);
        }
        bc_ bc_Var = this.JZ;
        if (bc_Var == null) {
            q.M("player");
            throw null;
        }
        cq cqVar = new cq(this, new i06.b2(new i06.b1(bc_Var, f.F(this, R.string._0_resource_name_obfuscated_res_0x7f141282)), new b(0, this, null, "", "bdfa66af8483", 0, (byte) 5), new cl(this, b)));
        cqVar.D = new f34.g(this);
        PendingIntent activity = PendingIntent.getActivity(this, 0, new Intent("android.intent.action.VIEW").setComponent(new ComponentName(getPackageName(), "com.anthropic.claude.deeplink.AppOnlyDeepLinkActivity")).addFlags(805306368), 201326592);
        activity.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            m.N(activity.isActivity());
        }
        cqVar.F = activity;
        m.B2(!cqVar.N);
        cqVar.N = true;
        Context context = cqVar.B;
        Object obj = cz.D;
        int iIntValue = ((Integer) d7.BD.get()).intValue();
        if (i < 27) {
            iIntValue = Math.max(iIntValue, (int) TypedValue.applyDimension(1, 320.0f, context.getResources().getDisplayMetrics()));
        }
        b08.f mVar = cqVar.J;
        if (mVar == null) {
            l lVar = new l(context);
            lVar.CG = (iIntValue * 2) - 1;
            mVar = new b10.m(lVar);
            cqVar.J = mVar;
        }
        b08.f c4Var = new b13.c4((Object) mVar, iIntValue, (byte) 4);
        cqVar.J = c4Var;
        if (i == 29) {
            AtomicReference atomicReference = cq.P;
            o55.b bVar = (o55.b) atomicReference.get();
            if (bVar == null) {
                Display defaultDisplay = ((WindowManager) context.getSystemService(WindowManager.class)).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                Point point2 = new Point();
                defaultDisplay.getRealSize(point2);
                int i24 = point2.y;
                int i39 = point2.x;
                Point point3 = new Point(i24 - (i39 - point.x), i39 - (i24 - point.y));
                bVar = new o55.b(2, new int[]{Math.max(point.x / 6, point.y / 6), Math.max(point3.x / 6, point3.y / 6)});
                atomicReference.set(bVar);
            }
            b08.f bfVar = new bf(c4Var, bVar);
            cqVar.J = bfVar;
            c4Var = bfVar;
        }
        cqVar.J = new io.sentry.internal.debugmeta.d(c4Var);
        this.K0 = new cz(cqVar.B, cqVar.C, cqVar.F, cqVar.K, cqVar.L, cqVar.M, cqVar.D, cqVar.G, cqVar.H, cqVar.J);
        bc_ bc_Var2 = this.JZ;
        if (bc_Var2 == null) {
            q.M("player");
            throw null;
        }
        bc_Var2.Q.B(new i06.k(this));
    }

    @Override // androidx.media3.session.MediaSessionService, z9.b7, android.app.Service
    public final void onDestroy() {
        dm dmVar;
        WeakReference weakReference = h02.g.D;
        if ((weakReference != null ? (FilePlaybackService) weakReference.get() : null) == this) {
            h02.g.D = null;
        }
        cr crVar = this.K4;
        if (crVar != null && (dmVar = (dm) crVar.L) != null) {
            bc_ bc_Var = this.JZ;
            if (bc_Var == null) {
                q.M("player");
                throw null;
            }
            boolean zR = cs.R(bc_Var);
            bc_ bc_Var2 = this.JZ;
            if (bc_Var2 == null) {
                q.M("player");
                throw null;
            }
            long jDS = bc_Var2.DS();
            bc_ bc_Var3 = this.JZ;
            if (bc_Var3 == null) {
                q.M("player");
                throw null;
            }
            Long lN = cs.N(bc_Var3);
            f0 f0Var = dmVar.D ? f0.CJ : f0.CK;
            if (!dmVar.C) {
                f2 f2Var = dmVar.B;
                ct ctVar = dmVar.J;
                f2Var.B(false);
                f2Var.D(f0Var, zR, jDS, lN, ctVar);
                dmVar.C = true;
            }
        }
        this.K7.removeCallbacksAndMessages(null);
        if (this.K3.C()) {
            b9.Q((b8) this.K3.getValue(), null);
        }
        cz czVar = this.K0;
        if (czVar == null) {
            q.M("session");
            throw null;
        }
        try {
            synchronized (cz.D) {
                cz.F.remove(czVar.B.L);
            }
            czVar.B.X();
        } catch (Exception unused) {
        }
        bc_ bc_Var4 = this.JZ;
        if (bc_Var4 == null) {
            q.M("player");
            throw null;
        }
        bc_Var4.F8();
        super.onDestroy();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public final int onStartCommand(Intent intent, int i, int i24) {
        boolean z;
        this.KB = i24;
        if (intent != null) {
            z = g28.c.D(intent, "androidx.media3.session.NOTIFICATION_DISMISSED_EVENT_KEY", false);
        }
        if (q.H(intent != null ? intent.getAction() : null, "android.intent.action.MEDIA_BUTTON") && !z) {
            this.K9 = true;
        }
        B3();
        try {
            super.onStartCommand(intent, i, i24);
            return 1;
        } finally {
            this.K8 = true;
        }
    }

    @Override // androidx.media3.session.MediaSessionService, android.app.Service
    public final void onTaskRemoved(Intent intent) {
        if (Build.VERSION.SDK_INT < 28) {
            this.KB++;
        }
        ((n) ss.H(n.class, null)).V();
        super.onTaskRemoved(intent);
    }
}
