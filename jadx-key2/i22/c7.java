package i22;

import m90.jk;

/* JADX INFO: loaded from: classes5.dex */
public final class c7 implements p69.g {
    public static final c7 CF = new c7();

    @Override // p69.g
    public final Object invoke(Object obj) {
        c3 c3Var = (c3) obj;
        q41.p pVar = c3Var.D;
        if (pVar != null) {
            return pVar;
        }
        String strB = c3Var.B();
        q41.p pVar2 = new q41.p(jk.BJ(strB));
        pVar2.CH = strB;
        return pVar2;
    }
}
