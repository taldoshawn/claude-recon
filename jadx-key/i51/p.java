package i51;

import android.content.SharedPreferences;
import d09.hp;
import g16.b1;
import g16.b2;
import h43.x;
import i22.bf;
import i70.d6;
import i94.br;
import i94.bx;
import i94.c1;
import j10.j8;
import j29.bc_;
import j77.fc;
import j78.d2;
import j79.b0;
import j81.bv;
import j82.bz;
import j82.cj;
import j82.fw;
import j83.l0;
import j84.bb0;
import k00.cm;
import k73.gl;
import k84.g8;
import okhttp3.OkHttpClient;
import p52.v;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class p implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ b2 CG;

    public /* synthetic */ p(b2 b2Var, byte b) {
        this.CF = b;
        this.CG = b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x01b4  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        byte b = this.CF;
        b2 b2Var = this.CG;
        boolean z8 = true;
        switch (b) {
            case 0:
                return Boolean.valueOf(new n((g21.t) b2Var.G(g21.t.class, null)).D());
            case 1:
                d6 d6Var = (d6) b2Var.J(d6.class, null);
                if (d6Var != null) {
                    z = d6Var.K();
                }
                return Boolean.valueOf(z);
            case 2:
                return (d6) b2Var.J(d6.class, null);
            case 3:
                return g62.f.B((g62.c) b2Var.G(g62.c.class, null));
            case 4:
                return (d23.r) b2Var.J(d23.r.class, null);
            case 5:
                return (br) b2Var.G(br.class, null);
            case 6:
                return ((g79.p) b2Var.G(g79.p.class, null)).B("password_manager_sign_in");
            case 7:
                return Boolean.valueOf(((c1) b2Var.G(c1.class, null)).G().B42() == bx.CG);
            case 8:
                return ((g79.d) b2Var.G(g79.d.class, null)).B("password_manager_claim_holders");
            case 9:
                j7.b.B1(b2Var.J(j8.class, null));
                return null;
            case 10:
                return (x) b2Var.J(x.class, null);
            case 11:
                return (bc_) b2Var.G(bc_.class, null);
            case 12:
                return (bf) b2Var.G(bf.class, b1.G);
            case 13:
                SharedPreferences sharedPreferences = ((i58.d) b2Var.G(i58.d.class, null)).B.getSharedPreferences("app_prefs", 0);
                sharedPreferences.getClass();
                return sharedPreferences;
            case 14:
                b0 b0Var = (b0) b2Var.L(b0.class, null);
                if (b0Var != null) {
                    b0Var.D.R();
                }
                l0 l0Var = (l0) b2Var.L(l0.class, null);
                if (l0Var != null) {
                    hp hpVar = hp.CG;
                    l0Var.H = hpVar;
                    l0Var.F.invoke(hpVar);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return (d05.b) b2Var.G(d05.b.class, null);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return (bv) b2Var.J(bv.class, null);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return (d2) b2Var.G(d2.class, null);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return (bz) b2Var.G(bz.class, null);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return (cj) b2Var.G(cj.class, null);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return (cm) b2Var.J(cm.class, null);
            case 21:
                return ((g79.d) b2Var.G(g79.d.class, null)).H("external_links", v.S(t4.l.B(new i58.c((i58.d) b2Var.G(i58.d.class, null), (byte) 0), v.B1("remembered_link_site_set"))));
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return (x) b2Var.J(x.class, null);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return (gl) b2Var.G(gl.class, null);
            case 24:
                OkHttpClient okHttpClientC = k78.j.C((OkHttpClient) b2Var.G(OkHttpClient.class, null), false, new bb0((Object) b2Var, z8, (byte) 12));
                fw fwVarBZ = fc.BZ(b2Var);
                if (fwVarBZ != null) {
                    okHttpClientC = fwVarBZ.F(okHttpClientC);
                }
                return j78.k.B4(okHttpClientC, "api/ws/speech_to_text/voice_stream");
            case 25:
                return Boolean.valueOf(new g8((g21.t) b2Var.G(g21.t.class, null)).B());
            case 26:
                return new g8((g21.t) b2Var.G(g21.t.class, null)).C();
            case 27:
                return Boolean.valueOf(new g8((g21.t) b2Var.G(g21.t.class, null)).D());
            case 28:
                return (g12.b) b2Var.G(g12.b.class, null);
            default:
                return (k88.hp) b2Var.J(k88.hp.class, null);
        }
    }
}
