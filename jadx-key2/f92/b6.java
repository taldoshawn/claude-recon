package f92;

import com.anthropic.claude.core.telemetry.SilentException;
import f88.v4;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b6 implements b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ b6(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }

    @Override // f92.b
    public final void run() {
        byte b = this.CF;
        Object obj = this.CH;
        Object obj2 = this.CG;
        byte b44 = 0;
        switch (b) {
            case 0:
                f60.dj djVar = (f60.dj) obj;
                Iterator it = ((k) obj2).J.iterator();
                while (it.hasNext()) {
                    ((p90.b0) ((p90.z) it.next())).C5(djVar);
                }
                break;
            case 1:
                p90.b0 b0Var = (p90.b0) obj;
                b0Var.BM(new f75.f(c72.bb.G(((bb) obj2).B.H.L.C, c72.h.MODEL_SWITCH, c72.bn.EXISTING_CHAT, null, null, null, 28), b0Var, b44));
                break;
            case 2:
                bx bxVar = (bx) obj2;
                c72.c2 c2Var = (c72.c2) obj;
                f53.ch chVar = bxVar.H;
                if (chVar != null) {
                    chVar.invoke(c2Var);
                }
                bxVar.H = null;
                break;
            case 3:
                ((p90.b0) ((p90.z) obj2)).C5((f60.dj) obj);
                break;
            case 4:
                ((cj) obj2).Q.C((f60.f6) obj);
                break;
            case 5:
                ((cj) ((d6) obj2).CF).H.BK.invoke((Boolean) obj);
                break;
            case 6:
                String str = (String) obj2;
                g59.b1.M(g59.b1.B, new SilentException(str), null, g59.z.CG, p52.bk.BS((p51.k[]) obj), p52.v.T("hub_store", str), 18);
                break;
            case 7:
                ((p69.g) obj2).invoke((f14.c4) obj);
                break;
            case 8:
                c68.m.H(((g4) obj2).D.B, (c70.p) obj);
                break;
            case 9:
                b58.dv dvVar = (b58.dv) obj2;
                c72.c2 c2Var2 = (c72.c2) obj;
                p90.cx cxVar = (p90.cx) dvVar.CH;
                if (cxVar != null) {
                    cxVar.J(null);
                }
                c72.bf bfVar = (c72.bf) dvVar.CG;
                if (c2Var2 != null) {
                    if (bfVar != null) {
                        bfVar.C(c2Var2);
                    }
                } else if (bfVar != null) {
                    bfVar.F();
                }
                break;
            case 10:
                c72.bb.D(((g4) obj2).D.C, c72.h.RESEARCH_RUN, (c72.c2) obj, null, null, null, null, null, null, null, null, null, null, null, null, 16380);
                break;
            default:
                ((p92.p) ((gn) obj2).H.getValue()).G((v4) obj);
                break;
        }
    }
}
