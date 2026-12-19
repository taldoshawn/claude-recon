package f92;

import com.anthropic.claude.core.telemetry.SilentException;
import f88.hq;
import f88.j7;
import java.util.Map;
import k09.pc;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n implements b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ n(Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
    }

    @Override // f92.b
    public final void run() {
        byte b = this.CF;
        Object obj = this.CJ;
        Object obj2 = this.CH;
        Object obj3 = this.CG;
        switch (b) {
            case 0:
                f04.f4 f4Var = (f04.f4) obj3;
                f4Var.J = p90.b9.BF(((cj) f4Var.D).P, null, 0, new d38.c((p90.cx) f4Var.J, f4Var, (p) obj2, (f60.b5) obj, (byte) 28), 3);
                break;
            case 1:
                g59.b1.M(g59.b1.B, new SilentException("hub ".concat((String) obj3)), null, g59.z.CG, f60.b1.H((gf) ((bz) obj2).CG, (Map) obj), null, 50);
                break;
            case 2:
                cj cjVar = (cj) obj2;
                String str = (String) obj;
                try {
                    ((p69.j) obj3).invoke(cjVar.F, new k32.c7(k26.h.B3(cjVar.D)));
                } catch (Exception e) {
                    f75.h.L("a conversation kind threw from ".concat(str), e, p52.v.T("hub_kind_fault", str));
                    return;
                }
                break;
            case 3:
                j7 j7Var = (j7) obj3;
                d0 d0Var = (d0) obj2;
                hq hqVar = (hq) obj;
                if (!j7Var.B) {
                    d0Var.W().L(hqVar.C, j7Var.D);
                } else {
                    d0Var.W().J(hqVar.C, j7Var.C);
                }
                break;
            case 4:
                d0 d0Var2 = (d0) obj3;
                cx cxVar = (cx) obj2;
                String str2 = cxVar.B;
                String str3 = cxVar.C;
                try {
                    d0Var2.W().Q(str3, str2, cxVar.D, (String) obj, new f34.g(d0Var2), cxVar.G == c22.c9.CG);
                } catch (Exception e14) {
                    d0Var2.B2("hub client tool run failed: ".concat(i3.b.B4(e14)), str3);
                    d0Var2.B1(str2, new pc(12, "An unexpected error occurred.", false, false, false), p52.b9.CF);
                    return;
                }
                break;
            default:
                b58.dv dvVar = (b58.dv) obj3;
                g4 g4Var = (g4) obj2;
                c09.b6 b6Var = (c09.b6) obj;
                f75.g gVar = g4Var.D;
                cj cjVar2 = g4Var.B;
                p96.f fVar = cjVar2.P;
                dvVar.CG = gVar.D(b6Var, fVar, (f75.q) ((b64.q) cjVar2.G.H).CH);
                if (b6Var == null) {
                    dvVar.CH = gVar.B(fVar, g10.b.F(new f91.bv(dvVar, g4Var, (byte) 23)));
                }
                break;
        }
    }
}
