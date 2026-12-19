package i13;

import android.content.Context;
import android.content.SharedPreferences;
import e92.hm;
import i02.gv;
import javax.net.ssl.HostnameVerifier;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cx implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ cx(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = 13;
        byte b44 = 16;
        byte b56 = 15;
        byte b78 = 14;
        switch (this.CF) {
            case 0:
                return (cf) ((g16.b2) obj).G(cf.class, null);
            case 1:
                g16.b2 b2Var = (g16.b2) obj;
                return new i23.b2(bs.B(b2Var).B(), new h42.n(0, (g62.c) b2Var.G(g62.c.class, null), null, "", "7470168de58f", 0, (byte) 20));
            case 2:
                return (OkHttpClient) ((g16.b2) obj).G(OkHttpClient.class, null);
            case 3:
                return new i23.k((q20.k) ((g16.b2) obj).G(q20.k.class, null));
            case 4:
                return new bl((g62.c) ((g16.b2) obj).G(g62.c.class, null));
            case 5:
                g16.b2 b2Var2 = (g16.b2) obj;
                return l32.b0.S(bs.J(b2Var2, new d37.d(b2Var2, b)));
            case 6:
                g16.b2 b2Var3 = (g16.b2) obj;
                return bs.F(b2Var3, bs.J(b2Var3, new cx((byte) 9)), false);
            case 7:
                g16.b2 b2Var4 = (g16.b2) obj;
                q20.bn bnVarC = ((OkHttpClient) b2Var4.G(OkHttpClient.class, g16.b1.B)).C();
                bnVarC.N = (q20.z) b2Var4.G(q20.z.class, null);
                i22.b4 b4Var = (i22.b4) b2Var4.J(i22.b4.class, null);
                if (b4Var != null) {
                    bnVarC.B(new d2(b4Var, new gv(b2Var4, (byte) 10)));
                }
                return new OkHttpClient(bnVarC);
            case 8:
                g16.b2 b2Var5 = (g16.b2) obj;
                return bs.F(b2Var5, (OkHttpClient) b2Var5.G(OkHttpClient.class, null), true);
            case 9:
                return p51.b2.B;
            case 10:
                g16.w wVar = (g16.w) obj;
                wVar.B(c8.B);
                c3 c3Var = new c3(b);
                g16.g gVar = wVar.B;
                g16.b5 b5Var = g16.b5.G;
                gVar.B(b5Var, 1, i22.c0.class, null, c3Var);
                gVar.F(b1.class);
                gVar.F(b0.class);
                gVar.F(i23.b4.class);
                gVar.B(b5Var, 1, b2.class, null, new c3(b78));
                gVar.B(b5Var, 1, cc.class, null, new c3(b56));
                gVar.B(b5Var, 1, HostnameVerifier.class, g16.b1.H, new c3(b44));
                gVar.B(b5Var, 1, OkHttpClient.class, g16.b1.B, new c3((byte) 17));
                g16.b0 b0Var = g16.b1.G;
                gVar.B(b5Var, 1, OkHttpClient.class, b0Var, new c3((byte) 18));
                gVar.B(b5Var, 1, i22.bf.class, b0Var, new c3((byte) 19));
                gVar.B(b5Var, 1, i22.b6.class, b0Var, new c3((byte) 20));
                gVar.B(b5Var, 1, i22.bf.class, g16.b1.T, new c3((byte) 21));
                return p51.b2.B;
            case 11:
                g16.c.J((g16.w) obj, g16.t.H, new c3((byte) 22));
                return p51.b2.B;
            case 12:
                i28.g gVar2 = (i28.g) obj;
                i28.d dVar = gVar2 instanceof i28.d ? (i28.d) gVar2 : null;
                if (dVar != null) {
                    return dVar.B();
                }
                return null;
            case 13:
                g16.w wVar2 = (g16.w) obj;
                cx cxVar = new cx(b78);
                g16.g gVar3 = wVar2.B;
                g16.b5 b5Var2 = g16.b5.G;
                gVar3.B(b5Var2, 2, i19.b.class, null, cxVar);
                wVar2.B(i58.k.B);
                gVar3.B(b5Var2, 1, i18.b.class, null, new cx(b56));
                gVar3.B(b5Var2, 1, i17.d.class, null, new cx(b44));
                return p51.b2.B;
            case 14:
                return new i19.b((q14.c) ((g16.b2) obj).G(q14.c.class, null));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g16.b2 b2Var6 = (g16.b2) obj;
                i58.j jVar = (i58.j) b2Var6.G(i58.j.class, null);
                SharedPreferences sharedPreferences = ((Context) b2Var6.G(Context.class, null)).getSharedPreferences("app_prefs", 0);
                sharedPreferences.getClass();
                return new i18.b(jVar, sharedPreferences);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g16.b2 b2Var7 = (g16.b2) obj;
                return new i17.d((Context) b2Var7.G(Context.class, null), (i19.b) b2Var7.G(i19.b.class, null), (i18.b) b2Var7.G(i18.b.class, null));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return hm.B0((g16.b2) obj);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return new i17.g((g62.c) ((g16.b2) obj).G(g62.c.class, null));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g16.b2 b2Var8 = (g16.b2) obj;
                i17.q qVarB0 = hm.B0(b2Var8);
                String str = ((k32.c) b2Var8.G(k32.c.class, null)).B;
                i17.g gVar4 = (i17.g) b2Var8.G(i17.g.class, null);
                i17.d dVar2 = qVarB0.B;
                g37.j jVar2 = qVarB0.C;
                return new i17.p(dVar2.B(jVar2, str), gVar4, qVarB0.D, f89.t.T(jVar2.B()).F, qVarB0.F);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                i17.p pVar = (i17.p) obj;
                synchronized (pVar.CL) {
                    pVar.K1 = true;
                }
                return p51.b2.B;
            case 21:
                g16.b2 b2Var9 = (g16.b2) obj;
                return f89.p.N(b2Var9, new i17.l((i17.p) b2Var9.G(i17.p.class, null), f89.t.T(((g37.j) b2Var9.G(g37.j.class, null)).B())));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return (i17.p) ((g16.b2) obj).G(i17.p.class, null);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return (i17.p) ((g16.b2) obj).G(i17.p.class, null);
            case 24:
                return (i17.p) ((g16.b2) obj).G(i17.p.class, null);
            case 25:
                return (i17.p) ((g16.b2) obj).G(i17.p.class, null);
            case 26:
                return ((i17.p) ((g16.b2) obj).G(i17.p.class, null)).CN;
            case 27:
                return new i17.r((i17.p) ((g16.b2) obj).G(i17.p.class, null));
            case 28:
                i17.q qVarB1 = hm.B0((g16.b2) obj);
                g62.c cVar = qVarB1.D;
                i17.g gVar5 = new i17.g(cVar);
                i17.d dVar3 = qVarB1.B;
                g37.j jVar3 = qVarB1.C;
                return new i17.p(dVar3.B(jVar3, null), gVar5, cVar, f89.t.T(jVar3.B()).F, qVarB1.F);
            default:
                ((i17.p) obj).P();
                return p51.b2.B;
        }
    }

    public /* synthetic */ cx(hm hmVar, byte b) {
        this.CF = b;
    }
}
