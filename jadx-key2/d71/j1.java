package d71;

import android.webkit.WebSettings;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j1 extends p70.n implements p69.b {
    public final /* synthetic */ byte CF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j1(int i, Object obj, Class cls, String str, String str2, int i24, byte b) {
        super(i, obj, cls, str, str2, i24);
        this.CF = b;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x01c0  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        d69.gc gcVar;
        WebSettings webSettings;
        d69.bl blVar;
        switch (this.CF) {
            case 0:
                return Long.valueOf(((g62.c) this.receiver).D());
            case 1:
                ((jg) this.receiver).F();
                return p51.b2.B;
            case 2:
                ((jg) this.receiver).F();
                return p51.b2.B;
            case 3:
                ((d69.g1) this.receiver).BS(null);
                return p51.b2.B;
            case 4:
                ((d69.g1) this.receiver).BS(null);
                return p51.b2.B;
            case 5:
                ((d69.g1) this.receiver).BS(null);
                return p51.b2.B;
            case 6:
                d69.f0 f0Var = (d69.f0) this.receiver;
                boolean zV = f0Var.V();
                f0Var.BF(false);
                if (zV) {
                    f0Var.K4.invoke(d69.n.CL);
                    f0Var.CN.invoke(d69.ck.CG);
                }
                return p51.b2.B;
            case 7:
                q qVar = (q) this.receiver;
                synchronized (qVar.B5) {
                    try {
                        p51.k kVar = qVar.B6;
                        if (kVar != null && (webSettings = (WebSettings) kVar.CG) != null) {
                            webSettings.setCacheMode(2);
                        }
                        if (qVar.B6 == null && (gcVar = qVar.B.L9) != null) {
                            z = !gcVar.B;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return Boolean.valueOf(z);
            case 8:
                d69.f0 f0Var2 = (d69.f0) this.receiver;
                f0Var2.L2 = true;
                f0Var2.L6 = true;
                f0Var2.L7 = true;
                return p51.b2.B;
            case 9:
                d69.f0 f0Var3 = (d69.f0) this.receiver;
                f0Var3.L2 = false;
                f0Var3.L6 = false;
                f0Var3.L7 = false;
                return p51.b2.B;
            case 10:
                d69.g1 g1Var = (d69.g1) this.receiver;
                if (g1Var.R() == d69.fs.CF && g1Var.KD) {
                    g1Var.BW();
                }
                return p51.b2.B;
            case 11:
                d69.g1 g1Var2 = (d69.g1) this.receiver;
                g1Var2.getClass();
                d69.g1.L(g1Var2, c70.hj.INVITATION_NOT_HELD, null, null, null, 28);
                return p51.b2.B;
            case 12:
                d69.g1 g1Var3 = (d69.g1) this.receiver;
                g1Var3.getClass();
                d69.g1.L(g1Var3, c70.hj.SIGN_IN_REQUIRED, null, null, null, 28);
                return p51.b2.B;
            case 13:
                return ((g29.d) this.receiver).G();
            case 14:
                return Long.valueOf(((g62.c) this.receiver).B());
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return Long.valueOf(((g62.c) this.receiver).G());
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                d69.c7 c7Var = (d69.c7) this.receiver;
                d69.c4 c4VarB = c7Var.B();
                if (!(c4VarB instanceof d69.c1)) {
                    if (c4VarB instanceof d69.c2) {
                        blVar = ((d69.c2) c4VarB).JX;
                    } else if (!(c4VarB instanceof d69.bx) && !p70.q.H(c4VarB, d69.c0.CH) && !p70.q.H(c4VarB, d69.bz.CH)) {
                        o80.k.X();
                        return null;
                    }
                    return p51.b2.B;
                }
                blVar = ((d69.c1) c4VarB).B;
                p79.v vVar = d69.c5.C;
                int i = c7Var.CN + 1;
                c7Var.CN = i;
                String strR = z7.d.R("accept-", i);
                c7Var.CM.setValue(new d69.bx(blVar, strR));
                if (((Boolean) c7Var.CF.invoke(new k32.b5(blVar.JX), new d69.c5(strR))).booleanValue()) {
                    c7Var.JX.add(new d69.c5(strR));
                    c7Var.CP = p90.b9.BF(c7Var.CL, null, 0, new d67.v(c7Var, strR, blVar, (byte) 8), 3);
                } else {
                    c7Var.C(blVar, d69.bw.Unavailable, true);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                ((h14.g6) this.receiver).D(false);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return ((d68.hb) this.receiver).CG.BZ();
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return ((d68.hb) this.receiver).P3();
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((d68.hb) this.receiver).QC();
                return p51.b2.B;
            case 21:
                ((d68.hb) this.receiver).P0();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return ((d68.hb) this.receiver).CG.BZ();
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return ((d68.hb) this.receiver).P3();
            case 24:
                ((d68.hb) this.receiver).QC();
                return p51.b2.B;
            case 25:
                ((d68.hb) this.receiver).P0();
                return p51.b2.B;
            case 26:
                ((d68.hb) this.receiver).QM(true);
                return p51.b2.B;
            case 27:
                ((d68.hb) this.receiver).P0();
                return p51.b2.B;
            case 28:
                return ((d68.hb) this.receiver).CG.BZ();
            default:
                d69.g1 g1Var4 = (d69.g1) this.receiver;
                if (((d69.b8) g1Var4.LV.getValue()) == d69.b8.CH && g1Var4.BC()) {
                    g1Var4.BV(true);
                }
                return p51.b2.B;
        }
    }
}
