package f60;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class fh implements cs {
    public final /* synthetic */ fj CF;
    public final /* synthetic */ cs CG;

    public fh(fj fjVar, cs csVar) {
        this.CF = fjVar;
        this.CG = csVar;
    }

    @Override // f60.cs
    public final Object B(String str, p58.f fVar) {
        return C(str, new f52.c1(this, fVar, (byte) 19));
    }

    public final Object C(String str, f52.c1 c1Var) {
        Object objB = c1Var.CG;
        p51.j.F(objB);
        boolean z = c1Var.CH;
        fj fjVar = this.CF;
        if (!z) {
            fjVar.B2("intent take back", g04.b.BC("messageId", str != null ? new g59.m(str) : null));
            c1Var.CH = true;
            objB = this.CG.B(str, c1Var);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        g59.b2[] b2VarArrS = fj.S((dj) objB);
        fjVar.B2("take back ended", (g59.b2[]) Arrays.copyOf(b2VarArrS, b2VarArrS.length));
        return objB;
    }
}
