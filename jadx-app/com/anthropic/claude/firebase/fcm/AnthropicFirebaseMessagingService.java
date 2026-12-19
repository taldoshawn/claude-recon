package com.anthropic.claude.firebase.fcm;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.LocaleList;
import android.provider.Settings;
import androidx.core.graphics.drawable.IconCompat;
import c68.b1;
import c70.bg;
import c70.p8;
import c70.sn;
import c70.st;
import c70.sv;
import com.anthropic.claude.core.telemetry.SilentException;
import com.google.firebase.messaging.FirebaseMessagingService;
import d37.kl;
import d38.d6;
import d54.ss;
import d54.v7;
import d98.fq;
import f04.dp;
import f04.f0;
import f16.db4;
import f24.d;
import f34.kj;
import f44.kk;
import f88.g6;
import f92.gt;
import g16.p;
import g37.w;
import g39.b5;
import g39.b7;
import g39.k;
import g39.s;
import g42.bj;
import g42.bl;
import g42.bq;
import g42.br;
import g42.bs;
import g42.bt;
import g42.bx;
import g42.c1;
import g53.q;
import g59.b2;
import g59.z;
import h01.bz;
import h34.j0;
import h40.t;
import h45.b0;
import h45.b4;
import h45.b6;
import h45.bc_;
import h45.x;
import h82.fc;
import i34.c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import k26.b8;
import k32.c7;
import k32.cm;
import k32.cw;
import k32.dc;
import k32.f2;
import o96.r;
import org.chromium.net.R;
import p4.bp;
import p51.h;
import p51.j;
import p52.bk;
import p52.v;
import p69.b;
import p69.g;
import p80.l;
import p80.m;
import p90.b9;
import p90.bd;
import p90.bf;
import p96.f;
import q13.c5;
import q14.n;

/* JADX INFO: loaded from: classes5.dex */
public final class AnthropicFirebaseMessagingService extends FirebaseMessagingService implements p {
    public static final long KM;
    public static final ConcurrentHashMap.KeySetView KN;
    public final h CN = j.C(1, new d(this, 25));
    public final h CP = j.C(1, new d(this, 26));
    public final h JX = j.C(1, new d(this, 27));
    public final h JZ = j.C(1, new d(this, 28));
    public final h K0 = j.C(1, new d(this, 29));
    public final h K1 = j.C(1, new h45.h(this, 0));
    public final h K2 = j.C(1, new h45.h(this, 1));
    public final h K3 = j.C(1, new h45.h(this, 2));
    public final h K4 = j.C(1, new h45.h(this, 3));
    public final h K5 = j.C(1, new d(this, 23));
    public final h K6 = j.C(1, new d(this, 24));
    public final p51.p K7 = j.D(new t(this, (byte) 8));
    public final p51.p K8 = j.D(new t(this, (byte) 9));
    public final p51.p K9 = j.D(new t(this, (byte) 10));
    public final p51.p KB = j.D(new t(this, (byte) 11));
    public final f KC = b9.D(b9.J());
    public final p51.p KD = j.D(new t(this, (byte) 12));
    public final p51.p KF = j.D(new t(this, (byte) 13));
    public final p51.p KG = j.D(new t(this, (byte) 14));
    public final p51.p KH = j.D(new t(this, (byte) 15));
    public final p51.p KJ = j.D(new t(this, (byte) 16));
    public boolean KK = true;
    public r KL;

    static {
        p80.h hVar = p80.j.CG;
        KM = l.W(1, m.SECONDS);
        ConcurrentHashMap.KeySetView keySetViewNewKeySet = ConcurrentHashMap.newKeySet();
        keySetViewNewKeySet.getClass();
        KN = keySetViewNewKeySet;
        ConcurrentHashMap.newKeySet().getClass();
    }

    public static void B3(String str, SecurityException securityException) {
        dp.C8(v.T("push_post_refused", str), z.CG, ss.N("Android refused to post a ", str, " notification"), securityException, false, null, null, 232);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bb A[EDGE_INSN: B:58:0x00bb->B:59:0x00bc BREAK  A[LOOP:0: B:50:0x009e->B:127:?]] */
    /* JADX WARN: Code duplicated, block: B:6:0x0009  */
    /* JADX WARN: Code duplicated, block: B:78:0x0103  */
    public static boolean B4(AnthropicFirebaseMessagingService anthropicFirebaseMessagingService, x xVar, String str, String str2, q qVar, int i) {
        boolean z;
        h45.j jVar;
        boolean z8;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        h45.z zVar;
        List list;
        List list2;
        if ((i & 4) != 0) {
            z = xVar.KG != null;
        }
        if ((i & 8) != 0) {
            str2 = null;
        }
        if ((i & 16) != 0) {
            qVar = null;
        }
        boolean z14 = true;
        if (((g29.d) anthropicFirebaseMessagingService.CN.getValue()).F() && ((jVar = (h45.j) anthropicFirebaseMessagingService.K9.getValue()) == null || !((c66.h) jVar).CK)) {
            if (str != null) {
                z8 = anthropicFirebaseMessagingService.N().D(str);
            }
            if (str2 != null) {
                String strR = ((g56.b9) anthropicFirebaseMessagingService.L()).R();
                z10 = strR != null ? str2.equals(strR) : false;
            }
            if (str != null) {
                z11 = anthropicFirebaseMessagingService.N().C(str);
            }
            String str3 = null;
            if (str != null) {
                c7 c7Var = new c7(str);
                if (!xVar.KV.B39()) {
                    c7Var = null;
                }
                if (c7Var != null) {
                    str3 = c7Var.B;
                }
            }
            if (str3 == null) {
                z12 = false;
                break;
            }
            b7 b7VarN = anthropicFirebaseMessagingService.N();
            synchronized (b7VarN.C) {
                list2 = (List) b7VarN.F.get(new c7(str3));
            }
            if (list2 != null && !list2.isEmpty()) {
                Iterator it = list2.iterator();
                do {
                    if (!it.hasNext()) {
                        z12 = false;
                        break;
                    }
                    z12 = true;
                } while (!((Boolean) ((b) it.next()).invoke()).booleanValue());
            } else {
                z12 = false;
                break;
            }
            Set set = g39.t.B;
            s sVar = xVar.KF;
            g39.r rVar = xVar.KN;
            if (str3 != null) {
                b7 b7VarN2 = anthropicFirebaseMessagingService.N();
                synchronized (b7VarN2.C) {
                    list = (List) b7VarN2.D.get(new c7(str3));
                }
                if (list == null) {
                    z13 = false;
                } else {
                    if (!list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (!((Boolean) ((b) it2.next()).invoke()).booleanValue()) {
                                    z13 = false;
                                }
                            }
                        }
                    }
                    z13 = true;
                }
            } else {
                z13 = false;
            }
            Set set2 = g39.t.B;
            if ((rVar != g39.r.PROJECT_DIGEST || !set2.contains(sVar)) && (rVar != g39.r.OTHER_SESSION_ASKED || !set2.contains(sVar) ? g39.t.D.contains(sVar) || (sVar == s.ROUTINES && (z || rVar == g39.r.DIALOG_PARK)) ? z8 : sVar != s.MARKETING && !g39.t.C.contains(sVar) && (!g39.t.F.contains(sVar) || (z10 && !z11) ? !g39.t.G.contains(sVar) || z8 || qVar == null || (zVar = (h45.z) anthropicFirebaseMessagingService.K8.getValue()) == null || !zVar.B(qVar) : z8) : (z8 && !z13) || z12)) {
                z14 = false;
            }
            if (!z14) {
                anthropicFirebaseMessagingService.B1("FCM in foreground: not shown", new b2("chat_on_screen", Boolean.valueOf(z8)), new b2("active_account", Boolean.valueOf(z10)), new b2("out_of_sight", Boolean.valueOf(z11)), new b2("request_in_sight", Boolean.valueOf(z12)));
            }
        }
        return z14;
    }

    public static g39.v B7(AnthropicFirebaseMessagingService anthropicFirebaseMessagingService, x xVar, bf bfVar, p80.v vVar, int i) {
        boolean z = true;
        if ((i & 2) != 0 && xVar.KG == null && xVar.KH == null) {
            z = false;
        }
        if ((i & 4) != 0) {
            bfVar = anthropicFirebaseMessagingService.B8("ChatCompletionMessagesPreferences.notificationStacks", "the notification joins no stack, as with the flag off", new h45.f(anthropicFirebaseMessagingService, (byte) 0));
        }
        if ((i & 8) != 0) {
            vVar = new p80.v(p80.v.L(p80.s.C(), KM));
        }
        if (!(bfVar != null ? p70.q.H(G(bfVar, vVar, "ChatCompletionMessagesPreferences.notificationStacks", "the notification joins no stack, as with the flag off"), Boolean.TRUE) : false)) {
            return null;
        }
        s sVar = xVar.KF;
        if (sVar != s.ARTIFACT_ACCESS_REQUEST) {
            Set set = g39.t.B;
            g39.r rVar = xVar.KN;
            if (!g39.t.D.contains(sVar) && (sVar != s.ROUTINES || (!z && rVar != g39.r.DIALOG_PARK))) {
                return g39.v.UPDATES;
            }
        }
        return g39.v.WAITING;
    }

    public static void B9(String str, String str2) {
        Object lVar;
        if (str == null || p79.x.D1(str) || str2 == null || p79.x.D1(str2)) {
            return;
        }
        try {
            b0 b0Var = (b0) p.J().J().J(b0.class, null);
            lVar = null;
            if (b0Var != null) {
                c cVar = (c) b0Var;
                if (cVar.B.BB(str, str2)) {
                    f89.t.X(cVar.C, str);
                }
                lVar = p51.b2.B;
            }
        } catch (Throwable th) {
            lVar = new p51.l(th);
        }
        Throwable thB = p51.m.B(lVar);
        if (thB != null) {
            SilentException.B(new SilentException("PostedPushListener could not be built or threw in the FCM service; the notification was posted: ".concat(i3.b.B4(thB))), z.CG, null, 6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003c  */
    public static g41.h BB(AnthropicFirebaseMessagingService anthropicFirebaseMessagingService, i91.c cVar, String str, String str2, k kVar, String str3, s sVar, g41.k kVar2, boolean z, boolean z8, boolean z10, String str4, String str5, g39.v vVar, boolean z11, int i) {
        boolean z12;
        if ((i & 32) != 0) {
            kVar2 = null;
        }
        if ((i & 64) != 0) {
            z = true;
        }
        if ((i & 256) != 0) {
            z10 = false;
        }
        if ((i & 512) != 0) {
            str4 = null;
        }
        if ((i & 1024) != 0) {
            str5 = null;
        }
        String str6 = cVar.D;
        String str7 = cVar.B;
        String str8 = cVar.C;
        Boolean bool = cVar.H;
        Boolean bool2 = Boolean.TRUE;
        boolean zH = p70.q.H(bool, bool2);
        if (p70.q.H(cVar.H, bool2)) {
            z12 = z8;
        }
        boolean zH2 = false;
        if (vVar == null) {
            bf bfVarB8 = anthropicFirebaseMessagingService.B8("ChatCompletionMessagesPreferences.chatRowsStayAfterStackTap", "the chat's notification auto-cancels, as with the flag off", new h45.f(anthropicFirebaseMessagingService, (byte) 1));
            if (bfVarB8 != null) {
                zH2 = p70.q.H(G(bfVarB8, new p80.v(p80.v.L(p80.s.C(), KM)), "ChatCompletionMessagesPreferences.chatRowsStayAfterStackTap", "the chat's notification auto-cancels, as with the flag off"), bool2);
            }
        } else if (vVar == g39.v.WAITING) {
            zH2 = true;
        }
        return new g41.h(str6, str7, str8, str, str2, kVar, str3, sVar, kVar2, z, zH, z12, z10, str4, zH2, vVar, z11, null, (g41.j) p.J().J().J(g41.j.class, null), str5, 131072);
    }

    public static g59.m BC(int i) {
        if (i != 1) {
            return i != 2 ? new g59.m("unknown") : new g59.m("normal");
        }
        return new g59.m("high");
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00da  */
    public static void BD(AnthropicFirebaseMessagingService anthropicFirebaseMessagingService, String str, String str2, s sVar, k kVar, String str3, String str4, String str5, String str6, int i) {
        int i24;
        Uri uri;
        String str7 = (i & 16) != 0 ? null : str3;
        String str8 = (i & 32) != 0 ? null : str4;
        String str9 = (i & 64) != 0 ? null : str5;
        String str10 = (i & 128) != 0 ? null : str6;
        NotificationChannel notificationChannelB2 = anthropicFirebaseMessagingService.B2(kVar);
        int iW = anthropicFirebaseMessagingService.W(notificationChannelB2);
        b1 b1VarK = anthropicFirebaseMessagingService.K();
        if (b1VarK != null) {
            String str11 = (str2 == null || str2.length() <= 0) ? null : str2;
            String str12 = sVar.CF;
            String str13 = (str7 == null || str7.length() <= 0) ? null : str7;
            String str14 = (str8 == null || str8.length() <= 0) ? null : str8;
            if (notificationChannelB2 == null) {
                i24 = 0;
            } else {
                if (iW != 0) {
                    notificationChannelB2 = null;
                }
                if (notificationChannelB2 == null) {
                    i24 = 0;
                } else if (notificationChannelB2.getImportance() >= 3 && notificationChannelB2.getSound() != null && !p70.q.H(notificationChannelB2.getSound(), Uri.EMPTY)) {
                    if (!p70.q.H(notificationChannelB2.getSound(), Settings.System.DEFAULT_NOTIFICATION_URI)) {
                        Uri sound = notificationChannelB2.getSound();
                        p61.c cVar = k.K7;
                        if (!cVar.isEmpty()) {
                            Iterator it = cVar.iterator();
                            do {
                                if (!it.hasNext()) {
                                    i24 = 4;
                                    break;
                                }
                                k kVar2 = (k) it.next();
                                uri = Uri.parse("android.resource://" + anthropicFirebaseMessagingService.getPackageName() + "/raw/" + kVar2.CJ);
                                uri.getClass();
                                i24 = 3;
                            } while (!uri.equals(sound));
                        } else {
                            i24 = 4;
                            break;
                        }
                    } else {
                        i24 = 2;
                    }
                } else {
                    i24 = 5;
                }
            }
            c68.m.H(b1VarK, new sv(str, str11, str12, str13, str14, str9, str10, iW, i24, kVar.F() ? Boolean.TRUE : null, 768));
        }
    }

    public static Object G(bd bdVar, p80.t tVar, String str, String str2) {
        Object obj;
        z zVar = z.CG;
        try {
            p51.m mVar = (p51.m) b9.BM(p58.l.CF, new kj((Object) bdVar, p80.j.B9(tVar.B()), (byte) 1));
            if (mVar == null && KN.add(str)) {
                SilentException.B(new SilentException(str + " did not answer within " + p80.j.B7(KM) + " in the FCM service; " + str2), z.CF, v.T("fcm_lookup_slow", str), 2);
            }
            if (mVar == null) {
                obj = null;
            } else {
                obj = mVar.CF;
                Throwable thB = p51.m.B(obj);
                if (thB != null) {
                    SilentException.B(new SilentException(str + " threw in the FCM service; " + str2 + ": " + i3.b.B4(thB)), zVar, null, 6);
                    obj = null;
                }
            }
            bdVar.J(null);
            return obj;
        } catch (Throwable th) {
            try {
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                if (!(th instanceof CancellationException)) {
                    SilentException.B(new SilentException(str + "'s answer could not be awaited in the FCM service; " + str2 + ": " + i3.b.B4(th)), zVar, null, 6);
                }
                return null;
            } finally {
                bdVar.J(null);
            }
        }
    }

    public static k M(x xVar) {
        Object next;
        k kVar;
        String str = xVar.K1;
        p52.d dVar = new p52.d(k.K7, (byte) 0);
        do {
            if (!dVar.hasNext()) {
                next = null;
                break;
            }
            next = dVar.next();
            kVar = (k) next;
            if (p70.q.H(str, kVar.CF)) {
                break;
            }
        } while (!p70.q.H(str, kVar.B()));
        k kVar2 = (k) next;
        return kVar2 == null ? b5.M(xVar.KF) : kVar2;
    }

    public static q X(String str, String str2) {
        if (p79.x.D1(str) || p79.x.D1(str2)) {
            return null;
        }
        return new q(str, str2);
    }

    public final boolean B0() {
        bf bfVarB8 = B8("PlayServicesStatusProvider", "the artifact-sharing card's tap is treated as a link from outside the app", new kl(this));
        return (bfVarB8 != null ? (bg) G(bfVarB8, new p80.v(p80.v.L(p80.s.C(), KM)), "PlayServicesStatusProvider", "the artifact-sharing card's tap is treated as a link from outside the app") : null) == bg.AVAILABLE;
    }

    public final void B1(String str, b2... b2VarArr) {
        if (this.KK) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.C(str, (b2[]) Arrays.copyOf(b2VarArr, b2VarArr.length), "Log");
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    public final NotificationChannel B2(k kVar) {
        String id;
        bp bpVar = new bp(this);
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        if (notificationManager == null) {
            id = kVar.CF;
        } else {
            NotificationChannel notificationChannel = kVar.CH ? null : notificationManager.getNotificationChannel(kVar.B());
            if (notificationChannel == null || (id = notificationChannel.getId()) == null) {
                id = kVar.CF;
            }
        }
        return bpVar.B.getNotificationChannel(id);
    }

    public final void B5(x xVar) {
        i98.b bVarB4;
        Object obj;
        Object obj2;
        h45.m mVarB2;
        r rVar = this.KL;
        if (rVar != null) {
            h45.j jVar = (h45.j) this.K9.getValue();
            Boolean bool = null;
            if (jVar == null || !((c66.h) jVar).CK || xVar.K4 != null) {
                rVar = null;
            }
            if (rVar == null || (bVarB4 = rVar.B4()) == null) {
                return;
            }
            i91.l lVar = xVar.K2;
            i91.c cVarBN = lVar != null ? h02.c.BN(lVar) : null;
            i91.l lVar2 = xVar.K2;
            i91.d dVar = (lVar2 == null || (mVarB2 = h02.c.B2(lVar2)) == null) ? null : mVarB2.B;
            ArrayList arrayList = (ArrayList) p52.t.C0(new String[]{cVarBN != null ? cVarBN.B : null, dVar != null ? dVar.B : null, xVar.KC});
            int size = arrayList.size();
            int i = 0;
            int i24 = 0;
            do {
                if (i24 >= size) {
                    obj = null;
                    break;
                } else {
                    obj = arrayList.get(i24);
                    i24++;
                }
            } while (((String) obj).length() <= 0);
            String str = (String) obj;
            ArrayList arrayList2 = (ArrayList) p52.t.C0(new String[]{cVarBN != null ? cVarBN.C : null, dVar != null ? dVar.C : null, xVar.KD});
            int size2 = arrayList2.size();
            do {
                if (i >= size2) {
                    obj2 = null;
                    break;
                } else {
                    obj2 = arrayList2.get(i);
                    i++;
                }
            } while (((String) obj2).length() <= 0);
            String str2 = (String) obj2;
            if (T(str) || V(str)) {
                return;
            }
            if (cVarBN != null) {
                String str3 = cVarBN.D;
                cm cmVar = cm.B;
                if (!cm.C(str3)) {
                    str3 = null;
                }
                if (str3 == null) {
                    str3 = null;
                }
                if (str3 == null) {
                    return;
                }
            }
            Bundle bundle = rVar.CF;
            String string = bundle.getString("google.message_id");
            if (string == null) {
                string = bundle.getString("message_id");
            }
            if (string == null) {
                string = "";
            }
            String str4 = str != null ? str : null;
            String str5 = str2 != null ? str2 : null;
            String str6 = bVarB4.B;
            String str7 = str6 == null ? "" : str6;
            String str8 = bVarB4.C;
            String str9 = str8 == null ? "" : str8;
            k kVarM = M(xVar);
            String str10 = bVarB4.D;
            try {
                Boolean boolValueOf = Boolean.valueOf(f0.D5(this, new v7(str4, (Serializable) str5, str7, str9, (Object) kVarM, (Object) (str10 == null ? string : str10), (Object) bk.BL(rVar.S(), new p51.k("google.message_id", string)), (byte) 11), B6(str)));
                B9(str, str2);
                bool = boolValueOf;
            } catch (SecurityException e) {
                B3("session", e);
            }
            B1("FCM: a push Firebase passed to the app while it is covered", new b2("shown", bool));
        }
    }

    public final kk B6(String str) {
        Object lVar;
        g33.m mVar = (g33.m) ss.H(g33.m.class, null);
        LinkedHashSet linkedHashSetW = ((g56.b9) L()).W();
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSetW) {
            String str2 = ((k32.c) obj).B;
            if (str == null || str.length() == 0 || p70.q.H(str2, str)) {
                if (f08.b.C1(L(), str2) != null) {
                    try {
                        g16.b2 b2VarB7 = ((g53.m) this.JZ.getValue()).B7(str2);
                        lVar = null;
                        if (b2VarB7 != null) {
                            lVar = ((i17.p) ((g37.v) b2VarB7.G(g37.v.class, null))).R();
                        }
                    } catch (Throwable th) {
                        lVar = new p51.l(th);
                    }
                    Throwable thB = p51.m.B(lVar);
                    if (thB != null) {
                        SilentException.B(new SilentException("FCM: could not read the saved session of an account whose sign-out was cut off, so its push may show: ".concat(i3.b.B4(thB))), z.CG, null, 6);
                    }
                    if (lVar instanceof p51.l) {
                        lVar = null;
                    }
                    if (p70.q.H((g37.b0) lVar, w.CH)) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        return new kk((Object) this, (Object) mVar, (Object) arrayList, (Object) str, (byte) 20);
    }

    public final bf B8(String str, String str2, g gVar) {
        try {
            return b9.M(this.KC, ((g12.j) p.J().J().G(g12.j.class, null)).C(), 0, new e54.bf(gVar, (byte) 3), 2);
        } catch (Throwable th) {
            SilentException.B(new SilentException(fq.B5(str, " could not be asked in the FCM service; ", str2, ": ", i3.b.B4(th))), z.CG, null, 6);
            return null;
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void C(Intent intent) {
        Object next;
        k kVar;
        String strQ = g28.c.Q(intent, "gcm.n.android_channel_id");
        if (strQ == null) {
            strQ = g28.c.Q(intent, "gcm.notification.android_channel_id");
        }
        p52.d dVar = new p52.d(k.K7, (byte) 0);
        do {
            if (!dVar.hasNext()) {
                next = null;
                break;
            }
            next = dVar.next();
            kVar = (k) next;
            if (p70.q.H(strQ, kVar.CF)) {
                break;
            }
        } while (!p70.q.H(strQ, kVar.B()));
        k kVar2 = (k) next;
        if (kVar2 != null) {
            intent.putExtra("gcm.n.android_channel_id", g39.q.Q(this, H(Boolean.parseBoolean(g28.c.Q(intent, "needs_you")), kVar2)));
        }
        super.C(intent);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x020f  */
    /* JADX WARN: Code duplicated, block: B:215:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:253:0x046e  */
    /* JADX WARN: Code duplicated, block: B:290:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:328:0x0576  */
    /* JADX WARN: Code duplicated, block: B:351:0x05df  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:399:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:46:0x0105  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v125, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r5v13, types: [int] */
    /* JADX WARN: Type inference failed for: r5v14, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object[], java.lang.String[]] */
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void D(r rVar) {
        Uri uri;
        Object next;
        Object lVar;
        boolean z;
        int i;
        String str;
        String str2;
        g42.g gVar;
        Long lC9;
        db4 db4Var;
        String str3;
        String str4;
        c1 c1Var;
        bc_ bc_Var;
        i91.j jVar;
        b4 b4Var;
        Boolean bool;
        Object lVar2;
        String str5;
        String str6;
        b1 b1VarK;
        String str7;
        String str8;
        String str9;
        Long lC10;
        String str10;
        br brVarB1;
        b1 b1VarK2;
        String str11;
        g42.z zVar;
        String str12;
        String str13;
        Object lVar3;
        Long l;
        String str14;
        String str15;
        LinkedHashSet linkedHashSetP;
        bf bfVarB8;
        this.KL = rVar;
        String str16 = (String) rVar.S().get("notification_feature_category");
        if (str16 == null) {
            str16 = "";
        }
        ?? r6 = 0;
        z = false;
        z = false;
        boolean z8 = false;
        p52.d dVar = new p52.d(s.K5, (byte) 0);
        do {
            uri = null;
            brVarB1 = null;
            zVar = null;
            bool = null;
            uri = null;
            if (!dVar.hasNext()) {
                next = null;
                break;
            }
            next = dVar.next();
        } while (!((s) next).CF.equals(str16));
        s sVar = (s) next;
        b1 b1Var = (b1) this.CP.getValue();
        HashMap mapS = rVar.S();
        try {
            q09.d dVarSerializer = q14.b4.Companion.serializer();
            String str17 = (String) mapS.get("payload");
            if (str17 == null) {
                str17 = "";
            }
            lVar = q14.p.J(q14.p.Q((n) bk.B9(q14.p.P((n) bk.B9((Map) c21.g.B(dVarSerializer, str17), "request")), "organization_uuid")));
        } catch (Throwable th) {
            lVar = new p51.l(th);
        }
        boolean z10 = lVar instanceof p51.l;
        Object obj = lVar;
        if (z10) {
            obj = null;
        }
        ArrayList arrayList = (ArrayList) p52.t.C0(new String[]{mapS.get("organization_uuid"), mapS.get("ccr_organization_id"), (String) obj});
        if (arrayList.isEmpty()) {
            z = true;
            break;
        }
        int size = arrayList.size();
        int i24 = 0;
        while (true) {
            if (i24 >= size) {
                z = true;
                break;
            }
            Object obj2 = arrayList.get(i24);
            i24++;
            String str18 = (String) obj2;
            if (!p79.x.D1(str18) && b1Var.F(str18)) {
                z = false;
                break;
            }
        }
        this.KK = z;
        Bundle bundle = rVar.CF;
        String string = bundle.getString("google.delivered_priority");
        if (string != null) {
            if ("high".equals(string)) {
                i = 1;
            } else if ("normal".equals(string)) {
                i = 2;
            } else {
                i = 0;
            }
        } else if ("1".equals(bundle.getString("google.priority_reduced"))) {
            i = 2;
        } else {
            string = bundle.getString("google.priority");
            if ("high".equals(string)) {
                i = 1;
            } else if ("normal".equals(string)) {
                i = 2;
            } else {
                i = 0;
            }
        }
        b2 b2VarBC = g04.b.BC("priority", BC(i));
        Bundle bundle2 = rVar.CF;
        String string2 = bundle2.getString("google.original_priority");
        if (string2 == null) {
            string2 = bundle2.getString("google.priority");
        }
        b2 b2VarBC2 = g04.b.BC("original_priority", BC("high".equals(string2) ? 1 : "normal".equals(string2) ? 2 : 0));
        String str19 = sVar != null ? sVar.CF : null;
        g59.m mVar = str19 != null ? new g59.m(str19) : null;
        if (mVar == null) {
            mVar = new g59.m("other");
        }
        B1("FCM received", b2VarBC, b2VarBC2, g04.b.BC("feature_category", mVar));
        HashMap mapS2 = rVar.S();
        byte b = 10;
        if (!mapS2.containsKey("itbl") && !p70.q.H(mapS2.get("notification_feature_category"), "marketing") && (str14 = (String) mapS2.get("release_token")) != null) {
            int length = str14.length();
            if (1 > length || length >= 129) {
                str14 = null;
                break;
            }
            for (int i39 = 0; i39 < str14.length(); i39++) {
                char cCharAt = str14.charAt(i39);
                if ('!' > cCharAt || cCharAt >= 127) {
                    str14 = null;
                    break;
                }
            }
            if (str14 != null && (str15 = (String) mapS2.get("account_uuid")) != null) {
                if (str15.length() <= 0) {
                    str15 = null;
                }
                if (str15 != null && (linkedHashSetP = ((g56.b9) L()).P()) != null && !z7.d.B6(linkedHashSetP, str15) && (bfVarB8 = B8("ReleaseTokens", "the release token of an account that left may not be saved until its next push", new f65.l((Object) this, (Object) str15, (Object) str14, b))) != null) {
                }
            }
        }
        HashMap mapS3 = rVar.S();
        Object obj3 = mapS3.get("notif_clear");
        Set set = g39.r.CG;
        if (!p70.q.H(obj3, "other_session_asked") || !p70.q.H(mapS3.get("notification_feature_category"), "bogosort") || mapS3.containsKey("itbl") || mapS3.containsKey("title") || mapS3.containsKey("body") || (str = (String) mapS3.get("account_uuid")) == null) {
            gVar = null;
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null || (str2 = (String) mapS3.get("ccr_notif_group_id")) == null) {
                gVar = null;
            } else {
                if (str2.length() <= 0) {
                    str2 = null;
                }
                if (str2 == null) {
                    gVar = null;
                } else {
                    String str20 = (String) mapS3.get("notif_created_ms");
                    if (str20 == null || (lC9 = p79.b5.C9(str20, 10)) == null || lC9.longValue() <= 0) {
                        lC9 = null;
                    }
                    if (lC9 != null) {
                        gVar = new g42.g(str, str2, lC9.longValue());
                    } else {
                        gVar = null;
                    }
                }
            }
        }
        if (gVar != null) {
            long jB5 = rVar.B5();
            Long lValueOf = jB5 > 0 ? Long.valueOf(jB5) : null;
            long j = gVar.D;
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                if (jLongValue <= j) {
                    j = jLongValue;
                }
            }
            HashMap map = bj.B;
            String str21 = gVar.B;
            String str22 = gVar.C;
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                int iL = bj.L(str21, str22, ":other-session-asked");
                SharedPreferences sharedPreferences = getSharedPreferences("other_session_asked_withdrawn_up_to", 0);
                if (j > sharedPreferences.getLong(String.valueOf(iL), 0L)) {
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    editorEdit.getClass();
                    editorEdit.putLong(String.valueOf(iL), j);
                    editorEdit.commit();
                }
                HashMap map2 = bj.B;
                synchronized (map2) {
                    g42.f fVarM = bj.M(notificationManager, iL, str21);
                    if (fVarM != null) {
                        if (fVarM.B39() && (l = fVarM.C) != null && l.longValue() <= j) {
                            notificationManager.cancel(iL);
                            map2.remove(Integer.valueOf(iL));
                            z8 = true;
                        }
                    }
                }
            }
            B1("FCM: a withdrawal of other_session_asked", new b2("removed", Boolean.valueOf(z8)));
            return;
        }
        HashMap mapS4 = rVar.S();
        if (!p70.q.H(mapS4.get("notif_clear"), "targets") || !p70.q.H(mapS4.get("notification_feature_category"), "notification_clear") || mapS4.containsKey("itbl") || (str12 = (String) mapS4.get("account_uuid")) == null) {
            db4Var = null;
        } else {
            if (str12.length() <= 0) {
                str12 = null;
            }
            if (str12 == null || (str13 = (String) mapS4.get("organization_uuid")) == null) {
                db4Var = null;
            } else {
                if (str13.length() <= 0) {
                    str13 = null;
                }
                if (str13 == null) {
                    db4Var = null;
                } else {
                    try {
                        q14.w wVar = bq.B;
                        String str23 = (String) mapS4.get("notif_clear_targets");
                        if (str23 == null) {
                            str23 = "";
                        }
                        b64.q qVar = wVar.C;
                        lVar3 = (Set) wVar.B(new q13.g(c5.B, (byte) 1), str23);
                    } catch (Throwable th2) {
                        lVar3 = new p51.l(th2);
                    }
                    if (p51.m.B(lVar3) == null) {
                        db4Var = new db4(str12, str13, (Set) lVar3);
                    } else {
                        g59.b1 b1Var2 = g59.b1.B;
                        g59.b1.K(z.CG, "NotificationClear: could not read the list of notifications to remove, so none were removed", new b2[0], null, null, 56);
                        db4Var = null;
                    }
                }
            }
        }
        if (db4Var != null) {
            String str24 = (String) db4Var.CF;
            if (T(str24) || V(str24)) {
                return;
            }
            try {
                HashMap map3 = bj.B;
                Object obj4 = g42.bd.B;
                zVar = (g42.z) g42.bd.B8(new gt(this, db4Var, (byte) 17));
            } catch (SecurityException e) {
                B3("project_summary", e);
            }
            if (zVar == null) {
                return;
            }
            b1 b1VarK3 = K();
            if (b1VarK3 != null) {
                c68.m.H(b1VarK3, new st((String) db4Var.CG, str24, zVar.B, r6));
            }
            ?? r2 = zVar.C;
            int size2 = r2.size();
            while (r6 < size2) {
                Object obj5 = r2.get(r6);
                r6++;
                br brVar = (br) obj5;
                b1 b1VarK4 = K();
                if (b1VarK4 != null) {
                    j82.g.BW(b1VarK4, brVar.B, brVar.C);
                }
            }
            return;
        }
        HashMap mapS5 = rVar.S();
        if (p70.q.H(mapS5.get("notif_clear"), "project_message_deleted") && f07.x.FB(mapS5) && (str11 = (String) mapS5.get("ccr_notif_message_id")) != null) {
            cm cmVar = cm.B;
            String strF = cm.F(str11, "cmsg");
            if (strF == null) {
                strF = null;
            }
            dc dcVar = strF != null ? new dc(strF) : null;
            if (dcVar != null) {
                str3 = dcVar.B;
            } else {
                str3 = null;
            }
        } else {
            str3 = null;
        }
        if (str3 != null) {
            String str25 = (String) rVar.S().get("account_uuid");
            if (str25 == null || str25.length() == 0 || T(str25) || V(str25)) {
                return;
            }
            try {
                Object obj6 = g42.bd.B;
                brVarB1 = g42.bd.B1(this, str3);
            } catch (SecurityException e14) {
                B3("session", e14);
            }
            if (brVarB1 == null || (b1VarK2 = K()) == null) {
                return;
            }
            j82.g.BW(b1VarK2, brVarB1.B, brVarB1.C);
            return;
        }
        HashMap mapS6 = rVar.S();
        if (p70.q.H(mapS6.get("notif_clear"), "project_deleted") && f07.x.FB(mapS6) && (str10 = (String) mapS6.get("ccr_notif_project_id")) != null) {
            cm cmVar2 = cm.B;
            String strF2 = cm.F(str10, "chan");
            if (strF2 == null) {
                strF2 = null;
            }
            f2 f2Var = strF2 != null ? new f2(strF2) : null;
            if (f2Var != null) {
                str4 = f2Var.B;
            } else {
                str4 = null;
            }
        } else {
            str4 = null;
        }
        if (str4 != null) {
            String str26 = (String) rVar.S().get("account_uuid");
            if (str26 == null) {
                return;
            }
            HashMap map4 = bj.B;
            bj.D(this, str26, str4);
            return;
        }
        HashMap mapS7 = rVar.S();
        if (p70.q.H(mapS7.get("ccr_notif_unread_count"), "0") && f07.x.FB(mapS7) && (str7 = (String) mapS7.get("account_uuid")) != null) {
            if (str7.length() <= 0) {
                str7 = null;
            }
            if (str7 == null || (str8 = (String) mapS7.get("ccr_notif_unread_count_group_id")) == null) {
                c1Var = null;
            } else {
                if (str8.length() <= 0) {
                    str8 = null;
                }
                if (str8 == null || (str9 = (String) mapS7.get("ccr_notif_unread_count_as_of")) == null || (lC10 = p79.b5.C9(str9, 10)) == null) {
                    c1Var = null;
                } else {
                    if (lC10.longValue() <= 0) {
                        lC10 = null;
                    }
                    if (lC10 != null) {
                        c1Var = new c1(str7, str8, lC10.longValue());
                    } else {
                        c1Var = null;
                    }
                }
            }
        } else {
            c1Var = null;
        }
        if (c1Var != null) {
            long jB6 = rVar.B5();
            Long lValueOf2 = jB6 > 0 ? Long.valueOf(jB6) : null;
            long j30 = c1Var.D;
            if (lValueOf2 != null) {
                long jLongValue2 = lValueOf2.longValue();
                if (jLongValue2 <= j30) {
                    j30 = jLongValue2;
                }
            }
            long j60 = j30;
            HashMap map5 = bj.B;
            String str27 = c1Var.B;
            String str28 = c1Var.C;
            Object obj7 = g42.bd.B;
            br brVar2 = (br) g42.bd.B8(new d6((Object) this, (Serializable) str27, (Object) str28, j60, (byte) 3));
            if (brVar2 == null || (b1VarK = K()) == null) {
                return;
            }
            j82.g.BW(b1VarK, brVar2.B, brVar2.C);
            return;
        }
        HashMap mapS8 = rVar.S();
        if (!p70.q.H(mapS8.get("notification_feature_category"), "orbit_widget_refresh") || mapS8.containsKey("itbl") || (str5 = (String) mapS8.get("account_uuid")) == null || (str6 = (String) mapS8.get("organization_uuid")) == null) {
            bc_Var = null;
        } else {
            String str29 = (String) mapS8.get("artifact_id");
            if (str29 != null) {
                if (!cw.B.H(str29)) {
                    str29 = null;
                }
                if (str29 == null) {
                    bc_Var = null;
                }
            } else {
                str29 = null;
            }
            bc_Var = new bc_(str5, str6, str29, p70.q.H(mapS8.get("kind"), "widget_data"));
        }
        if (bc_Var != null) {
            if (B0()) {
                try {
                    h45.bd bdVar = (h45.bd) p.J().J().J(h45.bd.class, null);
                    if (bdVar != null) {
                        ((fc) bdVar).D(bc_Var);
                        lVar2 = p51.b2.B;
                    } else {
                        lVar2 = null;
                    }
                } catch (Throwable th3) {
                    lVar2 = new p51.l(th3);
                }
                Throwable thB = p51.m.B(lVar2);
                if (thB != null) {
                    SilentException.B(new SilentException("WidgetPushListener could not be built or threw in the FCM service: ".concat(i3.b.B4(thB))), z.CG, null, 6);
                    return;
                }
                return;
            }
            return;
        }
        x xVarBR = h02.c.BR(rVar.S(), new h45.c(rVar, (byte) 2), new h45.c(rVar, (byte) 0), new h45.c(rVar, (byte) 1), rVar.B5(), new h45.d(this, (byte) 0), new h45.d(this, (byte) 1));
        if (xVarBR == null) {
            B1("FCM: push has an unknown category or lacks its title or body, dropping", new b2[0]);
            return;
        }
        if (this.K7.getValue() != null) {
            o80.k.T();
            return;
        }
        i91.l lVar4 = xVarBR.K2;
        if (lVar4 != null) {
            String str30 = lVar4.C;
            c21.b bVar = i91.b.J;
            if (p70.q.H(str30, bVar.C)) {
                i91.k kVar = (i91.k) h02.c.B4(lVar4, bVar, g51.p.B(i91.k.class));
                if (kVar != null) {
                    b4Var = new b4(1, kVar.B, kVar.C, kVar.D);
                } else {
                    b4Var = null;
                }
            } else {
                c21.b bVar2 = i91.b.H;
                if (!p70.q.H(str30, bVar2.C) || (jVar = (i91.j) h02.c.B4(lVar4, bVar2, g51.p.B(i91.j.class))) == null) {
                    b4Var = null;
                } else {
                    b4Var = new b4(2, jVar.B, jVar.C, jVar.D);
                }
            }
            if (b4Var != null) {
                z zVar2 = z.CG;
                String str31 = b4Var.JZ;
                int i100 = b4Var.JX;
                String str32 = b4Var.K0;
                boolean zT = T(str31);
                b1 b1VarK5 = K();
                if (b1VarK5 != null) {
                    c68.m.H(b1VarK5, new sn(b4Var.K0, b4Var.JZ, null, xVarBR.KF.CF, Boolean.valueOf(zT), (byte) 0));
                }
                if (zT || V(str31)) {
                    return;
                }
                if (p79.x.D1(str32)) {
                    SilentException.B(new SilentException(g6.D(i100).concat(" push carried no organization; not posted")), zVar2, null, 6);
                    return;
                }
                String str33 = b4Var.K1;
                cm cmVar3 = cm.B;
                String strF3 = cm.F(str33, "trig");
                String str34 = strF3 != null ? strF3 : null;
                if (str34 == null) {
                    SilentException.B(new SilentException(g6.D(i100).concat(" push carried no usable trigger id; not posted")), zVar2, null, 6);
                    return;
                }
                if (B4(this, xVarBR, null, null, null, 28)) {
                    g44.c cVar = new g44.c(b4Var.JX, str34, b4Var.JZ, b4Var.K0, xVarBR.JX, xVarBR.K0, xVarBR.KF, xVarBR.KW, B7(this, xVarBR, null, null, 14));
                    try {
                        k kVar2 = g44.b.B;
                        Boolean boolValueOf = Boolean.valueOf(g44.b.C(this, cVar, B6(str31)));
                        B9(str31, str32);
                        bool = boolValueOf;
                    } catch (SecurityException e97) {
                        B3("scheduled_task", e97);
                    }
                    if (p70.q.H(bool, Boolean.TRUE)) {
                        BD(this, b4Var.K0, b4Var.JZ, xVarBR.KF, g44.b.B, null, null, xVarBR.KW, xVarBR.KP, 48);
                        return;
                    }
                    return;
                }
                return;
            }
        }
        switch (xVarBR.KF.ordinal()) {
            case 0:
            case 1:
                Q(xVarBR);
                return;
            case 2:
            case 3:
            case 4:
            case 5:
                S(xVarBR);
                return;
            case 6:
                if (rVar.S().containsKey("payload") || xVarBR.KC == null) {
                    R(xVarBR);
                    return;
                } else {
                    P(xVarBR, false);
                    return;
                }
            case 7:
                B1("FCM: push names the app's own category tool_approval_send_failure, dropping", new b2[0]);
                return;
            case 8:
                B1("FCM: push names the app's own category ccr_permission_send_failure, dropping", new b2[0]);
                return;
            case 9:
                B1("FCM: push names the app's own category permission_needed, dropping", new b2[0]);
                return;
            case 10:
                b1 b1VarK6 = K();
                if (b1VarK6 != null) {
                    c68.m.H(b1VarK6, new sn("", null, null, xVarBR.KF.CF, null, (byte) 0));
                }
                if (!(xVarBR.JX.length() == 0 && xVarBR.K0.length() == 0) && B4(this, xVarBR, null, null, null, 28)) {
                    String str35 = xVarBR.JX;
                    String str36 = xVarBR.K0;
                    String str37 = xVarBR.K3;
                    String str38 = xVarBR.K4;
                    k kVarM = b5.M(xVarBR.KF);
                    g43.b bVar3 = new g43.b(str35, str36, str37, str38, kVarM);
                    if (str37 != null) {
                        String str39 = g28.n.D(str37) ? str37 : null;
                        if (str39 != null) {
                            uri = Uri.parse(str39);
                        }
                    }
                    NotificationManager notificationManager2 = (NotificationManager) getSystemService(NotificationManager.class);
                    if (notificationManager2 != null) {
                        if (str37 == null) {
                            str37 = str35;
                        }
                        int iHashCode = str37.hashCode();
                        notificationManager2.notify(iHashCode, b5.V(this, iHashCode, kVarM, str35, str36, 0, new f92.fc((Object) uri, (Object) bVar3, (byte) 23), s.MARKETING, null, 256));
                    }
                    BD(this, "", null, xVarBR.KF, kVarM, null, null, null, null, 240);
                    return;
                }
                return;
            default:
                P(xVarBR, true);
                return;
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void F() {
        g59.b1 b1Var = g59.b1.B;
        g59.b1.C("FCM onNewToken", new b2[0], "Log");
        ((h44.t) ((i92.d) this.K0.getValue())).G();
    }

    public final k H(boolean z, k kVar) {
        k kVarD;
        if (z && (kVarD = kVar.D()) != null) {
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            if ((notificationManager != null ? g39.q.P(notificationManager, kVarD) : null) == null) {
                kVarD = null;
            }
            if (kVarD != null) {
                return kVarD;
            }
        }
        return kVar;
    }

    public final b1 K() {
        b1 b1Var = (b1) this.CP.getValue();
        if (this.KK) {
            return b1Var;
        }
        return null;
    }

    public final g56.g L() {
        return (g56.g) this.K2.getValue();
    }

    public final b7 N() {
        return (b7) this.K4.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:76:0x013d  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void P(x xVar, boolean z) {
        String str;
        boolean z8;
        Boolean boolValueOf;
        s sVar = xVar.KF;
        String str2 = sVar.CF;
        String str3 = xVar.K0;
        String str4 = xVar.JX;
        String str5 = xVar.KC;
        String str6 = xVar.KD;
        boolean zT = T(str5);
        b1 b1VarK = K();
        int i = 0;
        Object[] objArr = 0;
        byte b = 0;
        if (b1VarK != null) {
            c68.m.H(b1VarK, new sn(str6 != null ? str6 : "", str5, objArr == true ? 1 : 0, str2, Boolean.valueOf(zT), b));
        }
        if (((g56.b9) L()).W().isEmpty()) {
            B1("FCM: artifact-sharing push with nobody signed in, not shown", new b2("feature_category", str2));
            return;
        }
        if (zT || V(str5)) {
            return;
        }
        if (p79.x.D1(str4) && p79.x.D1(str3)) {
            B1("FCM: artifact-sharing push has no words, not shown", new b2("feature_category", str2));
            return;
        }
        if (B4(this, xVar, null, null, null, 28)) {
            if (z) {
                g37.j jVar = (g37.j) this.K5.getValue();
                String str7 = xVar.K5;
                String str8 = h45.k.B;
                if (str7 == null || str7.equals("/artifacts")) {
                    str7 = str8;
                } else {
                    if (p79.b5.C5(str7, "/", false) && !p79.b5.C5(str7, "//", false)) {
                        while (true) {
                            if (i >= str7.length()) {
                                b8.B(str7);
                                break;
                            }
                            char cCharAt = str7.charAt(i);
                            if (cCharAt == '\\' || Character.isISOControl(cCharAt)) {
                                str7 = null;
                                break;
                            }
                            i++;
                        }
                    } else {
                        str7 = null;
                        break;
                    }
                    if (str7 == null) {
                        str = null;
                    }
                }
                String strBP = f89.t.BP(f89.t.B5(jVar), str7);
                if (g28.n.D(strBP)) {
                    g65.m mVar = new g65.m(strBP);
                    if (!str7.equals(str8) && !(h55.c.B(strBP) instanceof h55.f)) {
                        mVar = null;
                    }
                    if (mVar != null) {
                        str = mVar.B;
                    } else {
                        str = null;
                    }
                } else {
                    str = null;
                }
            } else {
                str = null;
            }
            if (z && str == null) {
                B1("FCM: artifact-sharing push's tap opens the app only: web_path is not a page the app opens on this site", new b2("feature_category", str2));
            }
            if (p79.x.D1(str4)) {
                str4 = "";
            }
            if (p79.x.D1(str3)) {
                str3 = "";
            }
            Uri uri = str != null ? Uri.parse(str) : null;
            String str9 = xVar.KW;
            if (xVar.K4 == null && str5 != null && !p79.x.D1(str5) && str6 != null && !p79.x.D1(str6)) {
                z8 = B0();
            }
            g40.d dVar = new g40.d(str4, str3, uri, str5, str6, sVar, str9, z8, xVar.K6, xVar.K7, xVar.K8, xVar.K9, xVar.KB, B7(this, xVar, null, null, 14), H(xVar.L2, b5.M(sVar)));
            try {
                HashMap map = g40.c.B;
                try {
                    boolValueOf = Boolean.valueOf(g40.c.C(this, dVar, B6(str5)));
                    B9(str5, str6);
                } catch (SecurityException e) {
                    e = e;
                    B3("artifact_sharing", e);
                    boolValueOf = null;
                }
            } catch (SecurityException e14) {
                e = e14;
            }
            if (boolValueOf != null) {
                if (boolValueOf.booleanValue()) {
                    BD(this, str6 != null ? str6 : "", str5, sVar, dVar.S, null, null, xVar.KW, null, 176);
                } else {
                    B1("FCM: artifact-sharing push not shown: its account is signing out or has signed out, or nobody is signed in", new b2("feature_category", str2));
                }
            }
        }
    }

    public final void Q(x xVar) {
        k kVarM;
        Boolean boolValueOf;
        boolean z;
        s sVar = xVar.KF;
        i91.c cVarZ = Z(xVar);
        if (cVarZ == null) {
            return;
        }
        String str = cVarZ.B;
        if (str.length() <= 0) {
            str = null;
        }
        String str2 = str != null ? str : null;
        String str3 = cVarZ.D;
        byte b = 1;
        if (!B4(this, xVar, str3, str2, X(cVarZ.B, cVarZ.C), 4)) {
            b7 b7VarN = N();
            if (b7VarN.D(str3) || !((Map) b7VarN.B.Q.getValue()).isEmpty()) {
                return;
            }
            try {
                b9.BN(new h45.g(this, b));
                z = !((g29.d) this.CN.getValue()).F();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                z = false;
            }
            if (!z) {
                return;
            }
        }
        String str4 = cVarZ.G;
        String str5 = str4 != null ? str4 : null;
        if (str5 != null) {
            bf bfVarB8 = B8("ChatCompletionMessagesPreferences", "the reply's notification is shown, even if the user already saw the reply in the app", new j0((Object) this, (Object) str5, (byte) 7));
            if (bfVarB8 != null ? p70.q.H(G(bfVarB8, new p80.v(p80.v.L(p80.s.C(), KM)), "ChatCompletionMessagesPreferences", "the reply's notification is shown, even if the user already saw the reply in the app"), Boolean.TRUE) : false) {
                return;
            }
        }
        String strF = (str5 == null || xVar.L5) ? xVar.JX : g35.f.F(this, R.string._0_resource_name_obfuscated_res_0x7f140b15);
        String str6 = xVar.K0;
        if (sVar == s.CODE) {
            kVarM = M(xVar);
        } else {
            kVarM = xVar.L3 ? k.ROUTINES : b5.M(sVar);
        }
        g41.h hVarBB = BB(this, cVarZ, strF, str6, kVarM, sVar == s.RESEARCH ? "ResearchPush" : "Notification", sVar, null, !p70.q.H(cVarZ.H, Boolean.TRUE), xVar.L4, xVar.L1, str5, xVar.KB, B7(this, xVar, null, null, 14), true, 32);
        String str7 = cVarZ.B;
        String str8 = cVarZ.C;
        try {
            boolValueOf = Boolean.valueOf(g41.f.G(this, hVarBB, L(), (g56.d) this.K3.getValue(), B6(cVarZ.B)));
            B9(str7, str8);
        } catch (SecurityException e) {
            B3("chat", e);
            boolValueOf = null;
        }
        if (p70.q.H(boolValueOf, Boolean.TRUE)) {
            BD(this, cVarZ.C, cVarZ.B, sVar, hVarBB.K3, null, cVarZ.D, null, null, 208);
        }
    }

    public final void R(x xVar) {
        Boolean boolValueOf;
        s sVar = xVar.KF;
        i91.c cVarZ = Z(xVar);
        if (cVarZ == null) {
            B5(xVar);
            return;
        }
        if (B4(this, xVar, cVarZ.D, null, null, 24)) {
            g41.h hVarBB = BB(this, cVarZ, xVar.JX, xVar.K0, H(xVar.L2, k.COMPLETION), "ChatPausedPush", sVar, xVar.KX, false, xVar.L4, false, null, null, B7(this, xVar, null, null, 12), ((g56.b9) L()).H(cVarZ.B) == null, 1856);
            String str = cVarZ.B;
            String str2 = cVarZ.C;
            try {
                boolValueOf = Boolean.valueOf(g41.f.G(this, hVarBB, L(), (g56.d) this.K3.getValue(), B6(cVarZ.B)));
                B9(str, str2);
            } catch (SecurityException e) {
                B3("chat", e);
                boolValueOf = null;
            }
            if (p70.q.H(boolValueOf, Boolean.TRUE)) {
                BD(this, cVarZ.C, cVarZ.B, sVar, hVarBB.K3, null, cVarZ.D, null, null, 208);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:145:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:243:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:246:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:262:0x040b  */
    /* JADX WARN: Code duplicated, block: B:265:0x0417 A[LOOP:2: B:263:0x0411->B:265:0x0417, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:268:0x042b  */
    /* JADX WARN: Code duplicated, block: B:269:0x042d  */
    /* JADX WARN: Code duplicated, block: B:271:0x0430  */
    /* JADX WARN: Code duplicated, block: B:273:0x0436  */
    /* JADX WARN: Code duplicated, block: B:275:0x0440  */
    /* JADX WARN: Code duplicated, block: B:276:0x0445  */
    /* JADX WARN: Code duplicated, block: B:279:0x0449  */
    /* JADX WARN: Code duplicated, block: B:282:0x044d  */
    /* JADX WARN: Code duplicated, block: B:286:0x0459  */
    /* JADX WARN: Code duplicated, block: B:289:0x0465  */
    /* JADX WARN: Code duplicated, block: B:310:0x04bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:311:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:312:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:341:0x0471 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x045f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:355:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void S(x xVar) {
        boolean z;
        g53.f fVar;
        k kVar;
        String str;
        bl blVar;
        bs bsVar;
        Iterator it;
        k kVar2;
        k kVar3;
        k kVar4;
        g39.r rVar;
        g42.q qVar;
        g42.v vVar;
        b1 b1VarK;
        String str2;
        String str3;
        int iOrdinal;
        b1 b1VarK2;
        k kVarD;
        NotificationManager notificationManager;
        Object objP;
        String str4;
        Long l;
        Object next;
        int iOrdinal2;
        Object lVar;
        String str5;
        h45.z zVar;
        i91.l lVar2;
        i91.c cVarBN;
        q qVarX;
        Set set = g39.t.B;
        if (g39.t.H.contains(xVar.KF)) {
            i91.l lVar3 = xVar.K2;
            if ((lVar3 != null ? h02.c.BN(lVar3) : null) != null) {
                R(xVar);
                return;
            }
        }
        if (xVar.KF == s.CODE && (zVar = (h45.z) this.K8.getValue()) != null && (lVar2 = xVar.K2) != null && (cVarBN = h02.c.BN(lVar2)) != null) {
            if (T(cVarBN.B)) {
                cVarBN = null;
            }
            if (cVarBN != null && (qVarX = X(cVarBN.B, cVarBN.C)) != null && !N().D(cVarBN.D) && zVar.B(qVarX)) {
                Q(xVar);
                return;
            }
        }
        i91.l lVar4 = xVar.K2;
        h45.m mVarB2 = lVar4 != null ? h02.c.B2(lVar4) : null;
        i91.d dVar = mVarB2 != null ? mVarB2.B : null;
        boolean zT = T(dVar != null ? dVar.B : null);
        b1 b1VarK3 = K();
        if (b1VarK3 != null) {
            if (dVar == null || (str5 = dVar.C) == null) {
                str5 = "";
            }
            c68.m.H(b1VarK3, new sn(str5, dVar != null ? dVar.B : null, null, xVar.KF.CF, Boolean.valueOf(zT), (byte) 0));
        }
        if (dVar == null) {
            if (this.KF.getValue() == null) {
                B5(xVar);
                return;
            } else {
                o80.k.T();
                return;
            }
        }
        if (zT || V(dVar.B)) {
            return;
        }
        s sVar = xVar.KF;
        String str6 = dVar.B;
        if (p79.x.D1(str6)) {
            str6 = null;
        }
        if (str6 == null) {
            str6 = null;
        }
        p79.x.D1(dVar.C);
        p79.x.D1(dVar.D);
        bt btVar = xVar.KL;
        f80.d dVar2 = new f80.d(sVar, str6, btVar != null ? btVar.N : null, btVar != null ? btVar.P : null);
        Iterator it2 = ((List) this.KJ.getValue()).iterator();
        while (it2.hasNext()) {
            try {
                ((k89.x) ((h45.b) it2.next())).B(dVar2);
                lVar = p51.b2.B;
            } catch (Throwable th) {
                lVar = new p51.l(th);
            }
            Throwable thB = p51.m.B(lVar);
            if (thB != null) {
                g59.b1 b1Var = g59.b1.B;
                g59.b1.L(thB, "AcceptedSessionPushListener threw in the FCM service; the push was handled anyway", z.CG, 8);
            }
        }
        byte b = 6;
        if (p79.x.D1(dVar.C)) {
            SilentException.B(new SilentException((mVarB2.C ? "cowork" : "code").concat("-session push carried no organization; not posted")), z.CG, null, 6);
            return;
        }
        Object obj = g42.bd.B;
        bt btVar2 = xVar.KL;
        synchronized (g42.bd.B) {
            try {
                Set setX = g42.bd.X(btVar2);
                if (!(setX instanceof Collection) || !setX.isEmpty()) {
                    Iterator it3 = setX.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (g42.bd.C.contains((String) it3.next())) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z && B4(this, xVar, j77.z.C1(dVar.D), null, X(dVar.B, dVar.C), 12)) {
            Set set2 = g39.t.B;
            s sVar2 = xVar.KF;
            g39.r rVar2 = xVar.KN;
            boolean z8 = !(xVar.KG != null) && (rVar2 == null || !((iOrdinal2 = rVar2.ordinal()) == 1 || iOrdinal2 == 5)) && sVar2 != s.HEARTH_SESSION_MENTIONED;
            String str7 = xVar.JZ;
            if (str7 == null) {
                str7 = xVar.JX;
            } else {
                if (!z8) {
                    str7 = null;
                }
                if (str7 == null) {
                    str7 = xVar.JX;
                }
            }
            String str8 = str7;
            if (z8 && this.KD.getValue() != null) {
                o80.k.T();
                return;
            }
            b6 b6Var = (b6) this.KG.getValue();
            bf bfVarB8 = b6Var != null ? B8("SessionPushAppearanceLookup", "the notification keeps the icon, colour and avatar it had, else shows the app's own", new j0(b6Var, dVar2, b)) : null;
            boolean z10 = xVar.KN == g39.r.THREAD_WAITS_ON_YOU;
            g42.x xVar2 = xVar.KJ;
            if (xVar2 != null) {
                HashMap map = bj.B;
                boolean z11 = xVar.KG != null;
                boolean z12 = xVar.KH != null;
                if (z11 || z12 || z10 || xVar2.F.size() > 3) {
                    xVar2 = null;
                }
                if (xVar2 != null && this.KH.getValue() != null) {
                    o80.k.T();
                    return;
                }
            }
            bf bfVarB9 = B8("ChatCompletionMessagesPreferences.notificationStacks", "the notification joins no stack, as with the flag off", new h45.f(this, (byte) 0));
            long jL = p80.v.L(p80.s.C(), KM);
            h45.b5 b5Var = bfVarB8 != null ? (h45.b5) G(bfVarB8, new p80.v(jL), "SessionPushAppearanceLookup", "the notification keeps the icon, colour and avatar it had, else shows the app's own") : null;
            String str9 = xVar.K0;
            s sVar3 = xVar.KF;
            k kVarH = H(xVar.L2, b5.M(sVar3));
            g42.q qVar2 = xVar.KG;
            g42.v vVar2 = xVar.KH;
            bx bxVar = xVar.KZ;
            Long l52 = xVar.L0;
            boolean z13 = mVarB2.C;
            boolean z14 = xVar.KF == s.HEARTH_SESSION_MENTIONED;
            h45.l lVar5 = xVar.KK;
            String str10 = lVar5 != null ? lVar5.C : null;
            String str11 = lVar5 != null ? lVar5.B : null;
            bt btVar3 = xVar.KL;
            g39.r rVar3 = xVar.KN;
            String str12 = xVar.KP;
            boolean z15 = xVar.KQ;
            boolean z16 = xVar.KR;
            boolean z17 = xVar.KS;
            g42.b7 b7Var = xVar.KT;
            g42.f fVar2 = xVar.KV;
            String str13 = xVar.KW;
            IconCompat iconCompat = b5Var != null ? b5Var.B : null;
            boolean z18 = ((b6) this.KG.getValue()) != null;
            boolean z19 = xVar.L6;
            boolean z20 = xVar.L7;
            g39.v vVarB7 = B7(this, xVar, bfVarB9, new p80.v(jL), 2);
            String strC0 = j77.z.C0(dVar.D);
            String str14 = dVar.B;
            String str15 = dVar.C;
            g53.m mVar = (g53.m) this.JZ.getValue();
            g16.b bVar = g16.b.H;
            bVar.getClass();
            String strConcat = "AccountScope:".concat(str14);
            synchronized (mVar.V) {
                g16.b4 b4VarN = mVar.B.N(bVar, strConcat);
                if (b4VarN == null) {
                    b4VarN = null;
                }
                fVar = b4VarN != null ? new g53.f(b4VarN) : null;
            }
            g16.b2 b2Var = fVar != null ? fVar.B : null;
            try {
                if (b2Var != null) {
                    kVar = null;
                    g67.h hVar = (g67.h) b2Var.L(g67.h.class, null);
                    if (hVar != null) {
                        if (!hVar.Q()) {
                            hVar = null;
                        }
                        if (hVar != null) {
                            c78.j jVarG = hVar.G();
                            Iterator it4 = v.T(jVarG.F, jVarG.D, jVarG.C).iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it4.next();
                                String str16 = (String) next;
                                if (str16 != null && !p79.x.D1(str16)) {
                                    break;
                                }
                            }
                            str = (String) next;
                        }
                    }
                    blVar = new bl(strC0, str14, str15, str8, str9, sVar3, kVarH, str, qVar2, vVar2, bxVar, l52, z13, z14, str10, str11, btVar3, false, rVar3, str12, z15, z16, z17, b7Var, fVar2, str13, iconCompat, z18, ((Boolean) this.KB.getValue()).booleanValue(), z19, z20, vVarB7);
                    HashMap map2 = bj.B;
                    if (rVar3 == g39.r.OTHER_SESSION_ASKED) {
                        if (btVar3 != null || (str4 = btVar3.B) == null) {
                            str4 = strC0;
                        }
                        long j = getSharedPreferences("other_session_asked_withdrawn_up_to", 0).getLong(String.valueOf(bj.L(str14, str4, ":other-session-asked")), 0L);
                        if (fVar2.B39() && (l = fVar2.C) != null && l.longValue() <= j) {
                            B1("FCM: dropping an other_session_asked push created before a withdrawal already received", new b2[0]);
                            return;
                        }
                    }
                    String str17 = dVar.B;
                    String str18 = dVar.C;
                    bs bsVarK = bj.K(this, blVar, B6(str17));
                    B9(str17, str18);
                    bsVar = bsVarK;
                    if (bsVar == 0) {
                        return;
                    }
                    it = bsVar.CG.iterator();
                    while (it.hasNext()) {
                        B3("project_summary", (SecurityException) it.next());
                    }
                    kVar2 = k.CODE;
                    if (g39.q.C(this, kVar2)) {
                        kVar3 = kVar2;
                    } else {
                        kVar3 = kVar;
                    }
                    if (kVar3 == null) {
                        kVarD = kVar2.D();
                        if (kVarD != null) {
                            notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                            if (notificationManager != null) {
                                objP = g39.q.P(notificationManager, kVarD);
                            } else {
                                objP = kVar;
                            }
                            if (objP == null) {
                                kVarD = kVar;
                            }
                            if (kVarD != null) {
                                kVar2 = kVarD;
                            }
                        }
                        kVar3 = kVar2;
                    }
                    if (W(B2(kVar3)) == 0) {
                        for (br brVar : bsVar.CF) {
                            b1VarK2 = K();
                            if (b1VarK2 != null) {
                                j82.g.BW(b1VarK2, brVar.B, brVar.C);
                            }
                        }
                    }
                    kVar4 = kVar;
                    BD(this, dVar.C, dVar.B, xVar.KF, blVar.K4, blVar.JX, null, xVar.KW, xVar.KP, 32);
                    rVar = xVar.KN;
                    if (rVar == null && ((iOrdinal = rVar.ordinal()) == 1 || iOrdinal == 5)) {
                        return;
                    }
                    qVar = xVar.KG;
                    vVar = xVar.KH;
                    String str19 = dVar.C;
                    String str20 = dVar.B;
                    String str21 = blVar.JX;
                    String str22 = xVar.KW;
                    if ((qVar == null || vVar != null) && (b1VarK = K()) != null) {
                        if (qVar == null && (str3 = qVar.H) != null) {
                            str2 = str3;
                        } else if (vVar != null) {
                            str2 = "AskUserQuestion";
                        } else {
                            str2 = kVar4;
                        }
                        c68.m.H(b1VarK, new p8(str19, str20, str21, str2, str22, (byte) 1));
                    }
                    return;
                }
                kVar = null;
                bs bsVarK2 = bj.K(this, blVar, B6(str17));
                B9(str17, str18);
                bsVar = bsVarK2;
            } catch (SecurityException e) {
                B3("session", e);
                bsVar = kVar;
            }
            str = kVar;
            blVar = new bl(strC0, str14, str15, str8, str9, sVar3, kVarH, str, qVar2, vVar2, bxVar, l52, z13, z14, str10, str11, btVar3, false, rVar3, str12, z15, z16, z17, b7Var, fVar2, str13, iconCompat, z18, ((Boolean) this.KB.getValue()).booleanValue(), z19, z20, vVarB7);
            HashMap map3 = bj.B;
            if (rVar3 == g39.r.OTHER_SESSION_ASKED) {
                if (btVar3 != null) {
                    str4 = strC0;
                } else {
                    str4 = strC0;
                }
                long j30 = getSharedPreferences("other_session_asked_withdrawn_up_to", 0).getLong(String.valueOf(bj.L(str14, str4, ":other-session-asked")), 0L);
                if (fVar2.B39()) {
                    B1("FCM: dropping an other_session_asked push created before a withdrawal already received", new b2[0]);
                    return;
                }
            }
            String str110 = dVar.B;
            String str111 = dVar.C;
            if (bsVar == 0) {
                return;
            }
            it = bsVar.CG.iterator();
            while (it.hasNext()) {
                B3("project_summary", (SecurityException) it.next());
            }
            kVar2 = k.CODE;
            if (g39.q.C(this, kVar2)) {
                kVar3 = kVar2;
            } else {
                kVar3 = kVar;
            }
            if (kVar3 == null) {
                kVarD = kVar2.D();
                if (kVarD != null) {
                    notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
                    if (notificationManager != null) {
                        objP = g39.q.P(notificationManager, kVarD);
                    } else {
                        objP = kVar;
                    }
                    if (objP == null) {
                        kVarD = kVar;
                    }
                    if (kVarD != null) {
                        kVar2 = kVarD;
                    }
                }
                kVar3 = kVar2;
            }
            if (W(B2(kVar3)) == 0) {
                while (r0.hasNext()) {
                    b1VarK2 = K();
                    if (b1VarK2 != null) {
                        j82.g.BW(b1VarK2, brVar.B, brVar.C);
                    }
                }
            }
            kVar4 = kVar;
            BD(this, dVar.C, dVar.B, xVar.KF, blVar.K4, blVar.JX, null, xVar.KW, xVar.KP, 32);
            rVar = xVar.KN;
            if (rVar == null) {
            }
            qVar = xVar.KG;
            vVar = xVar.KH;
            String str112 = dVar.C;
            String str23 = dVar.B;
            String str24 = blVar.JX;
            String str25 = xVar.KW;
            if (qVar == null) {
            }
            if (qVar == null) {
                if (vVar != null) {
                    str2 = "AskUserQuestion";
                } else {
                    str2 = kVar4;
                }
            } else if (vVar != null) {
                str2 = "AskUserQuestion";
            } else {
                str2 = kVar4;
            }
            c68.m.H(b1VarK, new p8(str112, str23, str24, str2, str25, (byte) 1));
        }
    }

    public final boolean T(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return !z7.d.B6(((g56.b9) L()).W(), str);
    }

    public final boolean V(String str) {
        h45.b1 b1VarBM = bz.BM(this, "PushAccountVeto could not be built or threw in the FCM service; the push was refused");
        if (b1VarBM == null) {
            return false;
        }
        if (str == null || str.length() > 0) {
        }
        boolean zB = b1VarBM.B();
        if (zB) {
            B1("FCM: push refused by this app's account veto", new b2[0]);
        }
        return zB;
    }

    public final int W(NotificationChannel notificationChannel) {
        if (!new bp(this).B.areNotificationsEnabled()) {
            return 2;
        }
        if (notificationChannel == null) {
            return 4;
        }
        return notificationChannel.getImportance() == 0 ? 3 : 0;
    }

    public final i91.c Z(x xVar) {
        String str;
        i91.l lVar = xVar.K2;
        i91.c cVarBN = lVar != null ? h02.c.BN(lVar) : null;
        if (cVarBN != null ? p70.q.H(cVarBN.H, Boolean.TRUE) : false) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.D.B(cVarBN.D);
        }
        boolean zT = T(cVarBN != null ? cVarBN.B : null);
        b1 b1VarK = K();
        if (b1VarK != null) {
            if (cVarBN == null || (str = cVarBN.C) == null) {
                str = "";
            }
            c68.m.H(b1VarK, new sn(str, cVarBN != null ? cVarBN.B : null, cVarBN != null ? cVarBN.D : null, xVar.KF.CF, Boolean.valueOf(zT), (byte) 0));
        }
        if (cVarBN != null) {
            String str2 = cVarBN.D;
            cm cmVar = cm.B;
            if (!cm.C(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = null;
            }
            if (str2 == null) {
                g59.b1 b1Var2 = g59.b1.B;
                g59.b1.K(z.CG, "chat push carried no usable chat id; not shown", new b2[0], null, null, 56);
                return null;
            }
        }
        if (!zT) {
            if (!V(cVarBN != null ? cVarBN.B : null)) {
                return cVarBN;
            }
        }
        return null;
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
    public final void onCreate() {
        Object lVar;
        super.onCreate();
        try {
            lVar = (o76.h) p.J().J().G(o76.h.class, null);
        } catch (Throwable th) {
            lVar = new p51.l(th);
        }
        Throwable thB = p51.m.B(lVar);
        if (thB != null) {
            SilentException.B(new SilentException("FirebaseApp unavailable in the FCM service", thB), null, null, 7);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService, android.app.Service
    public final void onDestroy() {
        b9.Q(this.KC, null);
        super.onDestroy();
    }
}
