package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements q09.d {
    public static final x B = new x();
    public static final bx C = new bx("kotlin.Double", q11.f.G);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        return Double.valueOf(fVar.W());
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.G(((Number) obj).doubleValue());
    }
}
