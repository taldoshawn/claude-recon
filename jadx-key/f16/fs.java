package f16;

import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fs implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g16.b2 CG;

    public /* synthetic */ fs(g16.b2 b2Var, byte b) {
        this.CF = b;
        this.CG = b2Var;
    }

    @Override // p69.b
    public final Object invoke() {
        g69.b bVar;
        byte b = this.CF;
        boolean z = false;
        g16.b2 b2Var = this.CG;
        switch (b) {
            case 0:
                return new f34.t3((g79.p) b2Var.G(g79.p.class, null), (g12.b) b2Var.G(g12.b.class, null), new dg(0, (g62.c) b2Var.G(g62.c.class, null), null, "", "aa85cd815312", 0, (byte) 2));
            case 1:
                return ((g79.d) b2Var.G(g79.d.class, null)).B("code_diff");
            case 2:
                if (((g66.bg) b2Var.G(g66.bg.class, null)).T() && (bVar = (g69.b) b2Var.J(g69.b.class, null)) != null && ((g69.k) bVar).B()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                f86.q qVar = (f86.q) b2Var.J(f86.q.class, null);
                if (qVar == null || !qVar.C()) {
                    return null;
                }
                return (f86.p) b2Var.J(f86.p.class, null);
            case 4:
                return (f34.sf) b2Var.G(f34.sf.class, null);
            case 5:
                return (j11.c8) b2Var.G(j11.c8.class, null);
            case 6:
                return (f33.fw) b2Var.J(f33.fw.class, null);
            case 7:
                return (f34.d0) b2Var.G(f34.d0.class, null);
            case 8:
                return (d08.n) b2Var.J(d08.n.class, null);
            case 9:
                return (g67.b6) b2Var.G(g67.b6.class, null);
            case 10:
                return (f31.k8) b2Var.G(f31.k8.class, null);
            case 11:
                return (h34.df) b2Var.G(h34.df.class, null);
            case 12:
                return (h34.k1) b2Var.G(h34.k1.class, null);
            case 13:
                return (j11.c8) b2Var.J(j11.c8.class, null);
            case 14:
                return (f34.hs) b2Var.J(f34.hs.class, null);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return (f34.g5) b2Var.J(f34.g5.class, null);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return (j11.c8) b2Var.J(j11.c8.class, null);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return new j11.w((j11.cd) b2Var.G(j11.cd.class, null), (g12.z) b2Var.G(g12.z.class, null), (g12.z) b2Var.G(g12.z.class, null));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                g21.k kVar = (g21.k) b2Var.G(g21.k.class, null);
                h35.c4.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar, h35.c4.W()));
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g21.k kVar2 = (g21.k) b2Var.G(g21.k.class, null);
                h35.c4.C.getClass();
                if (g21.p.N(kVar2, h35.c4.W()) && g21.p.C(kVar2, h35.c4.V())) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return d73.p.CG((i11.g) b2Var.G(i11.g.class, null), (g12.z) b2Var.G(g12.z.class, null), (c68.b1) b2Var.G(c68.b1.class, null), (g21.k) b2Var.G(g21.k.class, null));
            case 21:
                j19.b1 b1Var = (j19.b1) b2Var.J(j19.b1.class, null);
                if (b1Var != null && ((Boolean) b1Var.B.invoke()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return d73.p.CG((i11.g) b2Var.G(i11.g.class, null), (g12.z) b2Var.G(g12.z.class, null), (c68.b1) b2Var.G(c68.b1.class, null), (g21.k) b2Var.G(g21.k.class, null));
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return (f91.n) b2Var.G(f91.n.class, null);
            case 24:
                return f47.m.B(b2Var, (OkHttpClient) b2Var.G(OkHttpClient.class, null));
            case 25:
                return (q20.k) b2Var.G(q20.k.class, g16.b1.L);
            case 26:
                return (h34.k1) b2Var.G(h34.k1.class, null);
            case 27:
                return (h95.b9) b2Var.G(h95.b9.class, null);
            case 28:
                return (h95.b9) b2Var.G(h95.b9.class, null);
            default:
                return Boolean.valueOf(((k84.fw) b2Var.G(k84.fw.class, null)).B() == null);
        }
    }
}
