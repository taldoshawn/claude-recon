package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class b4 implements q09.d {
    public static final b4 B = new b4();
    public static final bx C = new bx("kotlin.Float", q11.f.H);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        return Float.valueOf(fVar.T());
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.B1(((Number) obj).floatValue());
    }
}
