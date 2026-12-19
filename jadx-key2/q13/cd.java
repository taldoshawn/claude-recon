package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class cd implements q09.d {
    public static final cd B = new cd();
    public static final b6 C = bq.B("kotlin.UInt", bc_.B);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        return new p51.t(fVar.N(C).G());
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.B6(C).B8(((p51.t) obj).CF);
    }
}
