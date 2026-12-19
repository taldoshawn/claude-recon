package f92;

import com.anthropic.claude.core.telemetry.SilentException;
import java.util.HashSet;

/* JADX INFO: loaded from: classes5.dex */
public final class dt extends q {
    public final HashSet CH;

    public dt(cj cjVar) {
        super(cjVar);
        this.CH = new HashSet();
    }

    @Override // f92.q
    public final void Q() {
        cj cjVar = (cj) this.CF;
        f62.n nVar = cjVar.F;
        if (cjVar.K) {
            nVar = null;
        }
        Boolean boolValueOf = nVar != null ? Boolean.valueOf(nVar.BN()) : null;
        Integer numJC = cjVar.F.JC();
        int iIntValue = numJC != null ? numJC.intValue() : 10;
        bm bmVar = new bm();
        bmVar.M(boolValueOf == null ? 0 : 1);
        if (boolValueOf != null) {
            bmVar.M(boolValueOf.booleanValue() ? 1 : 0);
        }
        bmVar.P(60000L);
        bmVar.P(600000L);
        bmVar.P(iIntValue);
        bmVar.P(2147483647L);
        bmVar.P(1000L);
        bmVar.P(30000L);
        f88.g6.H(92, 30L, bmVar.L(), cjVar);
    }

    public final void T(String str, String str2) {
        if (this.CH.add(str)) {
            g59.b1.M(g59.b1.B, new SilentException(str2), null, g59.z.CG, null, p52.t.C0(new String[]{"hub_store", str}), 26);
        }
    }
}
