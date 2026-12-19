package q13;

import java.util.Map;
import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c implements q09.d {
    public q09.c C(q12.c cVar, String str) {
        b64.q qVarB = cVar.B();
        p77.c cVarF = F();
        Map map = (Map) ((Map) qVarB.CJ).get(cVarF);
        q09.d dVar = map != null ? (q09.d) map.get(str) : null;
        if (!(dVar instanceof q09.d)) {
            dVar = null;
        }
        if (dVar != null) {
            return dVar;
        }
        Object obj = ((Map) qVarB.CK).get(cVarF);
        p69.g gVar = p70.bb.H(obj, 1) ? (p69.g) obj : null;
        if (gVar != null) {
            return (q09.c) gVar.invoke(str);
        }
        return null;
    }

    public q09.j D(q12.g gVar, Object obj) {
        b64.q qVarB = gVar.B();
        p77.c cVarF = F();
        qVarB.getClass();
        if (!((p70.h) cVarF).F(obj)) {
            return null;
        }
        Map map = (Map) ((Map) qVarB.CG).get(cVarF);
        q09.d dVar = map != null ? (q09.d) map.get(p70.b8.B(obj.getClass())) : null;
        q09.d dVar2 = dVar instanceof q09.j ? dVar : null;
        if (dVar2 != null) {
            return dVar2;
        }
        Object obj2 = ((Map) qVarB.CH).get(cVarF);
        p69.g gVar2 = p70.bb.H(obj2, 1) ? (p69.g) obj2 : null;
        if (gVar2 != null) {
            return (q09.j) gVar2.invoke(obj);
        }
        return null;
    }

    public p77.c F() {
        return p70.b8.B(q02.d.class);
    }

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        q11.g descriptor = getDescriptor();
        q12.c cVarC = fVar.C(descriptor);
        cVarC.getClass();
        String strP = null;
        Object objBF = null;
        while (true) {
            int iR = cVarC.R(getDescriptor());
            if (iR == -1) {
                if (objBF != null) {
                    cVarC.B5(descriptor);
                    return objBF;
                }
                p99.d.B5(e8.l.W("Polymorphic value has not been read for class ", strP));
                return null;
            }
            if (iR == 0) {
                strP = cVarC.P(getDescriptor(), iR);
            } else {
                if (iR != 1) {
                    StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    if (strP == null) {
                        strP = "unknown class";
                    }
                    sb.append(strP);
                    sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb.append(iR);
                    throw new SerializationException(sb.toString());
                }
                if (strP == null) {
                    p99.d.B3("Cannot read polymorphic value before its type token");
                    return null;
                }
                objBF = cVarC.BF(getDescriptor(), iR, l41.b.P(this, cVarC, strP), null);
            }
        }
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        q09.j jVarQ = l41.b.Q(this, gVar, obj);
        q12.d dVarC = gVar.C(getDescriptor());
        dVarC.BD(getDescriptor(), 0, jVarQ.getDescriptor().DG());
        dVarC.K(getDescriptor(), 1, jVarQ, obj);
        dVarC.F();
    }
}
