package j10;

import j18.bm3;
import j18.bm4;
import j18.cb9;
import j18.cd2;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes6.dex */
public final class hl {
    public final boolean B;
    public final k4 C;
    public volatile bm3 D;
    public final LinkedHashSet F = new LinkedHashSet();

    public hl(boolean z, k4 k4Var) {
        this.B = z;
        this.C = k4Var;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    /* JADX WARN: Code duplicated, block: B:8:0x0011  */
    public final bm3 B(cb9 cb9Var, boolean z) {
        bm4 bm4VarB4;
        bm3 bm3Var = this.D;
        if (bm3Var == null) {
            bm4VarB4 = cd2.B4(cb9Var);
            bm3Var = null;
            if (bm4VarB4 != null) {
                bm3Var = new bm3(cb9Var.C, bm4VarB4, z);
            }
        } else {
            if (!p70.q.H(bm3Var.B, cb9Var.C)) {
                bm3Var = null;
            }
            if (bm3Var == null) {
                bm4VarB4 = cd2.B4(cb9Var);
                bm3Var = null;
                if (bm4VarB4 != null) {
                    bm3Var = new bm3(cb9Var.C, bm4VarB4, z);
                }
            }
        }
        if (bm3Var == null || this.F.contains(bm3Var.B)) {
            return null;
        }
        return bm3Var;
    }

    public final void C(cb9 cb9Var, boolean z) {
        bm3 bm3VarB;
        if (this.B) {
            String str = cb9Var.C;
            bm3 bm3Var = this.D;
            if (p70.q.H(str, bm3Var != null ? bm3Var.B : null) || (bm3VarB = B(cb9Var, z)) == null) {
                return;
            }
            bm3 bm3Var2 = this.D;
            if (bm3Var2 != null) {
                this.F.add(bm3Var2.B);
            }
            this.D = bm3VarB;
            this.C.invoke(bm3VarB);
        }
    }
}
