package g44;

import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.anthropic.claude.firebase.fcm.AnthropicFirebaseMessagingService;
import d44.cg;
import f04.ds;
import f16.db4;
import f44.fs;
import f44.kk;
import g18.g;
import g39.b4;
import g39.b5;
import g39.k;
import g39.v;
import g42.bd;
import g42.c3;
import java.security.SecureRandom;
import p70.q;
import p79.x;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    public static final k B = k.ROUTINES;

    public static void B(Context context, String str) {
        StatusBarNotification statusBarNotification;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            int iHashCode = "scheduled-task:".concat(str).hashCode();
            String strB = g.B(str);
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
                if (statusBarNotification.getId() == iHashCode) {
                    Bundle bundle = statusBarNotification.getNotification().extras;
                    if (q.H(bundle != null ? bundle.getString("com.anthropic.claude.notification.extra.TRIGGER_ID_HASH") : null, strB)) {
                        break;
                    }
                }
                i++;
            }
            if (statusBarNotification != null) {
                Object obj = bd.B;
                bd.M(context, statusBarNotification.getId());
            }
        }
    }

    public static boolean C(AnthropicFirebaseMessagingService anthropicFirebaseMessagingService, c cVar, kk kkVar) {
        int iHashCode = "scheduled-task:".concat(cVar.JZ).hashCode();
        String str = cVar.K0;
        String str2 = cVar.K1;
        b4 b4Var = b4.B;
        fs fsVar = new fs(str, b5.B3(b4.C(str, str2, iHashCode)), null, (byte) 2);
        SecureRandom secureRandom = c3.D;
        c3 c3VarDZ = ds.DZ(iHashCode);
        v vVar = cVar.K6;
        db4 db4Var = null;
        if (vVar != null && !x.D1(str)) {
            db4Var = new db4(vVar, str, c3VarDZ);
        }
        Object obj = bd.B;
        return ((Boolean) bd.B8(new cg(kkVar, anthropicFirebaseMessagingService, iHashCode, cVar, db4Var, fsVar, c3VarDZ, (byte) 5))).booleanValue();
    }
}
