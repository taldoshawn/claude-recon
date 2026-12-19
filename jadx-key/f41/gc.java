package f41;

import d98.bp8;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class gc implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p51.p CG;

    public /* synthetic */ gc(p51.p pVar, byte b) {
        this.CF = b;
        this.CG = pVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.p pVar = this.CG;
        switch (b) {
            case 0:
                return Boolean.valueOf(((bp8) pVar.getValue()).B());
            case 1:
                return Boolean.valueOf(((f34.hr) ((f34.hs) pVar.getValue())).K());
            case 2:
                Boolean bool = (Boolean) ((f34.hr) ((f34.hs) pVar.getValue())).B8.getValue();
                bool.booleanValue();
                return bool;
            case 3:
                g21.k kVar = ((f16.fz) pVar.getValue()).B;
                f16.cw.C.getClass();
                return Boolean.valueOf(g21.p.C(kVar, f16.cw.DP()));
            case 4:
                OkHttpClient okHttpClient = (OkHttpClient) pVar.getValue();
                com.anthropic.claude.madewidget.scriptapi.c cVar = new com.anthropic.claude.madewidget.scriptapi.c(okHttpClient.N);
                q20.bn bnVarC = okHttpClient.C();
                bnVarC.L = false;
                bnVarC.M = false;
                bnVarC.H = false;
                bnVarC.K = q20.c.JS;
                bnVarC.F(p52.v.S(q20.bp.HTTP_1_1));
                bnVarC.C = new q20.s(0, 1L, TimeUnit.SECONDS);
                bnVarC.D(cVar);
                q20.b0 b0Var = new q20.b0();
                b0Var.G(6);
                bnVarC.B = b0Var;
                byte b44 = 2;
                bnVarC.F.add(new h91.c1(b44));
                h91.c1 c1Var = new h91.c1((byte) 0);
                ArrayList arrayList = bnVarC.D;
                arrayList.add(c1Var);
                arrayList.add(new f47.w(cVar, b44));
                arrayList.add(new h91.c1((byte) 1));
                return new OkHttpClient(bnVarC);
            case 5:
                return Boolean.valueOf(g36.s.G((g36.r) pVar.getValue()));
            case 6:
                return Boolean.valueOf(g36.s.G((g36.r) pVar.getValue()));
            case 7:
                return Boolean.valueOf(((Map) ((h93.p) pVar.getValue()).Q.getValue()) != null);
            case 8:
                boolean z = false;
                if (((j11.cd) pVar.getValue()).Q() && !((j11.cd) pVar.getValue()).J()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                pVar.getValue();
                return p51.b2.B;
            case 10:
                Boolean bool2 = (Boolean) pVar.getValue();
                bool2.getClass();
                return bool2;
            default:
                return Boolean.valueOf(((Number) pVar.getValue()).intValue() != 0);
        }
    }
}
