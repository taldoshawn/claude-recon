package j10;

import android.content.Context;
import j18.bk1;
import java.util.Map;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nj implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ nj(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        byte b44 = 11;
        byte b56 = 0;
        byte b78 = 0;
        byte b88 = 9;
        byte b100 = 2;
        byte b101 = 1;
        switch (b) {
            case 0:
                g16.b2 b2Var2 = (g16.b2) obj;
                return new n5((d32.b1) b2Var2.G(d32.b1.class, null), (g37.j) b2Var2.G(g37.j.class, null), new i41.m(b2Var2.G(j11.cb.class, null), (Object) new e60.b((g62.c) b2Var2.G(g62.c.class, null), (byte) 1), (byte) 19));
            case 1:
                g16.b2 b2Var3 = (g16.b2) obj;
                q20.bn bnVarC = ((OkHttpClient) b2Var3.G(OkHttpClient.class, null)).C();
                bnVarC.D.add((n5) b2Var3.G(n5.class, null));
                return new OkHttpClient(bnVarC);
            case 2:
                g16.b2 b2Var4 = (g16.b2) obj;
                return i13.bs.F(b2Var4, (OkHttpClient) b2Var4.G(OkHttpClient.class, nk.C), true);
            case 3:
                return new i23.l((i22.k) ((g16.b2) obj).G(i22.k.class, nr.B), null, 6);
            case 4:
                return l32.b0.S(nk.B((g16.b2) obj));
            case 5:
                g16.b2 b2Var5 = (g16.b2) obj;
                return i13.bs.F(b2Var5, nk.B(b2Var5), false);
            case 6:
                g16.b2 b2Var6 = (g16.b2) obj;
                return new i29.d(new n8((j11.c7) b2Var6.G(j11.c7.class, null), (byte) 1), p51.j.D(new d70.b8(b2Var6, nh.D, (byte) 2)), new p51.f(new i29.c((q39.b) b2Var6.G(q39.b.class, nk.D), (i23.l) b2Var6.G(i23.l.class, nk.B), (c98.m) b2Var6.G(c98.m.class, null))));
            case 7:
                ((q14.j) obj).D = true;
                return b2Var;
            case 8:
                g16.w wVar = (g16.w) obj;
                wVar.B(j49.f8.B);
                wVar.B(c64.b.B);
                nj njVar = new nj(b44);
                g16.g gVar = wVar.B;
                g16.b5 b5Var = g16.b5.G;
                gVar.B(b5Var, 1, j21.b.class, null, njVar);
                gVar.C(g21.q.class, b5Var, 1, j20.bd.class, new nj((byte) 12));
                gVar.C(g21.q.class, b5Var, 1, j20.bq.class, new nj((byte) 13));
                return b2Var;
            case 9:
                g16.b2 b2Var7 = (g16.b2) obj;
                return new j20.bl(new i41.m((g21.k) b2Var7.G(g21.k.class, null)), p51.j.D(new i46.f(b2Var7, (byte) 12)));
            case 10:
                g16.w wVar2 = (g16.w) obj;
                wVar2.B(new g16.v(new nj((byte) 21)));
                wVar2.B(c64.b.C);
                wVar2.B(j29.q.B);
                wVar2.B(j49.f8.C);
                g16.c.J(wVar2, g16.b9.H, new nj((byte) 14));
                return b2Var;
            case 11:
                g16.b2 b2Var8 = (g16.b2) obj;
                return new j21.b(p51.j.D(new h41.z(b2Var8, (byte) 16)), (g12.b) b2Var8.G(g12.b.class, null));
            case 12:
                return j20.bd.C;
            case 13:
                return j20.bq.C;
            case 14:
                g16.b3 b3Var = (g16.b3) obj;
                g16.g gVar2 = b3Var.B;
                g16.b5 b5Var2 = b3Var.C;
                gVar2.B(b5Var2, 3, j48.b.class, null, new j04.h((byte) 25));
                gVar2.B(b3Var.C, 3, j46.l.class, null, new nj((byte) 15));
                gVar2.B(b3Var.C, 3, j24.bw.class, null, new nj((byte) 16));
                gVar2.B(b5Var2, 3, j20.d.class, null, new j04.h((byte) 26));
                gVar2.B(b5Var2, 3, j46.b0.class, null, new j04.h((byte) 27));
                gVar2.B(b5Var2, 3, j43.d.class, null, new j04.h((byte) 28));
                gVar2.B(b5Var2, 3, j47.x.class, null, new j04.h((byte) 29));
                gVar2.B(b3Var.C, 3, j47.bh.class, null, new nj((byte) 17));
                gVar2.B(b5Var2, 3, j22.s.class, null, new j20.bm(b78));
                g16.d dVarB = gVar2.B(b5Var2, 3, j22.v.class, null, new j20.bm(b101));
                g16.c.B(dVarB, p70.b8.B(j58.b.class));
                g16.c.B(dVarB, p70.b8.B(e52.fk.class));
                gVar2.B(b5Var2, 3, j53.d.class, null, new j20.bm(b100));
                gVar2.B(b5Var2, 3, j20.ch.class, null, new j20.bm((byte) 3));
                gVar2.B(b3Var.C, 3, j21.d.class, null, new nj((byte) 18));
                gVar2.B(b3Var.C, 3, j20.bl.class, null, new nj(b88));
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g16.b2 b2Var9 = (g16.b2) obj;
                return new j46.l(new c62.b((g21.k) b2Var9.G(g21.k.class, null)), new i97.hz((g21.k) b2Var9.G(g21.k.class, null), 6), p51.j.D(new h41.z(b2Var9, (byte) 17)), (g67.h) b2Var9.G(g67.h.class, null), (g12.z) b2Var9.G(g12.z.class, null), (g33.n) b2Var9.G(g33.n.class, null), (k64.n) b2Var9.G(k64.n.class, null));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return j24.bw.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g16.b2 b2Var10 = (g16.b2) obj;
                return new j47.bh(new h41.z(b2Var10, (byte) 18), (h42.h) b2Var10.G(h42.h.class, null));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                g16.b2 b2Var11 = (g16.b2) obj;
                return new j21.d(new i41.m((g21.k) b2Var11.G(g21.k.class, null)), p51.j.D(new i46.f(b2Var11, b44)));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g16.b2 b2Var12 = (g16.b2) obj;
                return new j47.b((Context) b2Var12.G(Context.class, null), (c26.v) b2Var12.G(c26.v.class, g16.b1.K), (g12.j) b2Var12.G(g12.j.class, null));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g16.b3 b3Var2 = (g16.b3) obj;
                g16.g gVar3 = b3Var2.B;
                g16.b5 b5Var3 = b3Var2.C;
                gVar3.B(b5Var3, 3, j48.b.class, null, new j20.bp((byte) 0));
                gVar3.B(b5Var3, 3, j22.s.class, null, new j20.bp((byte) 1));
                g16.c.B(gVar3.B(b5Var3, 3, j22.v.class, null, new j20.bp((byte) 2)), p70.b8.B(j58.b.class));
                gVar3.B(b3Var2.C, 3, j21.d.class, null, new bk1(b88));
                gVar3.B(b3Var2.C, 3, j47.g.class, null, new bk1((byte) 10));
                gVar3.B(b3Var2.C, 3, j47.bh.class, null, new bk1((byte) 11));
                return b2Var;
            case 21:
                g16.w wVar3 = (g16.w) obj;
                wVar3.B(c63.k.B);
                g16.c.J(wVar3, g16.b9.H, new nj((byte) 22));
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g16.b3 b3Var3 = (g16.b3) obj;
                b3Var3.B.B(b3Var3.C, 3, j47.g.class, null, new nj((byte) 19));
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((g16.w) obj).B.C(g21.q.class, g16.b5.G, 1, j24.r.class, new nj((byte) 26));
                return b2Var;
            case 24:
                g16.c.J((g16.w) obj, g16.b9.H, new nj((byte) 25));
                return b2Var;
            case 25:
                g16.b3 b3Var4 = (g16.b3) obj;
                b3Var4.B.B(b3Var4.C, 3, j24.b3.class, null, new j20.bm((byte) 4));
                return b2Var;
            case 26:
                return j24.r.C;
            case 27:
                Map map = (Map) obj;
                boolean z = !map.isEmpty();
                map.clear();
                return Boolean.valueOf(z);
            case 28:
                g16.w wVar4 = (g16.w) obj;
                g16.c.J(wVar4, g16.b9.H, new nj((byte) 29));
                g16.c.J(wVar4, j25.ds.L, new j25.dl(b56));
                return b2Var;
            default:
                g16.b3 b3Var5 = (g16.b3) obj;
                g16.g gVar4 = b3Var5.B;
                g16.b5 b5Var4 = b3Var5.C;
                byte b102 = 5;
                g16.c.B(gVar4.B(b5Var4, 3, j25.ct.class, null, new j20.bm(b102)), p70.b8.B(j25.d9.class));
                gVar4.B(b3Var5.C, 3, j25.c6.class, null, new j25.dl(b101));
                byte b103 = 6;
                gVar4.B(b5Var4, 3, j25.v.class, null, new j20.bm(b103));
                gVar4.C(k42.b6.class, b3Var5.C, 3, j25.w.class, new j25.dl(b100));
                gVar4.C(k42.b6.class, b3Var5.C, 3, j25.bk.class, new j25.dl((byte) 3));
                gVar4.B(b3Var5.C, 3, i07.b.class, null, new j25.dl((byte) 4));
                gVar4.B(b5Var4, 3, j25.cl.class, null, new j20.bm((byte) 7));
                gVar4.B(b5Var4, 3, j25.dv.class, null, new j20.bm((byte) 8));
                int i = j25.bj.L;
                gVar4.B(b5Var4, 3, j25.bj.class, null, new j20.bm(b88));
                gVar4.C(g66.b9.class, b3Var5.C, 3, j25.dq.class, new j25.dl(b102));
                gVar4.C(g21.q.class, b3Var5.C, 3, j25.fn.class, new j25.dl(b103));
                return b2Var;
        }
    }
}
