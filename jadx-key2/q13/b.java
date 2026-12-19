package q13;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b implements q09.d {
    public Object C(int i) {
        return i == -1 ? new ArrayList() : new ArrayList(i);
    }

    public int D(Object obj) {
        return ((bt) obj).F();
    }

    public Iterator F(Object obj) {
        return ((Collection) obj).iterator();
    }

    public int G(Object obj) {
        return ((Collection) obj).size();
    }

    public final Object H(q12.f fVar) {
        q12.c cVarC = fVar.C(getDescriptor());
        int iK = cVarC.K(getDescriptor());
        if (iK < -1) {
            p99.d.B5(z7.d.R("Decoded collection size should be either non-negative, or -1 (meaning, unknown). Was: ", iK));
            return null;
        }
        Object objC = C(iK);
        int iD = D(objC);
        while (true) {
            int iR = cVarC.R(getDescriptor());
            if (iR == -1) {
                cVarC.B5(getDescriptor());
                return K(objC);
            }
            J(cVarC, iR + iD, objC);
        }
    }

    public abstract void J(q12.c cVar, int i, Object obj);

    public Object K(Object obj) {
        return ((bt) obj).B();
    }

    @Override // q09.c
    public Object deserialize(q12.f fVar) {
        return H(fVar);
    }
}
