package com.anthropic.claude.bell.tts;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.LocaleList;
import b59.b9;
import d2.fn;
import d54.ss;
import d77.fr;
import d89.h6;
import d89.ln;
import d94.b3;
import d94.b4;
import d94.b5;
import d94.b6;
import d94.c5;
import g12.j;
import g16.p;
import g59.z;
import g74.n;
import j78.cf;
import j93.bd;
import j93.t;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import k3.b1;
import k3.k;
import l09.h2;
import m90.jk;
import org.chromium.net.R;
import p4.q;
import p52.bk;
import p69.g;
import p93.d1;
import p93.v;
import p96.f;
import p99.d;

/* JADX INFO: loaded from: classes3.dex */
public final class TTSPlaybackService extends Service implements p {
    public static final c5 CM = new c5();
    public static final d1 CN = v.D(null);
    public static final LinkedHashMap CP = new LinkedHashMap();
    public static final d1 JX = v.D(Boolean.FALSE);
    public MediaSession CF;
    public boolean CG;
    public b6 CH;
    public boolean CJ;
    public RuntimeException CK;
    public f CL;

    public final Bitmap B() {
        b3 b3Var;
        Drawable drawableMutate;
        int i = Build.VERSION.SDK_INT;
        j93.v vVarCN = cf.CN(bd.K(), t.CH);
        if (vVarCN == null) {
            d.Q("Required value was null.");
            return null;
        }
        if (i >= 33) {
            b3Var = new b3(vVarCN.B, b1.D(vVarCN.C, 0.3f));
        } else {
            j93.d dVar = j93.d.B;
            b3Var = new b3(-10846308545855488L, bd.L().B.C8());
        }
        int i24 = (int) (getResources().getDisplayMetrics().density * 256.0f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i24, i24, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(k.B7(b3Var.B));
        Drawable drawable = getDrawable(R.drawable.notification_small_icon);
        if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
            drawableMutate.setTint(k.B7(b1.D(b3Var.C, 1.0f)));
            drawableMutate.setAlpha(p72.c.D(b1.F(b3Var.C) * 255.0f));
            int i39 = (i24 * 3) / 8;
            int i100 = (i24 * 5) / 8;
            drawableMutate.setBounds(i39, i39, i100, i100);
            drawableMutate.draw(canvas);
        }
        return bitmapCreateBitmap;
    }

    public final MediaMetadata C(int i) {
        MediaMetadata.Builder builder = new MediaMetadata.Builder();
        int iX = fn.X(i);
        String strF = null;
        if (iX != 0) {
            strF = iX != 1 ? g35.f.F(this, R.string._0_resource_name_obfuscated_res_0x7f142707) : g35.f.F(this, R.string._0_resource_name_obfuscated_res_0x7f142708);
        }
        if (strF == null) {
            strF = g35.f.F(this, R.string._0_resource_name_obfuscated_res_0x7f142706);
        }
        MediaMetadata.Builder builderPutString = builder.putString("android.media.metadata.TITLE", strF).putString("android.media.metadata.ARTIST", getApplicationInfo().loadLabel(getPackageManager()).toString());
        if (Build.VERSION.SDK_INT >= 30) {
            builderPutString.putBitmap("android.media.metadata.ART", B());
        }
        MediaMetadata mediaMetadataBuild = builderPutString.build();
        mediaMetadataBuild.getClass();
        return mediaMetadataBuild;
    }

    public final Notification D(b6 b6Var) {
        Notification.Action actionBuild;
        if (b6Var.JX == 2) {
            actionBuild = new Notification.Action.Builder(Icon.createWithResource(this, R.drawable.cds_icon_play_filled), g35.f.F(this, R.string._0_resource_name_obfuscated_res_0x7f14270a), S("com.anthropic.claude.tts.PLAY")).build();
            actionBuild.getClass();
        } else {
            actionBuild = new Notification.Action.Builder(Icon.createWithResource(this, R.drawable.cds_icon_pause_filled), g35.f.F(this, R.string._0_resource_name_obfuscated_res_0x7f142709), S("com.anthropic.claude.tts.PAUSE")).build();
            actionBuild.getClass();
        }
        g39.k kVar = g39.k.VOICE_MODE;
        Notification.Builder builder = new Notification.Builder(this, "tts_playback_notification_channel");
        int iX = fn.X(b6Var.JZ);
        String strF = null;
        if (iX != 0) {
            strF = iX != 1 ? g35.f.F(this, R.string._0_resource_name_obfuscated_res_0x7f142707) : g35.f.F(this, R.string._0_resource_name_obfuscated_res_0x7f142708);
        }
        if (strF == null) {
            strF = g35.f.F(this, R.string._0_resource_name_obfuscated_res_0x7f14270b);
        }
        Notification.Builder largeIcon = builder.setContentTitle(strF).setSmallIcon(R.drawable.notification_small_icon).setLargeIcon(B());
        j93.d dVar = j93.d.B;
        Notification.Builder builderAddAction = largeIcon.setColor(k.B7(-10846308545855488L)).setOngoing(true).setContentIntent(N()).setVisibility(1).setOnlyAlertOnce(true).addAction(actionBuild);
        Notification.Action actionBuild2 = new Notification.Action.Builder(Icon.createWithResource(this, R.drawable.cds_icon_stop_filled), g35.f.F(this, R.string._0_resource_name_obfuscated_res_0x7f140315), S("com.anthropic.claude.tts.STOP")).build();
        actionBuild2.getClass();
        Notification notificationBuild = builderAddAction.addAction(actionBuild2).setStyle(new Notification.MediaStyle().setMediaSession(G().getSessionToken()).setShowActionsInCompactView(0, 1)).build();
        notificationBuild.getClass();
        return notificationBuild;
    }

    public final PlaybackState F(b6 b6Var, int i) {
        PlaybackState.Builder builder = new PlaybackState.Builder();
        int iX = fn.X(b6Var.JX);
        int i24 = 3;
        if (iX != 0) {
            i24 = 2;
            if (iX != 1) {
                i24 = 6;
            }
        }
        PlaybackState.Builder actions = builder.setState(i24, -1L, 1.0f).setActions(519L);
        PlaybackState.CustomAction.Builder builder2 = new PlaybackState.CustomAction.Builder("stop", g35.f.F(this, R.string._0_resource_name_obfuscated_res_0x7f140315), R.drawable.cds_icon_stop_filled);
        Bundle bundle = new Bundle();
        bundle.putInt("refused_plays", i);
        PlaybackState playbackStateBuild = actions.addCustomAction(builder2.setExtras(bundle).build()).build();
        playbackStateBuild.getClass();
        return playbackStateBuild;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006c  */
    public final MediaSession G() {
        b6 b6Var;
        MediaSession mediaSession = this.CF;
        if (mediaSession != null) {
            if (!this.CG) {
                mediaSession = null;
            }
            if (mediaSession != null) {
                return mediaSession;
            }
        }
        R();
        MediaSession mediaSession2 = new MediaSession(this, "TTSPlayback");
        mediaSession2.setCallback(new b9(new h6((byte) 12)));
        mediaSession2.setSessionActivity(N());
        mediaSession2.setMetadata(C(1));
        d94.d dVarB = c5.B();
        d94.c cVar = dVarB instanceof d94.c ? (d94.c) dVarB : null;
        if (cVar != null) {
            boolean zBooleanValue = ((Boolean) cVar.B.getValue()).booleanValue();
            h2 h2Var = (h2) cVar.C.getValue();
            if (zBooleanValue) {
                b6Var = new b6(2, 1);
            } else if (h2Var == null) {
                b6Var = new b6(1, 1);
            } else {
                int iOrdinal = h2Var.ordinal();
                if (iOrdinal == 1) {
                    b6Var = new b6(3, 2);
                } else if (iOrdinal == 2) {
                    b6Var = new b6(3, 3);
                } else if (iOrdinal != 3) {
                    b6Var = new b6(1, 1);
                } else {
                    b6Var = new b6(2, 3);
                }
            }
            mediaSession2.setPlaybackState(F(b6Var, ((Number) cVar.D.getValue()).intValue()));
        }
        this.CH = null;
        this.CF = mediaSession2;
        this.CG = true;
        return mediaSession2;
    }

    public final Notification H() {
        g39.k kVar = g39.k.VOICE_MODE;
        q qVar = new q(this, "tts_playback_notification_channel");
        qVar.G = q.H(g35.f.F(this, R.string._0_resource_name_obfuscated_res_0x7f14270b));
        qVar.BF.icon = R.drawable.notification_small_icon;
        j93.d dVar = j93.d.B;
        qVar.B4 = k.B7(-10846308545855488L);
        qVar.S(2, true);
        qVar.S(16, false);
        qVar.J = N();
        qVar.B(0, g35.f.F(this, R.string._0_resource_name_obfuscated_res_0x7f140315), S("com.anthropic.claude.tts.STOP"));
        qVar.M = -1;
        qVar.BG = true;
        Notification notificationF = qVar.F();
        notificationF.getClass();
        return notificationF;
    }

    public final void K() {
        if (this.CL != null) {
            return;
        }
        f fVarD = p90.b9.D(jk.C9(p90.b9.J(), ((j) ss.H(j.class, null)).D()));
        this.CL = fVarD;
        p90.b9.BF(fVarD, null, 0, new fr((ln) ss.H(ln.class, null), this, (byte) 20), 3);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    public final Notification L() {
        b6 b6Var;
        d94.d dVarB = c5.B();
        if (dVarB == null || !(dVarB instanceof d94.c)) {
            return H();
        }
        d94.c cVar = (d94.c) dVarB;
        boolean zBooleanValue = ((Boolean) cVar.B.getValue()).booleanValue();
        h2 h2Var = (h2) cVar.C.getValue();
        if (zBooleanValue) {
            b6Var = new b6(2, 1);
        } else if (h2Var == null) {
            b6Var = new b6(1, 1);
        } else {
            int iOrdinal = h2Var.ordinal();
            if (iOrdinal == 1) {
                b6Var = new b6(3, 2);
            } else if (iOrdinal == 2) {
                b6Var = new b6(3, 3);
            } else if (iOrdinal != 3) {
                b6Var = new b6(1, 1);
            } else {
                b6Var = new b6(2, 3);
            }
        }
        return D(b6Var);
    }

    public final void M(b4 b4Var, int i) {
        d94.d dVarB = c5.B();
        if (dVarB != null) {
            dVarB.B(b4Var, b5.SYSTEM_CONTROLS);
            return;
        }
        stopForeground(1);
        this.CJ = false;
        stopSelf(i);
    }

    public final PendingIntent N() {
        g gVarC;
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setComponent(new ComponentName(getPackageName(), "com.anthropic.claude.deeplink.AppOnlyDeepLinkActivity"));
        intent.setFlags(805306368);
        d94.d dVarB = c5.B();
        if (dVarB != null && (gVarC = dVarB.C()) != null) {
            gVarC.invoke(intent);
        }
        PendingIntent activity = PendingIntent.getActivity(this, 501, intent, 201326592);
        activity.getClass();
        return activity;
    }

    public final void P(Notification notification) {
        NotificationManager notificationManager;
        if (this.CJ) {
            try {
                synchronized (CM) {
                    if (c5.B() != null && (notificationManager = (NotificationManager) getSystemService(NotificationManager.class)) != null) {
                        notificationManager.notify(501, notification);
                    }
                }
            } catch (RuntimeException e) {
                g59.b1 b1Var = g59.b1.B;
                z zVar = z.CG;
                Map mapSingletonMap = Collections.singletonMap("category", "tts");
                mapSingletonMap.getClass();
                g59.b1.M(b1Var, e, "TTSPlaybackService: the system refused to update the read-aloud notification.", zVar, mapSingletonMap, null, 48);
            }
        }
    }

    public final RuntimeException Q(String str) {
        try {
            Notification notificationL = L();
            if (Build.VERSION.SDK_INT >= 29) {
                startForeground(501, notificationL, 2);
            } else {
                startForeground(501, notificationL);
            }
            this.CJ = true;
            return null;
        } catch (RuntimeException e) {
            g59.b1.M(g59.b1.B, e, ss.N("TTSPlaybackService: startForeground(mediaPlayback) failed (", str, ")."), z.CG, bk.BC(new p51.k("category", "tts"), new p51.k("phase", str)), p52.v.T("read_aloud_service_refused", str, e.getClass().getSimpleName()), 16);
            return e;
        }
    }

    public final void R() {
        MediaSession mediaSession = this.CF;
        if (mediaSession != null) {
            mediaSession.setActive(false);
        }
        MediaSession mediaSession2 = this.CF;
        if (mediaSession2 != null) {
            mediaSession2.release();
        }
        this.CF = null;
        this.CG = false;
    }

    public final PendingIntent S(String str) {
        PendingIntent service = PendingIntent.getService(this, 502, new Intent(this, (Class<?>) TTSPlaybackService.class).setAction(str), 201326592);
        service.getClass();
        return service;
    }

    public final void T(boolean z) {
        PlaybackState.Builder state = new PlaybackState.Builder().setState(z ? 3 : 2, -1L, 1.0f);
        state.getClass();
        PlaybackState playbackStateBuild = state.setActions(0L).build();
        MediaSession mediaSession = this.CF;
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
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        g39.q.K(this, g39.k.TTS_PLAYBACK);
        this.CK = Q("on_create");
        Boolean bool = Boolean.TRUE;
        d1 d1Var = JX;
        d1Var.getClass();
        d1Var.R(null, bool);
        if (c5.B() instanceof d94.c) {
            K();
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        f fVar = this.CL;
        if (fVar != null) {
            p90.b9.Q(fVar, null);
        }
        ((NotificationManager) getSystemService(NotificationManager.class)).cancel(501);
        R();
        Boolean bool = Boolean.FALSE;
        d1 d1Var = JX;
        d1Var.getClass();
        d1Var.R(null, bool);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*  JADX ERROR: UnsupportedOperationException in pass: SwitchBreakVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$BaseSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:210)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor$IterativeSwitchRegionVisitor.leaveRegion(SwitchBreakVisitor.java:177)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.runSwitchTraverse(SwitchBreakVisitor.java:52)
        	at jadx.core.dex.visitors.regions.SwitchBreakVisitor.visit(SwitchBreakVisitor.java:45)
        */
    @Override // android.app.Service
    public final int onStartCommand(android.content.Intent r13, int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.bell.tts.TTSPlaybackService.onStartCommand(android.content.Intent, int, int):int");
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        ((n) ss.H(n.class, null)).V();
    }
}
