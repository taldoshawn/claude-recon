package q13;

import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bw extends t {
    public final bv C;

    @NeverInline
    public bw(q09.d dVar) {
        super(dVar);
        this.C = new bv(dVar.getDescriptor());
    }

    @Override // q13.b
    public final Object C(int i) {
        return i == -1 ? N() : M(i);
    }

    @Override // q13.b
    public final Iterator F(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    public bt M(int i) {
        return new h(i);
    }

    public bt N() {
        return new h();
    }

    public void P(q12.d dVar, Object obj, int i) {
        boolean[] zArr = (boolean[]) obj;
        for (int i24 = 0; i24 < i; i24++) {
            dVar.BF(this.C, i24, zArr[i24]);
        }
    }

    @Override // q13.b, q09.c
    public final Object deserialize(q12.f fVar) {
        return H(fVar);
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return this.C;
    }

    @Override // q13.t, q09.j
    public final void serialize(q12.g gVar, Object obj) {
        int iG = G(obj);
        q12.d dVarQ = gVar.Q(this.C, iG);
        P(dVarQ, obj, iG);
        dVarQ.F();
    }
}
