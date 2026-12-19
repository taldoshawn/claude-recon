package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements q09.d {
    public static final k B = new k();
    public static final bx C = new bx("kotlin.Boolean", q11.f.C);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        return Boolean.valueOf(fVar.B0());
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.Z(((Boolean) obj).booleanValue());
    }
}
