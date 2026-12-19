package f4;

import m4.dh;

/* JADX INFO: loaded from: classes2.dex */
public final class c9 implements cb {
    public final dh B;
    public cc C;
    public k1.p D;

    public c9(dh dhVar) {
        this.B = dhVar;
    }

    public final cc B() {
        cc ccVar = this.C;
        if (ccVar != null) {
            return ccVar;
        }
        p70.q.M("keyboardActions");
        throw null;
    }

    public final boolean C(int i) {
        p69.g gVar;
        dh dhVar;
        if (i == 7) {
            gVar = B().B;
        } else {
            if (i == 2 || i == 6 || i == 5 || i == 3 || i == 4) {
                B();
            } else if (i != 1 && i != 0) {
                p99.d.Q("invalid ImeAction");
                return false;
            }
            gVar = null;
        }
        if (gVar != null) {
            gVar.invoke(this);
            return true;
        }
        if (i == 6) {
            k1.p pVar = this.D;
            if (pVar != null) {
                pVar.B(1);
                return true;
            }
            p70.q.M("focusManager");
            throw null;
        }
        if (i != 5) {
            if (i != 7 || (dhVar = this.B) == null) {
                return false;
            }
            dhVar.FK();
            return true;
        }
        k1.p pVar2 = this.D;
        if (pVar2 != null) {
            pVar2.B(2);
            return true;
        }
        p70.q.M("focusManager");
        throw null;
    }
}
