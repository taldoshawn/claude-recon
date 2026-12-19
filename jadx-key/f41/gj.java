package f41;

import android.content.Context;
import android.os.Process;
import d98.bg8;
import d98.c97;
import f15.mr;
import f16.wg;
import f33.bq6;
import f33.qx;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gj implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ gj(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        byte b44 = 25;
        Object obj2 = null;
        boolean z = false;
        switch (b) {
            case 0:
                return f5.L;
            case 1:
                return gb.C;
            case 2:
                g16.w wVar = (g16.w) obj;
                wVar.B(f16.dt.C);
                wVar.B(f16.dt.F);
                wVar.B(f34.b6.C);
                return b2Var;
            case 3:
                g16.w wVar2 = (g16.w) obj;
                wVar2.B(e93.l.B);
                wVar2.B(f16.dt.B);
                wVar2.B(f16.dt.D);
                wVar2.B(f16.dt.G);
                wVar2.B(wg.C);
                wVar2.B(f16.dt.H);
                wVar2.B(qx.B);
                wVar2.B(f16.dt.J);
                wVar2.B(f16.dt.K);
                wVar2.B(f16.dt.L);
                wVar2.B(f34.b6.G);
                wVar2.B(f34.b6.J);
                wVar2.B(f34.b6.K);
                wVar2.B(f34.b6.M);
                wVar2.B(f34.b6.B);
                wVar2.B(f34.b6.L);
                wVar2.B(f34.b6.N);
                wVar2.B(f34.b6.D);
                return b2Var;
            case 4:
                g16.w wVar3 = (g16.w) obj;
                wVar3.B.B(g16.b5.G, 1, f43.d.class, null, new gj((byte) 5));
                g16.c.J(wVar3, g16.b.H, new gj((byte) 6));
                return b2Var;
            case 5:
                g16.b2 b2Var2 = (g16.b2) obj;
                return new f43.d(new d37.jq(p51.j.D(new mr(b2Var2, (byte) 16)), (byte) 24), (g12.b) b2Var2.G(g12.b.class, null));
            case 6:
                g16.b3 b3Var = (g16.b3) obj;
                b3Var.B.C(g33.d.class, b3Var.C, 3, f43.h.class, new gj((byte) 7));
                return b2Var;
            case 7:
                return new f43.h(p51.j.D(new mr((g16.b2) obj, (byte) 17)));
            case 8:
                f43.g gVar = (f43.g) obj;
                gVar.P = true;
                f43.d dVarF = gVar.F();
                p90.b9.BF(dVarF.B, null, 0, new bq6(dVarF, (byte) 29), 3);
                return b2Var;
            case 9:
                g16.w wVar4 = (g16.w) obj;
                g16.g gVar2 = wVar4.B;
                gVar2.F(c26.l.class);
                gVar2.B(g16.b5.G, 1, f47.b2.class, null, new gj((byte) 11));
                wVar4.B(k40.bh.B);
                wVar4.B(new g16.v(new gj((byte) 23)));
                return b2Var;
            case 10:
                g16.w wVar5 = (g16.w) obj;
                g16.c.J(wVar5, g16.b9.H, new gj((byte) 12));
                wVar5.B(new g16.v(new gj((byte) 16)));
                return b2Var;
            case 11:
                return new f47.b2(true);
            case 12:
                g16.b3 b3Var2 = (g16.b3) obj;
                g16.g gVar3 = b3Var2.B;
                gVar3.B(b3Var2.C, 3, k40.b8.class, null, new f34.d9((byte) 19));
                gVar3.B(b3Var2.C, 3, c26.v.class, g16.b1.K, new gj((byte) 13));
                gVar3.B(b3Var2.C, 3, k40.t.class, null, new gj((byte) 14));
                return b2Var;
            case 13:
                g16.b2 b2Var3 = (g16.b2) obj;
                c26.v vVar = (c26.v) b2Var3.G(c26.v.class, null);
                g12.j jVar = (g12.j) b2Var3.G(g12.j.class, null);
                c26.t tVarD = vVar.D();
                tVarD.CG = c42.h.B((c42.h) tVarD.CG, jVar.getDefault(), null, null, 0, null, 16381);
                tVarD.CJ = new p51.f(null);
                return tVarD.F();
            case 14:
                g16.b2 b2Var4 = (g16.b2) obj;
                return new k40.n((Context) b2Var4.G(Context.class, null), (c26.v) b2Var4.G(c26.v.class, g16.b1.K));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                c37.c cVar = new c37.c();
                c37.c.D(cVar, (Context) ((g16.b2) obj).G(Context.class, null));
                return cVar.B();
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g16.w wVar6 = (g16.w) obj;
                f47.bm bmVar = f47.m.B;
                wVar6.B(new g16.v(new gj(b44)));
                g16.c.J(wVar6, g16.b9.H, new gj((byte) 17));
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g16.b3 b3Var3 = (g16.b3) obj;
                gj gjVar = new gj((byte) 15);
                g16.g gVar4 = b3Var3.B;
                gVar4.B(b3Var3.C, 3, c37.g.class, null, gjVar);
                gVar4.B(b3Var3.C, 3, c26.v.class, null, new gj((byte) 21));
                gVar4.B(b3Var3.C, 3, c26.v.class, g16.b1.J, new gj((byte) 22));
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                g16.b2 b2Var5 = (g16.b2) obj;
                c26.t tVarD2 = ((c26.v) b2Var5.G(c26.v.class, f47.j.B)).D();
                c26.f fVar = new c26.f();
                f47.r.B(fVar, (g34.g) b2Var5.G(g34.g.class, null));
                f16.fs fsVar = new f16.fs(b2Var5, (byte) 24);
                f47.bm bmVar2 = f47.m.B;
                fVar.C(new c38.m(14, new c13.g(fsVar, (byte) 28), null), p70.b8.B(c26.b7.class));
                tVarD2.CM = fVar.F();
                return tVarD2.F();
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g16.b2 b2Var6 = (g16.b2) obj;
                return new f47.b9((g21.t) b2Var6.G(g21.t.class, null), (c72.f) b2Var6.G(c72.f.class, null), (g62.c) b2Var6.G(g62.c.class, null), (c97) b2Var6.G(c97.class, null), Process.getStartElapsedRealtime());
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g16.b2 b2Var7 = (g16.b2) obj;
                g12.j jVar2 = (g12.j) b2Var7.G(g12.j.class, null);
                c26.l pVar = (f47.b9) b2Var7.G(f47.b9.class, null);
                c26.t tVar = new c26.t((Context) b2Var7.G(Context.class, null));
                p90.b4 b4VarC = jVar2.C();
                tVar.CG = c42.h.B((c42.h) tVar.CG, b4VarC, b4VarC, b4VarC, 0, null, 16369);
                tVar.CG = c42.h.B((c42.h) tVar.CG, jVar2.B(), null, null, 0, null, 16381);
                List listH = b2Var7.H(c26.l.class);
                if (!listH.isEmpty()) {
                    ListIterator listIterator = listH.listIterator(listH.size());
                    pVar = pVar;
                    while (listIterator.hasPrevious()) {
                        pVar = new f47.p((c26.l) listIterator.previous(), pVar);
                    }
                }
                tVar.CL = pVar;
                tVar.CK = new p51.f(null);
                tVar.CG = c42.h.B((c42.h) tVar.CG, null, null, null, 4, null, 16351);
                ((c26.n) tVar.CN).B(c26.w.B, Boolean.FALSE);
                c26.f fVar2 = new c26.f();
                f47.r.B(fVar2, (g34.g) b2Var7.G(g34.g.class, null));
                bg8 bg8Var = new bg8(b2Var7, (byte) 24);
                f47.bm bmVar3 = f47.m.B;
                fVar2.C(new c38.m(14, new c13.g(bg8Var, (byte) 28), null), p70.b8.B(c26.b7.class));
                tVar.CM = fVar2.F();
                return tVar.F();
            case 21:
                g16.b2 b2Var8 = (g16.b2) obj;
                c37.g gVar5 = (c37.g) b2Var8.G(c37.g.class, null);
                g37.j jVar3 = (g37.j) b2Var8.G(g37.j.class, null);
                f47.b1 b1Var = (f47.b1) b2Var8.G(f47.b1.class, null);
                c26.t tVarD3 = ((c26.v) b2Var8.G(c26.v.class, f47.j.B)).D();
                tVarD3.getClass();
                tVarD3.CJ = new p51.f(gVar5);
                b1Var.B(tVarD3);
                c26.f fVar3 = new c26.f();
                f47.r.B(fVar3, (g34.g) b2Var8.G(g34.g.class, null));
                f47.x xVar = new f47.x(b1Var, (byte) 1);
                ArrayList arrayList = fVar3.B;
                arrayList.add(xVar);
                k40.b8 b8Var = (k40.b8) b2Var8.G(k40.b8.class, null);
                bg8 bg8Var2 = new bg8(b2Var8, b44);
                f47.bm bmVar4 = f47.m.B;
                fVar3.C(new c38.m(12, new f15.kf(bg8Var2, b8Var, b1Var, (byte) 2), new f47.k(b1Var, (byte) 0)), p70.b8.B(c26.b7.class));
                arrayList.add(new f47.x(jVar3, (byte) 0));
                arrayList.add(new c34.j((Context) b2Var8.G(Context.class, null), gVar5, (c68.b1) b2Var8.G(c68.b1.class, null), (g12.j) b2Var8.G(g12.j.class, null)));
                tVarD3.CM = fVar3.F();
                return tVarD3.F();
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g16.b2 b2Var9 = (g16.b2) obj;
                f47.b1 b1Var2 = (f47.b1) b2Var9.G(f47.b1.class, null);
                c26.t tVarD4 = ((c26.v) b2Var9.G(c26.v.class, f47.j.B)).D();
                b1Var2.B(tVarD4);
                c26.f fVar4 = new c26.f();
                fVar4.C(f47.bg.B, p70.b8.B(c26.b7.class));
                f47.r.B(fVar4, (g34.g) b2Var9.G(g34.g.class, null));
                f47.x xVar2 = new f47.x(b1Var2, (byte) 1);
                ArrayList arrayList2 = fVar4.B;
                arrayList2.add(xVar2);
                arrayList2.add(new f47.b0());
                f16.fs fsVar2 = new f16.fs(b2Var9, (byte) 25);
                f47.bm bmVar5 = f47.m.B;
                fVar4.C(new c38.m(12, new f15.kf(fsVar2, obj2, b1Var2, (byte) 2), new f47.k(b1Var2, z ? 1 : 0)), p70.b8.B(c26.b7.class));
                tVarD4.CM = fVar4.F();
                return tVarD4.F();
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                g16.w wVar7 = (g16.w) obj;
                f47.bm bmVar6 = f47.m.B;
                wVar7.B(new g16.v(new gj((byte) 26)));
                gj gjVar2 = new gj((byte) 19);
                g16.g gVar6 = wVar7.B;
                g16.b5 b5Var = g16.b5.G;
                gVar6.B(b5Var, 1, f47.b9.class, null, gjVar2);
                gVar6.B(b5Var, 2, c26.v.class, f47.j.B, new gj((byte) 20));
                return b2Var;
            case 24:
                g16.b3 b3Var4 = (g16.b3) obj;
                b3Var4.B.B(b3Var4.C, 3, c26.v.class, null, new gj((byte) 18));
                return b2Var;
            case 25:
                g16.c.J((g16.w) obj, g16.b9.H, new gj((byte) 27));
                return b2Var;
            case 26:
                ((g16.w) obj).B.B(g16.b5.G, 1, q20.k.class, g16.b1.L, new gj((byte) 28));
                return b2Var;
            case 27:
                g16.b3 b3Var5 = (g16.b3) obj;
                b3Var5.B.B(b3Var5.C, 3, f47.b1.class, null, new f34.d9((byte) 20));
                return b2Var;
            case 28:
                g16.b2 b2Var10 = (g16.b2) obj;
                return f47.m.B(b2Var10, (OkHttpClient) b2Var10.G(OkHttpClient.class, g16.b1.B));
            default:
                g16.w wVar8 = (g16.w) obj;
                g16.g gVar7 = wVar8.B;
                g16.b5 b5Var2 = g16.b5.G;
                gVar7.C(h53.g.class, b5Var2, 1, f51.c.class, new f34.d9((byte) 22));
                gVar7.B(b5Var2, 1, f52.h.class, null, new f34.d9((byte) 21));
                wVar8.B(new g16.v(new f49.l((byte) 11)));
                gVar7.C(g21.q.class, b5Var2, 1, f49.g.class, new f49.l((byte) 2));
                return b2Var;
        }
    }
}
