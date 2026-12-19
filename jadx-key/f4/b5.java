package f4;

import android.os.Handler;
import android.os.HandlerThread;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b5 implements p69.b {
    public final /* synthetic */ byte CF;

    @Override // p69.b
    public final Object invoke() {
        switch (this.CF) {
            case 0:
                return null;
            case 1:
                return new o6.m(0L);
            case 2:
                return new o6.m(0L);
            case 3:
                return false;
            case 4:
                return false;
            case 5:
                return false;
            case 6:
                g16.b0 b0Var = f62.c4.B;
                return null;
            case 7:
                return "hub waiting or not-sent message found on the walked branch; shown there once, not trailing";
            case 8:
                return new p79.v("[ \\t](?=\\n|\\z)|[^\\t\\n]\\t|[ \\t]{33}");
            case 9:
                return new p79.v("(?:^|\\n)\\n{11}");
            case 10:
                return Long.MAX_VALUE;
            case 11:
                return new p79.v("\u3000[ \\t  \u3000]|[ \\t  ]\u3000");
            case 12:
                return p52.bc_.CF;
            case 13:
                h9.b7 b7Var = g06.n.B;
                return g06.m.CF;
            case 14:
                return null;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                h9.b7 b7Var2 = g06.z.B;
                return g06.x.C;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return h47.d.BJ(q18.h.B);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return Boolean.FALSE;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return null;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                HashMap map = g25.c7.CN;
                return g25.c4.CH;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
            case 21:
                return null;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                return new SecureRandom();
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
            case 24:
                return null;
            case 25:
                try {
                    List list = (List) g61.b.B.get();
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        try {
                            ((p69.b) list.get(i)).invoke();
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable unused2) {
                }
                return p51.b2.B;
            case 26:
                g37.f fVar = g37.f.H;
                return p52.bk.BC(new p51.k("https://api.claude.ai", "https://claude.ai"), new p51.k("https://api.claude-ai.staging.ant.dev", "https://claude-ai.staging.ant.dev"));
            case 27:
                HandlerThread handlerThread = new HandlerThread("FrameMetricsJank");
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            case 28:
                return Double.valueOf(p74.f.CG.D());
            default:
                return null;
        }
    }

    public /* synthetic */ b5(byte b) {
        this.CF = b;
    }
}
