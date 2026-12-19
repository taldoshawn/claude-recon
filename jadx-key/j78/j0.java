package j78;

import android.content.Context;
import d09.pb;
import d98.bb8;
import d98.cq8;
import d98.ct8;
import d98.dg3;
import j81.nx;
import j83.q8;
import j83.q9;
import j84.bb0;
import java.io.File;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j0 implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g16.b2 CG;

    public /* synthetic */ j0(g16.b2 b2Var, byte b) {
        this.CF = b;
        this.CG = b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0166  */
    @Override // p69.b
    public final Object invoke() {
        boolean z;
        cq8 cq8Var;
        e59.h hVar;
        e81.bl blVar;
        dg3 dg3Var;
        ct8 ct8Var;
        g36.r rVar;
        e81.kq kqVar;
        byte b = this.CF;
        g16.b2 b2Var = this.CG;
        boolean z8 = true;
        boolean z10 = false;
        switch (b) {
            case 0:
                return ((g29.d) b2Var.G(g29.d.class, null)).CN;
            case 1:
                return c00.h.BJ((pb) b2Var.G(pb.class, null));
            case 2:
                j81.dr drVar = (j81.dr) b2Var.J(j81.dr.class, null);
                if (drVar != null) {
                    return drVar.H();
                }
                return null;
            case 3:
                return (pb) b2Var.G(pb.class, null);
            case 4:
                return (nx) b2Var.J(nx.class, null);
            case 5:
                return (j81.mz) b2Var.G(j81.mz.class, null);
            case 6:
                j81.dr drVar2 = (j81.dr) b2Var.J(j81.dr.class, null);
                if (drVar2 != null) {
                    return drVar2.H();
                }
                return null;
            case 7:
                if (b2Var.J(i44.m.class, null) == null) {
                    return Boolean.FALSE;
                }
                o80.k.T();
                return null;
            case 8:
                j81.dr drVar3 = (j81.dr) b2Var.L(j81.dr.class, null);
                if (drVar3 != null) {
                    drVar3.Q();
                }
                return p51.b2.B;
            case 9:
                return (j81.h6) b2Var.J(j81.h6.class, null);
            case 10:
                return (j81.lg) b2Var.J(j81.lg.class, null);
            case 11:
                return (j81.ld) b2Var.J(j81.ld.class, null);
            case 12:
                return (e81.f7) b2Var.J(e81.f7.class, null);
            case 13:
                e81.f7 f7Var = (e81.f7) b2Var.J(e81.f7.class, null);
                if (f7Var != null) {
                    z = f7Var.C4();
                }
                return Boolean.valueOf(z);
            case 14:
                return (e59.h) b2Var.J(e59.h.class, null);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                return (cx) b2Var.J(cx.class, null);
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                e37.bb bbVar = (e37.bb) b2Var.J(e37.bb.class, null);
                if (bbVar == null || (cq8Var = (cq8) b2Var.J(cq8.class, null)) == null || (hVar = (e59.h) b2Var.J(e59.h.class, null)) == null || (blVar = (e81.bl) b2Var.J(e81.bl.class, null)) == null || (dg3Var = (dg3) b2Var.J(dg3.class, null)) == null || (ct8Var = (ct8) b2Var.J(ct8.class, null)) == null) {
                    return null;
                }
                return new q8(bbVar, cq8Var, hVar, blVar, dg3Var, ct8Var);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                f60.jz jzVar = (f60.jz) b2Var.J(f60.jz.class, null);
                if (jzVar == null || (rVar = (g36.r) b2Var.J(g36.r.class, null)) == null || (kqVar = (e81.kq) b2Var.J(e81.kq.class, null)) == null) {
                    return null;
                }
                return new q9(jzVar, rVar, new j29.bf(2, kqVar, null, "", "47a1f6e99145", 0, (byte) 22));
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                ((e75.t) b2Var.G(e75.t.class, null)).D();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                e75.g gVar = (e75.g) b2Var.G(e75.g.class, null);
                synchronized (gVar.H) {
                    gVar.L = Long.valueOf(gVar.D.D());
                    gVar.J.setValue(null);
                    p90.b9.BF(gVar.G, null, 0, new bb8((Object) gVar, (byte) 25), 3);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                OkHttpClient okHttpClientC = k78.j.C((OkHttpClient) b2Var.G(OkHttpClient.class, null), true, new bb0((Object) b2Var, z10, (byte) 12));
                j82.fw fwVarBZ = j77.fc.BZ(b2Var);
                if (fwVarBZ != null) {
                    okHttpClientC = fwVarBZ.F(okHttpClientC);
                }
                if (okHttpClientC.N instanceof g37.q) {
                    q20.bn bnVarC = okHttpClientC.C();
                    bnVarC.D(q20.b4.B);
                    okHttpClientC = new OkHttpClient(bnVarC);
                }
                return k.B4(okHttpClientC, "voice-sdk/socket");
            case 21:
                g37.j jVar = (g37.j) b2Var.G(g37.j.class, null);
                if (!(jVar instanceof g37.f) && !(jVar instanceof g37.g)) {
                    z8 = false;
                }
                return Boolean.valueOf(z8);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return (d89.h9) b2Var.G(d89.h9.class, null);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return new d68.b9((d68.hh) b2Var.G(d68.hh.class, null), p6.f.B7((g37.j) b2Var.G(g37.j.class, null)));
            default:
                return new File(((Context) b2Var.G(Context.class, null)).getNoBackupFilesDir(), "widget_drawings");
        }
    }
}
