package g42;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.Annotation;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.anthropic.claude.firebase.fcm.AnthropicFirebaseMessagingService;
import d37.k1;
import d54.ss;
import f04.dp;
import f04.ds;
import f04.f1;
import f16.db4;
import f44.fs;
import f44.kk;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import k32.dd;
import k32.dg;
import m90.jk;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes5.dex */
public final class bj {
    public static final HashMap B = new HashMap();
    public static final List C = p52.v.T("", ":browser-card");

    public static f B(Bundle bundle) {
        String string = bundle.getString("com.anthropic.claude.notification.extra.ASKED_KIND");
        long j = bundle.getLong("com.anthropic.claude.notification.extra.ASKED_CREATED_AT");
        Long lValueOf = Long.valueOf(j);
        if (j <= 0) {
            lValueOf = null;
        }
        return new f(lValueOf, string, bundle.getString("com.anthropic.claude.notification.extra.ASKED_SESSION"));
    }

    public static void C(Context context, String str, String str2) {
        StatusBarNotification statusBarNotification;
        Notification notification;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            int iL = L(str, str2, ":project-digest");
            StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
            activeNotifications.getClass();
            int length = activeNotifications.length;
            int i = 0;
            while (true) {
                statusBarNotification = null;
                if (i >= length) {
                    break;
                }
                statusBarNotification = activeNotifications[i];
                if (statusBarNotification.getId() == iL) {
                    break;
                } else {
                    i++;
                }
            }
            Bundle bundle = null;
            if (statusBarNotification != null && (notification = statusBarNotification.getNotification()) != null) {
                bundle = notification.extras;
            }
            if (bundle != null && bundle.getBoolean("com.anthropic.claude.notification.extra.IS_PROJECT_DIGEST") && p70.q.H(bundle.getString("com.anthropic.claude.notification.extra.SESSION_ACCOUNT_ID"), str)) {
                notificationManager.cancel(iL);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    public static void D(Context context, String str, String str2) {
        StatusBarNotification statusBarNotification;
        boolean z;
        Notification notification;
        Bundle bundle;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            Iterator it = p52.t.D9(new k32.c[]{new k32.c(str), new k32.c("")}).iterator();
            while (it.hasNext()) {
                String str3 = ((k32.c) it.next()).B;
                b6 b6Var = b6.B;
                String strK = b6.K(str3, str2);
                Object obj = bd.B;
                synchronized (bd.B) {
                    b6 b6Var2 = b6.B;
                    b6.BC(context, notificationManager, new g39.f(strK, (byte) 4));
                }
                notificationManager.cancel(L(str3, str2, ":project-digest"));
                StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
                Iterator it2 = p52.v.T(":other-session-asked", ":other-session-finished").iterator();
                while (it2.hasNext()) {
                    int iL = L(str3, str2, (String) it2.next());
                    synchronized (B) {
                        try {
                            activeNotifications.getClass();
                            int length = activeNotifications.length;
                            int i = 0;
                            while (true) {
                                statusBarNotification = null;
                                if (i >= length) {
                                    break;
                                }
                                statusBarNotification = activeNotifications[i];
                                if (statusBarNotification.getId() == iL) {
                                    break;
                                } else {
                                    i++;
                                }
                            }
                            if (statusBarNotification != null && (notification = statusBarNotification.getNotification()) != null && (bundle = notification.extras) != null && bundle.containsKey("com.anthropic.claude.notification.extra.HAS_ALERTED")) {
                                z = p70.q.H(bundle.getString("com.anthropic.claude.notification.extra.SESSION_ACCOUNT_ID"), str3);
                            }
                            if (B.remove(Integer.valueOf(iL)) != null || z) {
                                notificationManager.cancel(iL);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
    }

    public static br F(Context context, String str, String str2) {
        Object obj = bd.B;
        return (br) bd.B8(new bf(str, str2, context));
    }

    public static br G(Context context, String str, String str2) {
        Object obj = bd.B;
        return (br) bd.B8(new bf(context, str, str2));
    }

    public static void H() {
        HashMap map = B;
        synchronized (map) {
            map.clear();
        }
    }

    public static br J(Context context, String str, String str2, c3 c3Var) {
        br brVarB4;
        b6 b6Var = b6.B;
        Object obj = bd.B;
        synchronized (bd.B) {
            b6 b6Var2 = b6.B;
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            brVarB4 = null;
            if (notificationManager != null) {
                if (c3Var != null) {
                    b6.J(c3Var);
                }
                b6.G(context, notificationManager, null);
                brVarB4 = b6.B4(context, notificationManager, str, str2, b6.B8(notificationManager), null);
            }
        }
        return brVarB4;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0142  */
    /* JADX WARN: Code duplicated, block: B:106:0x015a  */
    /* JADX WARN: Code duplicated, block: B:107:0x015f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0177  */
    /* JADX WARN: Code duplicated, block: B:117:0x0180  */
    /* JADX WARN: Code duplicated, block: B:119:0x0183  */
    /* JADX WARN: Code duplicated, block: B:120:0x0186  */
    /* JADX WARN: Code duplicated, block: B:123:0x019a  */
    /* JADX WARN: Code duplicated, block: B:125:0x019e  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:150:0x0226  */
    /* JADX WARN: Code duplicated, block: B:17:0x003a A[PHI: r15
      0x003a: PHI (r15v6 boolean) = (r15v5 boolean), (r15v7 boolean) binds: [B:14:0x0035, B:16:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:189:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:252:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:25:0x0058  */
    /* JADX WARN: Code duplicated, block: B:265:0x0405  */
    /* JADX WARN: Code duplicated, block: B:272:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x009c A[EDGE_INSN: B:274:0x009c->B:42:0x009c BREAK  A[LOOP:0: B:37:0x008f->B:41:0x009a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x009c A[EDGE_INSN: B:275:0x009c->B:42:0x009c BREAK  A[LOOP:0: B:37:0x008f->B:41:0x009a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x005e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:39:0x0092  */
    /* JADX WARN: Code duplicated, block: B:41:0x009a A[LOOP:0: B:37:0x008f->B:41:0x009a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00df  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:87:0x011a  */
    /* JADX WARN: Code duplicated, block: B:88:0x011d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0120  */
    /* JADX WARN: Code duplicated, block: B:99:0x013d  */
    /* JADX WARN: Instruction removed from duplicated block: B:125:0x019e, please report this as an issue */
    public static bs K(final AnthropicFirebaseMessagingService anthropicFirebaseMessagingService, final bl blVar, final kk kkVar) {
        boolean z;
        String strConcat;
        fs fsVar;
        boolean z8;
        String str;
        String str2;
        String str3;
        int iOrdinal;
        bt btVar;
        f fVar;
        boolean z10;
        String str4;
        String str5;
        int iL;
        Bundle bundle;
        StatusBarNotification[] statusBarNotificationArrB8;
        int length;
        int i;
        StatusBarNotification statusBarNotification;
        Notification notification;
        bc_ bc_VarBV;
        HashMap map;
        bh bhVar;
        boolean z11;
        boolean z12;
        String strB;
        f fVarB38;
        f fVarB;
        String str6;
        p4.q qVarB0;
        Bundle bundle2;
        boolean z13;
        String strB3;
        Bundle bundleB;
        String str7;
        Long l;
        String str8;
        boolean z14;
        boolean zB39;
        Long l52;
        String str9;
        boolean z15;
        Bundle bundle3;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final c4 c4Var = c4.C;
        final NotificationManager notificationManager = (NotificationManager) anthropicFirebaseMessagingService.getSystemService(NotificationManager.class);
        if (notificationManager == null) {
            return new bs();
        }
        g39.r rVar = blVar.KJ;
        if (rVar == null || !((iOrdinal = rVar.ordinal()) == 1 || iOrdinal == 5)) {
            final bt btVar2 = blVar.KG;
            final Intent intentB38 = f07.t.CH(blVar).B38(anthropicFirebaseMessagingService, blVar.JX, blVar.JZ, blVar.K0, blVar.KR);
            if (btVar2 != null) {
                intentB38.putExtra("com.anthropic.claude.intent.extra.NOTIFICATION_GROUP_KEY", btVar2.B);
            }
            String str10 = null;
            if (btVar2 != null && (str3 = btVar2.G) != null) {
                dd ddVar = new dd(str3);
                if (blVar.KC || blVar.K6 != null) {
                    ddVar = null;
                }
                if (ddVar != null) {
                    str10 = ddVar.B;
                }
            }
            final String str11 = null;
            if (str10 != null) {
                dd ddVar2 = new dd(str10);
                if (!blVar.KH) {
                    ddVar2 = null;
                }
                if (ddVar2 != null) {
                    str11 = ddVar2.B;
                }
            }
            if (blVar.KJ != g39.r.COORDINATOR_REPLY) {
                String str12 = blVar.JX;
                if (btVar2 == null || (str2 = btVar2.D) == null) {
                    str2 = null;
                }
                z = str12.equals(str2);
            }
            final String str13 = null;
            if (str11 != null) {
                dd ddVar3 = new dd(str11);
                if (!z) {
                    ddVar3 = null;
                }
                if (ddVar3 != null) {
                    str13 = ddVar3.B;
                }
            }
            String str14 = blVar.JZ;
            if (p79.x.D1(str14)) {
                str14 = null;
            }
            if (str14 == null) {
                str14 = null;
            }
            String str15 = blVar.JX;
            if (str13 != null) {
                strConcat = ":thread:".concat(str13);
            } else if (blVar.KL && blVar.K6 == null) {
                strConcat = ":browser-card";
            } else {
                strConcat = blVar.KC ? ":mentioned" : "";
            }
            if (str14 == null) {
                str14 = null;
            }
            if (str14 == null) {
                str14 = "";
            }
            final int iL2 = L(str14, j77.z.C0(str15), strConcat);
            SecureRandom secureRandom = c3.D;
            final c3 c3VarDZ = ds.DZ(iL2);
            c3VarDZ.D(intentB38);
            g39.v vVar = blVar.KZ;
            if (btVar2 != null) {
                vVar = null;
            }
            String str16 = blVar.JZ;
            db4 db4Var = (vVar == null || str16 == null || p79.x.D1(str16)) ? null : new db4(vVar, str16, c3VarDZ);
            if (db4Var != null) {
                db4Var.X(intentB38);
            }
            final PendingIntent activity = PendingIntent.getActivity(anthropicFirebaseMessagingService, iL2, intentB38, 201326592);
            final p4.q qVar = new p4.q(anthropicFirebaseMessagingService, g39.q.K(anthropicFirebaseMessagingService, blVar.K4));
            qVar.G = p4.q.H(blVar.K1);
            qVar.S(16, true);
            qVar.J = activity;
            qVar.M = 1;
            String str17 = blVar.JZ;
            String str18 = blVar.K0;
            if (btVar2 == null) {
                g39.b4 b4Var = g39.b4.B;
                fsVar = new fs(str17, g39.b5.B3(g39.b4.C(str17, str18, iL2)), null, (byte) 2);
            } else {
                fsVar = new fs(str17, null, str18, (byte) 2);
            }
            g39.b5.H(qVar, fsVar);
            Bundle bundle4 = new Bundle();
            Object obj = bd.B;
            bundle4.putString("com.anthropic.claude.notification.extra.SESSION_ID_HASH", g18.g.B(j77.z.C0(blVar.JX)));
            qVar.D(bundle4);
            if (db4Var != null) {
                db4Var.B6(anthropicFirebaseMessagingService, qVar);
            }
            if (btVar2 != null) {
                b6 b6Var = b6.B;
                qVar.W = b6.K(blVar.JZ, btVar2.B);
                qVar.BF.deleteIntent = b6.B(anthropicFirebaseMessagingService, blVar.JZ, btVar2.B, iL2, c3VarDZ);
                Bundle bundle5 = new Bundle();
                bundle5.putString("com.anthropic.claude.notification.extra.SESSION_KEY", blVar.JX);
                bundle5.putString("com.anthropic.claude.notification.extra.SESSION_NOTIF_GROUP_ID", btVar2.B);
                String str19 = btVar2.F;
                if (str19 == null) {
                    str19 = null;
                }
                bundle5.putString("com.anthropic.claude.notification.extra.SESSION_NOTIF_PROJECT_ID", str19);
                bundle5.putString("com.anthropic.claude.notification.extra.SESSION_APP_PAGE", btVar2.M);
                if (blVar.K3 == g39.s.CODE_REQUIRES_ACTION || blVar.KJ == g39.r.THREAD_WAITS_ON_YOU || blVar.KC || blVar.KL) {
                    z8 = true;
                } else {
                    z8 = false;
                    if (z && str13 == null) {
                        z8 = true;
                    }
                }
                bundle5.putBoolean("com.anthropic.claude.notification.extra.OUTLASTS_OLD_NEWS", z8);
                String str20 = str11;
                if (str11 == null) {
                    str20 = null;
                }
                bundle5.putString("com.anthropic.claude.notification.extra.SESSION_NOTIF_THREAD_ID", str20);
                if (str10 != null) {
                    dd ddVar4 = new dd(str10);
                    if (z) {
                        ddVar4 = null;
                    }
                    str = ddVar4 != null ? ddVar4.B : null;
                    if (str == null) {
                        str = null;
                    }
                } else {
                    str = null;
                }
                bundle5.putString("com.anthropic.claude.notification.extra.SESSION_OWN_THREAD_ID", str);
                bundle5.putBoolean("com.anthropic.claude.notification.extra.SESSION_IS_COWORK", blVar.KB);
                bundle5.putString("com.anthropic.claude.notification.extra.NOTIF_GROUP_NAME", btVar2.C);
                String str21 = btVar2.D;
                if (str21 == null) {
                    str21 = null;
                }
                bundle5.putString("com.anthropic.claude.notification.extra.NOTIF_OVERVIEW_SESSION_ID", str21);
                qVar.D(bundle5);
            }
            return (bs) bd.B8(new p69.b() { // from class: g42.bg
                /* JADX WARN: Code duplicated, block: B:100:0x029d  */
                /* JADX WARN: Code duplicated, block: B:154:0x03e8  */
                /* JADX WARN: Code duplicated, block: B:205:0x0505  */
                /* JADX WARN: Code duplicated, block: B:215:0x051c  */
                /* JADX WARN: Code duplicated, block: B:287:0x06af  */
                /* JADX WARN: Code duplicated, block: B:292:0x06b7  */
                /* JADX WARN: Code duplicated, block: B:365:0x0829  */
                /* JADX WARN: Code duplicated, block: B:37:0x009b  */
                /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // p69.b
                public final Object invoke() {
                    StatusBarNotification statusBarNotification2;
                    String group;
                    bc_ bc_VarBK;
                    int color;
                    Long lValueOf;
                    boolean z16;
                    StatusBarNotification statusBarNotification3;
                    p4.bs bsVar;
                    CharSequence charSequence;
                    boolean z17;
                    boolean z18;
                    ShortcutInfo shortcutInfoL;
                    int iOrdinal2;
                    Integer numValueOf;
                    ArrayList arrayListR;
                    Long l53;
                    Bundle bundle6;
                    Bundle bundle7;
                    Bundle bundle8;
                    Bundle bundle9;
                    Object obj2 = bd.B;
                    p69.b bVar = kkVar;
                    NotificationManager notificationManager2 = notificationManager;
                    bl blVar2 = blVar;
                    p4.q qVar2 = qVar;
                    AnthropicFirebaseMessagingService anthropicFirebaseMessagingService2 = anthropicFirebaseMessagingService;
                    int i24 = iL2;
                    PendingIntent pendingIntent = activity;
                    long j = jCurrentTimeMillis;
                    bt btVar3 = btVar2;
                    String str22 = str13;
                    Intent intent = intentB38;
                    String str23 = str11;
                    c3 c3Var = c3VarDZ;
                    p80.x xVar = c4Var;
                    if (!((Boolean) bVar.invoke()).booleanValue()) {
                        return null;
                    }
                    b6 b6Var2 = b6.B;
                    StatusBarNotification[] statusBarNotificationArrB9 = b6.B8(notificationManager2);
                    int length2 = statusBarNotificationArrB9.length;
                    int i39 = 0;
                    while (true) {
                        statusBarNotification2 = null;
                        if (i39 >= length2) {
                            break;
                        }
                        statusBarNotification2 = statusBarNotificationArrB9[i39];
                        if (statusBarNotification2.getId() == i24) {
                            break;
                        }
                        i39++;
                    }
                    Notification notification2 = statusBarNotification2 != null ? statusBarNotification2.getNotification() : null;
                    if (notification2 == null || (bundle9 = notification2.extras) == null || (group = bundle9.getString("com.anthropic.claude.notification.extra.SESSION_NOTIF_GROUP_ID")) == null) {
                        group = null;
                        if (notification2 != null) {
                            group = notification2.getGroup();
                        }
                    }
                    bc_ bc_VarBV2 = null;
                    if (notification2 != null && (bundle8 = notification2.extras) != null) {
                        bc_VarBV2 = f07.bs.BV(bundle8);
                    }
                    if (notification2 == null || (bundle7 = notification2.extras) == null || (bc_VarBK = f07.bs.BK(bundle7)) == null) {
                        bc_VarBK = null;
                    } else if (!p70.q.H(group, btVar3 != null ? btVar3.B : null)) {
                        bc_VarBK = null;
                    }
                    int i100 = R.drawable.notification_small_icon;
                    if (bc_VarBV2 != null) {
                        i100 = bc_VarBV2.B;
                    }
                    qVar2.BF.icon = i100;
                    if (bc_VarBV2 != null) {
                        color = bc_VarBV2.C;
                    } else {
                        color = anthropicFirebaseMessagingService2.getColor(R.color._0_resource_name_obfuscated_res_0x7f06003d);
                    }
                    qVar2.B4 = color;
                    Bundle bundle10 = new Bundle();
                    if (bc_VarBV2 != null) {
                        f07.bs.C2(bundle10, bc_VarBV2);
                    }
                    if (btVar3 != null && bc_VarBK != null) {
                        f07.bs.C1(bundle10, bc_VarBK);
                    }
                    qVar2.D(bundle10);
                    b6 b6Var3 = b6.B;
                    b0 b0VarS = b6.S(i24, notification2);
                    if (notification2 == null || (bundle6 = notification2.extras) == null) {
                        lValueOf = null;
                    } else {
                        long j30 = bundle6.getLong("com.anthropic.claude.notification.extra.LATEST_PUSH_SENT_AT");
                        lValueOf = Long.valueOf(j30);
                        if (j30 <= 0) {
                            lValueOf = null;
                        }
                    }
                    Long l74 = (Long) p52.b2.CG(p52.t.C0(new Long[]{lValueOf, b0VarS != null ? b0VarS.K4 : null}));
                    Long l76 = (Long) p52.b2.CG(p52.t.C0(new Long[]{l74, blVar2.K9}));
                    q qVar3 = blVar2.K6;
                    if (qVar3 != null) {
                        String str24 = blVar2.JX;
                        String str25 = blVar2.JZ;
                        String str26 = blVar2.K0;
                        String str27 = blVar2.K1;
                        String str28 = blVar2.K2;
                        g39.s sVar = blVar2.K3;
                        String str29 = blVar2.KR;
                        pendingIntent.getClass();
                        boolean z19 = blVar2.KV;
                        boolean z20 = blVar2.KN;
                        s sVarCH = f07.t.CH(blVar2);
                        boolean z21 = blVar2.KL;
                        RemoteViews remoteViews = new RemoteViews(anthropicFirebaseMessagingService2.getPackageName(), R.layout._0_resource_name_obfuscated_res_0x7f0e02ea);
                        remoteViews.setTextViewText(R.id.ccr_title, str27);
                        String str30 = str28;
                        if (p79.x.D1(str28)) {
                            str30 = null;
                        }
                        if (str30 != null) {
                            remoteViews.setTextViewText(R.id.ccr_context, str30);
                            remoteViews.setViewVisibility(R.id.ccr_context, 0);
                        }
                        String strConcat2 = qVar3.F;
                        if (strConcat2 != null) {
                            if (p79.x.D1(strConcat2)) {
                                strConcat2 = null;
                            }
                            if (strConcat2 != null) {
                                if (p70.q.H(qVar3.D, "Bash")) {
                                    strConcat2 = "$ ".concat(strConcat2);
                                }
                                remoteViews.setTextViewText(R.id.ccr_body, strConcat2);
                                remoteViews.setViewVisibility(R.id.ccr_body, 0);
                            }
                        }
                        n nVar = qVar3.J;
                        if (nVar != null) {
                            if (nVar instanceof l) {
                                remoteViews.setTextViewText(R.id.ccr_details_heading, g35.f.F(anthropicFirebaseMessagingService2, R.string._0_resource_name_obfuscated_res_0x7f140670));
                                remoteViews.setViewVisibility(R.id.ccr_details_heading, 0);
                                remoteViews.setViewVisibility(R.id.ccr_details_rows, 0);
                                for (k kVar : ((l) nVar).B) {
                                    RemoteViews remoteViews2 = new RemoteViews(anthropicFirebaseMessagingService2.getPackageName(), R.layout._0_resource_name_obfuscated_res_0x7f0e02eb);
                                    SpannableString spannableString = new SpannableString(e8.l.X(kVar.B, ": ", kVar.C));
                                    spannableString.setSpan(new StyleSpan(1), 0, kVar.B.length(), 33);
                                    remoteViews2.setTextViewText(R.id.ccr_details_row, spannableString);
                                    remoteViews.addView(R.id.ccr_details_rows, remoteViews2);
                                }
                            } else if (nVar.equals(j.CH)) {
                                remoteViews.setTextViewText(R.id.ccr_details_note, g35.f.F(anthropicFirebaseMessagingService2, R.string._0_resource_name_obfuscated_res_0x7f140671));
                                remoteViews.setViewVisibility(R.id.ccr_details_note, 0);
                            } else if (nVar.equals(m.CH)) {
                                remoteViews.setTextViewText(R.id.ccr_details_note, g35.f.F(anthropicFirebaseMessagingService2, R.string._0_resource_name_obfuscated_res_0x7f140672));
                                remoteViews.setViewVisibility(R.id.ccr_details_note, 0);
                            } else {
                                o80.k.X();
                                return null;
                            }
                        }
                        qVar2.H = p4.q.H(str28);
                        qVar2.S(2, true);
                        qVar2.S(16, false);
                        qVar2.B9 = 86400000L;
                        qVar2.B5(new p4.w());
                        qVar2.B6 = remoteViews;
                        Bundle bundle11 = new Bundle();
                        bundle11.putBoolean("com.anthropic.claude.notification.extra.IS_CCR_PERMISSION_PROMPT", true);
                        qVar2.D(bundle11);
                        qVar2.D(q2.f.B(new p51.k("com.anthropic.claude.notification.extra.ITEM_ID", qVar3.L)));
                        String strC = b9.B.C(g51.p.B(s.class), sVarCH);
                        String strN = ss.N(str27, "\n", str28);
                        if (!qVar3.K) {
                            if (z19) {
                                if (p70.q.H(qVar3.D, "AskUserQuestion")) {
                                    pendingIntent = null;
                                }
                            } else if (qVar3.G != null && !dp.CN(anthropicFirebaseMessagingService2, strN)) {
                                pendingIntent = null;
                            } else if (!r.B(qVar3.D) && qVar3.G == null) {
                                String str31 = qVar3.D;
                                if (str31 == null || (!k27.b.J(str31) && !k27.b.G(str31) && !k27.b.K(str31))) {
                                    pendingIntent = null;
                                }
                            } else {
                                p69.n nVar2 = qVar3.G != null ? bm.CF : bn.CF;
                                Intent intentT = dp.T(anthropicFirebaseMessagingService2, str24, str25, str26, qVar3, i24, sVar, str29, "com.anthropic.claude.action.CCR_PERMISSION_APPROVE", strC);
                                if (qVar3.G != null) {
                                    intentT.putExtra("com.anthropic.claude.intent.extra.CCR_APPROVE_CARD_TEXT", strN);
                                }
                                pendingIntent = (PendingIntent) nVar2.LN(anthropicFirebaseMessagingService2, intentT, 0, 201326592, new k32.c(str25), new dg(str26));
                            }
                        }
                        PendingIntent pendingIntent2 = pendingIntent;
                        if (pendingIntent != null && qVar3.G != null && !z19) {
                            remoteViews.setInt(R.id.ccr_title, "setMaxLines", Integer.MAX_VALUE);
                            remoteViews.setInt(R.id.ccr_context, "setMaxLines", Integer.MAX_VALUE);
                            remoteViews.setTextViewText(R.id.ccr_approve, g35.f.F(anthropicFirebaseMessagingService2, R.string._0_resource_name_obfuscated_res_0x7f1417ce));
                            remoteViews.setViewVisibility(R.id.ccr_approve, 0);
                            remoteViews.setOnClickPendingIntent(R.id.ccr_approve, pendingIntent2);
                        } else if (pendingIntent != null) {
                            boolean z22 = qVar3.K;
                            int i101 = R.string._0_resource_name_obfuscated_res_0x7f1417d3;
                            if (!z22 && !z19) {
                                i101 = R.string._0_resource_name_obfuscated_res_0x7f1417ce;
                            }
                            b05.bv bvVar = new b05.bv(g35.f.F(anthropicFirebaseMessagingService2, i101), pendingIntent2);
                            bvVar.D = true;
                            qVar2.C(bvVar.B());
                        }
                        String strF = g35.f.F(anthropicFirebaseMessagingService2, R.string._0_resource_name_obfuscated_res_0x7f1417d0);
                        PendingIntent broadcast = PendingIntent.getBroadcast(anthropicFirebaseMessagingService2, 0, dp.T(anthropicFirebaseMessagingService2, str24, str25, str26, qVar3, i24, sVar, str29, "com.anthropic.claude.action.CCR_PERMISSION_DENY", strC), 201326592);
                        broadcast.getClass();
                        qVar2.B(0, strF, broadcast);
                        if (!z21 && !z20) {
                            PendingIntent pendingIntentD = g39.b5.D(anthropicFirebaseMessagingService2, dp.T(anthropicFirebaseMessagingService2, str24, str25, str26, qVar3, i24, sVar, str29, "com.anthropic.claude.action.CCR_PERMISSION_DENY_WITH_COMMENT_AND_PROMPT_TAP", strC), 0, (Build.VERSION.SDK_INT < 31 ? 0 : 33554432) | 134217728, str25, str26);
                            p4.bv bvVar2 = new p4.bv("ccr_comment", g35.f.F(anthropicFirebaseMessagingService2, R.string._0_resource_name_obfuscated_res_0x7f14066e), null, true, 0, new Bundle(), new HashSet());
                            b05.bv bvVar3 = new b05.bv(g35.f.F(anthropicFirebaseMessagingService2, R.string._0_resource_name_obfuscated_res_0x7f14066f), pendingIntentD);
                            f1.V(bvVar3, bvVar2);
                            qVar2.C(bvVar3.B());
                        }
                        Bundle bundle12 = new Bundle();
                        bundle12.putString("com.anthropic.claude.notification.extra.CCR_PROMPT_KEY", g18.g.B(qVar3.B));
                        qVar2.D(bundle12);
                        shortcutInfoL = null;
                    } else {
                        boolean z23 = blVar2.KJ == g39.r.THREAD_WAITS_ON_YOU;
                        Long l80 = blVar2.K9;
                        if (l80 != null && l74 != null) {
                            z16 = l80.longValue() < l74.longValue();
                        }
                        Object obj3 = bd.B;
                        String str32 = blVar2.K1;
                        v vVar2 = blVar2.K7;
                        String str33 = blVar2.K2;
                        String strT = str33;
                        if (vVar2 != null && (strT = k33.t.T(str33)) == null) {
                            strT = "";
                        }
                        v vVar3 = blVar2.K7;
                        SpannableStringBuilder spannableStringBuilder = null;
                        if (vVar3 != null) {
                            spannableStringBuilder = new SpannableStringBuilder();
                            for (t tVar : vVar3.G) {
                                if (spannableStringBuilder.length() > 0) {
                                    spannableStringBuilder.append('\n');
                                }
                                int length3 = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) tVar.B);
                                spannableStringBuilder.setSpan(new StyleSpan(1), length3, spannableStringBuilder.length(), 33);
                                String str34 = tVar.C;
                                if (str34 != null) {
                                    spannableStringBuilder.append((CharSequence) ": ").append((CharSequence) str34);
                                }
                            }
                            Object obj4 = bd.B;
                            spannableStringBuilder.setSpan(new Annotation("questionOptions", bd.B0(vVar3.B, vVar3.D)), 0, spannableStringBuilder.length(), 33);
                        }
                        String strF2 = blVar2.K5;
                        String str35 = blVar2.KD;
                        String str36 = blVar2.KF;
                        Set set = g39.t.B;
                        g39.s sVar2 = blVar2.K3;
                        g39.r rVar2 = blVar2.KJ;
                        if (rVar2 == null || ((iOrdinal2 = rVar2.ordinal()) != 1 && iOrdinal2 != 5)) {
                            g39.s sVar3 = g39.s.HEARTH_SESSION_MENTIONED;
                        }
                        IconCompat iconCompatD = blVar2.KS;
                        int length4 = statusBarNotificationArrB9.length;
                        int i102 = 0;
                        while (true) {
                            statusBarNotification3 = null;
                            if (i102 >= length4) {
                                break;
                            }
                            statusBarNotification3 = statusBarNotificationArrB9[i102];
                            if (statusBarNotification3.getId() == i24) {
                                break;
                            }
                            i102++;
                        }
                        p4.b4 b4VarJ = statusBarNotification3 != null ? p4.b4.J(statusBarNotification3.getNotification()) : null;
                        if (str35 != null) {
                            bsVar = new p4.bs();
                            bsVar.B = str35;
                            bsVar.C = null;
                            bsVar.D = null;
                            bsVar.F = str36;
                            bsVar.G = false;
                            bsVar.H = false;
                        } else {
                            if (iconCompatD == null) {
                                iconCompatD = null;
                                if (b4VarJ != null) {
                                    String string = anthropicFirebaseMessagingService2.getApplicationInfo().loadLabel(anthropicFirebaseMessagingService2.getPackageManager()).toString();
                                    Iterator it = new p52.bn(b4VarJ.G).iterator();
                                    do {
                                        p52.bm bmVar = (p52.bm) it;
                                        iconCompatD = null;
                                        if (!bmVar.CG.hasPrevious()) {
                                            break;
                                        }
                                        p4.bs bsVar2 = ((p4.b3) bmVar.CG.previous()).D;
                                        if (bsVar2 != null) {
                                            if (bsVar2.F == null) {
                                                CharSequence charSequence2 = bsVar2.B;
                                                if (!p70.q.H(charSequence2 != null ? charSequence2.toString() : null, string)) {
                                                    bsVar2 = null;
                                                }
                                            } else {
                                                bsVar2 = null;
                                            }
                                            if (bsVar2 != null) {
                                                iconCompatD = bsVar2.C;
                                            }
                                        }
                                    } while (iconCompatD == null);
                                    if (iconCompatD == null) {
                                        iconCompatD = null;
                                    } else {
                                        int iC0 = iconCompatD.B;
                                        if (iC0 == -1) {
                                            iC0 = jk.C0(iconCompatD.C);
                                        }
                                        if (iC0 == 2) {
                                            iconCompatD = null;
                                        }
                                    }
                                }
                            }
                            CharSequence charSequenceLoadLabel = anthropicFirebaseMessagingService2.getApplicationInfo().loadLabel(anthropicFirebaseMessagingService2.getPackageManager());
                            if (iconCompatD == null) {
                                iconCompatD = IconCompat.D(anthropicFirebaseMessagingService2, R.drawable.notification_sender_avatar);
                            }
                            bsVar = new p4.bs();
                            bsVar.B = charSequenceLoadLabel;
                            bsVar.C = iconCompatD;
                            bsVar.D = null;
                            bsVar.F = null;
                            bsVar.G = false;
                            bsVar.H = false;
                        }
                        if (b4VarJ != null) {
                            p4.b3 b3Var = (p4.b3) p52.b2.CF(b4VarJ.G);
                            if (b3Var == null || spannableStringBuilder == null || bd.C(b3Var, "question").isEmpty()) {
                                b3Var = null;
                            }
                            ArrayList arrayList = b4VarJ.G;
                            ArrayList arrayList2 = new ArrayList();
                            int size = arrayList.size();
                            int i103 = 0;
                            while (i103 < size) {
                                Object obj5 = arrayList.get(i103);
                                i103++;
                                p4.b3 b3Var2 = (p4.b3) obj5;
                                b3Var2.getClass();
                                if (!bd.C(b3Var2, "questionOptions").isEmpty() || bd.P(b3Var2) || b3Var2 == b3Var || (z23 && !bd.C(b3Var2, "threadWaiting").isEmpty())) {
                                    arrayList2.add(obj5);
                                }
                            }
                            ArrayList arrayList3 = b4VarJ.G;
                            ArrayList arrayList4 = new ArrayList();
                            int size2 = arrayList3.size();
                            int i104 = 0;
                            while (i104 < size2) {
                                Object obj6 = arrayList3.get(i104);
                                i104++;
                                if (!arrayList2.contains((p4.b3) obj6)) {
                                    arrayList4.add(obj6);
                                }
                            }
                            ArrayList arrayListB9 = bd.B9(arrayList4);
                            if (arrayListB9.size() != b4VarJ.G.size()) {
                                b4VarJ = bd.B7(b4VarJ, arrayListB9);
                                break;
                            }
                            Iterable iterableQ = p52.v.Q(arrayListB9);
                            if (!(iterableQ instanceof Collection) || !((Collection) iterableQ).isEmpty()) {
                                Iterator it2 = iterableQ.iterator();
                                while (((p76.m) it2).CH) {
                                    int iNextInt = ((p52.bh) it2).nextInt();
                                    if (arrayListB9.get(iNextInt) != b4VarJ.G.get(iNextInt)) {
                                        b4VarJ = bd.B7(b4VarJ, arrayListB9);
                                        break;
                                    }
                                }
                            }
                        } else {
                            b4VarJ = null;
                        }
                        if (b4VarJ == null) {
                            if (strF2 == null) {
                                strF2 = g35.f.F(anthropicFirebaseMessagingService2, R.string._0_resource_name_obfuscated_res_0x7f141805);
                            }
                            p4.bs bsVar3 = new p4.bs();
                            bsVar3.B = strF2;
                            bsVar3.C = null;
                            bsVar3.D = null;
                            bsVar3.F = null;
                            bsVar3.G = false;
                            bsVar3.H = false;
                            b4VarJ = new p4.b4(bsVar3);
                        }
                        if (str35 == null) {
                            CharSequence charSequence3 = bsVar.B;
                            if (str32.equals(charSequence3 != null ? charSequence3.toString() : null)) {
                                str32 = null;
                            }
                        }
                        b4VarJ.K = str32;
                        Set setX = bd.X(btVar3);
                        if (spannableStringBuilder != null) {
                            b4VarJ.G(bd.T(spannableStringBuilder, setX), j, bsVar);
                        }
                        String str37 = strT;
                        if (z23) {
                            SpannableString spannableString2 = new SpannableString(str37);
                            spannableString2.setSpan(new Annotation("threadWaiting", ""), 0, spannableString2.length(), 33);
                            charSequence = spannableString2;
                        } else {
                            charSequence = str37;
                            if (spannableStringBuilder != null) {
                                SpannableString spannableString3 = new SpannableString(str37);
                                spannableString3.setSpan(new Annotation("question", ""), 0, spannableString3.length(), 33);
                                charSequence = spannableString3;
                            }
                        }
                        b4VarJ.G(bd.T(charSequence, setX), j, bsVar);
                        Object obj7 = bd.B;
                        qVar2.B5(b4VarJ);
                        qVar2.K(!bd.B5(b4VarJ));
                        if (blVar2.KC) {
                            z17 = true;
                            if (blVar2.KF == null) {
                                if ((btVar3 != null ? btVar3.G : null) == null) {
                                    z17 = false;
                                }
                            }
                        } else {
                            z17 = false;
                        }
                        if (blVar2.KM) {
                            z18 = z16 ? false : true;
                        }
                        if (str22 == null && !z17 && !z18 && !blVar2.KL) {
                            if (!blVar2.KN) {
                                String str38 = blVar2.JX;
                                String str39 = blVar2.JZ;
                                String str40 = blVar2.K0;
                                g39.s sVar4 = blVar2.K3;
                                String str41 = blVar2.KR;
                                pendingIntent.getClass();
                                qVar2.C(bd.J(anthropicFirebaseMessagingService2, str38, str39, str40, i24, sVar4, str41, pendingIntent, blVar2.K7, blVar2.KB));
                            }
                            if (blVar2.KW && blVar2.K7 == null && !blVar2.KB) {
                                g16.m mVar = g16.q.C;
                                if ((mVar != null ? (c5) mVar.J().J(c5.class, null) : null) != null) {
                                    String str42 = blVar2.JX;
                                    String strF3 = g35.f.F(anthropicFirebaseMessagingService2, R.string._0_resource_name_obfuscated_res_0x7f1417d4);
                                    Intent intentPutExtra = new Intent(intent).putExtra("com.anthropic.claude.intent.extra.CREDITS_OFFER", true);
                                    intentPutExtra.getClass();
                                    f07.bb.BK(qVar2, anthropicFirebaseMessagingService2, strF3, intentPutExtra, "claude-credits-offer", str42, "credits_offer:", i24 ^ 1129465156);
                                }
                            }
                            if (blVar2.KX) {
                                g16.m mVar2 = g16.q.C;
                                if ((mVar2 != null ? (c6) mVar2.J().J(c6.class, null) : null) != null) {
                                    f07.bb.BK(qVar2, anthropicFirebaseMessagingService2, g35.f.F(anthropicFirebaseMessagingService2, R.string._0_resource_name_obfuscated_res_0x7f1417d1), new Intent(intent), "claude-publish-offer", blVar2.JX, "publish_offer:", i24 ^ 1347764812);
                                }
                            }
                        }
                        shortcutInfoL = f07.b.L(qVar2, anthropicFirebaseMessagingService2, i24, blVar2.K1, b4VarJ, blVar2.KS, intent);
                    }
                    Long l100 = blVar2.K9;
                    Long lValueOf2 = null;
                    if (l100 != null) {
                        long jLongValue = l100.longValue();
                        long jLongValue2 = jLongValue;
                        if (b0VarS != null && (l53 = b0VarS.K4) != null) {
                            jLongValue2 = l53.longValue();
                        }
                        lValueOf2 = Long.valueOf(Math.max(jLongValue, jLongValue2));
                    }
                    String strK = null;
                    if (btVar3 != null) {
                        b6 b6Var4 = b6.B;
                        strK = b6.K(blVar2.JZ, btVar3.B);
                    }
                    bx bxVar = blVar2.K8;
                    if (blVar2.K6 != null || str23 != null) {
                        numValueOf = null;
                    } else if (bxVar != null && btVar3 != null && p70.q.H(lValueOf2, blVar2.K9)) {
                        if (bxVar instanceof bv) {
                            b6 b6Var5 = b6.B;
                            arrayListR = b6.Q(statusBarNotificationArrB9, blVar2.JZ);
                        } else {
                            b6 b6Var6 = b6.B;
                            arrayListR = b6.R(statusBarNotificationArrB9, blVar2.JZ, btVar3.B);
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size3 = arrayListR.size();
                        int i105 = 0;
                        while (i105 < size3) {
                            Object obj8 = arrayListR.get(i105);
                            i105++;
                            if (((b0) obj8).JX != i24) {
                                arrayList5.add(obj8);
                            }
                        }
                        int count = bxVar.getCount();
                        int size4 = arrayList5.size();
                        int i106 = 0;
                        int i107 = 0;
                        while (i106 < size4) {
                            Object obj9 = arrayList5.get(i106);
                            i106++;
                            int i108 = ((b0) obj9).K3;
                            if (i108 < 1) {
                                i108 = 1;
                            }
                            i107 += i108;
                        }
                        int i109 = count - i107;
                        if (i109 < 1) {
                            i109 = 1;
                        }
                        numValueOf = Integer.valueOf(i109);
                    } else if (b0VarS == null) {
                        numValueOf = null;
                    } else {
                        if (!p70.q.H(b0VarS.K2, strK)) {
                            b0VarS = null;
                        }
                        if (b0VarS != null) {
                            numValueOf = Integer.valueOf(b0VarS.K3);
                        } else {
                            numValueOf = null;
                        }
                    }
                    if (lValueOf2 != null) {
                        long jLongValue3 = lValueOf2.longValue();
                        Bundle bundle13 = new Bundle();
                        bundle13.putLong("com.anthropic.claude.notification.extra.PUSH_SENT_AT", jLongValue3);
                        qVar2.D(bundle13);
                    }
                    if (l76 != null) {
                        long jLongValue4 = l76.longValue();
                        Bundle bundle14 = new Bundle();
                        bundle14.putLong("com.anthropic.claude.notification.extra.LATEST_PUSH_SENT_AT", jLongValue4);
                        qVar2.D(bundle14);
                    }
                    if (numValueOf != null) {
                        qVar2.L = numValueOf.intValue();
                    }
                    boolean zC = g39.q.C(anthropicFirebaseMessagingService2, blVar2.K4);
                    b6 b6Var7 = b6.B;
                    Notification notificationF = qVar2.F();
                    notificationF.getClass();
                    b6.W(anthropicFirebaseMessagingService2, notificationManager2, c3Var, notificationF, xVar, zC, statusBarNotificationArrB9, blVar2.KZ != null, shortcutInfoL);
                    if (!zC) {
                        return new bs();
                    }
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    if (btVar3 != null) {
                        try {
                            br brVar = (br) new k1(anthropicFirebaseMessagingService2, notificationManager2, blVar2, btVar3, statusBarNotificationArrB9, i24, str23, bc_VarBK).invoke();
                            if (brVar != null) {
                                arrayList6.add(brVar);
                            }
                        } catch (SecurityException e) {
                            arrayList7.add(e);
                        }
                    }
                    if (group != null) {
                        String str43 = group;
                        if (!str43.equals(btVar3 != null ? btVar3.B : null)) {
                            try {
                                br brVarB4 = b6.B4(anthropicFirebaseMessagingService2, notificationManager2, blVar2.JZ, str43, statusBarNotificationArrB9, Integer.valueOf(i24));
                                if (brVarB4 != null) {
                                    arrayList6.add(brVarB4);
                                }
                            } catch (SecurityException e14) {
                                arrayList7.add(e14);
                            }
                        }
                    }
                    return new bs(arrayList6, arrayList7);
                }
            });
        }
        g39.r rVar2 = blVar.KJ;
        boolean zBooleanValue = true;
        if (rVar2 != null) {
            int iOrdinal2 = rVar2.ordinal();
            boolean z16 = true;
            if (iOrdinal2 != 1) {
                z16 = false;
                if (iOrdinal2 == 5) {
                    btVar = blVar.KG;
                    fVar = blVar.KQ;
                    z10 = false;
                    if (!fVar.B39() && !p70.q.H(fVar.B, "asked")) {
                        z10 = true;
                    }
                    if (btVar != null || (str4 = btVar.B) == null) {
                        str4 = blVar.JX;
                    }
                    String str22 = blVar.JZ;
                    if (z16) {
                        str5 = ":project-digest";
                    } else if (z10) {
                        str5 = ":other-session-finished";
                    } else {
                        str5 = ":other-session-asked";
                    }
                    iL = L(str22, str4, str5);
                    PendingIntent activity2 = PendingIntent.getActivity(anthropicFirebaseMessagingService, iL, f07.t.CH(blVar).B38(anthropicFirebaseMessagingService, blVar.JX, blVar.JZ, blVar.K0, blVar.KR), 201326592);
                    bundle = null;
                    if (z16 || blVar.KT) {
                        b6 b6Var2 = b6.B;
                        statusBarNotificationArrB8 = b6.B8(notificationManager);
                        length = statusBarNotificationArrB8.length;
                        i = 0;
                        while (true) {
                            statusBarNotification = null;
                            if (i >= length) {
                                break;
                            }
                            statusBarNotification = statusBarNotificationArrB8[i];
                            if (statusBarNotification.getId() == iL) {
                                break;
                            }
                            i++;
                        }
                        if (statusBarNotification != null && (notification = statusBarNotification.getNotification()) != null) {
                            bundle = notification.extras;
                        }
                    }
                    bc_VarBV = null;
                    if (bundle != null) {
                        bundle3 = bundle;
                        if (!blVar.KT) {
                            bundle3 = null;
                        }
                        if (bundle3 != null) {
                            bc_VarBV = f07.bs.BV(bundle3);
                        }
                    }
                    map = B;
                    synchronized (map) {
                        bhVar = (bh) map.get(Integer.valueOf(iL));
                        if (bhVar != null || p80.j.J(bhVar.C.B(), b6.F) > 0) {
                            bhVar = null;
                        }
                    }
                    z11 = false;
                    if (!z10) {
                        if (bhVar != null) {
                            z15 = bhVar.B;
                        } else {
                            z15 = false;
                            if (bundle != null && bundle.getBoolean("com.anthropic.claude.notification.extra.HAS_ALERTED")) {
                                z15 = true;
                            }
                        }
                        if (z15) {
                            z11 = true;
                        }
                    }
                    z12 = false;
                    if (!z16 && blVar.KP == b7.SOUND && !z11) {
                        z12 = true;
                    }
                    f fVar2 = blVar.KQ;
                    strB = null;
                    if (btVar != null && (str9 = btVar.L) != null) {
                        Object obj2 = bd.B;
                        strB = g18.g.B(j77.z.C0(str9));
                    }
                    fVarB38 = f.B38(fVar2, strB, 3);
                    if (bhVar != null) {
                        fVarB = bhVar.D;
                    } else {
                        fVarB = null;
                        if (bundle != null) {
                            fVarB = B(bundle);
                        }
                    }
                    if (fVarB != null && (fVarB38.B39() || p70.q.H(fVarB38.B, "asked"))) {
                        if (fVarB38.B39()) {
                            zB39 = fVarB.B39();
                        } else {
                            zB39 = false;
                            if (p70.q.H(fVarB.B, fVarB38.B) && p70.q.H(fVarB.D, fVarB38.D)) {
                                zB39 = true;
                            }
                        }
                        if (!zB39) {
                            fVarB38 = f.B38(fVarB38, null, 3);
                        } else if (fVarB38.C != null || (l52 = fVarB.C) == null) {
                            fVarB38 = f.B38(fVarB38, null, 5);
                        } else if (l52.longValue() > fVarB38.C.longValue()) {
                            fVarB38 = fVarB;
                        }
                    }
                    b6 b6Var3 = b6.B;
                    if (z16) {
                        str6 = null;
                        if (btVar != null) {
                            str6 = btVar.C;
                        }
                    } else {
                        str6 = blVar.K1;
                    }
                    qVarB0 = b6.B0(anthropicFirebaseMessagingService, str6, bc_VarBV, null, 8);
                    bundle2 = new Bundle();
                    bundle2.putBoolean("com.anthropic.claude.notification.extra.IS_PROJECT_DIGEST", z16);
                    if (!z16) {
                        if (!z11) {
                            z14 = z12;
                        }
                        bundle2.putBoolean("com.anthropic.claude.notification.extra.HAS_ALERTED", z14);
                    }
                    if (!z16 && (str8 = fVarB38.B) != null) {
                        bundle2.putString("com.anthropic.claude.notification.extra.ASKED_KIND", str8);
                    }
                    if (!z16 && (l = fVarB38.C) != null) {
                        bundle2.putLong("com.anthropic.claude.notification.extra.ASKED_CREATED_AT", l.longValue());
                    }
                    if (!z16 && (str7 = fVarB38.D) != null) {
                        bundle2.putString("com.anthropic.claude.notification.extra.ASKED_SESSION", str7);
                    }
                    qVarB0.D(bundle2);
                    if (bc_VarBV != null) {
                        Bundle bundle6 = new Bundle();
                        f07.bs.C2(bundle6, bc_VarBV);
                        qVarB0.D(bundle6);
                    }
                    qVarB0.H = p4.q.H(blVar.K2);
                    p4.p pVar = new p4.p(false);
                    pVar.H = p4.q.H(blVar.K2);
                    qVarB0.B5(pVar);
                    qVarB0.J = activity2;
                    qVarB0.S(16, true);
                    z13 = false;
                    if (!z16 && !z12) {
                        z13 = true;
                    }
                    qVarB0.BG = z13;
                    qVarB0.S(8, !z12);
                    String str23 = blVar.JZ;
                    String str24 = blVar.K0;
                    g39.b4 b4Var2 = g39.b4.B;
                    strB3 = g39.b5.B3(g39.b4.C(str23, str24, iL));
                    bundleB = q2.f.B(new p51.k("com.anthropic.claude.notification.extra.SESSION_ACCOUNT_ID", str23));
                    if (strB3 != null) {
                        bundleB.putString("com.anthropic.claude.notification.extra.SESSION_ORGANIZATION_STAMP", strB3);
                    }
                    qVarB0.D(bundleB);
                    Notification notificationF = qVarB0.F();
                    notificationF.getClass();
                    Object obj3 = bd.B;
                    zBooleanValue = ((Boolean) bd.B8(new g39.b(kkVar, anthropicFirebaseMessagingService, notificationManager, iL, notificationF, c4Var, z16, z11, z12, fVarB38, z10, blVar, str4))).booleanValue();
                }
            } else {
                btVar = blVar.KG;
                fVar = blVar.KQ;
                z10 = false;
                if (!fVar.B39()) {
                    z10 = true;
                }
                if (btVar != null) {
                    str4 = blVar.JX;
                } else {
                    str4 = blVar.JX;
                }
                String str25 = blVar.JZ;
                if (z16) {
                    str5 = ":project-digest";
                } else if (z10) {
                    str5 = ":other-session-finished";
                } else {
                    str5 = ":other-session-asked";
                }
                iL = L(str25, str4, str5);
                PendingIntent activity3 = PendingIntent.getActivity(anthropicFirebaseMessagingService, iL, f07.t.CH(blVar).B38(anthropicFirebaseMessagingService, blVar.JX, blVar.JZ, blVar.K0, blVar.KR), 201326592);
                bundle = null;
                if (z16) {
                    b6 b6Var4 = b6.B;
                    statusBarNotificationArrB8 = b6.B8(notificationManager);
                    length = statusBarNotificationArrB8.length;
                    i = 0;
                    while (true) {
                        statusBarNotification = null;
                        if (i >= length) {
                            break;
                            break;
                        }
                        statusBarNotification = statusBarNotificationArrB8[i];
                        if (statusBarNotification.getId() == iL) {
                            break;
                            break;
                        }
                        i++;
                    }
                    if (statusBarNotification != null) {
                        bundle = notification.extras;
                    }
                } else {
                    b6 b6Var5 = b6.B;
                    statusBarNotificationArrB8 = b6.B8(notificationManager);
                    length = statusBarNotificationArrB8.length;
                    i = 0;
                    while (true) {
                        statusBarNotification = null;
                        if (i >= length) {
                            break;
                            break;
                        }
                        statusBarNotification = statusBarNotificationArrB8[i];
                        if (statusBarNotification.getId() == iL) {
                            break;
                            break;
                        }
                        i++;
                    }
                    if (statusBarNotification != null) {
                        bundle = notification.extras;
                    }
                }
                bc_VarBV = null;
                if (bundle != null) {
                    bundle3 = bundle;
                    if (!blVar.KT) {
                        bundle3 = null;
                    }
                    if (bundle3 != null) {
                        bc_VarBV = f07.bs.BV(bundle3);
                    }
                }
                map = B;
                synchronized (map) {
                    bhVar = (bh) map.get(Integer.valueOf(iL));
                    if (bhVar != null) {
                        bhVar = null;
                    } else {
                        bhVar = null;
                    }
                    z11 = false;
                    if (!z10) {
                        if (bhVar != null) {
                            z15 = bhVar.B;
                        } else {
                            z15 = false;
                            if (bundle != null) {
                                z15 = true;
                            }
                        }
                        if (z15) {
                            z11 = true;
                        }
                    }
                    z12 = false;
                    if (!z16) {
                        z12 = true;
                    }
                    f fVar3 = blVar.KQ;
                    strB = null;
                    if (btVar != null) {
                        Object obj4 = bd.B;
                        strB = g18.g.B(j77.z.C0(str9));
                    }
                    fVarB38 = f.B38(fVar3, strB, 3);
                    if (bhVar != null) {
                        fVarB = bhVar.D;
                    } else {
                        fVarB = null;
                        if (bundle != null) {
                            fVarB = B(bundle);
                        }
                    }
                    if (fVarB != null) {
                        if (fVarB38.B39()) {
                            zB39 = fVarB.B39();
                        } else {
                            zB39 = false;
                            if (p70.q.H(fVarB.B, fVarB38.B)) {
                                zB39 = true;
                            }
                        }
                        if (!zB39) {
                            fVarB38 = f.B38(fVarB38, null, 3);
                        } else if (fVarB38.C != null) {
                            fVarB38 = f.B38(fVarB38, null, 5);
                        } else {
                            fVarB38 = f.B38(fVarB38, null, 5);
                        }
                    }
                    b6 b6Var6 = b6.B;
                    if (z16) {
                        str6 = null;
                        if (btVar != null) {
                            str6 = btVar.C;
                        }
                    } else {
                        str6 = blVar.K1;
                    }
                    qVarB0 = b6.B0(anthropicFirebaseMessagingService, str6, bc_VarBV, null, 8);
                    bundle2 = new Bundle();
                    bundle2.putBoolean("com.anthropic.claude.notification.extra.IS_PROJECT_DIGEST", z16);
                    if (!z16) {
                        if (!z11) {
                            if (z12) {
                            }
                        }
                        bundle2.putBoolean("com.anthropic.claude.notification.extra.HAS_ALERTED", z14);
                    }
                    if (!z16) {
                        bundle2.putString("com.anthropic.claude.notification.extra.ASKED_KIND", str8);
                    }
                    if (!z16) {
                        bundle2.putLong("com.anthropic.claude.notification.extra.ASKED_CREATED_AT", l.longValue());
                    }
                    if (!z16) {
                        bundle2.putString("com.anthropic.claude.notification.extra.ASKED_SESSION", str7);
                    }
                    qVarB0.D(bundle2);
                    if (bc_VarBV != null) {
                        Bundle bundle7 = new Bundle();
                        f07.bs.C2(bundle7, bc_VarBV);
                        qVarB0.D(bundle7);
                    }
                    qVarB0.H = p4.q.H(blVar.K2);
                    p4.p pVar2 = new p4.p(false);
                    pVar2.H = p4.q.H(blVar.K2);
                    qVarB0.B5(pVar2);
                    qVarB0.J = activity3;
                    qVarB0.S(16, true);
                    z13 = false;
                    if (!z16) {
                        z13 = true;
                    }
                    qVarB0.BG = z13;
                    qVarB0.S(8, !z12);
                    String str26 = blVar.JZ;
                    String str27 = blVar.K0;
                    g39.b4 b4Var3 = g39.b4.B;
                    strB3 = g39.b5.B3(g39.b4.C(str26, str27, iL));
                    bundleB = q2.f.B(new p51.k("com.anthropic.claude.notification.extra.SESSION_ACCOUNT_ID", str26));
                    if (strB3 != null) {
                        bundleB.putString("com.anthropic.claude.notification.extra.SESSION_ORGANIZATION_STAMP", strB3);
                    }
                    qVarB0.D(bundleB);
                    Notification notificationF2 = qVarB0.F();
                    notificationF2.getClass();
                    Object obj5 = bd.B;
                    zBooleanValue = ((Boolean) bd.B8(new g39.b(kkVar, anthropicFirebaseMessagingService, notificationManager, iL, notificationF2, c4Var, z16, z11, z12, fVarB38, z10, blVar, str4))).booleanValue();
                }
            }
        }
        if (zBooleanValue) {
            return new bs();
        }
        return null;
    }

    public static int L(String str, String str2, String str3) {
        return (str + ":" + str2 + str3).hashCode();
    }

    public static f M(NotificationManager notificationManager, int i, String str) {
        StatusBarNotification statusBarNotification;
        Notification notification;
        Bundle bundle;
        bh bhVar = (bh) B.get(Integer.valueOf(i));
        if (bhVar != null) {
            return bhVar.D;
        }
        StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
        activeNotifications.getClass();
        int length = activeNotifications.length;
        int i24 = 0;
        while (true) {
            statusBarNotification = null;
            if (i24 >= length) {
                break;
            }
            statusBarNotification = activeNotifications[i24];
            if (statusBarNotification.getId() == i) {
                break;
            }
            i24++;
        }
        if (statusBarNotification == null || (notification = statusBarNotification.getNotification()) == null || (bundle = notification.extras) == null) {
            return null;
        }
        if (!p70.q.H(bundle.getString("com.anthropic.claude.notification.extra.SESSION_ACCOUNT_ID"), str)) {
            bundle = null;
        }
        if (bundle != null) {
            return B(bundle);
        }
        return null;
    }

    public static LinkedHashSet N(String str, String str2) {
        Set<k32.c> setD9 = p52.t.D9(new k32.c[]{new k32.c(str), null});
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (k32.c cVar : setD9) {
            String str3 = cVar != null ? cVar.B : null;
            List<String> list = C;
            ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
            for (String str4 : list) {
                String str5 = str3;
                if (str3 == null) {
                    str5 = null;
                }
                if (str5 == null) {
                    str5 = "";
                }
                arrayList.add(Integer.valueOf(L(str5, j77.z.C0(str2), str4)));
            }
            p52.b7.BB(linkedHashSet, arrayList);
        }
        return linkedHashSet;
    }
}
