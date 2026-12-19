package d71;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class bl implements q09.d {
    public static final bl B = new bl();
    public static final q13.bx C = m90.kq.C("StrictLong", q11.f.K);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        Long lR;
        Map map = d1.B;
        q14.n nVarF = ((q15.bh) fVar).F();
        q14.b9 b9Var = nVarF instanceof q14.b9 ? (q14.b9) nVarF : null;
        if (b9Var == null || b9Var.D()) {
            b9Var = null;
        }
        if (b9Var != null && (lR = q14.p.R(b9Var)) != null) {
            return lR;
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
        gVar.T(((Number) obj).longValue());
    }
}
