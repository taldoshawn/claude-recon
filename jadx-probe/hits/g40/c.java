package g40;

import android.app.Notification;
import android.app.NotificationManager;
import android.net.Uri;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.anthropic.claude.firebase.fcm.AnthropicFirebaseMessagingService;
import d44.cg;
import f04.ds;
import f16.db4;
import f44.fs;
import f44.kk;
import f44.p6;
import g16.p;
import g39.b4;
import g39.b5;
import g39.k;
import g39.s;
import g42.b6;
import g42.bd;
import g42.c3;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p52.b2;
import p52.b3;
import p52.v;
import p69.j;
import p70.q;
import p79.x;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {
    public static final HashMap B = new HashMap();

    public static void B(NotificationManager notificationManager, j jVar) {
        HashMap map = B;
        Collection collectionValues = map.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (!((b) it.next()).B()) {
                it.remove();
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            b bVar = (b) entry.getValue();
            if (((Boolean) jVar.invoke(bVar.B, bVar.C)).booleanValue()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            notificationManager.cancel(((Number) it2.next()).intValue());
        }
        map.keySet().removeAll(setKeySet);
    }

    public static boolean C(AnthropicFirebaseMessagingService anthropicFirebaseMessagingService, d dVar, kk kkVar) {
        String str = dVar.G;
        s sVar = dVar.H;
        String str2 = dVar.F;
        String str3 = sVar.CF;
        Uri uri = dVar.D;
        List listT = v.T(str3, uri != null ? uri.toString() : null, str2);
        String str4 = dVar.M;
        if (dVar.P == null) {
            str4 = null;
        }
        int iHashCode = b2.CZ(listT, v.V(str4)).hashCode();
        String strB3 = null;
        if (str2 != null) {
            b4 b4Var = b4.B;
            strB3 = b5.B3(b4.C(str2, str, iHashCode));
        }
        int iHashCode2 = v.T(Integer.valueOf(iHashCode), strB3).hashCode();
        fs fsVar = null;
        if (str2 != null) {
            b4 b4Var2 = b4.B;
            fsVar = new fs(str2, b5.B3(b4.C(str2, str, iHashCode2)), null, (byte) 2);
        }
        SecureRandom secureRandom = c3.D;
        c3 c3VarDZ = ds.DZ(iHashCode2);
        g39.v vVar = dVar.R;
        db4 db4Var = null;
        if (vVar != null && str2 != null && !x.D1(str2)) {
            db4Var = new db4(vVar, str2, c3VarDZ);
        }
        Object obj = bd.B;
        return ((Boolean) bd.B8(new cg((Object) kkVar, (p) anthropicFirebaseMessagingService, iHashCode2, (Object) dVar, (Object) db4Var, (Object) fsVar, (Object) c3VarDZ, (byte) 4))).booleanValue();
    }

    public static Notification D(NotificationManager notificationManager, int i) {
        StatusBarNotification statusBarNotification;
        b6 b6Var = b6.B;
        StatusBarNotification[] statusBarNotificationArrB8 = b6.B8(notificationManager);
        int length = statusBarNotificationArrB8.length;
        int i24 = 0;
        while (true) {
            statusBarNotification = null;
            if (i24 >= length) {
                break;
            }
            statusBarNotification = statusBarNotificationArrB8[i24];
            if (statusBarNotification.getId() == i) {
                break;
            }
            i24++;
        }
        if (statusBarNotification != null) {
            return statusBarNotification.getNotification();
        }
        return null;
    }

    public static void F(NotificationManager notificationManager, String str) {
        Object next;
        k kVar;
        StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
        activeNotifications.getClass();
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : activeNotifications) {
            String channelId = statusBarNotification.getNotification().getChannelId();
            p52.d dVar = new p52.d(k.K7, (byte) 0);
            do {
                next = null;
                if (!dVar.hasNext()) {
                    break;
                }
                next = dVar.next();
                kVar = (k) next;
                if (q.H(channelId, kVar.CF)) {
                    break;
                }
            } while (!q.H(channelId, kVar.B()));
            if (((k) next) == k.ARTIFACTS) {
                arrayList.add(statusBarNotification);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Bundle bundle = ((StatusBarNotification) obj).getNotification().extras;
            if ((bundle != null ? bundle.getString("com.anthropic.claude.notification.extra.SESSION_ACCOUNT_ID") : null) == null) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(b3.B5(arrayList2, 10));
        int size2 = arrayList2.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList2.get(i24);
            i24++;
            arrayList3.add(Integer.valueOf(((StatusBarNotification) obj2).getId()));
        }
        int size3 = arrayList3.size();
        int i39 = 0;
        while (i39 < size3) {
            Object obj3 = arrayList3.get(i39);
            i39++;
            notificationManager.cancel(((Number) obj3).intValue());
        }
        B(notificationManager, new p6(str, (byte) 6));
    }
}
