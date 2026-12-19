package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class b7 implements b5 {
    public final /* synthetic */ q09.d B;

    public b7(q09.d dVar) {
        this.B = dVar;
    }

    @Override // q13.b5
    public final q09.d[] childSerializers() {
        return new q09.d[]{this.B};
    }

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        throw new IllegalStateException("unsupported");
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        throw new IllegalStateException("unsupported");
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        throw new IllegalStateException("unsupported");
    }
}
