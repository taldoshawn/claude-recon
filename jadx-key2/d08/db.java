package d08;

/* JADX INFO: loaded from: classes2.dex */
public final class db implements q09.d {
    public static final db B;

    static {
        db dbVar = new db();
        c92.bq bqVar = c92.bq.B;
        B = dbVar;
    }

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        q15.bh bhVar = fVar instanceof q15.bh ? (q15.bh) fVar : null;
        return Boolean.valueOf(bhVar != null ? !p70.q.H(bhVar.F(), q14.p.B(Boolean.FALSE)) : fVar.B0());
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        c92.bq bqVar = c92.bq.B;
        return c92.bq.C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        c92.bq bqVar = c92.bq.B;
        gVar.Z(zBooleanValue);
    }
}
