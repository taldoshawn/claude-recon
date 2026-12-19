package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class cm implements q09.d {
    public static final cm C = new cm();
    public final /* synthetic */ c77.g B = new c77.g("kotlin.Unit", p51.b2.B);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) throws Throwable {
        this.B.deserialize(fVar);
        return p51.b2.B;
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return this.B.getDescriptor();
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        this.B.serialize(gVar, (p51.b2) obj);
    }
}
