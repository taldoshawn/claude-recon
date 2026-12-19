package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class c5 implements q09.d {
    public static final c5 B = new c5();
    public static final bx C = new bx("kotlin.String", q11.f.M);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        return fVar.B4();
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
