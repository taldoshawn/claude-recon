package q13;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t extends b {
    public final q09.d B;

    public t(q09.d dVar) {
        this.B = dVar;
    }

    @Override // q13.b
    public void J(q12.c cVar, int i, Object obj) {
        L(i, obj, cVar.BF(getDescriptor(), i, this.B, null));
    }

    public void L(int i, Object obj, Object obj2) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    @Override // q09.j
    public void serialize(q12.g gVar, Object obj) {
        int iG = G(obj);
        q12.d dVarQ = gVar.Q(getDescriptor(), iG);
        Iterator itF = F(obj);
        for (int i = 0; i < iG; i++) {
            dVarQ.K(getDescriptor(), i, this.B, itF.next());
        }
        dVarQ.F();
    }
}
