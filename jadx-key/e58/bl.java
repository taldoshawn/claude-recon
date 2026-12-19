package e58;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.service.notification.StatusBarNotification;
import android.view.View;
import android.view.ViewTreeObserver;
import com.anthropic.claude.login.LoginScreens;
import d08.d9;
import d54.ss;
import d89.lq;
import d98.b50;
import d98.b55;
import d98.b79;
import d98.mm;
import e32.k0;
import e92.lx;
import e92.m1;
import f04.ds;
import f15.h4;
import f15.kf;
import f33.cx1;
import f34.dd;
import f34.hj;
import f36.b86;
import f41.gz;
import h0.j8;
import h0.jh;
import h75.g8;
import h75.gv;
import h75.m3;
import h9.dq;
import j77.f0;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import k32.fv;
import k59.k8;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bl implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ bl(b79 b79Var, mm mmVar, k0 k0Var, h9.c6 c6Var) {
        this.CF = (byte) 2;
        this.CG = b79Var;
        this.CK = mmVar;
        this.CH = k0Var;
        this.CJ = c6Var;
    }

    @Override // p69.b
    public final Object invoke() {
        StatusBarNotification statusBarNotification;
        m3 m3Var;
        m3 m3Var2;
        p58.f fVar = null;
        byte b = 3;
        switch (this.CF) {
            case 0:
                ch chVar = (ch) this.CG;
                b55 b55Var = (b55) this.CH;
                b50 b50Var = (b50) this.CJ;
                chVar.D.invoke(c8.L(b55.V(b55Var, b50Var, ((mm) this.CK).T2(), false, b55Var.N(), null, null, 48), b50Var));
                return p51.b2.B;
            case 1:
                m1 m1Var = (m1) this.CG;
                lq lqVar = (lq) this.CH;
                p69.b bVar = (p69.b) this.CJ;
                lx lxVar = (lx) this.CK;
                String strD = m1Var.B.D();
                boolean z = true;
                if ((!(strD != null ? fv.C(strD, lqVar.D) : false) || ((Boolean) bVar.invoke()).booleanValue()) && ((Boolean) lxVar.invoke()).booleanValue()) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                b79 b79Var = (b79) this.CG;
                d98.d5 d5Var = b79Var.N;
                mm mmVar = (mm) this.CK;
                k0 k0Var = (k0) this.CH;
                boolean z8 = false;
                if (!((Boolean) ((h9.c6) this.CJ).getValue()).booleanValue() && !d5Var.B4() && !d5Var.P() && !mmVar.SW() && mmVar.X3.H() == null && !k0Var.XM() && k0Var.N3.G().CH.length() == 0 && !((Boolean) b79Var.Q.J.invoke()).booleanValue()) {
                    z8 = true;
                }
                return Boolean.valueOf(z8);
            case 3:
                String str = (String) this.CG;
                String str2 = (String) this.CH;
                hj hjVar = (hj) this.CJ;
                i58.q qVar = (i58.q) this.CK;
                if (p70.q.H(str, str2)) {
                    dd ddVar = (dd) hjVar.H.getValue();
                    p52.b9 b9Var = p52.b9.CF;
                    ddVar.B9(b9Var);
                    ddVar.B8(b9Var);
                } else {
                    Set set = dd.B3;
                    i58.p pVarB = qVar.B();
                    pVarB.K("remembered_computers_v1");
                    pVarB.K("recent_computer_folders");
                    pVarB.B();
                }
                Set set2 = dd.B3;
                f34.b6.C(qVar, null);
                return p51.b2.B;
            case 4:
                p51.h hVar = (p51.h) this.CG;
                f78.b6 b6Var = (f78.b6) this.CH;
                String str3 = (String) this.CJ;
                f78.bf bfVar = (f78.bf) this.CK;
                i22.k kVar = (i22.k) hVar.getValue();
                if (kVar == null) {
                    return null;
                }
                int i = f78.bk.G;
                return new i27.l(kVar, p79.x.DF(b6Var.CF, "/"), new f75.f(bfVar, str3, b));
            case 5:
                return new kf((n00.d) this.CH, (q20.bf) this.CJ, (q20.bf) this.CK, ((f62.c2) this.CG).invoke(), (byte) 4);
            case 6:
                g16.b2 b2Var = (g16.b2) this.CG;
                q20.s sVar = (q20.s) this.CH;
                d32.b1 b1Var = (d32.b1) this.CJ;
                i14.f fVar2 = (i14.f) this.CK;
                OkHttpClient okHttpClient = (OkHttpClient) b2Var.J(OkHttpClient.class, null);
                if (okHttpClient == null) {
                    return null;
                }
                f53.cz czVar = new f53.cz(b1Var, (byte) 12);
                int i24 = f78.bd.C;
                i13.c cVar = (i13.c) b2Var.G(i13.c.class, null);
                i22.bf bfVarG = f78.bd.G(b2Var, okHttpClient, sVar, czVar);
                int i39 = f78.bk.G;
                return i13.c.B(cVar, bfVarG, fVar2, null, false, null, 232);
            case 7:
                g19.x xVar = (g19.x) this.CG;
                g19.g gVar = (g19.g) this.CH;
                g19.m mVar = (g19.m) this.CJ;
                p69.b bVar2 = (p69.b) this.CK;
                try {
                    if ((xVar instanceof g19.w) && !gVar.D) {
                        gVar.D = mVar.M(((g19.w) xVar).CF) != g19.f.CH;
                    }
                    if (mVar.J(xVar)) {
                        return null;
                    }
                    return bVar2.invoke();
                } catch (Exception e) {
                    String strN = ss.N(i3.b.BM(xVar), " event not built: ", c68.p.N(e));
                    try {
                        mVar.N.B(i3.b.BM(xVar), g19.b3.CJ, 1, 0L);
                        break;
                    } catch (Throwable unused) {
                    }
                    try {
                        mVar.T.C(strN, null);
                        return null;
                    } catch (Throwable unused2) {
                        return null;
                    }
                }
            case 8:
                g24.b bVar3 = (g24.b) this.CG;
                g21.b1 b1Var2 = (g21.b1) this.CH;
                try {
                    return bVar3.J(b1Var2.B, (c78.cv) this.CJ, (p80.n) this.CK);
                } catch (CancellationException e14) {
                    throw e14;
                } catch (Exception e97) {
                    if (bVar3.P || !b1Var2.D) {
                        return null;
                    }
                    bVar3.P = true;
                    g59.b1 b1Var3 = g59.b1.B;
                    g59.b1.L(e97, "Could not record a flag exposure; later failures on this event queue go unreported", g59.z.CG, 8);
                    return null;
                }
            case 9:
                g25.c7 c7Var = (g25.c7) this.CG;
                String strC2 = (String) this.CH;
                p69.b bVar4 = (p69.b) this.CJ;
                p69.g gVar2 = (p69.g) this.CK;
                HashMap map = g25.c7.CN;
                q41.bf bfVarD = c7Var.D(false);
                q41.bf bfVarB = null;
                if (bfVarD != null) {
                    if (g25.c7.C()) {
                        strC2 = p79.b5.C2(strC2, ':', (char) 42889);
                    }
                    bfVarB = g25.bl.B(bfVarD, strC2.concat(".json"));
                }
                return bfVarB == null ? bVar4.invoke() : gVar2.invoke(bfVarB);
            case 10:
                Intent intent = (Intent) this.CG;
                Context context = (Context) this.CH;
                NotificationManager notificationManager = (NotificationManager) this.CJ;
                String str4 = (String) this.CK;
                p51.b2 b2Var2 = p51.b2.B;
                SecureRandom secureRandom = g42.c3.D;
                g42.c3 c3VarCW = ds.CW(intent);
                if (c3VarCW != null) {
                    g42.b6 b6Var2 = g42.b6.B;
                    g42.b6.J(c3VarCW);
                } else {
                    c3VarCW = null;
                }
                g42.b6 b6Var3 = g42.b6.B;
                g42.b6.G(context, notificationManager, null);
                g39.v vVarP = g39.b5.P(g28.c.Q(intent, "com.anthropic.claude.intent.extra.NOTIFICATION_STACK"));
                if (vVarP != null) {
                    StatusBarNotification[] statusBarNotificationArrB8 = g42.b6.B8(notificationManager);
                    int length = statusBarNotificationArrB8.length;
                    int i100 = 0;
                    while (true) {
                        statusBarNotification = null;
                        if (i100 < length) {
                            statusBarNotification = statusBarNotificationArrB8[i100];
                            if (c3VarCW == null || statusBarNotification.getId() != c3VarCW.B() || statusBarNotification.getNotification().extras.getLong("com.anthropic.claude.intent.extra.NOTIFICATION_POST_STAMP") != c3VarCW.C() || (statusBarNotification.getNotification().flags & 16) == 0) {
                                i100++;
                            }
                        }
                    }
                    if (statusBarNotification != null) {
                        Object obj = g42.bd.B;
                        g42.bd.M(context, statusBarNotification.getId());
                    } else {
                        g42.b6.B5(g42.b6.B, context, notificationManager, str4, vVarP, statusBarNotificationArrB8, null, null, 96);
                    }
                }
                return b2Var2;
            case 11:
                g77.b4 b4Var = (g77.b4) this.CG;
                b4Var.C.X((String) this.CH, (String) this.CJ, p52.bk.BJ((LinkedHashMap) this.CK, b4Var.V));
                return p51.b2.B;
            case 12:
                h11.c8 c8Var = (h11.c8) this.CG;
                o6.d dVar = (o6.d) this.CH;
                return new o6.h(c8Var.H.N() > 0 ? ((o6.h) h0.ct.BB(0.0f, new o6.h((dVar.D1(((e4.cm) this.CK).B(dVar)) - ((e4.cz) this.CJ).GT()) + 0.0f))).CF : 0.0f);
            case 13:
                j8 j8Var = (j8) this.CG;
                h9.c6 c6Var = (h9.c6) this.CH;
                h9.c6 c6Var2 = (h9.c6) this.CJ;
                h9.c6 c6Var3 = (h9.c6) this.CK;
                h9.b7 b7Var = h16.n.B;
                boolean z10 = true;
                if (!((Boolean) c6Var.getValue()).booleanValue() && !((Boolean) c6Var2.getValue()).booleanValue() && ((j8) c6Var3.getValue()) != j8Var) {
                    h16.b9 b9Var2 = h16.b9.B;
                    if (!h16.b9.D(j8Var.B())) {
                        z10 = false;
                    }
                }
                return Boolean.valueOf(z10);
            case 14:
                h31.j jVar = (h31.j) this.CG;
                h9.c6 c6Var4 = (h9.c6) this.CH;
                p69.b bVar5 = (p69.b) this.CJ;
                p69.g gVar3 = (p69.g) this.CK;
                c6Var4.setValue(Boolean.FALSE);
                if (jVar != null) {
                    bVar5.invoke();
                    gVar3.invoke(jVar);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                z9.x xVar2 = (z9.x) this.CG;
                z9.x xVar3 = (z9.x) this.CH;
                g74.b0 b0Var = (g74.b0) this.CJ;
                dq dqVar = (dq) this.CK;
                boolean z11 = false;
                if (b0Var.C() && !((Boolean) dqVar.getValue()).booleanValue()) {
                    z11 = true;
                }
                return Boolean.valueOf(h34.c9.H(xVar2, xVar3, z11));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                com.anthropic.claude.login.g gVar4 = (com.anthropic.claude.login.g) this.CG;
                g8 g8Var = (g8) this.CH;
                h9.c6 c6Var5 = (h9.c6) this.CJ;
                h9.c6 c6Var6 = (h9.c6) this.CK;
                boolean z12 = false;
                if (!((Boolean) c6Var5.getValue()).booleanValue() && gVar4.D()) {
                    if (g8Var == null || (m3Var = g8Var.C) == null) {
                        m3Var = (m3) c6Var6.getValue();
                    }
                    if (m3Var == null || !m3Var.P9()) {
                        z12 = true;
                    }
                }
                return Boolean.valueOf(z12);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p69.b bVar6 = (p69.b) this.CG;
                p90.b8 b8Var = (p90.b8) this.CH;
                jh jhVar = (jh) this.CJ;
                String str5 = (String) this.CK;
                bVar6.invoke();
                p90.b9.BF(b8Var, null, 0, new h34.d1(jhVar, str5, fVar, b), 3);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                l4.c cVar2 = (l4.c) this.CG;
                g8 g8Var2 = (g8) this.CH;
                p69.g gVar5 = (p69.g) this.CJ;
                LoginScreens loginScreens = (LoginScreens) this.CK;
                if (cVar2.B() == 2 && g8Var2 != null && (m3Var2 = g8Var2.C) != null) {
                    m3Var2.LB.setValue(Boolean.TRUE);
                }
                gv gvVar = ((LoginScreens.MagicLinkSent) loginScreens).B;
                String str6 = gvVar.B;
                if (gvVar.F) {
                    str6 = null;
                }
                gVar5.invoke(str6);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g16.b2 b2Var3 = (g16.b2) this.CG;
                g66.bg bgVar = (g66.bg) this.CH;
                d68.w wVar = (d68.w) this.CJ;
                return new h83.c6(new h83.c3((c79.dd) b2Var3.G(c79.dd.class, null), (c79.c) b2Var3.G(c79.c.class, null), bgVar.D, bgVar.F, wVar), (d68.b9) b2Var3.G(d68.b9.class, null), (h91.w) b2Var3.G(h91.w.class, null), (h88.m) b2Var3.G(h88.m.class, null), new h83.d5((h88.c8) b2Var3.G(h88.c8.class, null), (h88.b7) b2Var3.G(h88.b7.class, null), (h88.d2) b2Var3.G(h88.d2.class, null), (h88.bj) b2Var3.G(h88.bj.class, null), (g62.c) b2Var3.G(g62.c.class, null), (g12.j) b2Var3.G(g12.j.class, null)), new f80.d((k08.bk) b2Var3.G(k08.bk.class, null), (c78.l) b2Var3.G(c78.l.class, null), bgVar), new h24.ch(p51.j.D(new gz(b2Var3, (byte) 7)), new h4((g20.b) this.CK, (byte) 3)), (h91.s) b2Var3.G(h91.s.class, null), (h91.k) b2Var3.G(h91.k.class, null), (h91.bh) b2Var3.G(h91.bh.class, null), (h88.bz) b2Var3.G(h88.bz.class, null), (h83.ct) b2Var3.G(h83.ct.class, null), (g62.c) b2Var3.G(g62.c.class, null), (q14.c) b2Var3.G(q14.c.class, null), new cx1(wVar, (byte) 28));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                h9.bf bfVar2 = (h9.bf) this.CG;
                i3.b bVar7 = (i3.b) this.CH;
                i2.j jVar2 = (i2.j) this.CJ;
                h9.c0 c0Var = (h9.c0) this.CK;
                i3.c cVar3 = bfVar2.BM;
                i3.b bVar8 = cVar3.C;
                try {
                    cVar3.C = bVar7;
                    i2.j jVar3 = bfVar2.BF;
                    int[] iArr = bfVar2.S;
                    d0.bb bbVar = bfVar2.B1;
                    bfVar2.S = null;
                    bfVar2.B1 = null;
                    try {
                        bfVar2.BF = jVar2;
                        boolean z13 = cVar3.G;
                        try {
                            cVar3.G = false;
                            bfVar2.BJ(c0Var.B, c0Var.J, c0Var.C, true);
                            cVar3.G = z13;
                            bfVar2.BF = jVar3;
                            bfVar2.S = iArr;
                            bfVar2.B1 = bbVar;
                            cVar3.C = bVar8;
                            return p51.b2.B;
                        } catch (Throwable th) {
                            cVar3.G = z13;
                            throw th;
                        }
                    } catch (Throwable th2) {
                        bfVar2.BF = jVar3;
                        bfVar2.S = iArr;
                        bfVar2.B1 = bbVar;
                        throw th2;
                    }
                } catch (Throwable th3) {
                    cVar3.C = bVar8;
                    throw th3;
                }
            case 21:
                p69.b bVar9 = (p69.b) this.CG;
                k38.x xVar4 = (k38.x) this.CH;
                o98.d dVar2 = (o98.d) this.CJ;
                h9.c6 c6Var7 = (h9.c6) this.CK;
                boolean z14 = true;
                if (((Boolean) bVar9.invoke()).booleanValue() && !xVar4.G() && ((b86) dVar2.CF) == null && ((z9.x) c6Var7.getValue()).C().B(z9.w.CK)) {
                    z14 = false;
                }
                return Boolean.valueOf(z14);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                Context context2 = (Context) this.CG;
                g62.c cVar4 = (g62.c) this.CH;
                String str7 = (String) this.CJ;
                i52.g gVar6 = (i52.g) this.CK;
                Context applicationContext = context2.getApplicationContext();
                applicationContext.getSharedPreferences("plaid_link_prefs", 0).getClass();
                applicationContext.getSharedPreferences("app_prefs", 0).getClass();
                SharedPreferences sharedPreferences = context2.getApplicationContext().getSharedPreferences("money_plaid_session_ids_".concat(str7), 0);
                sharedPreferences.getClass();
                return new i52.j(new i58.q(sharedPreferences), cVar4, gVar6);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                g56.b9 b9Var3 = (g56.b9) this.CG;
                g56.d dVar3 = (g56.d) this.CH;
                c68.cl clVar = (c68.cl) this.CJ;
                j70.v vVar = ((j70.w) this.CK).CF;
                String strR = b9Var3.R();
                if (strR == null) {
                    return j70.s.CH;
                }
                String strD2 = ((g56.bb) dVar3).B(strR).D();
                if (strD2 == null) {
                    return vVar;
                }
                Boolean boolG = clVar.G(strD2);
                return !(boolG != null ? boolG.booleanValue() : true) ? new j70.r(strR) : vVar;
            case 24:
                f0.T(false, (String) this.CG, (c72.bb) this.CH, (j73.bg) this.CJ, (p69.b) this.CK);
                return p51.b2.B;
            case 25:
                return j77.b0.BP((d9) ((p51.p) this.CG).getValue(), (q14.c) ((p51.p) this.CH).getValue(), ((g66.bg) ((p51.p) this.CJ).getValue()).D, new j80.bb(((p51.p) this.CK).getValue(), (byte) 0));
            case 26:
                ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.CG;
                View view = (View) this.CH;
                k56.m1 m1Var2 = (k56.m1) this.CJ;
                p69.b bVar10 = (p69.b) this.CK;
                if (!viewTreeObserver.isAlive()) {
                    viewTreeObserver = view.getViewTreeObserver();
                }
                viewTreeObserver.removeOnTouchModeChangeListener(m1Var2);
                bVar10.invoke();
                return p51.b2.B;
            case 27:
                l04.bf bfVar3 = (l04.bf) this.CG;
                p69.b bVar11 = (p69.b) this.CH;
                l04.b6 b6Var4 = (l04.b6) this.CJ;
                p69.b bVar12 = (p69.b) this.CK;
                if (bfVar3 == null || b6Var4.K(bfVar3.CF)) {
                    bVar11.invoke();
                } else {
                    bVar12.invoke();
                }
                return p51.b2.B;
            case 28:
                h9.c6 c6Var8 = (h9.c6) this.CG;
                h9.c6 c6Var9 = (h9.c6) this.CH;
                h9.c6 c6Var10 = (h9.c6) this.CJ;
                h9.c6 c6Var11 = (h9.c6) this.CK;
                if (((Boolean) c6Var8.getValue()).booleanValue()) {
                    ((p69.b) c6Var9.getValue()).invoke();
                } else {
                    p69.b bVar13 = (p69.b) c6Var10.getValue();
                    if (bVar13 == null) {
                        bVar13 = (p69.b) c6Var11.getValue();
                    }
                    bVar13.invoke();
                }
                return p51.b2.B;
            default:
                k61.cm cmVar = (k61.cm) this.CG;
                k8 k8Var = (k8) this.CH;
                k1.b2 b2Var4 = (k1.b2) this.CJ;
                k61.cc ccVar = (k61.cc) this.CK;
                boolean z15 = false;
                if (cmVar != null) {
                    if (k8Var.D ? k51.l.C6(b2Var4) : ccVar.BB(cmVar)) {
                        z15 = true;
                    }
                }
                return Boolean.valueOf(z15);
        }
    }

    public /* synthetic */ bl(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
        this.CK = obj4;
    }
}
