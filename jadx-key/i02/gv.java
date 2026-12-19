package i02;

import j78.hx;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gv implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g16.b2 CG;

    public /* synthetic */ gv(g16.b2 b2Var, byte b) {
        this.CF = b;
        this.CG = b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c9  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        boolean z8;
        boolean z10;
        boolean z11;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        g16.b2 b2Var2 = this.CG;
        boolean z12 = true;
        switch (b) {
            case 0:
                return (OkHttpClient) b2Var2.G(OkHttpClient.class, g16.b1.F);
            case 1:
                g67.bc_ bc_Var = (g67.bc_) b2Var2.L(g67.bc_.class, null);
                if (bc_Var != null) {
                    p90.b9.BF(bc_Var.H, bc_Var.G.B(), 0, new f92.c5(bc_Var, (byte) 2), 2);
                }
                return b2Var;
            case 2:
                return ((i13.w) b2Var2.G(i13.w.class, null)).B;
            case 3:
                g21.t tVar = (g21.t) b2Var2.L(g21.t.class, null);
                if (tVar == null) {
                    return null;
                }
                i43.c.C.getClass();
                return (i43.b) g21.p.Q(tVar, i43.c.J(), g51.p.B(i43.b.class), null);
            case 4:
                return (i20.b4) b2Var2.G(i20.b4.class, null);
            case 5:
                return (i20.bm) b2Var2.G(i20.bm.class, null);
            case 6:
                q20.bn bnVarC = ((OkHttpClient) b2Var2.G(OkHttpClient.class, g16.b1.B)).C();
                i3.b.C5(bnVarC);
                bnVarC.N = q20.z.JT;
                bnVarC.B2 = q21.l.D(i13.c8.C);
                return ((i20.bc_) b2Var2.G(i20.bc_.class, null)).B(new OkHttpClient(bnVarC));
            case 7:
                return new i29.c((q39.b) b2Var2.G(q39.b.class, null), (i23.l) b2Var2.G(i23.l.class, null), (c98.m) b2Var2.G(c98.m.class, null));
            case 8:
                return (OkHttpClient) b2Var2.G(OkHttpClient.class, g16.b1.B);
            case 9:
                g21.t tVar2 = (g21.t) b2Var2.L(g21.t.class, null);
                if (tVar2 != null) {
                    i13.bt.C.getClass();
                    g21.h hVarT = i13.bt.T();
                    z = hVarT.C(tVar2.M(g21.p.K(hVarT))) ? false : true;
                }
                return Boolean.valueOf(!z);
            case 10:
                g21.t tVar3 = (g21.t) b2Var2.L(g21.t.class, null);
                if (tVar3 != null) {
                    i13.bt.C.getClass();
                    z8 = g21.p.N(tVar3, i13.bt.Q());
                }
                return Boolean.valueOf(z8);
            case 11:
                return (g67.h) b2Var2.L(g67.h.class, null);
            case 12:
                i22.bf bfVar = (i22.bf) b2Var2.J(i22.bf.class, null);
                if (bfVar != null) {
                    return i13.c.B((i13.c) ((g16.b4) b2Var2).L.J().G(i13.c.class, null), bfVar, null, null, false, null, 254);
                }
                return null;
            case 13:
                return (g21.t) b2Var2.G(g21.t.class, null);
            case 14:
                String str = ((k32.c8) b2Var2.G(k32.c8.class, null)).B;
                if (((c68.cl) b2Var2.G(c68.cl.class, null)).X(null).ordinal() != 1) {
                    return null;
                }
                return str;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                j7.b.B1(b2Var2.J(i36.d0.class, null));
                return Boolean.valueOf(i36.bj.P((g21.t) b2Var2.G(g21.t.class, null)));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return Long.valueOf(((g19.t) b2Var2.G(g19.t.class, null)).H.get());
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g21.t tVar4 = (g21.t) b2Var2.L(g21.t.class, null);
                boolean z13 = true;
                if (tVar4 != null) {
                    i43.c.C.getClass();
                    i43.b bVar = (i43.b) g21.p.Q(tVar4, i43.c.J(), g51.p.B(i43.b.class), null);
                    z13 = !(bVar != null ? p70.q.H(bVar.S, Boolean.FALSE) : false);
                }
                return Boolean.valueOf(z13);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return Boolean.valueOf(((i36.b1) b2Var2.G(i36.b1.class, null)).B() != null);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return (g21.k) b2Var2.L(g21.k.class, null);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return (g20.b) b2Var2.L(g20.b.class, null);
            case 21:
                return (i45.d) b2Var2.L(i45.d.class, null);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                k08.bk bkVar = (k08.bk) b2Var2.L(k08.bk.class, null);
                if (bkVar != null) {
                    return bkVar.Q();
                }
                return null;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return (f49.j) b2Var2.L(f49.j.class, null);
            case 24:
                i45.d dVar = (i45.d) b2Var2.J(i45.d.class, null);
                if (dVar != null) {
                    z10 = dVar.B();
                }
                return Boolean.valueOf(z10);
            case 25:
                hx hxVar = (hx) b2Var2.J(hx.class, null);
                if (hxVar != null) {
                    g21.k kVar = hxVar.B;
                    j78.fm.C.getClass();
                    g21.m mVarP = g21.p.P(kVar, j78.fm.B8());
                    z11 = mVarP != null ? mVarP.C.C() : true;
                }
                return Boolean.valueOf(z11);
            case 26:
                return (i52.j) b2Var2.G(i52.j.class, null);
            case 27:
                ((d59.h) b2Var2.G(d59.h.class, null)).J.C(b2Var);
                return b2Var;
            case 28:
                d59.h hVar = (d59.h) b2Var2.G(d59.h.class, null);
                if (!hVar.F() && (!hVar.B() || !hVar.G(false))) {
                    z12 = false;
                }
                return Boolean.valueOf(z12);
            default:
                return Boolean.valueOf(((d59.h) b2Var2.G(d59.h.class, null)).B());
        }
    }
}
