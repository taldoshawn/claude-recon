package g04;

import android.app.Notification;
import android.net.Uri;
import android.provider.Settings;
import android.widget.RemoteViews;
import d0.bn;
import d2.c5;
import d54.ss;
import f04.dp;
import f88.dx;
import f88.k6;
import f88.kl;
import f88.kn;
import f88.ks;
import f88.kt;
import f88.kv;
import f88.kw;
import f88.lt;
import f88.lv;
import f88.m0;
import f88.tv;
import g4.bh;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ g(byte b) {
        this.CF = b;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x015c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0188  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f7  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        boolean z8;
        boolean z10;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                return dp.B1((dx) obj);
            case 1:
                return dp.B1((dx) obj);
            case 2:
                kw kwVar = (kw) obj;
                if (kwVar instanceof kn) {
                    z = ((kn) kwVar).isOpen() ? false : true;
                }
                return Boolean.valueOf(z);
            case 3:
                return Boolean.valueOf(((m0) obj).equals(lv.CH));
            case 4:
                return Boolean.valueOf(((m0) obj) instanceof lt);
            case 5:
                dx dxVar = (dx) obj;
                return dx.B(dxVar, null, null, kl.B(dxVar.D, null, new k6(null, null), null, null, null, null, null, null, 253), null, 11);
            case 6:
                dx dxVar2 = (dx) obj;
                return dx.B(dxVar2, null, null, kl.B(dxVar2.D, new tv(null, 7), null, null, null, null, null, null, null, 226), null, 11);
            case 7:
                dx dxVar3 = (dx) obj;
                kl klVar = dxVar3.D;
                return dx.B(dxVar3, null, null, kl.B(klVar, null, k6.B(klVar.C, null, null, 1), null, null, null, null, null, null, 253), null, 11);
            case 8:
                kw kwVar2 = (kw) obj;
                if (kwVar2 instanceof kt) {
                    m0 m0Var = ((kt) kwVar2).KB;
                    m0Var.getClass();
                    z8 = m0Var instanceof ks;
                }
                return Boolean.valueOf(z8);
            case 9:
                return Boolean.valueOf(b0.c.BK(((f88.bc_) obj).F));
            case 10:
                int i = b8.C;
                return Boolean.FALSE;
            case 11:
                kw kwVar3 = (kw) obj;
                if (kwVar3 instanceof kv) {
                    z10 = ((kv) kwVar3).isOpen() ? false : true;
                }
                return Boolean.valueOf(z10);
            case 12:
                return Boolean.FALSE;
            case 13:
                return ((g16.b5) obj).C;
            case 14:
                return ((g16.b5) obj).C;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return p52.bb.CF;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                Uri uri = Settings.System.DEFAULT_NOTIFICATION_URI;
                uri.getClass();
                return uri;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((Long) obj).getClass();
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                obj2.getClass();
                long[] jArr = (long[]) obj2;
                Object obj3 = list.get(1);
                obj3.getClass();
                int iIntValue = ((Integer) obj3).intValue();
                Object obj4 = list.get(2);
                obj4.getClass();
                int iIntValue2 = ((Integer) obj4).intValue();
                Object obj5 = list.get(3);
                obj5.getClass();
                int iIntValue3 = ((Integer) obj5).intValue();
                Object obj6 = list.get(4);
                obj6.getClass();
                List list2 = (List) obj6;
                int length = jArr.length / 4;
                bn bnVar = new bn(length);
                for (int i24 = 0; i24 < length; i24++) {
                    Object objC4 = p52.b2.C4(list2, i24);
                    n4.f fVar = null;
                    if (objC4 != null) {
                        n4.f.B.getClass();
                        fVar = (n4.f) n4.d.C.C.invoke(objC4);
                    }
                    bnVar.C(fVar);
                }
                d0.bf bfVar = new d0.bf(jArr.length);
                bfVar.D(bfVar.C, jArr);
                return new bh(bnVar, bfVar, iIntValue, iIntValue2, iIntValue3);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return b2Var;
            case 21:
                ((g5.f) obj).R();
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((g5.f) obj).B2();
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                Notification.Builder builder = (Notification.Builder) obj;
                builder.setOnlyAlertOnce(true).setProgress(0, 0, true);
                builder.setStyle(new Notification.BigTextStyle());
                return b2Var;
            case 24:
                Notification notification = (Notification) obj;
                RemoteViews remoteViews = notification.bigContentView;
                if (remoteViews != null) {
                    remoteViews.setViewVisibility(R.id.ccr_approve, 0);
                }
                RemoteViews remoteViews2 = notification.bigContentView;
                if (remoteViews2 != null) {
                    remoteViews2.setOnClickPendingIntent(R.id.ccr_approve, notification.contentIntent);
                }
                notification.flags |= 8;
                return b2Var;
            case 25:
                String str = (String) obj;
                return str.length() + ":" + str;
            case 26:
                return d2.r.B1(c5.J(null, 0.0f, 3).B(c5.L(null, 0.85f, 5)), c5.K(null, 0.0f, 3).B(c5.M(null, 0.85f, 5)));
            case 27:
                return ss.N("(?:", (String) obj, ")");
            case 28:
                return Integer.valueOf(((p79.q) obj).D().CF);
            default:
                return Integer.valueOf(((p79.q) obj).D().CF);
        }
    }
}
