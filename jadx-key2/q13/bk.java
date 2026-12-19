package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class bk implements q09.d {
    public static final bk B = new bk();
    public static final bx C = new bx("kotlin.Long", q11.f.K);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        return Long.valueOf(fVar.M());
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
