package com.anthropic.claude.networking.connectrpc;

import com.anthropic.claude.networking.rpc.contract.ConnectException;
import i28.c;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlinx.serialization.SerializationException;
import p51.k;
import p52.b9;
import p52.bb;
import p52.bk;
import p52.d;
import p69.g;
import p79.b5;
import p79.x;
import q14.b1;
import q14.b4;
import q14.f;
import q14.n;
import q41.l;
import q41.p;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b {
    /* JADX WARN: Code duplicated, block: B:28:0x0086  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [p52.b9] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    public static final ConnectException B(b4 b4Var, i28.b bVar, Map map, int i) throws UnreadableError {
        Object next;
        ?? arrayList;
        p pVar;
        String strJ = J(b4Var, "code");
        d dVar = new d(i28.b.K4, (byte) 0);
        do {
            next = null;
            if (!dVar.hasNext()) {
                break;
            }
            next = dVar.next();
        } while (!((i28.b) next).CF.equals(strJ));
        i28.b bVar2 = (i28.b) next;
        if (bVar2 != null) {
            bVar = bVar2;
        }
        String strJ2 = J(b4Var, "message");
        n nVar = (n) b4Var.get("details");
        if (nVar == null || nVar.equals(b1.INSTANCE)) {
            arrayList = b9.CF;
        } else {
            if (!(nVar instanceof f)) {
                throw M(nVar);
            }
            List<n> list = ((f) nVar).CF;
            arrayList = new ArrayList(list.size());
            for (n nVar2 : list) {
                if (!(nVar2 instanceof b4)) {
                    throw M(nVar2);
                }
                b4 b4Var2 = (b4) nVar2;
                String strJ3 = J(b4Var2, "value");
                String strJ4 = J(b4Var2, "type");
                if (strJ4 != null) {
                    if (strJ3 != null) {
                        byte[] bArrB = q41.b.B(strJ3);
                        pVar = bArrB != null ? new p(bArrB) : null;
                        if (pVar == null) {
                            pVar = p.CJ;
                        }
                    } else {
                        pVar = p.CJ;
                    }
                    arrayList.add(new c(strJ4, pVar));
                }
            }
        }
        return new ConnectException(bVar, strJ2, null, map, arrayList, Integer.valueOf(i), 4);
    }

    public static final i28.b C(int i) {
        if (i == 400) {
            return i28.b.INTERNAL_ERROR;
        }
        if (i == 401) {
            return i28.b.UNAUTHENTICATED;
        }
        if (i == 403) {
            return i28.b.PERMISSION_DENIED;
        }
        if (i == 404) {
            return i28.b.UNIMPLEMENTED;
        }
        if (i != 429) {
            switch (i) {
                case 502:
                case 503:
                case 504:
                    break;
                default:
                    return i28.b.UNKNOWN;
            }
        }
        return i28.b.UNAVAILABLE;
    }

    public static final ConnectException D(l lVar, Map map, g gVar) {
        i28.b bVar = i28.b.UNKNOWN;
        try {
            b4 b4VarH = H(lVar);
            n nVar = (n) b4VarH.get("error");
            if (nVar != null && !nVar.equals(b1.INSTANCE)) {
                if (nVar instanceof b4) {
                    return B((b4) nVar, bVar, bk.BJ(map, K(b4VarH)), 200);
                }
                throw M(nVar);
            }
            gVar.invoke(K(b4VarH));
            return null;
        } catch (UnreadableError e) {
            return new ConnectException(bVar, null, e.CF, null, null, 200, 26);
        }
    }

    public static final boolean F(n nVar) {
        if (!(nVar instanceof q14.b9)) {
            return false;
        }
        q14.b9 b9Var = (q14.b9) nVar;
        return !b9Var.D() && !(nVar instanceof b1) && q14.p.H(b9Var) == null && q14.p.K(b9Var) == null;
    }

    public static final boolean G(String str) {
        return b5.BX(x.FG(x.F2(str, ';', str)).toString(), "application/json");
    }

    public static final b4 H(l lVar) throws UnreadableError {
        String strGC = lVar.GC();
        if (x.D1(strGC)) {
            throw new UnreadableError(new EOFException("the error or end-of-stream body is empty"));
        }
        try {
            n nVarD = q14.c.F.D(strGC);
            b4 b4Var = nVarD instanceof b4 ? (b4) nVarD : null;
            if (b4Var != null) {
                return b4Var;
            }
            throw M(nVarD);
        } catch (SerializationException unused) {
            throw new UnreadableError(new IOException("the error or end-of-stream body is not JSON"));
        }
    }

    public static final String J(b4 b4Var, String str) throws UnreadableError {
        n nVar = (n) b4Var.get(str);
        if (nVar == null || (nVar instanceof b1)) {
            return null;
        }
        if ((nVar instanceof q14.b9) && !F(nVar)) {
            q14.b9 b9Var = (q14.b9) nVar;
            if (b9Var.D() || q14.p.H(b9Var) == null) {
                return b9Var.B();
            }
        }
        throw M(nVar);
    }

    public static final Map K(b4 b4Var) {
        Object obj = b4Var.get("metadata");
        Map map = obj instanceof b4 ? (b4) obj : null;
        if (map == null) {
            map = bb.CF;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            n nVar = (n) entry.getValue();
            f fVar = nVar instanceof f ? (f) nVar : null;
            k kVar = null;
            if (fVar != null) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                ArrayList arrayList2 = new ArrayList();
                for (n nVar2 : fVar.CF) {
                    q14.b9 b9Var = nVar2 instanceof q14.b9 ? (q14.b9) nVar2 : null;
                    String strJ = b9Var != null ? q14.p.J(b9Var) : null;
                    if (strJ != null) {
                        arrayList2.add(strJ);
                    }
                }
                kVar = new k(lowerCase, arrayList2);
            }
            if (kVar != null) {
                arrayList.add(kVar);
            }
        }
        return bk.BF(bk.BQ(arrayList), "set-cookie");
    }

    public static final ConnectException L(int i, l lVar, Map map) {
        i28.b bVarC = C(i);
        try {
            return B(H(lVar), bVarC, map, i);
        } catch (UnreadableError e) {
            return new ConnectException(bVarC, null, e.CF, map, null, Integer.valueOf(i), 18);
        }
    }

    public static final UnreadableError M(n nVar) {
        return F(nVar) ? new UnreadableError(new IOException("the error or end-of-stream body is not JSON")) : new UnreadableError(new IllegalArgumentException("the error or end-of-stream body is JSON, but not in the Connect protocol's form"));
    }
}
