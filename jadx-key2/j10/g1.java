package j10;

import j18.cc0;
import j18.cc3;
import j18.cf2;
import j18.cf6;
import j18.cj3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g1 {
    public static final j18.m B(cc3 cc3Var) {
        cf6 cf6Var = cc3Var instanceof cf6 ? (cf6) cc3Var : null;
        if (cf6Var == null) {
            return null;
        }
        if (!p70.q.H(cf6Var.D, "task_progress")) {
            cf6Var = null;
        }
        if (cf6Var == null) {
            return null;
        }
        String str = cf6Var.BD;
        p51.k kVar = new p51.k(cf6Var.BF, cf6Var.CX);
        Iterable iterable = cf6Var.BQ;
        if (iterable == null) {
            iterable = p52.b9.CF;
        }
        HashSet hashSet = new HashSet();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            hashSet.add(jt.L((cj3) it.next()));
        }
        return new j18.m(cf6Var, str, kVar, hashSet);
    }

    public static final void C(ArrayList arrayList, List list) {
        j18.m mVarB;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(D((cc3) it.next()));
            int iR = p52.v.R(arrayList);
            j18.m mVarB2 = B((cc3) arrayList.get(iR));
            if (mVarB2 != null) {
                if (mVarB2.F.isEmpty()) {
                    mVarB2 = null;
                }
                if (mVarB2 != null) {
                    while (true) {
                        iR--;
                        if (-1 >= iR || (mVarB = B((cc3) arrayList.get(iR))) == null) {
                            break;
                        }
                        HashSet hashSet = mVarB.F;
                        if (p70.q.H(mVarB.C, mVarB2.C)) {
                            if (!mVarB.D.equals(mVarB2.D)) {
                                break;
                            }
                            if (!hashSet.isEmpty()) {
                                if (!mVarB2.F.containsAll(hashSet)) {
                                    break;
                                }
                                Object obj = arrayList.get(iR);
                                cf6 cf6Var = (cf6) mVarB.B;
                                cf6Var.BQ = null;
                                arrayList.set(iR, cf6Var);
                                break;
                            }
                        }
                    }
                }
            }
        }
    }

    public static final cc3 D(cc3 cc3Var) {
        cc0.b bVar;
        if (cc3Var instanceof cf2) {
            ((cf2) cc3Var).S = null;
        }
        if (cc3Var instanceof cf6) {
            cf6 cf6Var = (cf6) cc3Var;
            cf6Var.B7 = null;
            cf6Var.B8 = null;
            cf6Var.B9 = null;
            cf6Var.BB = null;
            cf6Var.BC = null;
            cf6Var.CH = null;
            cf6Var.CJ = null;
        }
        cc0 cc0Var = cc3Var instanceof cc0 ? (cc0) cc3Var : null;
        if (cc0Var != null && (bVar = cc0Var.D) != null) {
            q14.b4 b4VarK = jt.K(cc0Var);
            if (!((b4VarK != null ? (q14.n) b4VarK.get("commands") : null) instanceof q14.f)) {
                q14.n b4Var = bVar.G;
                if (b4Var == null) {
                    b4Var = null;
                } else if (F(b4Var, 256) < 0) {
                    q14.b4 b4Var2 = b4Var instanceof q14.b4 ? (q14.b4) b4Var : null;
                    b4Var = null;
                    if (b4Var2 != null) {
                        p78.r<Map.Entry> rVarC8 = p78.t.C8(p78.t.BR(new p52.b0(b4Var2.CF.entrySet(), (byte) 1), new l((byte) 4)), 32);
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : rVarC8) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                        b4Var = new q14.b4(linkedHashMap);
                    }
                }
                q14.n nVar = bVar.K;
                if (nVar == null || F(nVar, 256) < 0) {
                    nVar = null;
                }
                String str = bVar.B;
                String str2 = bVar.C;
                String str3 = bVar.D;
                j18.pj pjVar = bVar.F;
                p52.b9 b9Var = p52.b9.CF;
                cc0.b bVar2 = new cc0.b(str, str2, str3, pjVar, b4Var, b9Var, b9Var, nVar);
                if (!bVar2.equals(bVar)) {
                    return new cc0(cc0Var.B, cc0Var.C, bVar2, cc0Var.F, cc0Var.G, cc0Var.H, cc0Var.J, cc0Var.K);
                }
            }
        }
        return cc3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int F(q14.n nVar, int i) {
        if (nVar != 0) {
            if (nVar instanceof q14.b9) {
                return i - ((q14.b9) nVar).B().length();
            }
            if (nVar instanceof q14.f) {
                int iF = i - 4;
                for (q14.n nVar2 : (Iterable) nVar) {
                    if (iF < 0) {
                        break;
                    }
                    iF = F(nVar2, iF - 4);
                }
                return iF;
            }
            if (nVar instanceof q14.b4) {
                int iF2 = i - 4;
                for (Map.Entry entry : ((q14.b4) nVar).CF.entrySet()) {
                    String str = (String) entry.getKey();
                    q14.n nVar3 = (q14.n) entry.getValue();
                    if (iF2 < 0) {
                        break;
                    }
                    iF2 = F(nVar3, (iF2 - str.length()) - 4);
                }
                return iF2;
            }
        }
        o80.k.X();
        return 0;
    }

    public static final boolean G(cc3 cc3Var, HashSet hashSet) {
        if (!(cc3Var instanceof cc0)) {
            return false;
        }
        cc0 cc0Var = (cc0) cc3Var;
        cc0.b bVar = cc0Var.D;
        if (p52.b2.BQ(hashSet, bVar != null ? bVar.B : null)) {
            return true;
        }
        q14.b4 b4VarK = jt.K(cc0Var);
        return (b4VarK != null ? (q14.n) b4VarK.get("commands") : null) instanceof q14.f;
    }
}
