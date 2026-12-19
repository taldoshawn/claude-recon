package f92;

import f33.cx1;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class gq extends q {
    public final HashSet CH;
    public Long CJ;
    public boolean CK;
    public final HashMap CL;
    public Map CM;

    public gq(cj cjVar) {
        super(cjVar);
        this.CH = new HashSet();
        this.CL = new HashMap();
        this.CM = p52.bb.CF;
    }

    @Override // f92.q
    public final void B() {
        gf gfVar = (gf) this.CG;
        h4 h4VarBT = gfVar.BT();
        boolean z = false;
        if (h4VarBT != null && h4VarBT.F) {
            z = true;
        }
        if (z && !this.CK) {
            f60.b1.C(gfVar, "hub workspace set-up stated", g04.b.BF("status", gfVar.J()));
        }
        if (!z && this.CK) {
            f60.b1.C(gfVar, "hub workspace set-up cleared", g04.b.BF("status", gfVar.J()));
        }
        this.CK = z;
        boolean z8 = gfVar.B.DS() != null;
        Long l = this.CJ;
        if (z8 != (l != null)) {
            if (l != null) {
                f60.b1.C(gfVar, "hub lifecycle left Stopping", new g59.b2("ms", Long.valueOf(V() - l.longValue())), g04.b.BF("status", gfVar.J()));
            }
            this.CJ = this.CJ == null ? Long.valueOf(V()) : null;
        }
        this.CM = h47.d.CC(gfVar, this.CM, new cx1(this, (byte) 12));
    }

    public final void T(String str, g59.m mVar, boolean z) {
        f60.b1.C((gf) this.CG, "hub resume token cleared", g04.b.BC("stage", z ? new g59.m("on arrival, held") : new g59.m("on arrival")), g04.b.BC("event", mVar), g04.b.BC("version", str != null ? new g59.m(str) : null));
    }

    public final long V() {
        return ((cj) this.CF).K().F;
    }
}
