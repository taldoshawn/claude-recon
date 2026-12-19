package h29;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c2 extends g51.c {
    public final List B;

    public c2(List list) {
        this.B = list;
    }

    public final d00.h B38() {
        d00.b5 b5VarB39 = B39();
        d00.bx bxVar = b5VarB39 != null ? b5VarB39.G : null;
        if (bxVar instanceof d00.h) {
            return (d00.h) bxVar;
        }
        return null;
    }

    public final d00.b5 B39() {
        Object objCC = p52.b2.CC(this.B);
        if (!((d00.b5) objCC).H) {
            objCC = null;
        }
        return (d00.b5) objCC;
    }
}
