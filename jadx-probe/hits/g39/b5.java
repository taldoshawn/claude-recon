package g39;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import d47.cp;
import d47.cq;
import f16.db4;
import f44.fs;
import g02.c1;
import g42.c3;
import g56.b9;
import g56.bb;
import java.util.Set;
import k32.cm;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b5 {
    public static final int B = 616146981;

    public static final boolean B(String str, String str2) {
        if (str == null || p79.x.D1(str)) {
            return false;
        }
        cm cmVar = cm.B;
        String strH = cm.H(str);
        if (strH != null) {
            str = strH;
        }
        String strH2 = cm.H(str2);
        if (strH2 != null) {
            str2 = strH2;
        }
        return str.equals(str2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    public static void B0(Context context, Set set) {
        s sVar = s.PERMISSION_NEEDED;
        k kVarM = M(sVar);
        k kVarD = kVarM.D();
        if (kVarD != null) {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if ((notificationManager != null ? q.P(notificationManager, kVarD) : null) == null) {
                kVarD = null;
            }
            if (kVarD == null) {
                kVarD = kVarM;
            }
        } else {
            kVarD = kVarM;
        }
        String strF = g35.f.F(context, R.string._0_resource_name_obfuscated_res_0x7f1418fd);
        String strF2 = g35.f.F(context, R.string._0_resource_name_obfuscated_res_0x7f14139e);
        d51.w wVar = new d51.w(set, (byte) 12);
        int i = B;
        Notification notificationV = V(context, i, kVarD, strF, strF2, 1, wVar, sVar, null, 256);
        try {
            NotificationManager notificationManager2 = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (notificationManager2 != null) {
                notificationManager2.notify("permission_needed", i, notificationV);
            }
        } catch (SecurityException unused) {
        }
    }

    public static fs B1(String str, String str2, int i) {
        b4 b4Var = b4.B;
        return new fs(str, B3(b4.C(str, str2, i)), null, (byte) 2);
    }

    public static final PendingIntent B2(Context context, Intent intent, int i, int i24, String str, String str2) {
        if (!p79.x.D1(str) && !p79.x.D1(str2)) {
            g16.m mVar = g16.q.C;
            h hVar = mVar != null ? (h) mVar.J().J(h.class, null) : null;
            if (hVar != null && io.sentry.config.b.B6(((cq) hVar).C.C.B())) {
                return F(context, intent, i, i24);
            }
        }
        return null;
    }

    public static final String B3(b3 b3Var) {
        b1 b1Var = b3Var instanceof b1 ? (b1) b3Var : null;
        if (b1Var != null) {
            return b1Var.B;
        }
        return null;
    }

    public static final String C(String str, g56.g gVar, g56.d dVar) {
        if (((b9) gVar).B4(str)) {
            return ((bb) dVar).B(str).B();
        }
        return null;
    }

    public static final PendingIntent D(Context context, Intent intent, int i, int i24, String str, String str2) {
        if (S(str, str2)) {
            return F(context, intent, i, i24);
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i, intent, i24);
        broadcast.getClass();
        return broadcast;
    }

    public static final PendingIntent F(Context context, Intent intent, int i, int i24) {
        Intent intentAddFlags = new Intent(intent).setClassName(context.getPackageName(), "com.anthropic.claude.notification.NotificationAnswerActivity").addFlags(268435456);
        intentAddFlags.getClass();
        PendingIntent activity = PendingIntent.getActivity(context, i, intentAddFlags, i24);
        activity.getClass();
        return activity;
    }

    public static final Notification G(Context context) {
        q.K(context, k.ANSWER_SENDING);
        Intent intentAddFlags = new Intent().setComponent(new ComponentName(context.getPackageName(), "com.anthropic.claude.mainactivity.AppOnlyMainActivity")).addFlags(872415232);
        intentAddFlags.getClass();
        p4.q qVar = new p4.q(context, "answer_sending");
        qVar.BF.icon = R.drawable.notification_small_icon;
        qVar.B4 = context.getColor(R.color._0_resource_name_obfuscated_res_0x7f06003d);
        qVar.G = p4.q.H(g35.f.F(context, R.string._0_resource_name_obfuscated_res_0x7f1417d9));
        qVar.J = PendingIntent.getActivity(context, 0, intentAddFlags, 67108864);
        qVar.Z = true;
        Notification notificationF = qVar.F();
        notificationF.getClass();
        return notificationF;
    }

    public static final void H(p4.q qVar, fs fsVar) {
        Bundle bundleB = q2.f.B(new p51.k("com.anthropic.claude.notification.extra.SESSION_ACCOUNT_ID", fsVar.C));
        String str = fsVar.D;
        if (str != null) {
            bundleB.putString("com.anthropic.claude.notification.extra.SESSION_ORGANIZATION_STAMP", str);
        }
        String str2 = fsVar.F;
        if (str2 != null) {
            bundleB.putString("com.anthropic.claude.notification.extra.SESSION_ORGANIZATION_ID", str2);
        }
        qVar.D(bundleB);
    }

    public static s J(String str) {
        Object next;
        p52.d dVar = new p52.d(s.K5, (byte) 0);
        do {
            next = null;
            if (!dVar.hasNext()) {
                break;
            }
            next = dVar.next();
        } while (!((s) next).CF.equals(str));
        return (s) next;
    }

    public static r K(String str) {
        Object next;
        p52.d dVar = new p52.d(r.JZ, (byte) 0);
        do {
            next = null;
            if (!dVar.hasNext()) {
                break;
            }
            next = dVar.next();
        } while (!((r) next).CF.equals(str));
        return (r) next;
    }

    public static r L(String str) {
        Object next;
        p52.d dVar = new p52.d(r.JZ, (byte) 0);
        while (true) {
            next = null;
            if (!dVar.hasNext()) {
                break;
            }
            next = dVar.next();
            r rVar = (r) next;
            if (rVar != r.PROJECT_GROUP_SUMMARY && rVar.CF.equals(str)) {
                break;
            }
        }
        return (r) next;
    }

    public static final k M(s sVar) {
        switch (sVar.ordinal()) {
            case 0:
                return k.COMPLETION;
            case 1:
                return k.RESEARCH;
            case 2:
                return k.CODE;
            case 3:
                return k.CODE;
            case 4:
                return k.CODE;
            case 5:
                return k.ROUTINES;
            case 6:
                return k.COMPLETION;
            case 7:
                return k.COMPLETION;
            case 8:
                return k.CODE;
            case 9:
                return k.COMPLETION;
            case 10:
                return k.MARKETING;
            default:
                return k.ARTIFACTS;
        }
    }

    public static fs N(String str) {
        return new fs(str, null, null, (byte) 2);
    }

    public static v P(String str) {
        Object next;
        p52.d dVar = new p52.d(v.CK, (byte) 0);
        do {
            next = null;
            if (!dVar.hasNext()) {
                break;
            }
            next = dVar.next();
        } while (!p70.q.H(((v) next).name(), str));
        return (v) next;
    }

    public static db4 Q(v vVar, String str, c3 c3Var) {
        if (vVar == null || str == null || p79.x.D1(str)) {
            return null;
        }
        return new db4(vVar, str, c3Var);
    }

    public static fs R(Bundle bundle) {
        String string = bundle.getString("com.anthropic.claude.notification.extra.SESSION_ACCOUNT_ID");
        if (string != null) {
            return new fs(string, bundle.getString("com.anthropic.claude.notification.extra.SESSION_ORGANIZATION_STAMP"), bundle.getString("com.anthropic.claude.notification.extra.SESSION_ORGANIZATION_ID"), (byte) 2);
        }
        return null;
    }

    public static final boolean S(String str, String str2) {
        g16.m mVar = g16.q.C;
        h hVar = mVar != null ? (h) mVar.J().J(h.class, null) : null;
        return (hVar == null || p79.x.D1(str) || p79.x.D1(str2) || !((cp) ((cq) hVar).B).B.C()) ? false : true;
    }

    public static final Notification T(Context context, int i, k kVar, String str, String str2, int i24, p69.g gVar, s sVar, p69.j jVar) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setComponent(new ComponentName(context.getPackageName(), "com.anthropic.claude.deeplink.AppOnlyDeepLinkActivity"));
        intent.setFlags(805306368);
        intent.putExtra("com.anthropic.claude.intent.extra.SOURCE", "Notification");
        if (sVar != null) {
            String str3 = sVar.CF;
            intent.putExtra("google.message_id", "local-" + str3 + "-" + i);
            intent.putExtra("notification_feature_category", str3);
        }
        gVar.invoke(intent);
        PendingIntent activity = PendingIntent.getActivity(context, i, intent, 201326592);
        p4.q qVar = new p4.q(context, q.K(context, kVar));
        qVar.G = p4.q.H(str);
        qVar.H = p4.q.H(str2);
        p4.p pVar = new p4.p(false);
        pVar.H = p4.q.H(str2);
        qVar.B5(pVar);
        qVar.BF.icon = R.drawable.notification_small_icon;
        qVar.B4 = context.getColor(R.color._0_resource_name_obfuscated_res_0x7f06003d);
        qVar.S(16, true);
        qVar.J = activity;
        qVar.M = i24;
        jVar.invoke(qVar, intent);
        Notification notificationF = qVar.F();
        notificationF.getClass();
        return notificationF;
    }

    public static /* synthetic */ Notification V(Context context, int i, k kVar, String str, String str2, int i24, p69.g gVar, s sVar, p69.j jVar, int i39) {
        if ((i39 & 128) != 0) {
            sVar = null;
        }
        if ((i39 & 256) != 0) {
            jVar = new c1((byte) 1);
        }
        return T(context, i, kVar, str, str2, i24, gVar, sVar, jVar);
    }

    public static final boolean W(String str, String str2) {
        return Build.VERSION.SDK_INT == 34 && S(str, str2);
    }

    public static final boolean X(String str, String str2) {
        int i = Build.VERSION.SDK_INT;
        return (i == 33 || i == 35) && S(str, str2);
    }

    public static String Z(String str) {
        String strB;
        r rVarL = L(str);
        if (rVarL != null && (strB = rVarL.B()) != null) {
            return strB;
        }
        if (r.CG.contains(str)) {
            return str;
        }
        return null;
    }
}
