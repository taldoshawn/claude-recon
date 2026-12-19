package j83;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class qq {
    public final p90.b8 B;
    public final j78.jg C;
    public final j78.j2 D;
    public final j78.jg F;
    public final j78.jg G;
    public j81.lg H;
    public e81.jk J;
    public final h9.cj K = h9.j.BH(p52.bc_.CF);
    public boolean L;

    public qq(p90.b8 b8Var, j78.jg jgVar, j78.j2 j2Var, j78.jg jgVar2, j78.jg jgVar3) {
        this.B = b8Var;
        this.C = jgVar;
        this.D = j2Var;
        this.F = jgVar2;
        this.G = jgVar3;
    }

    public final void B(Collection collection) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (p70.q.H(((d09.ct) obj).C, "recent_chats")) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            C();
            return;
        }
        if (!this.L) {
            j81.lg lgVar = this.H;
            if ((lgVar != null ? lgVar.D() : null) != j81.lf.CH) {
                return;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (!((d09.ct) obj2).B40()) {
                F();
                return;
            }
        }
    }

    public final void C() {
        j81.lg lgVar = this.H;
        if (lgVar == null) {
            lgVar = (j81.lg) this.C.invoke();
        }
        if (lgVar != null) {
            lgVar.G.clear();
            lgVar.J++;
            lgVar.G(false);
            lgVar.H(null);
            p90.cx cxVar = lgVar.H;
            if (cxVar != null) {
                cxVar.J(null);
            }
            lgVar.D.setValue(null);
        }
        this.L = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
    
        if (r2.B() == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final j83.qm D() {
        /*
            r3 = this;
            j81.lg r2 = r3.H
            if (r2 == 0) goto L24
            j81.lf r0 = r2.D()
            j81.lf r1 = j81.lf.CG
            if (r0 == r1) goto L18
            j81.l5 r3 = r3.H(r2)
            if (r3 == 0) goto L18
            j83.ql r0 = new j83.ql
            r0.<init>(r3)
            return r0
        L18:
            j81.lf r0 = r2.D()
            if (r0 != 0) goto L27
            boolean r0 = r2.B()
            if (r0 != 0) goto L30
        L24:
            j83.qk r0 = j83.qk.CH
            return r0
        L27:
            int r0 = r0.ordinal()
            if (r0 == 0) goto L36
            r1 = 1
            if (r0 == r1) goto L33
        L30:
            j83.qh r0 = j83.qh.CH
            return r0
        L33:
            j83.qg r0 = j83.qg.CH
            return r0
        L36:
            j83.qj r0 = j83.qj.CH
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j83.qq.D():j83.qm");
    }

    public final void F() {
        j81.lg lgVar = this.H;
        if (lgVar == null) {
            lgVar = (j81.lg) this.C.invoke();
            if (lgVar != null) {
                this.H = lgVar;
                this.J = (e81.jk) this.G.invoke();
                qp qpVar = new qp(this, lgVar);
                p90.b8 b8Var = this.B;
                p90.b9.BF(b8Var, null, 0, qpVar, 3);
                p90.b9.BF(b8Var, null, 0, new qp(lgVar, this), 3);
            } else {
                lgVar = null;
            }
        }
        if (lgVar == null || !lgVar.B()) {
            this.L = false;
        }
        if (lgVar != null) {
            G(lgVar);
        }
    }

    public final void G(j81.lg lgVar) {
        ArrayList arrayListJ = J(lgVar);
        HashSet hashSet = new HashSet();
        int size = arrayListJ.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListJ.get(i);
            i++;
            hashSet.add(new k32.bp(((j81.l2) obj).B));
        }
        if (lgVar.B()) {
            return;
        }
        if (lgVar.D() == j81.lf.CH || (lgVar.K && lgVar.D() == j81.lf.CF)) {
            lgVar.H(null);
        }
        lgVar.K = false;
        int i24 = lgVar.J + 1;
        lgVar.J = i24;
        lgVar.G(true);
        lgVar.H = p90.b9.BF(lgVar.C, null, 0, new d37.h7((Object) lgVar, i24, (Object) hashSet, (byte) 22), 3);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d6  */
    public final j81.l5 H(j81.lg lgVar) {
        boolean z;
        boolean z8;
        j81.l5 l5VarC = lgVar.C();
        if (l5VarC != null) {
            e81.jk jkVar = this.J;
            if (jkVar != null) {
                h9.cj cjVar = this.K;
                if (((Set) cjVar.getValue()).isEmpty()) {
                    List list = l5VarC.B;
                    if (list != null && list.isEmpty()) {
                        jkVar = null;
                        break;
                    }
                    Iterator it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            jkVar = null;
                            break;
                        }
                    } while (((j81.l2) it.next()).C.length() != 0);
                }
                if (jkVar != null) {
                    List<j81.l2> list2 = l5VarC.B;
                    ArrayList arrayList = new ArrayList(p52.b3.B5(list2, 10));
                    for (j81.l2 l2Var : list2) {
                        c84.m mVarBS = ((e81.f7) jkVar).V.BS(l2Var.B);
                        if (mVarBS != null) {
                            if (mVarBS.F.length() <= 0) {
                                mVarBS = null;
                            } else if (l2Var.C.length() != 0) {
                                if (!d54.ss.B4(l2Var.B, (Set) cjVar.getValue()) || mVarBS.D.compareTo(l2Var.D) < 0) {
                                    mVarBS = null;
                                }
                            }
                            if (mVarBS != null) {
                                l2Var = new j81.l2(l2Var.B, mVarBS.F, l2Var.D);
                            }
                        }
                        arrayList.add(l2Var);
                    }
                    l5VarC = j81.l5.B38(l5VarC, arrayList, false, 6);
                }
            }
        } else {
            l5VarC = null;
        }
        ArrayList arrayListJ = J(lgVar);
        if (arrayListJ.isEmpty()) {
            return l5VarC;
        }
        List list3 = l5VarC != null ? l5VarC.B : null;
        if (list3 == null) {
            list3 = p52.b9.CF;
        }
        ArrayList arrayListCZ = p52.b2.CZ(arrayListJ, list3);
        if (l5VarC != null) {
            z = l5VarC.C;
        }
        if (l5VarC != null) {
            z8 = l5VarC.D;
        }
        return new j81.l5(arrayListCZ, z, z8);
    }

    public final ArrayList J(j81.lg lgVar) {
        e81.b7 b7VarJ;
        Set setB6 = p52.bs.B6(lgVar.G, lgVar.F);
        ArrayList arrayList = new ArrayList();
        Iterator it = setB6.iterator();
        while (it.hasNext()) {
            String str = ((k32.bp) it.next()).B;
            e81.jk jkVar = this.J;
            c84.m mVar = null;
            if (jkVar != null && (b7VarJ = ((e81.f7) jkVar).J(str)) != null) {
                mVar = b7VarJ.CF;
            }
            if (mVar != null) {
                arrayList.add(mVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((c84.m) obj).F.length() > 0) {
                arrayList2.add(obj);
            }
        }
        List<c84.m> listDD = p52.b2.DD(arrayList2, new fs((byte) 4));
        ArrayList arrayList3 = new ArrayList(p52.b3.B5(listDD, 10));
        for (c84.m mVar2 : listDD) {
            arrayList3.add(new j81.l2(mVar2.B, mVar2.F, mVar2.D));
        }
        return arrayList3;
    }
}
