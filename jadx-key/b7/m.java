package b7;

import android.os.Bundle;
import android.os.StatFs;
import b85.cg;
import c61.c88;
import c61.cf0;
import c61.cj8;
import c61.tj;
import java.io.File;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.ServiceConfigurationError;
import okhttp3.OkHttpClient;
import q13.bc_;
import q13.c0;
import q13.c5;
import q20.bn;
import q41.bf;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m implements p69.b {
    public final /* synthetic */ byte CF;

    @Override // p69.b
    public final Object invoke() {
        long jM;
        byte b = 4;
        switch (this.CF) {
            case 0:
                return p51.b2.B;
            case 1:
                return new c0(p70.b8.B(String.class), c5.B);
            case 2:
                return new q13.g(c5.B, (byte) 0);
            case 3:
                return new q13.g(bc_.B, (byte) 0);
            case 4:
                return new c77.g("androidx.savedstate.serialization.serializers.NullValue", b85.c5.INSTANCE, new Annotation[0]);
            case 5:
                return new c0(p70.b8.B(Bundle.class), cg.B);
            case 6:
                return new q13.g(cg.B, (byte) 0);
            case 7:
                return new q13.g(bc_.B, (byte) 0);
            case 8:
                return new c0(p70.b8.B(String.class), c5.B);
            case 9:
                return new q13.g(c5.B, (byte) 0);
            case 10:
                throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
            case 11:
                return c27.c.B;
            case 12:
                return c27.q.B;
            case 13:
                q41.b7 b7Var = q41.w.CF;
                bf bfVarL = q41.w.CG.L("coil3_disk_cache");
                try {
                    File file = bfVarL.toFile();
                    file.mkdir();
                    StatFs statFs = new StatFs(file.getAbsolutePath());
                    jM = p76.v.M((long) (statFs.getBlockSizeLong() * statFs.getBlockCountLong() * 0.02d), 10485760L, 262144000L);
                    break;
                } catch (Exception unused) {
                    jM = 10485760;
                }
                return new c30.n(jM, p58.l.CF, b7Var, bfVarL);
            case 14:
                return new c41.c(new OkHttpClient(new bn()));
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                try {
                    return c48.f.B(p78.t.CB(new p78.b(new p52.b0(Arrays.asList(new c50.c(), new c41.j()).iterator(), b))));
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(th.getMessage(), th);
                }
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                try {
                    return c48.f.B(p78.t.CB(new p78.b(new p52.b0(Arrays.asList(new c50.f(), new c33.c(), new c45.b()).iterator(), b))));
                } catch (Throwable th2) {
                    throw new ServiceConfigurationError(th2.getMessage(), th2);
                }
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return new p48.m(p48.r.M, p48.r.X);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return new p48.m(p48.r.X, tj.CK);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                return new p48.m(p48.r.X, p48.r.K);
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                return new p48.m(p48.r.X, cj8.K4);
            case 21:
                return new p48.m(p48.r.X, p48.r.K);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return new p48.m(p48.r.X, c88.CP);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                return new p48.m(p48.r.X, cf0.CL);
            case 24:
                p48.h hVar = p48.r.X;
                return new p48.m(hVar, hVar);
            case 25:
                return new p48.m(p48.r.X, p48.r.K);
            case 26:
                return null;
            case 27:
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    public /* synthetic */ m(byte b) {
        this.CF = b;
    }
}
