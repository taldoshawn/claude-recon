package i22;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import d38.cl;
import d38.dp;
import d98.kq;
import e89.sm;
import f15.l4;
import h34.d1;
import i02.cd;
import i02.gv;
import java.util.LinkedHashMap;
import k32.dg;
import k88.jh;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bj implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ bj(byte b) {
        this.CF = b;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x04d8  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        byte b = 1;
        p58.f fVar = null;
        p58.f fVar2 = null;
        switch (this.CF) {
            case 0:
                return p52.bb.CF;
            case 1:
                return p51.b2.B;
            case 2:
                q20.bh bhVar = (q20.bh) obj;
                if (!(bhVar instanceof i23.b5)) {
                    z = bhVar instanceof i23.j;
                }
                return Boolean.valueOf(z);
            case 3:
                return Boolean.valueOf(((q20.bh) obj) instanceof i23.b5);
            case 4:
                p51.q qVar = (p51.q) obj;
                return qVar.CF + "=" + qVar.CH;
            case 5:
                return ((Throwable) obj).getCause();
            case 6:
                return ((Throwable) obj).getMessage();
            case 7:
                i33.bz bzVar = (i33.bz) l01.b.H(((l01.bd) obj).B.D(), "GroveNoticeSavedState", g51.p.C(i33.bz.class));
                i33.c cVar = new i33.c();
                cVar.CF = bzVar;
                return cVar;
            case 8:
                g16.c.J((g16.w) obj, g16.b9.H, new bj((byte) 9));
                return p51.b2.B;
            case 9:
                g16.b3 b3Var = (g16.b3) obj;
                g16.g gVar = b3Var.B;
                g16.b5 b5Var = b3Var.C;
                gVar.B(b5Var, 3, i33.b2.class, null, new i20.b9(b));
                gVar.B(b3Var.C, 3, i33.b1.class, null, new bj((byte) 10));
                g16.c.B(gVar.B(b3Var.C, 3, i33.z.class, null, new bj((byte) 11)), p70.b8.B(g66.c.class));
                gVar.B(b3Var.C, 3, i33.t.class, null, new bj((byte) 12));
                gVar.B(b5Var, 3, i33.bx.class, null, new i20.b9((byte) 2));
                gVar.B(b3Var.C, 3, i33.bc_.class, null, new bj((byte) 13));
                gVar.B(b3Var.C, 3, i33.bl.class, null, new bj((byte) 14));
                gVar.C(g21.q.class, b3Var.C, 3, i33.s.class, new bj((byte) 15));
                return p51.b2.B;
            case 10:
                g16.b2 b2Var = (g16.b2) obj;
                return new i33.b1((c68.b1) b2Var.G(c68.b1.class, null), (g66.l) b2Var.G(g66.l.class, null), ((k32.c) b2Var.G(k32.c.class, null)).B, ((dg) b2Var.G(dg.class, null)).B, (g12.z) b2Var.G(g12.z.class, null));
            case 11:
                g16.b2 b2Var2 = (g16.b2) obj;
                return new i33.z((c68.b1) b2Var2.G(c68.b1.class, null), (g66.l) b2Var2.G(g66.l.class, null), ((k32.c) b2Var2.G(k32.c.class, null)).B, ((dg) b2Var2.G(dg.class, null)).B, (g12.z) b2Var2.G(g12.z.class, null));
            case 12:
                return new i33.t((cl) ((g16.b2) obj).G(cl.class, null));
            case 13:
                g16.b2 b2Var3 = (g16.b2) obj;
                i58.q qVarD = ((i58.v) ((i58.t) b2Var3.G(i58.t.class, null))).D();
                i33.b2 b2Var4 = (i33.b2) b2Var3.G(i33.b2.class, null);
                g29.d dVar = (g29.d) b2Var3.G(g29.d.class, null);
                d26.f fVar3 = (d26.f) b2Var3.G(d26.f.class, null);
                g66.bg bgVar = (g66.bg) b2Var3.G(g66.bg.class, null);
                g62.c cVar2 = (g62.c) b2Var3.G(g62.c.class, null);
                g12.z zVar = (g12.z) b2Var3.G(g12.z.class, null);
                g12.j jVar = (g12.j) b2Var3.G(g12.j.class, null);
                g73.b bVar = (g73.b) b2Var3.G(g73.b.class, null);
                if (b2Var3.J(g12.t.class, null) == null) {
                    return new i33.bc_(qVarD, b2Var4, dVar, fVar3, bgVar, cVar2, zVar, jVar, bVar, new i33.bp((g74.n) b2Var3.G(g74.n.class, null), (g68.b) b2Var3.G(g68.b.class, null), (i33.b2) b2Var3.G(i33.b2.class, null), p51.j.D(new h80.c4(b2Var3, (byte) 16)), ((g66.bg) b2Var3.G(g66.bg.class, null)).F, (e59.h) b2Var3.J(e59.h.class, null), (g62.c) b2Var3.G(g62.c.class, null), (g12.z) b2Var3.G(g12.z.class, null)));
                }
                o80.k.T();
                return null;
            case 14:
                g16.b2 b2Var5 = (g16.b2) obj;
                return new i33.bl(((i58.v) ((i58.t) b2Var5.G(i58.t.class, null))).D(), (i33.b2) b2Var5.G(i33.b2.class, null), (i33.bc_) b2Var5.G(i33.bc_.class, null), (d26.f) b2Var5.G(d26.f.class, null), (g66.bg) b2Var5.G(g66.bg.class, null), ((dp) b2Var5.G(dp.class, null)).F, (g62.c) b2Var5.G(g62.c.class, null), (g07.b) b2Var5.G(g07.b.class, null), (g29.d) b2Var5.G(g29.d.class, null), (g12.z) b2Var5.G(g12.z.class, null));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return i33.s.C;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                ((q14.j) obj).D = true;
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                i60.t tVar = (i60.t) obj;
                g31.c cVar3 = g31.c.CG;
                c48.m mVar = g31.l.B;
                if (mVar != null && mVar.H(cVar3)) {
                    mVar.J(cVar3, "Claude", "Training consent library error: " + tVar);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                bj bjVar = new bj((byte) 19);
                g16.g gVar2 = ((g16.w) obj).B;
                g16.b5 b5Var2 = g16.b5.G;
                gVar2.B(b5Var2, 1, h45.b0.class, null, bjVar);
                gVar2.B(b5Var2, 1, i34.d.class, null, new bj((byte) 20));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g16.b2 b2Var6 = (g16.b2) obj;
                return new i34.c((g53.m) b2Var6.G(g53.m.class, null), (Context) b2Var6.G(Context.class, null));
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                g16.b2 b2Var7 = (g16.b2) obj;
                return new i34.d((g62.c) b2Var7.G(g62.c.class, null), new LinkedHashMap(), (g53.m) b2Var7.G(g53.m.class, null), (d38.g) b2Var7.G(d38.g.class, null), b2Var7, (Context) b2Var7.G(Context.class, null));
            case 21:
                ((g16.w) obj).B.B(g16.b5.G, 1, i34.g.class, null, new bj((byte) 22));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g16.b2 b2Var8 = (g16.b2) obj;
                return new i34.g((Context) b2Var8.G(Context.class, null), (g12.b) b2Var8.G(g12.b.class, null), (g12.j) b2Var8.G(g12.j.class, null), (g79.d) b2Var8.G(g79.d.class, null), (g25.f) b2Var8.G(g25.f.class, null), (jh) b2Var8.G(jh.class, null), (k92.c5) b2Var8.G(k92.c5.class, null), (k92.b5) b2Var8.G(k92.b5.class, null), (k92.c0) b2Var8.G(k92.c0.class, null), (k89.bd) b2Var8.G(k89.bd.class, null), (k89.w) b2Var8.G(k89.w.class, null), (k92.v) b2Var8.G(k92.v.class, null), (c68.b1) b2Var8.G(c68.b1.class, null), new d38.c0(b2Var8, (byte) 7), new cd(b2Var8, fVar, b), new kq((Object) b2Var8, fVar, (byte) 6));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                new Handler(Looper.getMainLooper()).post((Runnable) obj);
                return p51.b2.B;
            case 24:
                return j07.c5.B;
            case 25:
                g16.b2 b2Var9 = (g16.b2) obj;
                return new j07.c6((j07.bc_) b2Var9.J(j07.bc_.class, null), (g56.bf) b2Var9.G(g56.bf.class, null), (g56.b0) b2Var9.G(g56.b0.class, null));
            case 26:
                g16.b2 b2Var10 = (g16.b2) obj;
                g12.j jVar2 = (g12.j) b2Var10.G(g12.j.class, null);
                String strG = g14.j.G();
                int length = strG.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = strG.charAt(i);
                    if ('0' > cCharAt || cCharAt >= ':') {
                        strG = strG.substring(0, i);
                        byte b44 = 14;
                        return new c72.m(jVar2, new c72.k(p79.b5.C7(strG, 10)), new gv(b2Var10, b44), new d37.d(b2Var10, b44), (g12.b) b2Var10.G(g12.b.class, null), (g73.b) b2Var10.G(g73.b.class, null));
                    }
                }
                byte b410 = 14;
                return new c72.m(jVar2, new c72.k(p79.b5.C7(strG, 10)), new gv(b2Var10, b410), new d37.d(b2Var10, b410), (g12.b) b2Var10.G(g12.b.class, null), (g73.b) b2Var10.G(g73.b.class, null));
            case 27:
                return new c71.d(p51.j.D(new h80.c4((g16.b2) obj, (byte) 18)));
            case 28:
                g16.b2 b2Var11 = (g16.b2) obj;
                return new g19.t((g12.b) b2Var11.G(g12.b.class, null), ((g12.j) b2Var11.G(g12.j.class, null)).C(), (g19.s) b2Var11.G(g19.s.class, null), new sm((byte) 21));
            default:
                g16.b2 b2Var12 = (g16.b2) obj;
                p51.p pVarD = p51.j.D(new h80.c4(b2Var12, (byte) 19));
                p51.p pVarD2 = p51.j.D(new h80.c4(b2Var12, (byte) 20));
                return new i36.b7(new d1(pVarD2, fVar2, (byte) 13), new d54.b6(pVarD2, (byte) 15), new l4(pVarD2, fVar2, (byte) 1), new d54.b6(pVarD2, (byte) 16), (g12.b) b2Var12.G(g12.b.class, null), (g12.j) b2Var12.G(g12.j.class, null), (g62.c) b2Var12.G(g62.c.class, null), (g36.r) b2Var12.G(g36.r.class, null), p51.j.D(new h80.c4(b2Var12, (byte) 21)), new i13.c5(pVarD, (byte) 2), new g86.q(pVarD, null));
        }
    }
}
