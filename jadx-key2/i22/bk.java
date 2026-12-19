package i22;

import e89.sm;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class bk {
    public final bh B;
    public final g65.c C;
    public final String[] D;
    public final b9 F;
    public final c9 G;
    public final boolean H;
    public final n J;
    public final p69.g K;

    public bk(bh bhVar, g65.c cVar, String[] strArr, b9 b9Var, c9 c9Var, boolean z, n nVar, p69.g gVar) {
        this.B = bhVar;
        this.C = cVar;
        this.D = strArr;
        this.F = b9Var;
        this.G = c9Var;
        this.H = z;
        this.J = nVar;
        this.K = gVar;
    }

    public static bk C(bk bkVar, String[] strArr) {
        return new bk(bkVar.B, bkVar.C, strArr, bkVar.F, bkVar.G, bkVar.H, bkVar.J, bkVar.K);
    }

    public final bk B(String str, String str2) {
        if (F(str) != null) {
            sm.L(this, " already has a ", str, " header, so another cannot be added");
            return null;
        }
        c13.q qVar = new c13.q(3);
        qVar.C(this.D);
        qVar.B(str);
        qVar.B(str2);
        ArrayList arrayList = qVar.B;
        return C(this, (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final boolean D() {
        String str;
        b9 b9Var = this.F;
        bb bbVar = b9Var instanceof bb ? (bb) b9Var : null;
        return (bbVar == null || (str = bbVar.C) == null || !p79.b5.C5(str, "application/connect+", false)) ? false : true;
    }

    public final String F(String str) {
        String[] strArr = this.D;
        int length = strArr.length / 2;
        for (int i = 0; i < length; i++) {
            int i24 = i * 2;
            if (p79.b5.BX(strArr[i24], str)) {
                return strArr[i24 + 1];
            }
        }
        return null;
    }

    public final bk G(String str, String str2) {
        n nVar = this.J;
        b9.F(str, nVar.B, nVar.C, "withHeader()");
        return B(str, b9.G(str, str2, nVar));
    }

    public final String toString() {
        return this.J.toString();
    }
}
