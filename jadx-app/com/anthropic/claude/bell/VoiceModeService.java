package com.anthropic.claude.bell;

import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.IBinder;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import b05.bv;
import b16.b;
import d54.ss;
import d72.mw;
import d77.fr;
import d79.c6;
import d89.fd;
import d89.js;
import d89.jz;
import d89.k3;
import d89.lf;
import d89.lg;
import d89.ln;
import d89.mk;
import d89.r;
import d89.w;
import d92.br;
import e99.f4;
import g12.j;
import g16.p;
import g56.bg;
import g59.b1;
import g59.z;
import g62.c;
import g74.n;
import io.sentry.internal.debugmeta.d;
import j93.bd;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import l09.cf;
import l09.d3;
import m90.jk;
import o80.k;
import org.chromium.net.R;
import p4.bp;
import p4.bs;
import p4.q;
import p4.t;
import p52.b2;
import p52.bc_;
import p52.bk;
import p52.v;
import p69.g;
import p80.h;
import p80.l;
import p80.m;
import p90.b4;
import p90.b9;
import p90.cx;
import p90.d0;
import p96.f;

/* JADX INFO: loaded from: classes4.dex */
public final class VoiceModeService extends Service implements p {
    public static final long KK;
    public static final long KL;
    public static final long KM;
    public static final long KN;
    public static final long KP;
    public static final long KQ;
    public static final /* synthetic */ int KR = 0;
    public br CF;
    public d CG;
    public cx CH;
    public MediaSession CJ;
    public final jz CK = new jz(this);
    public final ln CL = (ln) ss.H(ln.class, null);
    public final j CM;
    public final c CN;
    public final g29.d CP;
    public final n JX;
    public final bg JZ;
    public f K0;
    public final f K1;
    public final mw K2;
    public final mw K3;
    public cx K4;
    public cx K5;
    public int K6;
    public WeakReference K7;
    public cx K8;
    public int K9;
    public boolean KB;
    public boolean KC;
    public long KD;
    public volatile boolean KF;
    public js KG;
    public Long KH;
    public cx KJ;

    static {
        h hVar = p80.j.CG;
        m mVar = m.MINUTES;
        KK = l.W(1, mVar);
        KL = l.W(30, mVar);
        m mVar2 = m.SECONDS;
        KM = l.W(5, mVar2);
        l.W(30, mVar2);
        l.W(1, mVar);
        l.W(30, mVar2);
        l.W(0, mVar2);
        l.W(0, mVar2);
        l.W(3, mVar2);
        long jW = l.W(5, mVar2);
        l.W(30, mVar2);
        l.W(10, mVar2);
        l.W(1, mVar2);
        bc_ bc_Var = bc_.CF;
        b2.DZ(bc_Var);
        b2.DZ(bc_Var);
        KN = p80.j.B2(jW, l.W(2, mVar2));
        KP = l.W(2, mVar2);
        KQ = l.W(1, mVar2);
    }

    public VoiceModeService() {
        j jVar = (j) ss.H(j.class, null);
        this.CM = jVar;
        this.CN = (c) ss.H(c.class, null);
        this.CP = (g29.d) ss.H(g29.d.class, null);
        this.JX = (n) ss.H(n.class, null);
        if (p.J().J().J(w.class, null) != null) {
            k.T();
            throw null;
        }
        this.JZ = (bg) ss.H(bg.class, null);
        b4 b4Var = jVar.getDefault();
        d0 d0VarJ = b9.J();
        b4Var.getClass();
        this.K0 = b9.D(jk.C9(b4Var, d0VarJ));
        b4 b4VarD = jVar.D();
        d0 d0VarJ2 = b9.J();
        b4VarD.getClass();
        this.K1 = b9.D(jk.C9(b4VarD, d0VarJ2));
        int i = 1;
        Class cls = null;
        int i24 = 0;
        this.K2 = new mw(i, this, cls, "", "57b5935eb327", i24, (byte) 12);
        this.K3 = new mw(i, this, cls, "", "964e0a95c766", i24, (byte) 15);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x0101  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b9  */
    public static Notification B(VoiceModeService voiceModeService, boolean z, boolean z8, int i) {
        boolean z10;
        String str;
        ActivityManager activityManager;
        boolean z11 = (i & 2) != 0;
        if ((i & 4) != 0) {
            z8 = false;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setComponent(new ComponentName(voiceModeService.getPackageName(), "com.anthropic.claude.deeplink.CallWindowActivity"));
        intent.setFlags(805306368);
        d dVar = voiceModeService.CG;
        if (dVar != null) {
            ((g) dVar.CG).invoke(intent);
        }
        PendingIntent activity = PendingIntent.getActivity(voiceModeService, 500, intent, 201326592);
        Intent intent2 = new Intent(voiceModeService, (Class<?>) VoiceModeService.class);
        intent2.setAction("com.anthropic.claude.bell.STOP");
        PendingIntent service = PendingIntent.getService(voiceModeService, 503, intent2, 201326592);
        br brVar = voiceModeService.CF;
        boolean z12 = false;
        if (brVar != null && brVar.CL()) {
            z12 = true;
        }
        PendingIntent service2 = PendingIntent.getService(voiceModeService, 504, new Intent(voiceModeService, (Class<?>) VoiceModeService.class).setAction(z12 ? "com.anthropic.claude.bell.UNMUTE" : "com.anthropic.claude.bell.MUTE"), 201326592);
        br brVar2 = voiceModeService.CF;
        if (brVar2 == null || !brVar2.BM()) {
            br brVar3 = voiceModeService.CF;
            z10 = true;
            if (brVar3 != null && brVar3.B4()) {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        int i24 = R.drawable.cds_icon_microphone;
        if (z12) {
            i24 = R.drawable.cds_icon_microphone_slash;
        }
        IconCompat iconCompatD = IconCompat.D(voiceModeService, i24);
        int i39 = R.string._0_resource_name_obfuscated_res_0x7f140311;
        if (z12) {
            i39 = R.string._0_resource_name_obfuscated_res_0x7f140316;
        }
        bv bvVar = new bv(iconCompatD, g35.f.F(voiceModeService, i39), service2);
        bvVar.D = z12;
        p4.l lVarB = bvVar.B();
        long jCT = voiceModeService.N() ? j93.d.M : bd.L().B.CT();
        g39.k kVar = g39.k.VOICE_MODE;
        q qVar = new q(voiceModeService, "voice_mode_notification_channel_v2");
        boolean zM = voiceModeService.M();
        int i100 = R.string._0_resource_name_obfuscated_res_0x7f141808;
        if (zM) {
            i100 = R.string._0_resource_name_obfuscated_res_0x7f142889;
        }
        qVar.G = q.H(g35.f.F(voiceModeService, i100));
        Notification notification = qVar.BF;
        notification.icon = R.drawable.notification_small_icon;
        qVar.B4 = k3.k.B7(jCT);
        qVar.B0 = true;
        qVar.B1 = true;
        qVar.S(2, true);
        qVar.S(16, false);
        if (z) {
            str = new k61.c(voiceModeService).B() ? null : "call";
        }
        qVar.B2 = str;
        notification.when = voiceModeService.KD;
        qVar.N = true;
        boolean z13 = false;
        if (p70.q.H(Build.MODEL, "I2501") && Build.VERSION.SDK_INT >= 37) {
            z13 = true;
        }
        qVar.P = !z13;
        qVar.J = activity;
        notification.deleteIntent = service;
        qVar.BC = z8 ? 2 : 1;
        qVar.BG = z;
        if (z11) {
            int i101 = Build.VERSION.SDK_INT;
            boolean z14 = false;
            if (i101 >= 28 && (activityManager = (ActivityManager) voiceModeService.getSystemService(ActivityManager.class)) != null && activityManager.isBackgroundRestricted()) {
                z14 = true;
            }
            if (i101 < 31 || ((i101 >= 33 && z14) || !g39.q.C(voiceModeService, g39.k.VOICE_MODE))) {
                if (z10) {
                    qVar.C(lVarB);
                }
                qVar.B(0, g35.f.F(voiceModeService, R.string._0_resource_name_obfuscated_res_0x7f140315), service);
            } else {
                CharSequence charSequenceLoadLabel = voiceModeService.getApplicationInfo().loadLabel(voiceModeService.getPackageManager());
                IconCompat iconCompatD2 = IconCompat.D(voiceModeService, R.drawable.claude_spark_icon);
                bs bsVar = new bs();
                bsVar.B = charSequenceLoadLabel;
                bsVar.C = iconCompatD2;
                bsVar.D = null;
                bsVar.F = null;
                bsVar.G = false;
                bsVar.H = true;
                Objects.requireNonNull(service, "hangUpIntent is required");
                t tVar = new t();
                if (TextUtils.isEmpty(charSequenceLoadLabel)) {
                    p99.d.B3("person must have a non-empty a name");
                    return null;
                }
                tVar.G = 2;
                tVar.H = bsVar;
                tVar.J = null;
                tVar.K = null;
                tVar.L = service;
                qVar.B5(tVar);
                if (voiceModeService.M()) {
                    qVar.P(g35.f.F(voiceModeService, R.string._0_resource_name_obfuscated_res_0x7f142889));
                }
                if (z10) {
                    qVar.C(lVarB);
                }
            }
        } else {
            if (z10) {
                qVar.C(lVarB);
            }
            qVar.B(0, g35.f.F(voiceModeService, R.string._0_resource_name_obfuscated_res_0x7f140315), service);
        }
        Notification notificationF = qVar.F();
        notificationF.getClass();
        return notificationF;
    }

    public static boolean L(lg lgVar) {
        br brVar = (br) lgVar;
        return (brVar.BM() || (brVar.BV().Z.B.W.CF.getValue() instanceof d3)) ? false : true;
    }

    public final void C() {
        this.KH = Long.valueOf(this.CN.B());
        this.KC = false;
        this.CL.K(false, null, null, false, false);
        if (this.KF) {
            stopForeground(1);
            this.KF = false;
        }
        new bp(this).B.cancel(null, 500);
        stopSelf();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    public final void D(long j, int i, boolean z) {
        boolean z8;
        if (i != this.K6) {
            return;
        }
        boolean zC = g39.q.C(this, g39.k.VOICE_MODE);
        br brVar = this.CF;
        if (brVar != null) {
            brVar.DH(false, zC);
            boolean z10 = !zC;
            brVar.MZ = z10;
            if (!zC) {
                brVar.BV().getClass();
            }
            brVar.CH(false);
            if (!zC) {
                d92.g gVar = brVar.BV().B6;
                cx cxVar = (cx) gVar.M;
                if (cxVar != null) {
                    z8 = cxVar.F();
                }
                cx cxVar2 = (cx) gVar.M;
                if (cxVar2 != null) {
                    cxVar2.J(null);
                }
                if (z8 || brVar.NL) {
                    brVar.NM.setValue(Boolean.TRUE);
                }
                brVar.NL = false;
            }
            if (!zC) {
                brVar.Q();
            }
            if (!zC && !brVar.Q()) {
                brVar.D9(true);
                brVar.MW = true;
            }
            brVar.BV().Z.B.DK.F(z10);
            if (brVar.CP()) {
                brVar.MT = true;
            }
            brVar.DK(false);
        }
        cx cxVar3 = this.K5;
        if (cxVar3 != null) {
            cxVar3.J(null);
        }
        boolean zAreNotificationsEnabled = new bp(this).B.areNotificationsEnabled();
        j jVar = this.CM;
        if (zAreNotificationsEnabled) {
            this.K5 = b9.BF(this.K0, jVar.B(), 0, new d65.n((Object) this, (byte) 17), 2);
        }
        br brVar2 = this.CF;
        boolean z11 = (brVar2 == null || !brVar2.BM() || z) ? false : true;
        long j30 = j;
        if (!z11) {
            j30 = zC ? KL : KK;
        }
        cx cxVar4 = this.K4;
        if (cxVar4 != null) {
            cxVar4.J(null);
        }
        this.K4 = b9.BF(this.K0, jVar.B(), 0, new k3(zC, z11, j30, this, z, j, i), 2);
    }

    public final void F(mk mkVar) {
        br brVar = this.CF;
        l30.c cVar = brVar != null ? brVar.BV().Z : null;
        this.KF = false;
        K(mkVar);
        cx cxVar = this.CH;
        if (cxVar != null) {
            cxVar.J(null);
        }
        if (cVar != null) {
            this.CH = b9.BF(this.K1, null, 0, new r((Object) mkVar, (Object) this, (Object) cVar, (byte) 2), 3);
            return;
        }
        stopForeground(1);
        new bp(this).B.cancel(null, 500);
        stopSelf();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0018  */
    public final void G(mk mkVar, boolean z) {
        boolean z8;
        ln lnVar = this.CL;
        lf lfVar = lnVar.N;
        lnVar.P++;
        lnVar.S = z;
        br brVar = this.CF;
        if (brVar != null) {
            z8 = brVar.B6();
        }
        F(mkVar);
        if (mkVar != mk.BACKGROUND) {
            if (lfVar != null) {
                lfVar.H(z8, z);
            }
        } else if (lfVar != null) {
            fd fdVar = lfVar.H;
            f4 f4Var = fdVar.C;
            if (lfVar.P) {
                return;
            }
            lfVar.Q = true;
            if (lfVar.V) {
                lfVar.J();
                fdVar.H.invoke();
            } else {
                lfVar.Z = z8;
                f4Var.invoke();
            }
        }
    }

    public final void H(String str) {
        br brVar;
        d dVar = this.CG;
        String str2 = null;
        if (dVar != null) {
            k32.c cVar = new k32.c((String) dVar.CF);
            if (this.CF == null) {
                cVar = null;
            }
            if (cVar != null) {
                str2 = cVar.B;
            }
        }
        lf lfVar = this.CL.N;
        String str3 = str2;
        if (lfVar != null) {
            str3 = lfVar.D;
        }
        boolean zH = str3 != null ? p70.q.H(str, str3) : false;
        mk mkVar = mk.ENDED_BY_APP;
        if (zH) {
            G(mkVar, false);
            return;
        }
        if (!(str2 != null ? p70.q.H(str, str2) : false) || (brVar = this.CF) == null) {
            return;
        }
        brVar.M(mkVar);
    }

    public final void K(mk mkVar) {
        ln lnVar = this.CL;
        lnVar.K(false, null, null, false, false);
        lnVar.R.setValue(Boolean.FALSE);
        MediaSession mediaSession = this.CJ;
        if (mediaSession != null) {
            mediaSession.setActive(false);
        }
        MediaSession mediaSession2 = this.CJ;
        if (mediaSession2 != null) {
            mediaSession2.release();
        }
        this.CJ = null;
        br brVar = this.CF;
        if (brVar != null) {
            lnVar.N = null;
            lnVar.Q++;
        }
        if (brVar != null) {
            brVar.M(mkVar);
        }
        this.CF = null;
        this.K7 = null;
        this.KC = false;
        this.KD = 0L;
        b9.Q(this.K0, null);
    }

    public final boolean M() {
        br brVar = this.CF;
        return (brVar != null ? brVar.C7() : null) == cf.K4;
    }

    public final boolean N() {
        boolean z = (getResources().getConfiguration().uiMode & 48) == 32;
        if (((g56.b9) this.JZ).Z().ordinal() != 0) {
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            UiModeManager uiModeManager = (UiModeManager) applicationContext.getSystemService(UiModeManager.class);
            Integer numValueOf = uiModeManager != null ? Integer.valueOf(uiModeManager.getNightMode()) : null;
            if (numValueOf != null && numValueOf.intValue() == 2) {
                return true;
            }
            if (numValueOf != null && numValueOf.intValue() == 1) {
                if (!z) {
                    return false;
                }
                PowerManager powerManager = (PowerManager) getSystemService(PowerManager.class);
                return powerManager == null || powerManager.isPowerSaveMode();
            }
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    public final js P() {
        br brVar;
        boolean z;
        Boolean boolValueOf;
        boolean zN = N();
        LocaleList locales = getResources().getConfiguration().getLocales();
        locales.getClass();
        br brVar2 = this.CF;
        if (brVar2 != null) {
            boolValueOf = null;
            if (!brVar2.BM()) {
                brVar = this.CF;
                z = false;
                if (brVar != null && brVar.CL()) {
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            }
        } else {
            brVar = this.CF;
            z = false;
            if (brVar != null) {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        return new js(zN, locales, boolValueOf, M());
    }

    public final RuntimeException Q(int i) {
        Notification notificationB = B(this, true, false, 4);
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                startForeground(500, notificationB, i);
            } else {
                startForeground(500, notificationB);
            }
            e = null;
        } catch (RuntimeException e) {
            e = e;
        }
        if (e != null) {
            return e;
        }
        cx cxVar = this.CH;
        if (cxVar != null) {
            cxVar.J(null);
        }
        this.KF = true;
        this.KG = null;
        return null;
    }

    public final void R(int i) {
        String str;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
            if (i != 3) {
                throw null;
            }
        }
        Notification notificationB = B(this, z, i == 3, 2);
        js jsVarP = null;
        if (this.KF) {
            try {
                NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                if (notificationManager != null) {
                    notificationManager.notify(500, notificationB);
                }
                if (i != 1) {
                    jsVarP = P();
                }
            } catch (RuntimeException e) {
                b1 b1Var = b1.B;
                if (i == 1) {
                    str = "BellModeService: CallStyle upgrade rejected after startForeground; kept plain notification.";
                } else if (i == 2) {
                    str = "BellModeService: CallStyle re-post raced FGS teardown; dropped.";
                } else {
                    if (i != 3) {
                        throw null;
                    }
                    str = "BellModeService: heads-up re-alert raced FGS teardown; dropped.";
                }
                b1.M(b1Var, e, str, ((e instanceof IllegalArgumentException) || (e instanceof SecurityException)) ? z.CF : z.CG, bk.BC(new p51.k("category", "bell"), new p51.k("phase", c6.B(i))), v.T("bell_notification_repost_refused", c6.B(i), e.getClass().getSimpleName()), 16);
            }
        }
        this.KG = jsVarP;
    }

    public final void S() {
        if (P().equals(this.KG)) {
            return;
        }
        R(2);
    }

    public final void T() {
        if (b9.BC(this.K0)) {
            return;
        }
        b4 b4Var = this.CM.getDefault();
        d0 d0VarJ = b9.J();
        b4Var.getClass();
        this.K0 = b9.D(jk.C9(b4Var, d0VarJ));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000b  */
    public final void V(MediaSession mediaSession) {
        boolean z;
        br brVar = this.CF;
        if (brVar != null) {
            z = brVar.CL();
        }
        PlaybackState playbackStateBuild = new PlaybackState.Builder().setState(z ? 2 : 3, -1L, 1.0f).setActions(516L).build();
        if (mediaSession != null) {
            mediaSession.setPlaybackState(playbackStateBuild);
        }
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        Context contextCreateConfigurationContext;
        Configuration configuration = g30.g.F;
        if (configuration == null || !p70.q.H(LocaleList.getDefault(), g30.g.D)) {
            configuration = null;
        }
        if (configuration != null && (contextCreateConfigurationContext = context.createConfigurationContext(configuration)) != null) {
            context = contextCreateConfigurationContext;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        this.KB = true;
        return this.CK;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        S();
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        ln lnVar = this.CL;
        lnVar.K(true, null, null, false, false);
        lnVar.V = this.K2;
        lnVar.W = this.K3;
        g39.q.K(this, g39.k.VOICE_MODE);
        if (this.KD == 0) {
            this.KD = this.CN.D();
        }
        RuntimeException runtimeExceptionQ = Q(2);
        if (runtimeExceptionQ != null) {
            b1.M(b1.B, runtimeExceptionQ, "BellModeService.onCreate: startForeground(mediaPlayback) failed.", z.CG, bk.BC(new p51.k("category", "bell"), new p51.k("phase", "onCreate")), v.T("bell_service_not_promoted", "on_create", runtimeExceptionQ.getClass().getSimpleName()), 16);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.KF = false;
        cx cxVar = this.CH;
        if (cxVar != null) {
            cxVar.J(null);
        }
        super.onDestroy();
        ln lnVar = this.CL;
        if (lnVar.V == this.K2) {
            lnVar.V = null;
        }
        if (lnVar.W == this.K3) {
            lnVar.W = null;
        }
        mk mkVar = lnVar.T;
        if (mkVar == null) {
            mkVar = mk.SERVICE_STOPPED;
        }
        K(mkVar);
        new bp(this).B.cancel(null, 500);
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        this.KB = true;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:76:0x014a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0157  */
    /* JADX WARN: Code duplicated, block: B:89:0x0165  */
    /* JADX WARN: Code duplicated, block: B:91:0x0169  */
    /* JADX WARN: Code duplicated, block: B:94:0x0176  */
    /* JADX WARN: Code duplicated, block: B:95:0x017b  */
    /* JADX WARN: Code duplicated, block: B:97:0x0182  */
    /* JADX WARN: Code duplicated, block: B:99:0x0185  */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i24) {
        br brVar;
        cx cxVar;
        boolean zH;
        boolean zBM;
        cx cxVar2;
        boolean z;
        boolean z8;
        ActivityManager activityManager;
        cx cxVar3;
        this.K9 = i24;
        byte b = 1;
        if (p70.q.H(intent != null ? intent.getAction() : null, "com.anthropic.claude.bell.MUTE")) {
            brVar = this.CF;
            if (brVar != null) {
            }
            if (brVar == null) {
                cxVar2 = this.CH;
                if (cxVar2 != null) {
                }
                C();
                return 2;
            }
            cxVar = this.KJ;
            if (cxVar != null) {
                cxVar.J(null);
            }
            zH = p70.q.H(intent.getAction(), "com.anthropic.claude.bell.MUTE");
            if (zH) {
                zBM = brVar.BM();
            } else {
                zBM = true;
                if (L(brVar)) {
                    zBM = false;
                }
            }
            if (!zBM) {
                if (!zH) {
                }
                if (!zH) {
                }
                if (zH) {
                }
                brVar.DM();
                return 2;
            }
        } else {
            if (!p70.q.H(intent != null ? intent.getAction() : null, "com.anthropic.claude.bell.UNMUTE")) {
                if (p70.q.H(intent != null ? intent.getAction() : null, "com.anthropic.claude.bell.STOP")) {
                    G(mk.NOTIFICATION, true);
                    return 2;
                }
                Long l = this.KH;
                if (l != null) {
                    if ((intent != null ? g28.c.J(intent, "com.anthropic.claude.bell.ASKED_AT_MS", Long.MAX_VALUE) : Long.MAX_VALUE) <= l.longValue()) {
                        if (this.CF == null && ((cxVar3 = this.CH) == null || !cxVar3.F())) {
                            stopSelf(i24);
                            return 2;
                        }
                    }
                }
                if (this.KD == 0) {
                    this.KD = this.CN.D();
                }
                RuntimeException runtimeExceptionQ = Q(130);
                if (runtimeExceptionQ != null) {
                    int i39 = Build.VERSION.SDK_INT;
                    z zVar = z.CG;
                    if (i39 >= 31 && b.X(runtimeExceptionQ)) {
                        b1 b1Var = b1.B;
                        Map mapSingletonMap = Collections.singletonMap("category", "bell");
                        mapSingletonMap.getClass();
                        b1.M(b1Var, runtimeExceptionQ, "BellModeService: startForeground() not allowed, app is in background. Stopping service.", zVar, mapSingletonMap, v.T("bell_service_not_promoted", "in_background"), 16);
                        C();
                        return 2;
                    }
                    if (i39 < 31 || !(runtimeExceptionQ instanceof SecurityException)) {
                        throw runtimeExceptionQ;
                    }
                    b1 b1Var2 = b1.B;
                    Map mapSingletonMap2 = Collections.singletonMap("category", "bell");
                    mapSingletonMap2.getClass();
                    b1.M(b1Var2, runtimeExceptionQ, "BellModeService: startForeground() failed microphone FGS permission check. Stopping service.", zVar, mapSingletonMap2, null, 48);
                    C();
                    return 2;
                }
                this.KH = null;
                int i100 = Build.VERSION.SDK_INT;
                if (i100 >= 28 && (activityManager = (ActivityManager) getSystemService(ActivityManager.class)) != null) {
                    z = activityManager.isBackgroundRestricted();
                }
                if (i100 >= 31 && (i100 < 33 || !z)) {
                    z8 = g39.q.C(this, g39.k.VOICE_MODE);
                }
                b1 b1Var3 = b1.B;
                b1.C("Bell Mode: promoted to foreground", new g59.b2[]{new g59.b2("call_style", Boolean.valueOf(z8)), new g59.b2("background_restricted", Boolean.valueOf(z))}, "Log");
                if (z8) {
                    R(1);
                }
                MediaSession mediaSession = this.CJ;
                if (mediaSession != null) {
                    mediaSession.setActive(false);
                }
                MediaSession mediaSession2 = this.CJ;
                if (mediaSession2 != null) {
                    mediaSession2.release();
                }
                this.CJ = null;
                MediaSession mediaSession3 = new MediaSession(this, "BellModeVoice");
                mediaSession3.setCallback(new b59.b9(this, b));
                mediaSession3.setActive(true);
                V(mediaSession3);
                this.CJ = mediaSession3;
                return 2;
            }
            brVar = this.CF;
            if (brVar != null && this.KB) {
                this.KC = true;
                return 2;
            }
            if (brVar == null) {
                cxVar2 = this.CH;
                if (cxVar2 != null || !cxVar2.F()) {
                    C();
                    return 2;
                }
            } else {
                cxVar = this.KJ;
                if (cxVar != null) {
                    cxVar.J(null);
                }
                zH = p70.q.H(intent.getAction(), "com.anthropic.claude.bell.MUTE");
                if (zH) {
                    zBM = brVar.BM();
                } else {
                    zBM = true;
                    if (L(brVar)) {
                        zBM = false;
                    }
                }
                if (!zBM) {
                    if (!zH && brVar.CL()) {
                        brVar.D9(true);
                        return 2;
                    }
                    if (!zH || brVar.CL()) {
                        if (zH && g14.g.C(this)) {
                            this.KJ = b9.BF(this.K0, this.CM.B(), 0, new fr(this, brVar, (byte) 10), 2);
                            return 2;
                        }
                        brVar.DM();
                        return 2;
                    }
                }
            }
        }
        return 2;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        cx cxVar;
        super.onTaskRemoved(intent);
        if (Build.VERSION.SDK_INT < 28) {
            this.K9++;
        }
        lf lfVar = this.CL.N;
        g74.b1 b1Var = lfVar != null ? (g74.b1) lfVar.C.K : null;
        cx cxVar2 = this.K8;
        if (cxVar2 != null) {
            cxVar2.J(null);
        }
        n nVar = this.JX;
        if (lfVar != null || (cxVar = this.CH) == null || !cxVar.F()) {
            if (b1Var != null && nVar.S(b1Var.B)) {
                T();
                this.K8 = b9.BF(this.K0, this.CM.B(), 0, new r((Object) this, (Object) b1Var, (Object) lfVar, (byte) 4), 2);
            } else if (b1Var != null || lfVar == null || !lfVar.C.B) {
                G(mk.NAVIGATED_AWAY, true);
            }
        }
        nVar.V();
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        this.KB = false;
        if (this.CF != null) {
            mk mkVar = this.CL.T;
            if (mkVar != null) {
                F(mkVar);
                return true;
            }
        } else {
            cx cxVar = this.CH;
            if (cxVar == null || !cxVar.F()) {
                stopSelf(this.K9);
                return true;
            }
        }
        return true;
    }
}
