package h29;

import android.content.Context;
import d00.ct;
import d00.d0;
import d00.dl;
import d00.dp;
import d00.dz;
import d98.c41;
import d98.nk;
import f41.gz;
import h14.h4;
import h34.cc;
import h34.db;
import h34.dc;
import h34.df;
import h34.f7;
import h34.g0;
import h34.g1;
import h34.hc;
import h34.j1;
import h34.j4;
import h34.kt;
import h34.m4;
import java.util.List;
import k32.dg;
import k88.f3;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ r(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        byte b44 = 0;
        switch (b) {
            case 0:
                return Boolean.valueOf(((d00.bx) obj) instanceof d00.f);
            case 1:
                return Boolean.valueOf(((d00.bx) obj) instanceof d0);
            case 2:
                return Boolean.valueOf(((d00.bx) obj) instanceof dz);
            case 3:
                return Boolean.valueOf(((d00.bx) obj) instanceof ct);
            case 4:
                return Boolean.valueOf(((d00.bx) obj) instanceof dp);
            case 5:
                return Boolean.valueOf(((d00.bx) obj) instanceof dl);
            case 6:
                return Boolean.valueOf(((d00.bx) obj) instanceof d00.h);
            case 7:
                g16.w wVar = (g16.w) obj;
                g16.c.J(wVar, g16.b9.H, new r((byte) 8));
                wVar.B(new g16.v(new r((byte) 12)));
                return b2Var;
            case 8:
                g16.b3 b3Var = (g16.b3) obj;
                r rVar = new r((byte) 9);
                g16.g gVar = b3Var.B;
                gVar.B(b3Var.C, 3, b7.class, null, rVar);
                gVar.C(g21.q.class, b3Var.C, 3, q.class, new r((byte) 10));
                return b2Var;
            case 9:
                g16.b2 b2Var2 = (g16.b2) obj;
                g68.k kVar = (g68.k) b2Var2.G(g68.k.class, null);
                c78.l lVar = (c78.l) b2Var2.G(c78.l.class, null);
                g67.h hVar = (g67.h) b2Var2.G(g67.h.class, null);
                c78.b4 b4Var = (c78.b4) b2Var2.G(c78.b4.class, null);
                g62.c cVar = (g62.c) b2Var2.G(g62.c.class, null);
                d00.b8 b8Var = (d00.b8) b2Var2.G(d00.b8.class, null);
                g21.k kVar2 = (g21.k) b2Var2.G(g21.k.class, null);
                g66.bg bgVar = (g66.bg) b2Var2.G(g66.bg.class, null);
                o98.d dVar = new o98.d((i59.d) b2Var2.G(i59.d.class, null));
                p pVar = (p) b2Var2.G(p.class, null);
                g12.z zVar = (g12.z) b2Var2.G(g12.z.class, null);
                g66.c cVar2 = (g66.c) b2Var2.G(g66.c.class, null);
                bw b8Var2 = (bw) b2Var2.J(bw.class, null);
                if (b8Var2 == null) {
                    b8Var2 = new b8();
                }
                return new b7(kVar, lVar, hVar, b4Var, cVar, b8Var, kVar2, bgVar, dVar, pVar, zVar, cVar2, b8Var2);
            case 10:
                return q.C;
            case 11:
                g16.b2 b2Var3 = (g16.b2) obj;
                return new c((bn) b2Var3.J(bn.class, null), (g46.b) b2Var3.G(g46.b.class, null), (d54.b1) b2Var3.J(d54.b1.class, null), (f3) b2Var3.J(f3.class, null), (nk) b2Var3.J(nk.class, null), (d54.b3) b2Var3.J(d54.b3.class, null));
            case 12:
                g16.c.J((g16.w) obj, g16.b9.H, new r((byte) 13));
                return b2Var;
            case 13:
                g16.b3 b3Var2 = (g16.b3) obj;
                b3Var2.B.B(b3Var2.C, 3, p.class, null, new r((byte) 11));
                return b2Var;
            case 14:
                g16.c.J((g16.w) obj, g16.b9.H, new r((byte) 15));
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g16.b3 b3Var3 = (g16.b3) obj;
                g16.g gVar2 = b3Var3.B;
                g16.b5 b5Var = b3Var3.C;
                gVar2.B(b5Var, 3, h32.f.class, null, new h25.g((byte) 5));
                gVar2.B(b5Var, 3, h32.h.class, null, new h25.g((byte) 6));
                gVar2.B(b3Var3.C, 3, h32.c.class, null, new r((byte) 16));
                gVar2.C(g21.q.class, b3Var3.C, 3, h32.g.class, new r((byte) 17));
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g16.b2 b2Var4 = (g16.b2) obj;
                byte b56 = 5;
                return new h32.c((h32.f) b2Var4.G(h32.f.class, null), (g66.bg) b2Var4.G(g66.bg.class, null), (c68.b1) b2Var4.G(c68.b1.class, null), (g12.z) b2Var4.G(g12.z.class, null), new d56.b9(p51.j.D(new gz(b2Var4, b56)), b56));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return h32.g.C;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                List list = (List) obj;
                g92.s sVar = (g92.s) p52.b2.C1(list);
                return new g92.s(sVar.C(), sVar.B(), p52.b2.BT(list, 1));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g16.b3 b3Var4 = (g16.b3) obj;
                g16.c.B(b3Var4.B.B(b3Var4.C, 3, h34.k.class, null, new h34.l(b44)), p70.b8.B(dc.class));
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g16.c.J((g16.w) obj, g16.b9.H, new r((byte) 19));
                return b2Var;
            case 21:
                g16.c.J((g16.w) obj, g16.b9.H, new r((byte) 22));
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g16.b3 b3Var5 = (g16.b3) obj;
                r rVar2 = new r((byte) 23);
                g16.g gVar3 = b3Var5.B;
                g16.c.B(gVar3.B(b3Var5.C, 3, h34.h.class, null, rVar2), p70.b8.B(cc.class));
                gVar3.B(b3Var5.C, 3, h34.bq.class, null, new h34.l((byte) 1));
                g16.c.B(gVar3.B(b3Var5.C, 3, hc.class, null, new r((byte) 24)), p70.b8.B(kt.class));
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                g16.b2 b2Var5 = (g16.b2) obj;
                return new h34.h((Context) b2Var5.G(Context.class, null), (g62.c) b2Var5.G(g62.c.class, null), ((k32.c) b2Var5.G(k32.c.class, null)).B, ((dg) b2Var5.G(dg.class, null)).B, (g39.x) b2Var5.J(g39.x.class, null), new h4((g66.bg) b2Var5.G(g66.bg.class, null), (g33.n) b2Var5.G(g33.n.class, null), (byte) 4));
            case 24:
                g16.b2 b2Var6 = (g16.b2) obj;
                return j1.S((Context) b2Var6.G(Context.class, null), (cc) b2Var6.G(cc.class, null), (k64.n) b2Var6.G(k64.n.class, null), (h34.bq) b2Var6.G(h34.bq.class, null), (g12.z) b2Var6.G(g12.z.class, null), (g12.j) b2Var6.G(g12.j.class, null), (g33.n) b2Var6.G(g33.n.class, null));
            case 25:
                return j4.c.B38((j4.c) obj, 447);
            case 26:
                g16.w wVar2 = (g16.w) obj;
                wVar2.B(new g16.v(new r((byte) 20)));
                g16.c.J(wVar2, g16.b9.H, new r((byte) 27));
                return b2Var;
            case 27:
                g16.b3 b3Var6 = (g16.b3) obj;
                r rVar3 = new r((byte) 28);
                g16.g gVar4 = b3Var6.B;
                g16.c.B(gVar4.B(b3Var6.C, 3, m4.class, null, rVar3), p70.b8.B(df.class));
                gVar4.C(g21.q.class, b3Var6.C, 3, g0.class, new r((byte) 29));
                gVar4.C(g21.q.class, b3Var6.C, 3, g1.class, new db((byte) 0));
                return b2Var;
            case 28:
                g16.b2 b2Var7 = (g16.b2) obj;
                return new m4((dc) b2Var7.G(dc.class, null), (g25.cc) b2Var7.G(g25.cc.class, null), (i22.k) b2Var7.G(i22.k.class, null), (g25.m) b2Var7.G(g25.m.class, null), (g12.z) b2Var7.G(g12.z.class, null), (g12.j) b2Var7.G(g12.j.class, null), (g62.c) b2Var7.G(g62.c.class, null), (c41) b2Var7.G(c41.class, null), (g33.n) b2Var7.G(g33.n.class, null), (g66.bg) b2Var7.G(g66.bg.class, null), new f7((g21.k) b2Var7.G(g21.k.class, null)), q41.w.CF);
            default:
                return g0.C;
        }
    }
}
