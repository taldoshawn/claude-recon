package m00;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import k26.b4;
import okhttp3.OkHttpClient;
import p52.b2;
import q20.bn;
import q20.bp;
import q20.c2;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ h CG;

    public /* synthetic */ c(h hVar, byte b) {
        this.CF = b;
        this.CG = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [byte] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // p69.b
    public final Object invoke() {
        File file;
        byte b = this.CF;
        h hVar = this.CG;
        switch (b) {
            case 0:
                return (p01.f) hVar.BJ.getValue();
            case 1:
                q20.t tVar = q20.t.G;
                f70.l lVar = new f70.l();
                lVar.B = tVar.B;
                lVar.D = tVar.D;
                lVar.F = tVar.F;
                lVar.C = tVar.C;
                lVar.F(c2.TLS_1_2, c2.TLS_1_3);
                q20.r[] rVarArr = h.BS;
                lVar.C((q20.r[]) Arrays.copyOf(rVarArr, rVarArr.length));
                q20.t tVarB = lVar.B();
                bn bnVar = new bn();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                bnVar.B2 = q21.l.C("timeout", 45000L, timeUnit);
                bnVar.B5 = q21.l.C("timeout", 45000L, timeUnit);
                bnVar.F(p52.v.T(bp.HTTP_2, bp.HTTP_1_1));
                bnVar.C(p52.v.S(tVarB));
                bnVar.D(new m03.l(hVar.P));
                return new OkHttpClient(bnVar);
            case 2:
                p51.p pVar = hVar.BK;
                File file2 = (File) pVar.getValue();
                l90.f fVar = hVar.B;
                if (b4.W(file2, fVar)) {
                    file = (File) pVar.getValue();
                } else {
                    file = new File(new File(hVar.F(), "ndk_crash_reports_v2"), "last_view_event");
                    if (!b4.W(file, fVar)) {
                        file = null;
                    }
                }
                ?? B = 0;
                B = 0;
                if (file != null) {
                    List listF = new m13.g(fVar).F(file, new m41.l("rum", null));
                    if (!listF.isEmpty()) {
                        B = new m09.j(fVar, B).B(new String(((l94.g) b2.CC(listF)).B, p79.c.B));
                    }
                }
                if (B != 0) {
                    hVar.B();
                }
                return B;
            case 3:
                return new File(hVar.F(), "last_view_event");
            default:
                return new m13.g(hVar.B);
        }
    }
}
