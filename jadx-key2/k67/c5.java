package k67;

import android.content.Context;
import j78.j5;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c5 implements p69.g {
    public final /* synthetic */ byte CF;

    public /* synthetic */ c5(byte b) {
        this.CF = b;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = 0;
        byte b44 = 1;
        byte b56 = 19;
        byte b78 = 0;
        byte b88 = 22;
        byte b100 = 26;
        switch (this.CF) {
            case 0:
                return Boolean.FALSE;
            case 1:
                return h9.j.BH(Boolean.valueOf(((Long) obj).longValue() == dl.F));
            case 2:
                ((Long) obj).getClass();
                return p51.b2.B;
            case 3:
                n1.b6.BX((n1.b9) obj);
                return p51.b2.B;
            case 4:
                ((k1.t) obj).M(new k63.ct(b100));
                return p51.b2.B;
            case 5:
                return Boolean.valueOf(o6.h.D(o6.k.F(((o6.k) obj).B), 840.0f) < 0);
            case 6:
                return Boolean.valueOf(o6.h.D(o6.k.D(((o6.k) obj).B), 480.0f) < 0);
            case 7:
                return Boolean.valueOf(o6.h.D(o6.k.F(((o6.k) obj).B), 600.0f) >= 0);
            case 8:
                g16.c.J((g16.w) obj, g16.b9.H, new c5((byte) 9));
                return p51.b2.B;
            case 9:
                g16.b3 b3Var = (g16.b3) obj;
                g16.g gVar = b3Var.B;
                g16.b5 b5Var = b3Var.C;
                gVar.B(b5Var, 3, k69.n.class, null, new j5(b56));
                gVar.B(b5Var, 3, k69.m.class, null, new j5((byte) 20));
                gVar.B(b5Var, 3, k69.q.class, null, new j5((byte) 21));
                gVar.C(g21.q.class, b3Var.C, 3, k69.k.class, new c5((byte) 10));
                return p51.b2.B;
            case 10:
                return k69.k.C;
            case 11:
                ((Long) obj).getClass();
                return p51.b2.B;
            case 12:
                return p51.b2.B;
            case 13:
                k6.h.DJ((k6.h) obj, 0L, 0L, 0L, 0.0f, null, null, 0, 126);
                return p51.b2.B;
            case 14:
                g16.w wVar = (g16.w) obj;
                wVar.B.F(h43.bk.class);
                g16.c.J(wVar, g16.b9.H, new c5((byte) 15));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                g16.b3 b3Var2 = (g16.b3) obj;
                c5 c5Var = new c5((byte) 16);
                g16.g gVar2 = b3Var2.B;
                gVar2.B(b3Var2.C, 3, k70.b.class, null, c5Var);
                g16.c.G(gVar2.B(b3Var2.C, 3, k70.h.class, null, new c5((byte) 17)), new c5((byte) 18));
                gVar2.B(b3Var2.C, 3, h43.b.class, null, new c5(b56));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g16.b2 b2Var = (g16.b2) obj;
                return new k70.b(p51.j.D(new k61.b((Context) b2Var.G(Context.class, null), (byte) 2)), new g53.q(((k32.c) b2Var.G(k32.c.class, null)).B, ((k32.dg) b2Var.G(k32.dg.class, null)).B));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g16.b2 b2Var2 = (g16.b2) obj;
                return new k70.h((k70.b) b2Var2.G(k70.b.class, null), (g12.b) b2Var2.G(g12.b.class, null), (g12.j) b2Var2.G(g12.j.class, null), (g33.n) b2Var2.G(g33.n.class, null));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                k70.h hVar = (k70.h) obj;
                synchronized (hVar.D) {
                    hVar.L = true;
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g16.b2 b2Var3 = (g16.b2) obj;
                return g14.j.H() ? new h43.f(new i51.p(b2Var3, b88), (g29.d) b2Var3.G(g29.d.class, null), (g36.r) b2Var3.G(g36.r.class, null), (g12.z) b2Var3.G(g12.z.class, null)) : (k70.h) b2Var3.G(k70.h.class, null);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((g16.w) obj).B.B(g16.b5.G, 1, k54.bc_.class, k71.b.B, new c5(b88));
                return p51.b2.B;
            case 21:
                g16.w wVar2 = (g16.w) obj;
                wVar2.B(k71.b.C);
                wVar2.B.B(g16.b5.G, 1, k54.bc_.class, null, new c5((byte) 23));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g16.b2 b2Var4 = (g16.b2) obj;
                return new k71.g((k71.d) b2Var4.G(k71.d.class, null), p51.j.D(new j80.bc_(b2Var4, (byte) 8)), (k72.f) b2Var4.G(k72.f.class, null));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return (k54.bc_) ((g16.b2) obj).G(k54.bc_.class, k71.b.B);
            case 24:
                c5 c5Var2 = new c5((byte) 25);
                g16.g gVar3 = ((g16.w) obj).B;
                g16.b5 b5Var2 = g16.b5.G;
                gVar3.B(b5Var2, 1, k71.d.class, null, c5Var2);
                gVar3.B(b5Var2, 1, k62.b.class, null, new c5(b100));
                gVar3.B(b5Var2, 1, g90.fk.class, null, new c5((byte) 27));
                gVar3.C(g21.q.class, b5Var2, 1, g81.c.class, new c5((byte) 28));
                return p51.b2.B;
            case 25:
                g16.b2 b2Var5 = (g16.b2) obj;
                return new k71.d(((k64.n) b2Var5.G(k64.n.class, null)).F(), new h75.bs((g21.t) b2Var5.G(g21.t.class, null)), (Context) b2Var5.G(Context.class, null));
            case 26:
                g16.b2 b2Var6 = (g16.b2) obj;
                return new k62.b((k54.bc_) b2Var6.G(k54.bc_.class, null), (k64.n) b2Var6.G(k64.n.class, null), (g62.c) b2Var6.G(g62.c.class, null), (g12.j) b2Var6.G(g12.j.class, null), new k71.c((g56.bg) b2Var6.G(g56.bg.class, null), b78));
            case 27:
                k54.bp bpVar = (k54.bp) ((g16.b2) obj).G(k54.bp.class, null);
                h9.b7 b7Var = g90.fl.B;
                return new g90.fk(new g82.cd(bpVar, (byte) 4), new g82.fr(bpVar, b44));
            case 28:
                return g81.c.C;
            default:
                g16.g gVar4 = ((g16.w) obj).B;
                g16.b5 b5Var3 = g16.b5.G;
                g16.c.B(gVar4.B(b5Var3, 1, k72.p.class, null, new j5(b88)), p70.b8.B(k72.f.class));
                gVar4.C(g21.q.class, b5Var3, 1, k72.l.class, new k72.m(b));
                return p51.b2.B;
        }
    }
}
