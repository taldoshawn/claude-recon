package q13;

/* JADX INFO: loaded from: classes2.dex */
public final class bp implements q09.d {
    public final q09.d B;
    public final c1 C;

    public bp(q09.d dVar) {
        this.B = dVar;
        this.C = new c1(dVar.getDescriptor());
    }

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        return fVar.B8() ? fVar.B2(this.B) : fVar.J();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && bp.class == obj.getClass() && p70.q.H(this.B, ((bp) obj).B);
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return this.C;
    }

    public final int hashCode() {
        return this.B.hashCode();
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        if (obj == null) {
            gVar.V();
        } else {
            gVar.B4();
            gVar.B7(obj, this.B);
        }
    }
}
