package g39;

import android.app.NotificationManager;
import android.content.Context;
import d54.ss;
import f44.fs;
import g42.bd;

/* JADX INFO: loaded from: classes5.dex */
public final class d {
    public final /* synthetic */ byte B = 1;

    public static void B(Context context, String str, String str2, boolean z) {
        Object lVar;
        try {
            String strF = F(str, str2, true);
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            lVar = null;
            if (notificationManager != null) {
                notificationManager.cancel(strF, strF.hashCode());
                lVar = p51.b2.B;
            }
        } catch (Throwable th) {
            lVar = new p51.l(th);
        }
        Throwable thB = p51.m.B(lVar);
        if (thB == null || !z) {
            return;
        }
        g59.b1 b1Var = g59.b1.B;
        g59.b1.L(thB, "The not-sent card could not be shown or removed", g59.z.CG, 8);
    }

    public static void C(Context context, String str, String str2, s sVar, boolean z, boolean z8, String str3, boolean z10, boolean z11, boolean z12, p69.b bVar) {
        Object lVar;
        try {
            String strF = F(str, str2, z);
            int iHashCode = strF.hashCode();
            String str4 = str3 != null ? str2 : null;
            b4 b4Var = b4.B;
            fs fsVar = new fs(str, b5.B3(b4.C(str, str4, iHashCode)), null, (byte) 2);
            Object obj = bd.B;
            bd.B8(new b(bVar, context, iHashCode, sVar, z10, z, str3, z11, z12, strF, str, str2, fsVar));
            lVar = p51.b2.B;
        } catch (Throwable th) {
            lVar = new p51.l(th);
        }
        Throwable thB = p51.m.B(lVar);
        if (thB == null || !z8) {
            return;
        }
        g59.b1 b1Var = g59.b1.B;
        g59.b1.L(thB, "The not-sent card could not be shown or removed", g59.z.CG, 8);
    }

    public static /* synthetic */ void D(Context context, String str, String str2, s sVar, boolean z, boolean z8, String str3, boolean z10, boolean z11, boolean z12, p69.b bVar, int i) {
        if ((i & 64) != 0) {
            str3 = null;
        }
        if ((i & 128) != 0) {
            z10 = false;
        }
        if ((i & 256) != 0) {
            z11 = false;
        }
        if ((i & 512) != 0) {
            z12 = false;
        }
        C(context, str, str2, sVar, z, z8, str3, z10, z11, z12, bVar);
    }

    public static String F(String str, String str2, boolean z) {
        String str3 = "answer_not_sent:" + z + ":" + str;
        b4 b4Var = b4.B;
        String strB3 = b5.B3(b4.C(str, str2, str3.hashCode()));
        if (strB3 == null) {
            strB3 = "";
        }
        return ss.N(str3, ":", strB3);
    }

    public String toString() {
        switch (this.B) {
            case 1:
                return "TappedPush";
            default:
                return super.toString();
        }
    }
}
