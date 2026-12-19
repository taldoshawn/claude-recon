package d71;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class bk implements q09.d {
    public static final bk B = new bk();
    public static final q13.bx C = m90.kq.C("StrictInt", q11.f.J);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        Integer numM;
        Map map = d1.B;
        q14.n nVarF = ((q15.bh) fVar).F();
        q14.b9 b9Var = nVarF instanceof q14.b9 ? (q14.b9) nVarF : null;
        if (b9Var == null || b9Var.D()) {
            b9Var = null;
        }
        if (b9Var != null && (numM = q14.p.M(b9Var)) != null) {
            return numM;
        }
        f62.bs.H("not an unquoted integer");
        return null;
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.B8(((Number) obj).intValue());
    }
}
