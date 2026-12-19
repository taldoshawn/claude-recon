package d98;

import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bg8 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g16.b2 CG;

    public /* synthetic */ bg8(g16.b2 b2Var, byte b) {
        this.CF = b;
        this.CG = b2Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        g16.b2 b2Var = this.CG;
        byte b44 = 0;
        switch (b) {
            case 0:
                return (e32.c9) b2Var.G(e32.c9.class, null);
            case 1:
                return b2Var.H(e89.fp.class);
            case 2:
                return (e37.bb) b2Var.G(e37.bb.class, null);
            case 3:
                return (h43.x) b2Var.J(h43.x.class, null);
            case 4:
                return (e38.dp) b2Var.J(e38.dp.class, null);
            case 5:
                return (e32.c9) b2Var.G(e32.c9.class, null);
            case 6:
                return (c26.v) b2Var.G(c26.v.class, g16.b1.K);
            case 7:
                return b2Var.H(e89.hr.class);
            case 8:
                return (i62.d1) b2Var.J(i62.d1.class, null);
            case 9:
                return (i97.cc) b2Var.J(i97.cc.class, null);
            case 10:
                return (d23.b5) b2Var.G(d23.b5.class, g16.b1.B1);
            case 11:
                return (d23.r) b2Var.J(d23.r.class, null);
            case 12:
                return (j19.b1) b2Var.J(j19.b1.class, null);
            case 13:
                return ((j73.b9) b2Var.G(j73.b9.class, null)).J(((g66.bg) b2Var.G(g66.bg.class, null)).D).B;
            case 14:
                return (f34.d0) b2Var.G(f34.d0.class, null);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return b2Var.H(f14.c2.class);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return (j10.nl) b2Var.G(j10.nl.class, null);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return (f16.d35) b2Var.G(f16.d35.class, null);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return (d38.dp) b2Var.G(d38.dp.class, null);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return (f34.d0) b2Var.G(f34.d0.class, null);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return (f34.d0) b2Var.G(f34.d0.class, null);
            case 21:
                return (f34.nj) b2Var.G(f34.nj.class, null);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return (f34.dd) b2Var.L(f34.dd.class, null);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return new dq5((c68.b1) b2Var.G(c68.b1.class, null), new c68.b9(((g66.bg) b2Var.G(g66.bg.class, null)).D, null), new f36.b48((h32.f) b2Var.G(h32.f.class, null), (byte) 5));
            case 24:
                return (q20.k) b2Var.G(q20.k.class, g16.b1.L);
            case 25:
                i13.bl blVar = (i13.bl) b2Var.G(i13.bl.class, null);
                OkHttpClient okHttpClientB = f47.m.B(b2Var, (OkHttpClient) b2Var.G(OkHttpClient.class, null));
                p51.p pVarD = p51.j.D(new i00.v(okHttpClientB, (byte) 12));
                p51.p pVarD2 = p51.j.D(new i13.bh(pVarD, blVar, b44));
                q20.bn bnVarC = okHttpClientB.C();
                bnVarC.D.add(new d92.cb(blVar, pVarD, pVarD2, (byte) 1));
                return new OkHttpClient(bnVarC);
            case 26:
                g79.d dVar = (g79.d) b2Var.G(g79.d.class, null);
                i58.d dVar2 = (i58.d) b2Var.G(i58.d.class, null);
                return dVar.H("connector_auth_started", p52.v.S(t4.l.B(new i58.c(dVar2, (byte) 0), p52.v.B1("connector_auth_started_state_digests"))));
            case 27:
                return b2Var.H(f62.p.class);
            case 28:
                return (f62.h2) b2Var.G(f62.h2.class, null);
            default:
                return (f62.h2) b2Var.G(f62.h2.class, null);
        }
    }
}
