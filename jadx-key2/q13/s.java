package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class s implements q09.d {
    public static final s B = new s();
    public static final bx C = new bx("kotlin.Char", q11.f.F);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        return Character.valueOf(fVar.B1());
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.B3(((Character) obj).charValue());
    }
}
