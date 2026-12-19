package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class c4 implements q09.d {
    public static final c4 B = new c4();
    public static final bx C = new bx("kotlin.Short", q11.f.L);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        return Short.valueOf(fVar.S());
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.W(((Number) obj).shortValue());
    }
}
