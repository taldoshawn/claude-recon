package f92;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Process;
import com.anthropic.claude.core.di.DiException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cl implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ cl(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) throws Exception {
        byte b = 0;
        byte b44 = 1;
        byte b56 = 29;
        switch (this.CF) {
            case 0:
                return new cm(((g12.j) ((g16.b2) obj).G(g12.j.class, null)).getDefault());
            case 1:
                return p51.b2.B;
            case 2:
                return f88.fc.C;
            case 3:
                if (obj instanceof l55.c) {
                    ((l55.c) obj).onDestroy();
                }
                return p51.b2.B;
            case 4:
                return l45.b.B((l54.f) obj);
            case 5:
                return obj;
            case 6:
                cl clVar = new cl((byte) 7);
                g16.g gVar = ((g16.w) obj).B;
                g16.b5 b5Var = g16.b5.G;
                gVar.B(b5Var, 1, g12.j.class, null, clVar);
                gVar.B(b5Var, 1, g12.b.class, null, new g12.d());
                return p51.b2.B;
            case 7:
                return g12.g.B;
            case 8:
                throw ((Exception) obj);
            case 9:
                g16.w wVar = (g16.w) obj;
                wVar.B.B(g16.b5.G, 1, k32.c8.class, null, g14.h.CG);
                wVar.B(new g16.v(new cl((byte) 10)));
                return p51.b2.B;
            case 10:
                cl clVar2 = new cl((byte) 11);
                g16.g gVar2 = ((g16.w) obj).B;
                g16.b5 b5Var2 = g16.b5.G;
                gVar2.B(b5Var2, 1, g14.d.class, null, clVar2);
                gVar2.B(b5Var2, 1, g14.b.class, null, new cl((byte) 12));
                gVar2.B(b5Var2, 1, g46.b.class, null, new cl((byte) 13));
                gVar2.B(b5Var2, 1, g46.c.class, null, new cl((byte) 14));
                gVar2.B(b5Var2, 1, g14.k.class, null, new cl((byte) 15));
                g16.c.B(gVar2.B(b5Var2, 1, g48.b.class, null, new g14.h(b44)), p70.b8.B(g48.h.class));
                gVar2.B(b5Var2, 1, g48.k.class, null, new cl((byte) 16));
                g16.c.B(gVar2.B(b5Var2, 1, g74.b.class, null, new g14.h((byte) 2)), p70.b8.B(g74.x.class));
                g16.c.B(gVar2.B(b5Var2, 1, g74.f.class, null, new g14.h((byte) 3)), p70.b8.B(g74.bb.class));
                g16.c.B(gVar2.B(b5Var2, 1, g14.c.class, null, new g14.h((byte) 4)), p70.b8.B(g14.f.class));
                gVar2.B(b5Var2, 1, g74.z.class, null, new cl((byte) 17));
                return p51.b2.B;
            case 11:
                SharedPreferences sharedPreferences = ((Context) ((g16.b2) obj).G(Context.class, null)).getSharedPreferences("device_id_prefs", 0);
                sharedPreferences.getClass();
                return new g14.d(sharedPreferences);
            case 12:
                return new g14.b((Context) ((g16.b2) obj).G(Context.class, null));
            case 13:
                g16.b2 b2Var = (g16.b2) obj;
                return new g46.b((Context) b2Var.G(Context.class, null), (g12.b) b2Var.G(g12.b.class, null), (g12.j) b2Var.G(g12.j.class, null), (g29.d) b2Var.G(g29.d.class, null));
            case 14:
                return new g46.c((Context) ((g16.b2) obj).G(Context.class, null));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return new g14.k((Context) ((g16.b2) obj).G(Context.class, null));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return new g48.k(Process.getStartElapsedRealtime(), Process.getStartUptimeMillis());
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return new g74.z(Build.VERSION.SDK_INT >= 29);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return ((Class) obj).getName();
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return ((Class) obj).getName();
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return ((Class) obj).getName();
            case 21:
                throw new IllegalStateException("seed slot read before open() filled it");
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return new g16.b6((String) obj);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return ((g16.b2) obj).B;
            case 24:
                g16.m mVar = g16.q.C;
                if (mVar != null) {
                    return mVar.J();
                }
                throw new DiException("No global Di: call startDi { } first", null);
            case 25:
                return Boolean.valueOf(!p79.x.D1((String) obj));
            case 26:
                g16.c.J((g16.w) obj, g16.b.H, new cl(b56));
                return p51.b2.B;
            case 27:
                g16.c.J((g16.w) obj, g16.b9.H, new cl((byte) 28));
                return p51.b2.B;
            case 28:
                g16.b3 b3Var = (g16.b3) obj;
                b3Var.B.B(b3Var.C, 3, g20.b.class, null, new g20.c(b));
                return p51.b2.B;
            default:
                g16.b3 b3Var2 = (g16.b3) obj;
                b3Var2.B.B(b3Var2.C, 3, g20.d.class, null, new g20.c(b44));
                return p51.b2.B;
        }
    }
}
