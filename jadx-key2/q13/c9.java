package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class c9 implements q09.d {
    public static final c9 B = new c9();
    public static final b6 C = bq.B("kotlin.UByte", n.B);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        return new p51.r(fVar.N(C).BD());
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.B6(C).J(((p51.r) obj).CF);
    }
}
