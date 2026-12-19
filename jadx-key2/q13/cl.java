package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class cl implements q09.d {
    public static final cl B = new cl();
    public static final b6 C = bq.B("kotlin.UShort", c4.B);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        return new p51.b0(fVar.N(C).S());
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.B6(C).W(((p51.b0) obj).CF);
    }
}
