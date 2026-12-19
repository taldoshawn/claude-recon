package d37;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.service.notification.StatusBarNotification;
import com.anthropic.claude.firebase.fcm.AnthropicFirebaseMessagingService;
import d54.zc;
import j84.b27;
import j84.bn2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k1 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ int CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;

    public /* synthetic */ k1(int i, p90.b8 b8Var, h9.cj cjVar, b15.d dVar, d00.bq bqVar, p69.b bVar, j08.p pVar, p69.j jVar) {
        this.CF = (byte) 2;
        this.CG = i;
        this.CN = b8Var;
        this.CH = cjVar;
        this.CJ = dVar;
        this.CL = bqVar;
        this.CK = bVar;
        this.CM = pVar;
        this.CP = jVar;
    }

    @Override // p69.b
    public final Object invoke() {
        l04.bf bfVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj = this.CP;
        Object obj2 = this.CN;
        int i = this.CG;
        Object obj3 = this.CM;
        Object obj4 = this.CK;
        Object obj5 = this.CJ;
        Object obj6 = this.CL;
        Object obj7 = this.CH;
        switch (b) {
            case 0:
                j63.bb bbVar = (j63.bb) obj7;
                k9.D((c68.b1) obj5, i, 2);
                k9.C((p69.b) obj4, (List) obj6, bbVar, (j63.b9) obj3, (p90.b8) obj2, (j63.k) obj, bbVar.B7());
                return b2Var;
            case 1:
                AnthropicFirebaseMessagingService anthropicFirebaseMessagingService = (AnthropicFirebaseMessagingService) obj7;
                NotificationManager notificationManager = (NotificationManager) obj5;
                g42.bl blVar = (g42.bl) obj4;
                g42.bt btVar = (g42.bt) obj6;
                StatusBarNotification[] statusBarNotificationArr = (StatusBarNotification[]) obj3;
                String str = (String) obj2;
                g42.bc_ bc_Var = (g42.bc_) obj;
                g42.b6 b6Var = g42.b6.B;
                String str2 = blVar.JZ;
                String str3 = blVar.JX;
                String str4 = blVar.K1;
                boolean z = blVar.K6 != null;
                String str5 = blVar.K0;
                String str6 = btVar.C;
                boolean z8 = blVar.KB;
                String str7 = btVar.D;
                String str8 = str7;
                if (str7 == null) {
                    str8 = null;
                }
                String str9 = btVar.F;
                String str10 = str9;
                if (str9 == null) {
                    str10 = null;
                }
                if (str == null) {
                    str = null;
                }
                String str11 = btVar.M;
                g42.b2 b2Var2 = new g42.b2(str3, str4, z, str2, str5, str6, z8, str8, str10, str, bc_Var, str11);
                PendingIntent pendingIntentB1 = str7 != null ? g42.b6.B1(anthropicFirebaseMessagingService, btVar.B, str9, str7, str3, str2, str5, z8, str11, null) : null;
                ArrayList arrayListD0 = p52.b2.D0(g42.b6.D(statusBarNotificationArr, str2, btVar.B, Integer.valueOf(i)), b2Var2);
                String str12 = btVar.B;
                return g42.b6.B6(anthropicFirebaseMessagingService, notificationManager, str2, str12, arrayListD0, g42.b6.R(statusBarNotificationArr, str2, str12).size(), b2Var2, btVar.C, pendingIntentB1, g42.b6.BB(statusBarNotificationArr, str2, btVar.B));
            case 2:
                p90.b8 b8Var = (p90.b8) obj2;
                h9.cj cjVar = (h9.cj) obj7;
                b15.d dVar = (b15.d) obj5;
                d00.bq bqVar = (d00.bq) obj6;
                p69.b bVar = (p69.b) obj4;
                j08.p pVar = (j08.p) obj3;
                p69.j jVar = (p69.j) obj;
                if (((Integer) cjVar.getValue()) == null) {
                    cjVar.setValue(Integer.valueOf(i));
                    p90.b9.BF(b8Var, null, 0, new f29.g((Object) dVar, (Object) bqVar, (Object) bVar, (Object) pVar, (Object) jVar, (byte) 28), 3).BM(new zc(cjVar, (byte) 6));
                }
                return b2Var;
            case 3:
                bn2 bn2Var = (bn2) obj7;
                j84.h4 h4Var = (j84.h4) obj6;
                bn2Var.B = (j84.f0) obj5;
                bn2Var.C = i;
                ((j84.h4[]) obj4)[0] = h4Var;
                ((int[]) obj3)[0] = i;
                h4Var.L((b27) obj2);
                ((h24.ch) obj).B = p52.bc_.CF;
                return b2Var;
            case 4:
                k56.h5 h5Var = (k56.h5) obj5;
                k51.bk bkVar = (k51.bk) obj6;
                k51.g8 g8Var = (k51.g8) obj3;
                k51.cf cfVar = (k51.cf) obj2;
                h9.c6 c6Var = (h9.c6) obj;
                if (k51.cx.B((l4.c) obj7) && ((h5Var == null || !h5Var.D()) && p70.q.H(c6Var.getValue(), obj4) && bkVar.C.N() == i && !bkVar.B() && g8Var.F.size() == 0)) {
                    cfVar.F();
                }
                return b2Var;
            default:
                k51.bk bkVar2 = (k51.bk) obj7;
                List list = (List) obj6;
                k56.h5 h5Var2 = (k56.h5) obj5;
                k59.fq fqVar = (k59.fq) obj4;
                k17.p pVar2 = (k17.p) obj2;
                Set set = (Set) obj;
                h9.b7 b7Var = k59.bw.B;
                boolean z10 = true;
                if (!((Boolean) ((h9.c6) obj3).getValue()).booleanValue() && (bkVar2 == null || (!bkVar2.B() && bkVar2.F.N() == i))) {
                    if (list.isEmpty()) {
                        z10 = h5Var2 != null ? false : false;
                    } else {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (fqVar.D(((l04.bf) it.next()).CF, pVar2)) {
                            }
                        }
                        if ((h5Var2 != null || !h5Var2.D()) && !fqVar.F() && ((bfVar = fqVar.C) == null || !set.contains(bfVar) || (h5Var2 != null && h5Var2.C()))) {
                        }
                    }
                }
                return Boolean.valueOf(z10);
        }
    }

    public /* synthetic */ k1(AnthropicFirebaseMessagingService anthropicFirebaseMessagingService, NotificationManager notificationManager, g42.bl blVar, g42.bt btVar, StatusBarNotification[] statusBarNotificationArr, int i, String str, g42.bc_ bc_Var) {
        this.CF = (byte) 1;
        this.CH = anthropicFirebaseMessagingService;
        this.CJ = notificationManager;
        this.CK = blVar;
        this.CL = btVar;
        this.CM = statusBarNotificationArr;
        this.CG = i;
        this.CN = str;
        this.CP = bc_Var;
    }

    public /* synthetic */ k1(k51.bk bkVar, List list, k56.h5 h5Var, k59.fq fqVar, h9.c6 c6Var, int i, k17.p pVar, Set set) {
        this.CF = (byte) 5;
        this.CH = bkVar;
        this.CL = list;
        this.CJ = h5Var;
        this.CK = fqVar;
        this.CM = c6Var;
        this.CG = i;
        this.CN = pVar;
        this.CP = set;
    }

    public /* synthetic */ k1(l4.c cVar, k56.h5 h5Var, Object obj, k51.bk bkVar, int i, k51.g8 g8Var, k51.cf cfVar, h9.c6 c6Var) {
        this.CF = (byte) 4;
        this.CH = cVar;
        this.CJ = h5Var;
        this.CK = obj;
        this.CL = bkVar;
        this.CG = i;
        this.CM = g8Var;
        this.CN = cfVar;
        this.CP = c6Var;
    }

    public /* synthetic */ k1(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.CF = b;
        this.CH = obj;
        this.CJ = obj2;
        this.CG = i;
        this.CK = obj3;
        this.CL = obj4;
        this.CM = obj5;
        this.CN = obj6;
        this.CP = obj7;
    }
}
