package i13;

import i02.gp;
import java.util.ArrayList;
import java.util.List;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ g(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        byte b44 = 1;
        byte b56 = 0;
        byte b78 = 0;
        switch (b) {
            case 0:
                g16.b3 b3Var = (g16.b3) obj;
                g gVar = new g((byte) 3);
                g16.g gVar2 = b3Var.B;
                gVar2.B(b3Var.C, 3, i14.f.class, null, gVar);
                gVar2.B(b3Var.C, 3, i17.k.class, null, new g((byte) 4));
                gVar2.B(b3Var.C, 3, i22.k.class, null, new gp((byte) 20));
                gVar2.B(b3Var.C, 3, i22.l.class, null, new gp((byte) 21));
                gVar2.B(b3Var.C, 3, i22.c5.class, g16.b1.B0, new gp((byte) 22));
                gVar2.B(b3Var.C, 3, i22.k.class, g16.b1.D, new gp((byte) 23));
                gVar2.B(b3Var.C, 3, i22.c.class, null, new gp((byte) 24));
                return b2Var;
            case 1:
                g16.b2 b2Var2 = (g16.b2) obj;
                return c.B((c) b2Var2.G(c.class, null), (i22.bf) b2Var2.G(i22.bf.class, g16.b1.T), null, null, false, null, 254);
            case 2:
                return new f((g16.b2) obj);
            case 3:
                g16.b2 b2Var3 = (g16.b2) obj;
                k32.cm cmVar = k32.cm.B;
                return new i14.f(new i01.g(k32.cm.H(((k32.c) b2Var3.G(k32.c.class, null)).B), (d57.b5) b2Var3.J(d57.b5.class, null), (byte) 4));
            case 4:
                return new h((i14.f) ((g16.b2) obj).G(i14.f.class, null));
            case 5:
                return (q20.br) obj;
            case 6:
                g16.w wVar = (g16.w) obj;
                wVar.B(bs.G);
                wVar.B(j.C);
                g gVar3 = new g((byte) 14);
                g16.g gVar4 = wVar.B;
                g16.b5 b5Var = g16.b5.G;
                gVar4.B(b5Var, 1, q14.c.class, null, gVar3);
                gVar4.B(b5Var, 1, String.class, g16.b1.N, new g((byte) 15));
                gVar4.B(b5Var, 1, String.class, g16.b1.X, new g((byte) 16));
                gVar4.B(b5Var, 1, g37.j.class, g16.b1.Z, new g((byte) 17));
                gVar4.B(b5Var, 1, String.class, g16.b1.P, new g((byte) 18));
                gVar4.B(b5Var, 1, c.class, null, new g((byte) 19));
                gVar4.F(i22.p.class);
                gVar4.F(i22.bg.class);
                gVar4.F(bp.class);
                g16.c.B(gVar4.B(b5Var, 1, c98.m.class, null, new br(b78)), p70.b8.B(c98.k.class));
                gVar4.C(g21.q.class, b5Var, 1, bt.class, new g((byte) 7));
                return b2Var;
            case 7:
                return bt.C;
            case 8:
                g16.b3 b3Var2 = (g16.b3) obj;
                g16.b0 b0Var = g16.b1.Q;
                g gVar5 = new g((byte) 9);
                g16.g gVar6 = b3Var2.B;
                gVar6.B(b3Var2.C, 3, String.class, b0Var, gVar5);
                gVar6.B(b3Var2.C, 3, String.class, g16.b1.R, new g((byte) 10));
                return b2Var;
            case 9:
                g16.b2 b2Var4 = (g16.b2) obj;
                return h0.ct.T(bs.B(b2Var4).B(), "/mobile/web-view-sandbox-runtime/", ((g66.bg) b2Var4.G(g66.bg.class, null)).F, "/");
            case 10:
                g16.b2 b2Var5 = (g16.b2) obj;
                g37.j jVarB = bs.B(b2Var5);
                g66.bg bgVar = (g66.bg) b2Var5.G(g66.bg.class, null);
                g16.v vVar = c8.B;
                return h0.ct.T(p79.x.FL(jVarB.B(), '/'), "/mobile/mcp-app-runtime/", bgVar.F, "/");
            case 11:
                g16.w wVar2 = (g16.w) obj;
                wVar2.B(bs.H);
                wVar2.B(j.D);
                return b2Var;
            case 12:
                g16.w wVar3 = (g16.w) obj;
                wVar3.B(bs.J);
                wVar3.B(j.F);
                return b2Var;
            case 13:
                g16.w wVar4 = (g16.w) obj;
                wVar4.B(bs.K);
                g16.c.J(wVar4, g16.b9.H, new g((byte) 8));
                return b2Var;
            case 14:
                return f93.h.Z();
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return e8.l.B8(bs.B((g16.b2) obj).B(), "/api/");
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g37.j jVarB5 = f89.t.B5(bs.B((g16.b2) obj));
                k26.b8.B("/settings/billing");
                return f89.t.BP(jVarB5, "/settings/billing");
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return f89.t.B5(bs.B((g16.b2) obj));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return bs.B((g16.b2) obj) instanceof g37.f ? "https://www.claudeusercontent.com" : "https://staging.claudeusercontent.com";
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g16.b2 b2Var6 = (g16.b2) obj;
                p51.p pVarD = p51.j.D(new h80.c4(b2Var6, (byte) 10));
                q14.c cVar = (q14.c) b2Var6.G(q14.c.class, null);
                c98.k kVar = (c98.k) b2Var6.G(c98.k.class, null);
                i22.bn bnVar = (i22.bn) b2Var6.G(i22.bn.class, null);
                g12.j jVar = (g12.j) b2Var6.G(g12.j.class, null);
                g37.j jVarB2 = bs.B(b2Var6);
                c71.b bVar = new c71.b(pVarD, (byte) 4);
                bn bnVar2 = new bn((w) b2Var6.G(w.class, null), (g30.h) b2Var6.G(g30.h.class, null));
                g73.b bVar2 = (g73.b) b2Var6.G(g73.b.class, null);
                List listH = b2Var6.H(bp.class);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listH) {
                    if (obj2 instanceof i22.b8) {
                        arrayList.add(obj2);
                    }
                }
                return new c(cVar, kVar, bnVar, jVar, jVarB2, bVar, bnVar2, bVar2, arrayList, b2Var6.H(i22.p.class), new gp((byte) 18));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return Boolean.valueOf(((q20.bh) obj) instanceof c9);
            case 21:
                g16.b2 b2Var7 = (g16.b2) obj;
                return ((i20.bc_) b2Var7.G(i20.bc_.class, null)).B((OkHttpClient) b2Var7.G(OkHttpClient.class, null));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g16.b2 b2Var8 = (g16.b2) obj;
                q20.bn bnVarC = ((OkHttpClient) b2Var8.G(OkHttpClient.class, null)).C();
                i3.b.C5(bnVarC);
                bnVarC.N = q20.z.JT;
                return ((i20.bc_) b2Var8.G(i20.bc_.class, null)).B(new OkHttpClient(bnVarC));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                g16.b2 b2Var9 = (g16.b2) obj;
                return c8.C(b2Var9, bs.F(b2Var9, (OkHttpClient) b2Var9.G(OkHttpClient.class, g16.b1.C), true), new h81.b1((b4) b2Var9.G(b4.class, null), (byte) 11), (q20.z) b2Var9.G(q20.z.class, null), c8.B((cj) b2Var9.G(cj.class, null), (i17.b0) b2Var9.J(i17.b0.class, null), null), null);
            case 24:
                g16.v vVar2 = c8.B;
                return null;
            case 25:
                g16.w wVar5 = (g16.w) obj;
                wVar5.B(i20.bb.B);
                g gVar7 = new g((byte) 28);
                g16.g gVar8 = wVar5.B;
                g16.b5 b5Var2 = g16.b5.G;
                gVar8.B(b5Var2, 1, g37.j.class, null, gVar7);
                gVar8.B(b5Var2, 1, i22.bn.class, null, new g((byte) 29));
                gVar8.B(b5Var2, 1, w.class, null, new c3(b56));
                byte b88 = 2;
                gVar8.B(b5Var2, 1, cr.class, null, new br(b88));
                gVar8.B(b5Var2, 1, cj.class, null, new c3(b44));
                byte b100 = 3;
                gVar8.B(b5Var2, 1, c72.ck.class, null, new br(b100));
                gVar8.B(b5Var2, 1, bc_.class, null, new c3(b88));
                gVar8.B(b5Var2, 1, i20.bj.class, null, new c3(b100));
                gVar8.B(b5Var2, 1, c4.class, null, new c3((byte) 4));
                gVar8.B(b5Var2, 1, i31.j.class, null, new c3((byte) 5));
                gVar8.B(b5Var2, 1, c1.class, null, new c3((byte) 6));
                gVar8.B(b5Var2, 1, i22.b4.class, null, new c3((byte) 7));
                return b2Var;
            case 26:
                g16.w wVar6 = (g16.w) obj;
                wVar6.B(i17.f.D);
                g16.c.J(wVar6, g16.b.H, new g((byte) 27));
                return b2Var;
            case 27:
                g16.b3 b3Var3 = (g16.b3) obj;
                g16.b0 b0Var2 = g16.b1.C;
                g gVar9 = new g((byte) 21);
                g16.g gVar10 = b3Var3.B;
                gVar10.B(b3Var3.C, 3, OkHttpClient.class, b0Var2, gVar9);
                gVar10.B(b3Var3.C, 3, OkHttpClient.class, g16.b1.M, new g((byte) 22));
                gVar10.B(b3Var3.C, 3, b4.class, null, new br((byte) 1));
                gVar10.B(b3Var3.C, 3, i22.bf.class, null, new g((byte) 23));
                return b2Var;
            case 28:
                return ((g56.b9) ((g16.b2) obj).G(g56.b9.class, null)).B2();
            default:
                g16.v vVar3 = c8.B;
                return i22.v.C;
        }
    }
}
