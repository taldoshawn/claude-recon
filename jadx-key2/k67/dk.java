package k67;

import android.os.Looper;
import k84.hp;
import k88.gs;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dk implements p69.b {
    public final /* synthetic */ byte CF;

    public /* synthetic */ dk(byte b) {
        this.CF = b;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = 16;
        switch (this.CF) {
            case 0:
                return null;
            case 1:
                return h9.j.BH(Boolean.FALSE);
            case 2:
                return null;
            case 3:
                return new t();
            case 4:
            case 5:
                return null;
            case 6:
                return h9.j.BH(Boolean.FALSE);
            case 7:
                return null;
            case 8:
                return 0;
            case 9:
                return dz.B;
            case 10:
            case 11:
            case 12:
                return null;
            case 13:
                return new c72.c3(b);
            case 14:
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return null;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                k68.v.CF.D();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return k58.dm.G("usage", new k72.m((byte) 11));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return new k84.d4(new c72.c3(b), new k81.s((byte) 5));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return Boolean.valueOf(Looper.getMainLooper().getQueue().isIdle());
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return null;
            case 21:
                return new p79.v("Profile [0-9]+");
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                k84.gp gpVarB = hp.B();
                String str = gpVarB != null ? gpVarB.C : null;
                return str == null ? "" : str;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                gs.JJ.getClass();
                return new u6.d6(k88.gn.D());
            case 24:
            case 25:
            case 26:
                return null;
            case 27:
                return new k51.c7((byte) 24);
            case 28:
                return Long.valueOf(p74.f.CG.M());
            default:
                throw new IllegalStateException("Root RouterContext was not provided");
        }
    }
}
