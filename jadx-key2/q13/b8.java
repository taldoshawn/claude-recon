package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class b8 implements q09.d {
    public static final b8 B = new b8();
    public static final bx C = new bx("kotlin.time.Instant", q11.f.M);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        p80.n nVar = p80.n.CH;
        return p80.h.F(fVar.B4());
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        gVar.BC(((p80.n) obj).toString());
    }
}
