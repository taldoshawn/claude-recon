package j82;

import c70.jj;
import d09.rr;
import h34.gf;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    public final gf B;
    public final fw C;
    public final h9.cj D;
    public final h9.cj F = h9.j.BH(null);
    public final p90.b0 G = p90.b9.C();
    public boolean H;

    public b(j jVar, gf gfVar, fw fwVar) {
        this.B = gfVar;
        this.C = fwVar;
        this.D = h9.j.BH(new b8(jVar, p52.bb.CF));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    public final boolean B(ft ftVar) {
        boolean z;
        if (!this.G.C5(ftVar)) {
            return false;
        }
        this.F.setValue(ftVar);
        if (!this.H) {
            return true;
        }
        b8 b8VarC = C();
        gf gfVar = this.B;
        String str = (String) gfVar.D;
        dh dhVar = (dh) gfVar.C;
        Set set = b8VarC.K1;
        boolean z8 = ftVar instanceof fr;
        if (z8) {
            if (!p70.q.H(dhVar.V, Boolean.FALSE) && !set.isEmpty()) {
                z = b8VarC.K2 == 0;
            }
            dhVar.V = Boolean.valueOf(z);
        }
        if ((ftVar instanceof fs) && !((fs) ftVar).B) {
            return true;
        }
        LinkedHashSet linkedHashSet = dhVar.BG;
        LinkedHashSet linkedHashSet2 = dhVar.BF;
        linkedHashSet.add(new rr(str));
        if (!dhVar.BD.contains(new rr(str)) || linkedHashSet2.contains(new rr(str))) {
            return true;
        }
        String str2 = dhVar.B;
        if (str2 == null) {
            str2 = null;
        }
        int i = z8 ? 2 : 3;
        Boolean boolValueOf = Boolean.valueOf(!set.isEmpty());
        if (!z8) {
            boolValueOf = null;
        }
        Boolean boolValueOf2 = Boolean.valueOf(!b8VarC.B39().isEmpty());
        if (!z8) {
            boolValueOf2 = null;
        }
        if (!((fh) gfVar.F).BR(dhVar, new jj(str2, i, boolValueOf, boolValueOf2, (byte) 1))) {
            return true;
        }
        linkedHashSet2.add(new rr(str));
        return true;
    }

    public final b8 C() {
        return (b8) this.D.getValue();
    }

    public final ft D() {
        return (ft) this.F.getValue();
    }

    public final void F(j.b bVar, c cVar) {
        if (D() == null) {
            b8 b8VarC = C();
            this.D.setValue(new b8(b8VarC.JX, p52.bk.BL(b8VarC.JZ, new p51.k(Integer.valueOf(bVar.B), cVar))));
        }
    }
}
