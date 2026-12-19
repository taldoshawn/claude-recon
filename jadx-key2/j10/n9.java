package j10;

import android.content.Context;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n9 implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ n9(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) throws Exception {
        switch (this.CF) {
            case 0:
                g16.b2 b2Var = (g16.b2) obj;
                return new nc((j9) b2Var.G(j9.class, null), (g73.b) b2Var.G(g73.b.class, null));
            case 1:
                return new nd((jb) ((g16.b2) obj).G(jb.class, null));
            case 2:
                return (m5) ((g16.b2) obj).G(m5.class, null);
            case 3:
                return (m5) ((g16.b2) obj).G(m5.class, null);
            case 4:
                g16.b2 b2Var2 = (g16.b2) obj;
                g73.b bVar = (g73.b) b2Var2.G(g73.b.class, null);
                return new m5((jv) b2Var2.G(jv.class, null), (j9) b2Var2.G(j9.class, null), p51.j.D(new j03.n((Object) b2Var2, (Object) bVar, (byte) 5)), (q14.c) b2Var2.G(q14.c.class, null), (g12.j) b2Var2.G(g12.j.class, null), (j11.c7) b2Var2.G(j11.c7.class, null), (g62.c) b2Var2.G(g62.c.class, null), bVar);
            case 5:
                return new g6((g34.d) ((g16.b2) obj).J(g34.d.class, null));
            case 6:
                g16.b2 b2Var3 = (g16.b2) obj;
                return nh.B(b2Var3, (i22.bf) b2Var3.G(i22.bf.class, nh.B), true);
            case 7:
                d08.bn bnVar = ((g6) obj).D;
                if (bnVar != null) {
                    i97.bj.G(bnVar);
                }
                return p51.b2.B;
            case 8:
                g16.b2 b2Var4 = (g16.b2) obj;
                return new g7((j11.c7) b2Var4.G(j11.c7.class, null), (g6) b2Var4.G(g6.class, null), p51.j.D(new h41.z(b2Var4, (byte) 14)), (g36.r) b2Var4.G(g36.r.class, null), (g12.z) b2Var4.G(g12.z.class, null), (g12.j) b2Var4.G(g12.j.class, null), (g62.c) b2Var4.G(g62.c.class, null));
            case 9:
                g16.b2 b2Var5 = (g16.b2) obj;
                g73.b bVar2 = (g73.b) b2Var5.G(g73.b.class, null);
                return i93.cc.BV((j9) b2Var5.G(j9.class, null), new d((Object) b2Var5, (Object) bVar2, (byte) 6));
            case 10:
                g16.b2 b2Var6 = (g16.b2) obj;
                j11.c7 c7Var = (j11.c7) b2Var6.G(j11.c7.class, null);
                i22.k kVar = (i22.k) b2Var6.G(i22.k.class, nf.B);
                q14.c cVar = (q14.c) b2Var6.G(q14.c.class, null);
                g12.z zVar = (g12.z) b2Var6.G(g12.z.class, null);
                String str = ((k32.dg) b2Var6.G(k32.dg.class, null)).B;
                c68.b1 b1Var = (c68.b1) b2Var6.G(c68.b1.class, null);
                b64.q qVar = new b64.q();
                qVar.CF = zVar;
                qVar.CG = str;
                qVar.CH = b1Var;
                qVar.CJ = new o88.f((byte) 3);
                i22.bn bnVar2 = (i22.bn) b2Var6.J(i22.bn.class, null);
                if (bnVar2 == null) {
                    bnVar2 = i22.v.D;
                }
                return new mk(kVar, cVar, qVar, bnVar2, new f11.k(c7Var, (byte) 2));
            case 11:
                g16.b2 b2Var7 = (g16.b2) obj;
                return new j11.j((j11.cb) b2Var7.G(j11.cb.class, null), (j11.ct) b2Var7.G(j11.ct.class, null), new i36.df(0, (j11.cd) b2Var7.G(j11.cd.class, null), null, "", "7e00c165b407", 0, (byte) 7));
            case 12:
                return (j11.j) ((g16.b2) obj).G(j11.j.class, null);
            case 13:
                g16.b2 b2Var8 = (g16.b2) obj;
                return new jf();
            case 14:
                g16.b2 b2Var9 = (g16.b2) obj;
                return new jf();
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                j11.c7 c7Var2 = (j11.c7) ((g16.b2) obj).G(j11.c7.class, null);
                return new nq(p52.v.T(new i13.bg(new h34.ff(c7Var2, j11.c7.class, "projectActSigning", "getProjectActSigning()Z", 0, (byte) 14), (byte) 3), new i13.bg(new h34.ff(c7Var2, j11.c7.class, "readsSessionEndCode", "getReadsSessionEndCode()Z", 0, (byte) 15), (byte) 2)));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g16.b2 b2Var10 = (g16.b2) obj;
                return new fg(new j01.b2((j11.c7) b2Var10.G(j11.c7.class, null), j11.c7.class, "readsSessionEndCode", "getReadsSessionEndCode()Z", 0, (byte) 3), (i14.f) b2Var10.G(i14.f.class, null), (g29.d) b2Var10.G(g29.d.class, null), (g67.bv) b2Var10.G(g67.bv.class, null), (g33.n) b2Var10.G(g33.n.class, null), new d45.bf((c78.l) b2Var10.G(c78.l.class, null), (byte) 10), (g12.z) b2Var10.G(g12.z.class, null));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g16.b2 b2Var11 = (g16.b2) obj;
                j11.c9 c9Var = (j11.c9) b2Var11.G(j11.c9.class, null);
                return new j11.ct(c9Var, ((k32.c) b2Var11.G(k32.c.class, null)).B);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((j11.ct) obj).D = true;
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return (j11.ct) ((g16.b2) obj).G(j11.ct.class, null);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g16.b3 b3Var = (g16.b3) obj;
                g16.g gVar = b3Var.B;
                byte b = 24;
                g16.c.B(gVar.B(b3Var.C, 3, j11.b.class, null, new j04.h(b)), p70.b8.B(j11.c9.class));
                gVar.B(b3Var.C, 3, j11.c2.class, null, new n9((byte) 21));
                gVar.B(b3Var.C, 3, j11.cb.class, null, new n9((byte) 22));
                g16.b5 b5Var = b3Var.C;
                gVar.C(g33.d.class, b5Var, 3, j11.cc.class, new n9((byte) 23));
                gVar.C(g33.d.class, b5Var, 3, j11.cf.class, new n9(b));
                gVar.C(g33.d.class, b5Var, 3, j11.bp.class, new n9((byte) 25));
                gVar.C(g33.d.class, b5Var, 3, j11.bn.class, new n9((byte) 26));
                return p51.b2.B;
            case 21:
                g16.b2 b2Var12 = (g16.b2) obj;
                return new j11.c2((Context) b2Var12.G(Context.class, null), ((k32.c) b2Var12.G(k32.c.class, null)).B, (j11.ct) b2Var12.G(j11.ct.class, null));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return (j11.c2) ((g16.b2) obj).G(j11.c2.class, null);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return new j11.cc((j11.cb) ((g16.b2) obj).G(j11.cb.class, null));
            case 24:
                return new j11.cf((j11.ct) ((g16.b2) obj).G(j11.ct.class, null));
            case 25:
                return new j11.bp((Context) ((g16.b2) obj).G(Context.class, null));
            case 26:
                return new j11.bn();
            case 27:
                g16.c.J((g16.w) obj, g16.b.H, new n9((byte) 20));
                return p51.b2.B;
            case 28:
                g16.b3 b3Var2 = (g16.b3) obj;
                nj njVar = new nj((byte) 0);
                g16.g gVar2 = b3Var2.B;
                gVar2.B(b3Var2.C, 2, n5.class, null, njVar);
                gVar2.B(b3Var2.C, 3, OkHttpClient.class, nk.C, new nj((byte) 1));
                gVar2.B(b3Var2.C, 3, i22.bf.class, nh.B, new nj((byte) 2));
                gVar2.B(b3Var2.C, 3, i23.l.class, nk.B, new nj((byte) 3));
                gVar2.B(b3Var2.C, 3, q39.b.class, nk.D, new nj((byte) 4));
                gVar2.B(b3Var2.C, 3, i22.bf.class, nh.F, new nj((byte) 5));
                gVar2.B(b3Var2.C, 3, i22.c5.class, nh.C, new nj((byte) 6));
                return p51.b2.B;
            default:
                g16.c.J((g16.w) obj, g16.b9.H, new n9((byte) 28));
                return p51.b2.B;
        }
    }
}
