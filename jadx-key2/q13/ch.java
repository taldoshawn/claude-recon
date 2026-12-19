package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class ch implements q09.d {
    public static final ch B = new ch();
    public static final b6 C = bq.B("kotlin.ULong", bk.B);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        return new p51.w(fVar.N(C).M());
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.B6(C).T(((p51.w) obj).CF);
    }
}
