package j10;

import j18.cc0;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class dp {
    public static final Set B = p52.t.D9(new String[]{"accept", "decline", "cancel"});

    public static final String B(cc0.b bVar) {
        String str = bVar.B;
        if (str == null || !bVar.B42()) {
            return null;
        }
        Set set = B;
        q14.n nVar = bVar.G;
        q14.b4 b4Var = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
        q14.n nVar2 = b4Var != null ? (q14.n) b4Var.get("action") : null;
        q14.b9 b9Var = nVar2 instanceof q14.b9 ? (q14.b9) nVar2 : null;
        String strB = null;
        if (b9Var != null) {
            if (!b9Var.D()) {
                b9Var = null;
            }
            if (b9Var != null) {
                strB = b9Var.B();
            }
        }
        if (p52.b2.BQ(set, strB)) {
            return str;
        }
        return null;
    }
}
