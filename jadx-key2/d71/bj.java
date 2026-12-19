package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class bj implements q09.d {
    public static final bj B = new bj();
    public static final q13.bx C = m90.kq.C("StrictBoolean", q11.f.C);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        Boolean boolH;
        q14.n nVarF = ((q15.bh) fVar).F();
        q14.b9 b9Var = nVarF instanceof q14.b9 ? (q14.b9) nVarF : null;
        if (b9Var != null) {
            if (b9Var.D()) {
                b9Var = null;
            }
            if (b9Var != null && (boolH = q14.p.H(b9Var)) != null) {
                return boolH;
            }
        }
        f62.bs.H("not an unquoted boolean");
        return null;
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.Z(((Boolean) obj).booleanValue());
    }
}
