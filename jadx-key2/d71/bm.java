package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class bm implements q09.d {
    public static final bm B = new bm();
    public static final q13.bx C = m90.kq.C("StrictText", q11.f.M);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        String strB;
        q14.n nVarF = ((q15.bh) fVar).F();
        q14.b9 b9Var = nVarF instanceof q14.b9 ? (q14.b9) nVarF : null;
        if (b9Var != null) {
            if (!b9Var.D()) {
                b9Var = null;
            }
            if (b9Var != null && (strB = b9Var.B()) != null) {
                return strB;
            }
        }
        f62.bs.H("not a string");
        return null;
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.BC((String) obj);
    }
}
