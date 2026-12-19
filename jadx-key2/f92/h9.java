package f92;

import f88.t0;
import f88.t7;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h9 {
    public static final Set B = p52.t.D9(new k16.s[]{k16.s.QUIZ, k16.s.TRANSLATION, k16.s.LINK_PREVIEW});

    public static final void B(br brVar) {
        ArrayList arrayList = brVar.C;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            obj.getClass();
            f88.v vVar = (f88.v) obj;
            f88.bb bbVar = vVar.B.F;
            f88.b3 b3Var = bbVar instanceof f88.b3 ? (f88.b3) bbVar : null;
            if (b3Var != null) {
                Set set = B;
                t0 t0Var = b3Var.H;
                if (p52.b2.BQ(set, t0Var != null ? f07.b5.BF(t0Var) : null)) {
                    arrayList.set(i, f88.v.B(vVar, f88.bc_.B(vVar.B, null, 0, f88.b3.B(b3Var, null, null, null, null, null, null, null, -33, 127), false, false, 119), null, 2));
                }
            }
        }
    }

    public static final t0 C(t7 t7Var, t0 t0Var, t0 t0Var2) {
        if (t7Var == t7.CF) {
            return t0Var2;
        }
        if (t7Var == t7.CG || t7Var == t7.CH) {
            return t0Var;
        }
        return null;
    }
}
