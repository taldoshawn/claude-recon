package f62;

import android.app.ActivityManager;
import android.content.Context;
import d89.l1;
import java.util.Set;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c0 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g16.b2 CG;

    public /* synthetic */ c0(g16.b2 b2Var, byte b) {
        this.CF = b;
        this.CG = b2Var;
    }

    @Override // p69.b
    public final Object invoke() {
        Set set;
        boolean zN;
        byte b = this.CF;
        g16.b2 b2Var = this.CG;
        switch (b) {
            case 0:
                return (i22.k) b2Var.G(i22.k.class, null);
            case 1:
                return (f78.b2) b2Var.G(f78.b2.class, null);
            case 2:
                return (f78.b2) b2Var.G(f78.b2.class, null);
            case 3:
                return (OkHttpClient) b2Var.G(OkHttpClient.class, g16.b1.B);
            case 4:
                return ((g79.d) b2Var.G(g79.d.class, null)).B("app_update");
            case 5:
                return (c72.bb) b2Var.G(c72.bb.class, null);
            case 6:
                return (g33.g) b2Var.J(g33.g.class, null);
            case 7:
                return (g12.b1) b2Var.J(g12.b1.class, null);
            case 8:
                g77.q qVar = (g77.q) b2Var.G(g77.q.class, null);
                k29.b bVar = (k29.b) b2Var.G(k29.b.class, null);
                g56.bf bfVar = (g56.bf) b2Var.G(g56.bf.class, null);
                g78.bj bjVar = (g78.bj) b2Var.G(g78.bj.class, null);
                g21.t tVar = (g21.t) b2Var.G(g21.t.class, null);
                g77.n nVar = qVar instanceof g77.n ? (g77.n) qVar : null;
                Set set2 = null;
                if (nVar != null && (set = nVar.G) != null && !set.isEmpty() && bVar == k29.b.CF && !((g56.b9) bfVar).B7() && p52.t.D9(new String[]{null, "off"}).contains(bjVar.Q)) {
                    g77.x.C.getClass();
                    if (g21.p.N(tVar, g77.x.K())) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        try {
                            ActivityManager.getMyMemoryState(runningAppProcessInfo);
                            break;
                        } catch (Throwable unused) {
                        }
                        if (runningAppProcessInfo.importance != 100 || runningAppProcessInfo.importanceReasonCode != 0) {
                            set2 = set;
                        }
                    }
                }
                return set2 == null ? p52.bc_.CF : set2;
            case 9:
                return ((g78.bj) b2Var.G(g78.bj.class, null)).Q;
            case 10:
                return (g45.k) b2Var.J(g45.k.class, null);
            case 11:
                g77.x.C.getClass();
                return g78.w.N(b2Var, g77.x.N());
            case 12:
                g78.bc_ bc_Var = new g78.bc_();
                q20.bn bnVarC = ((OkHttpClient) b2Var.G(OkHttpClient.class, g16.b1.G)).C();
                bnVarC.D.add(0, bc_Var);
                return new i13.c0(new OkHttpClient(bnVarC));
            case 13:
                Boolean bool = (Boolean) ((l1) b2Var.G(l1.class, null)).D.B().getValue();
                if (bool != null) {
                    zN = bool.booleanValue();
                } else {
                    g21.k kVar = ((d89.h9) b2Var.G(d89.h9.class, null)).B;
                    d89.fx.C.getClass();
                    zN = g21.p.N(kVar, d89.fx.BH());
                }
                return Boolean.valueOf(zN);
            case 14:
                return (h34.h9) b2Var.G(h34.h9.class, null);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g21.k kVar2 = ((h34.f7) b2Var.G(h34.f7.class, null)).B;
                h34.g1.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar2, h34.g1.V()));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return b2Var.H(h43.bk.class);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return (h45.w) b2Var.G(h45.w.class, null);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                h02.g.C1((Context) b2Var.G(Context.class, null));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return b2Var.H(h75.kg.class);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return (g33.m) b2Var.J(g33.m.class, null);
            case 21:
                return (h75.cf) b2Var.J(h75.cf.class, null);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                j7.b.B1(b2Var.J(h80.dc.class, null));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return (d38.g7) b2Var.J(d38.g7.class, null);
            case 24:
                return (i92.d) b2Var.J(i92.d.class, null);
            case 25:
                return (h82.f9) b2Var.G(h82.f9.class, null);
            case 26:
                return (h88.bz) b2Var.G(h88.bz.class, null);
            case 27:
                return g30.g.F((g30.h) b2Var.G(g30.h.class, null));
            case 28:
                return (k84.h6) b2Var.G(k84.h6.class, null);
            default:
                return (g37.v) b2Var.G(g37.v.class, null);
        }
    }
}
