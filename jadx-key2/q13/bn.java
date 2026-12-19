package q13;

import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes2.dex */
public final class bn implements q09.d {
    public static final bn B = new bn();
    public static final bm C = bm.B;

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        throw new SerializationException("'kotlin.Nothing' does not have instances");
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        throw new SerializationException("'kotlin.Nothing' cannot be serialized");
    }
}
