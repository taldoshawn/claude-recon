package d94;

import d47.d9;
import d54.b32;
import d89.fx;
import d89.h5;
import d89.h9;
import d98.b55;
import d98.b84;
import d98.bg4;
import d98.bn6;
import d98.bt7;
import d98.c42;
import d98.c43;
import d98.c45;
import d98.c54;
import d98.c95;
import d98.cc7;
import d98.cn5;
import d98.cp1;
import d98.cq2;
import d98.cq7;
import d98.cq9;
import d98.ct8;
import d98.d1;
import d98.d90;
import d98.dc3;
import d98.dd;
import d98.dg3;
import d98.dk8;
import d98.dn;
import d98.dp;
import d98.fs;
import d98.fv;
import d98.fw;
import d98.m5;
import d98.p1;
import e32.k7;
import e32.mf;
import e81.f7;
import k67.gf;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c7 implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ c7(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = 3;
        byte b44 = 13;
        byte b56 = 1;
        byte b78 = 7;
        byte b88 = 15;
        byte b100 = 14;
        byte b101 = 6;
        byte b102 = 12;
        byte b103 = 5;
        byte b104 = 8;
        switch (this.CF) {
            case 0:
                g21.k kVar = ((h9) ((g16.b2) obj).G(h9.class, null)).B;
                fx.C.getClass();
                return g21.p.C(kVar, fx.CQ()) ? c8.CF : new t();
            case 1:
                c4 c4Var = (c4) obj;
                t tVar = c4Var instanceof t ? (t) c4Var : null;
                if (tVar != null) {
                    tVar.close();
                }
                return p51.b2.B;
            case 2:
                g16.c.J((g16.w) obj, g16.b9.H, new c7(b));
                return p51.b2.B;
            case 3:
                g16.b3 b3Var = (g16.b3) obj;
                c7 c7Var = new c7((byte) 4);
                g16.g gVar = b3Var.B;
                g16.c.G(gVar.B(b3Var.C, 3, bd.class, null, c7Var), new c7(b103));
                gVar.B(b3Var.C, 3, c2.class, g.B, new c7(b101));
                gVar.B(b3Var.C, 2, c2.class, null, new c7(b78));
                return p51.b2.B;
            case 4:
                g16.b2 b2Var = (g16.b2) obj;
                return new bd((g25.m) b2Var.G(g25.m.class, null), (g33.n) b2Var.G(g33.n.class, null), (g33.b) b2Var.G(g33.b.class, null));
            case 5:
                h80.x xVar = ((bd) obj).G;
                if (xVar != null) {
                    xVar.B();
                }
                return p51.b2.B;
            case 6:
                return c9.B((g16.b2) obj);
            case 7:
                return c9.B((g16.b2) obj);
            case 8:
                Long l = (Long) obj;
                l.longValue();
                return l;
            case 9:
                g16.w wVar = (g16.w) obj;
                g16.g gVar2 = wVar.B;
                gVar2.F(g66.b9.class);
                gVar2.F(g66.b.class);
                g16.c.J(wVar, g16.b9.H, new c7((byte) 10));
                return p51.b2.B;
            case 10:
                g16.b3 b3Var2 = (g16.b3) obj;
                c7 c7Var2 = new c7((byte) 11);
                g16.g gVar3 = b3Var2.B;
                gVar3.B(b3Var2.C, 3, d97.d.class, null, c7Var2);
                gVar3.B(b3Var2.C, 3, d97.b.class, null, new c7(b102));
                return p51.b2.B;
            case 11:
                return new d97.d(((g16.b2) obj).H(g66.b9.class));
            case 12:
                return new d97.b(((g16.b2) obj).H(g66.b.class));
            case 13:
                g16.c.J((g16.w) obj, g16.b9.H, new c7(b100));
                return p51.b2.B;
            case 14:
                g16.b3 b3Var3 = (g16.b3) obj;
                b3Var3.B.B(b3Var3.C, 3, cc7.class, null, new m5(b101));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return new dg3(((g16.b2) obj).H(c45.class));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return new c95(((g16.b2) obj).H(dk8.class));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return new cp1((g21.k) ((g16.b2) obj).G(g21.k.class, null));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                g16.b2 b2Var2 = (g16.b2) obj;
                return new cq9((e59.h) b2Var2.G(e59.h.class, null), (cp1) b2Var2.G(cp1.class, null), (cq2) b2Var2.G(cq2.class, null), (mf) b2Var2.J(mf.class, null));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return new ct8((cq7) ((g16.b2) obj).J(cq7.class, null));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return d1.C;
            case 21:
                g16.w wVar2 = (g16.w) obj;
                g16.g gVar4 = wVar2.B;
                gVar4.F(c45.class);
                gVar4.F(c42.class);
                gVar4.F(dk8.class);
                g16.c.J(wVar2, g16.b9.H, new c7((byte) 22));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g16.b3 b3Var4 = (g16.b3) obj;
                c7 c7Var3 = new c7(b88);
                g16.g gVar5 = b3Var4.B;
                gVar5.B(b3Var4.C, 3, dg3.class, null, c7Var3);
                gVar5.B(b3Var4.C, 3, c95.class, null, new c7((byte) 16));
                gVar5.B(b3Var4.C, 3, cp1.class, null, new c7((byte) 17));
                g16.b5 b5Var = b3Var4.C;
                gVar5.B(b5Var, 3, cq2.class, null, new m5(b78));
                gVar5.B(b5Var, 3, b55.class, null, new m5(b104));
                gVar5.B(b3Var4.C, 3, cq9.class, null, new c7((byte) 18));
                gVar5.B(b5Var, 3, bt7.class, null, new m5((byte) 9));
                gVar5.B(b3Var4.C, 3, ct8.class, null, new c7((byte) 19));
                gVar5.B(b5Var, 3, c54.class, null, new m5((byte) 10));
                gVar5.B(b5Var, 3, dc3.class, null, new m5((byte) 11));
                gVar5.C(g21.q.class, b3Var4.C, 3, d1.class, new c7((byte) 20));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                g16.w wVar3 = (g16.w) obj;
                wVar3.B(p1.B);
                wVar3.B(e38.b3.C);
                wVar3.B(e22.j.B);
                wVar3.B(k7.B);
                wVar3.B(e59.c.B);
                wVar3.B(e65.d.B);
                wVar3.B(e81.bv.B);
                wVar3.B(e99.b5.B);
                fs fsVar = new fs((byte) 10);
                g16.g gVar6 = wVar3.B;
                g16.b5 b5Var2 = g16.b5.G;
                gVar6.B(b5Var2, 1, b84.class, null, fsVar);
                gVar6.C(gf.class, b5Var2, 1, bg4.class, new fs(b102));
                gVar6.C(gf.class, b5Var2, 1, cn5.class, new fs(b44));
                gVar6.C(g21.q.class, b5Var2, 1, dd.class, new fs(b100));
                gVar6.C(g21.q.class, b5Var2, 1, dn.class, new fs(b88));
                gVar6.C(g21.q.class, b5Var2, 1, dp.class, new fs((byte) 16));
                gVar6.C(g21.q.class, b5Var2, 1, e50.b3.class, new fs((byte) 17));
                gVar6.C(g21.q.class, b5Var2, 1, e82.f.class, new c7((byte) 24));
                gVar6.C(g21.q.class, b5Var2, 1, e56.s.class, new c7((byte) 25));
                gVar6.C(g21.q.class, b5Var2, 1, h35.c4.class, new c7((byte) 26));
                gVar6.C(g21.q.class, b5Var2, 1, j92.h.class, new fs((byte) 11));
                return p51.b2.B;
            case 24:
                return e82.f.C;
            case 25:
                return e56.s.C;
            case 26:
                return h35.c4.C;
            case 27:
                g16.b3 b3Var5 = (g16.b3) obj;
                c7 c7Var4 = new c7((byte) 28);
                g16.g gVar7 = b3Var5.B;
                gVar7.B(b3Var5.C, 3, c43.class, null, c7Var4);
                gVar7.B(b3Var5.C, 3, e89.c1.class, null, new fs((byte) 0));
                gVar7.B(b3Var5.C, 3, e98.bv.class, null, new fs(b56));
                g16.b5 b5Var3 = b3Var5.C;
                gVar7.B(b5Var3, 3, e80.c.class, null, new m5(b102));
                gVar7.B(b3Var5.C, 3, e44.b9.class, null, new fs((byte) 2));
                gVar7.B(b5Var3, 3, e74.b1.class, null, new m5(b44));
                gVar7.B(b3Var5.C, 3, d98.fx.class, null, new fs(b));
                gVar7.C(k42.b6.class, b3Var5.C, 3, e50.c.class, new fs(b103));
                gVar7.C(k42.b6.class, b3Var5.C, 3, e50.b6.class, new fs(b101));
                gVar7.B(b5Var3, 3, e86.r.class, null, new m5(b100));
                gVar7.B(b5Var3, 3, e46.b.class, null, new m5(b88));
                gVar7.B(b3Var5.C, 3, e46.d.class, null, new fs(b78));
                gVar7.B(b5Var3, 3, f06.b6.class, null, new m5((byte) 16));
                gVar7.B(b5Var3, 3, f06.b.class, null, new m5((byte) 17));
                gVar7.B(b3Var5.C, 3, fv.class, null, new fs(b104));
                gVar7.B(b3Var5.C, 3, fw.class, null, new fs((byte) 9));
                gVar7.B(b3Var5.C, 3, d90.class, null, new c7((byte) 29));
                gVar7.B(b5Var3, 3, e00.bd.class, null, new m5((byte) 18));
                return p51.b2.B;
            case 28:
                return new bn6();
            default:
                g16.b2 b2Var3 = (g16.b2) obj;
                f7 f7Var = (f7) b2Var3.G(f7.class, null);
                return new d90(new b32(1, f7Var, null, "", "226946ed665d", 0, (byte) 21), new d9(p93.v.B2(g10.b.F(new e30.j(f7Var, b104)), 1), b103), (f04.bl) b2Var3.G(f04.bl.class, null), (h5) b2Var3.G(h5.class, null));
        }
    }
}
