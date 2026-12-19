package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements q09.d {
    public static final n B = new n();
    public static final bx C = new bx("kotlin.Byte", q11.f.D);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        return Byte.valueOf(fVar.BD());
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.J(((Number) obj).byteValue());
    }
}
