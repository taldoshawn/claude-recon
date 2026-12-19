package e32;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class kp {
    public final ArrayList B = new ArrayList();

    public final void B(boolean z, h9.m mVar, int i) {
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2000969284);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.M(z) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= (i & 64) == 0 ? bfVar.L(this) : bfVar.N(this) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            if (z) {
                bfVar.CD(-1213864569);
                z8 = !((Boolean) bfVar.Q(k47.bq.J)).booleanValue();
                bfVar.Z(false);
            } else {
                bfVar.CD(1024905262);
                bfVar.Z(false);
                z8 = false;
            }
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            Object obj = objBV;
            if (objBV == bsVar) {
                kn knVar = new kn();
                knVar.B = false;
                bfVar.CQ(knVar);
                obj = knVar;
            }
            kn knVar2 = (kn) obj;
            boolean z10 = true;
            if ((i24 & 112) != 32 && ((i24 & 64) == 0 || !bfVar.N(this))) {
                z10 = false;
            }
            boolean zN = bfVar.N(knVar2) | z10;
            Object objBV2 = bfVar.BV();
            if (zN || objBV2 == bsVar) {
                objBV2 = new e00.cv((Object) this, (Object) knVar2, (byte) 22);
                bfVar.CQ(objBV2);
            }
            h9.j.J(this, (p69.g) objBV2, bfVar);
            boolean zN2 = bfVar.N(knVar2) | bfVar.M(z8);
            Object objBV3 = bfVar.BV();
            if (zN2 || objBV3 == bsVar) {
                objBV3 = new d38.bc_((Object) knVar2, z8, (byte) 9);
                bfVar.CQ(objBV3);
            }
            h9.j.R((p69.b) objBV3, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d47.c1((Object) this, z, i, (byte) 3);
        }
    }

    public final boolean C() {
        kn knVar = (kn) p52.b2.CF(this.B);
        return knVar != null && knVar.B;
    }
}
