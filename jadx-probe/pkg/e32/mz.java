package e32;

import androidx.compose.ui.node.Owner;
import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class mz {
    public boolean B;
    public final Object C;
    public Object D;
    public Object F;
    public Object G;
    public Object H;

    public mz(k3 k3Var, c9 c9Var) {
        this.C = k3Var;
        this.D = c9Var;
        this.F = h9.j.BH(ms.CF);
        this.G = h9.j.BH(p52.bc_.CF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [i0.c] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [i0.c] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [j6.v] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [j6.v] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static void J(j6.v vVar, m2.g gVar) {
        if (!vVar.CF.K2) {
            m0.b.D("visitSubtreeIf called on an unattached node");
        }
        i0.c cVar = new i0.c(new j6.v[16], 0);
        j6.v vVar2 = vVar.CF;
        j6.v vVar3 = vVar2.CL;
        if (vVar3 == null) {
            m3.d.B(cVar, vVar2);
        } else {
            cVar.D(vVar3);
        }
        while (true) {
            int i = cVar.CH;
            if (i == 0) {
                return;
            }
            j6.v vVar4 = (j6.v) cVar.P(i - 1);
            j6.v vVar5 = vVar4;
            if ((vVar4.CJ & 32) != 0) {
                while (true) {
                    if (vVar5 != null && vVar5.K2) {
                        ?? R = vVar5;
                        ?? cVar2 = 0;
                        if ((vVar5.CH & 32) != 0) {
                            while (R != 0) {
                                if (R instanceof m2.d) {
                                    if (((m2.d) R).BM().Q(gVar)) {
                                        break;
                                    }
                                } else if ((R.CH & 32) != 0 && (R instanceof m3.l)) {
                                    j6.v vVar6 = ((m3.l) R).K4;
                                    int i24 = 0;
                                    cVar2 = cVar2;
                                    R = R;
                                    while (vVar6 != null) {
                                        if ((vVar6.CH & 32) != 0) {
                                            i24++;
                                            cVar2 = cVar2;
                                            if (i24 == 1) {
                                                R = vVar6;
                                            } else {
                                                if (cVar2 == 0) {
                                                    cVar2 = new i0.c(new j6.v[16], 0);
                                                }
                                                if (R != 0) {
                                                    cVar2.D(R);
                                                    R = 0;
                                                }
                                                cVar2.D(vVar6);
                                            }
                                        }
                                        vVar6 = vVar6.CL;
                                        cVar2 = cVar2;
                                        R = R;
                                    }
                                    if (i24 != 1) {
                                    }
                                }
                                R = m3.d.R(cVar2);
                            }
                        }
                        vVar5 = vVar5.CL;
                    }
                }
            }
            m3.d.B(cVar, vVar4);
        }
    }

    public Object B(mt mtVar) {
        Set setD;
        Object objP = mtVar.CH;
        p51.j.F(objP);
        boolean z = mtVar.CK;
        p51.b2 b2Var = p51.b2.B;
        if (!z) {
            setD = D();
            if (((ms) ((h9.cj) this.F).getValue()) == ms.CJ && !setD.isEmpty()) {
                mtVar.CG = setD;
                mtVar.CK = true;
                objP = P(setD, new mt(this, mtVar, (byte) 1));
                Object obj = p59.b.CF;
                if (objP == obj) {
                    return obj;
                }
            }
            return b2Var;
        }
        setD = mtVar.CG;
        Set set = (Set) objP;
        if (p70.q.H(D(), setD)) {
            ((h9.cj) this.G).setValue(set);
        }
        return b2Var;
    }

    public Object C(e38.h0 h0Var, j0 j0Var, d98.m1 m1Var) {
        Object objInvoke = m1Var.CG;
        p51.j.F(objInvoke);
        byte b = m1Var.CH;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            if (h0Var != null || (h0Var = (e38.h0) this.H) != null) {
                m1Var.CJ = h0Var;
                m1Var.CH = (byte) 1;
                objInvoke = j0Var.invoke(m1Var);
                if (objInvoke != bVar) {
                }
                return bVar;
            }
            return b2Var;
        }
        h0Var = (e38.h0) m1Var.CJ;
        if (b != 1) {
            return b2Var;
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            c9 c9Var = (c9) this.D;
            m1Var.CJ = null;
            m1Var.CH = (byte) 2;
            Object objL = ((e38.cm) c9Var.B).M.L(h0Var, m1Var);
            if (objL != bVar) {
                objL = b2Var;
            }
            if (objL != bVar) {
                objL = b2Var;
            }
            if (objL == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }

    public Set D() {
        return (Set) ((h9.cj) this.G).getValue();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    public Object F(List list, List list2, boolean z, mv mvVar) {
        int i;
        h9.cj cjVar = (h9.cj) this.F;
        p51.j.F(mvVar.CH);
        if (mvVar.CJ) {
            i = mvVar.CG;
        } else {
            boolean z8 = this.B;
            this.B = false;
            if (list.isEmpty()) {
                i = 0;
            } else {
                i = 1;
                if (!z && !z8) {
                    i = 0;
                }
            }
            if (i != 0) {
                c9 c9Var = (c9) this.D;
                mvVar.CG = i;
                mvVar.CJ = true;
                Object objP = ((e38.cm) c9Var.B).M.P(list, mvVar);
                p59.b bVar = p59.b.CF;
                Object obj = p51.b2.B;
                if (objP != bVar) {
                    objP = obj;
                }
                if (objP == bVar) {
                    obj = objP;
                }
                if (obj == bVar) {
                    return bVar;
                }
            } else if (list2 != null && ((ms) cjVar.getValue()) != ms.CJ) {
                ((h9.cj) this.G).setValue(p52.b2.DZ(list2));
                if (((ms) cjVar.getValue()) == ms.CF) {
                    N(ms.CG);
                }
            }
        }
        return Boolean.valueOf(i != 0);
    }

    public Object G(List list, List list2, boolean z, p58.f fVar) {
        return F(list, list2, z, new mv(this, fVar, (byte) 0));
    }

    public void H() {
        if (this.B) {
            return;
        }
        this.B = true;
        m4.b2 b2Var = (m4.b2) this.C;
        l20.bn bnVar = new l20.bn(this, (byte) 20);
        d0.bn bnVar2 = b2Var.LT;
        if (bnVar2.H(bnVar)) {
            return;
        }
        bnVar2.C(bnVar);
    }

    public Object K(String str, k26.s sVar, e38.h0 h0Var, mw mwVar) throws Throwable {
        mz mzVar;
        Object objBK = mwVar.CH;
        boolean z = mwVar.CK;
        ms msVar = ms.CJ;
        if (z) {
            mzVar = mwVar.CG;
            try {
                p51.j.F(objBK);
            } catch (Throwable th) {
                th = th;
                mzVar.N(msVar);
                throw th;
            }
        } else {
            p51.j.F(objBK);
            N(ms.CH);
            mzVar = this;
            try {
                c9 c9Var = (c9) this.D;
                e38.fv fvVar = new e38.fv(h0Var);
                mwVar.CG = this;
                mwVar.CK = true;
                objBK = c9Var.BK(str, sVar, fvVar, mwVar);
                p59.b bVar = p59.b.CF;
                if (objBK == bVar) {
                    return bVar;
                }
            } catch (Throwable th2) {
                th = th2;
                mzVar.N(msVar);
                throw th;
            }
        }
        if (((Number) objBK).intValue() > 0) {
            g21.k kVar = ((k3) this.C).B;
            k2.C.getClass();
            g21.p.C(kVar, k2.BC());
        }
        mzVar.N(msVar);
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0092 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:18:0x0052, B:27:0x0089, B:30:0x0092), top: B:49:0x0052 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b5 A[Catch: all -> 0x0039, PHI: r0 r3 r5 r7
      0x00b5: PHI (r0v11 int) = (r0v6 int), (r0v22 int) binds: [B:29:0x0090, B:32:0x00af] A[DONT_GENERATE, DONT_INLINE]
      0x00b5: PHI (r3v5 e32.mz) = (r3v2 e32.mz), (r3v6 e32.mz) binds: [B:29:0x0090, B:32:0x00af] A[DONT_GENERATE, DONT_INLINE]
      0x00b5: PHI (r5v3 java.util.Set) = (r5v1 java.util.Set), (r5v4 java.util.Set) binds: [B:29:0x0090, B:32:0x00af] A[DONT_GENERATE, DONT_INLINE]
      0x00b5: PHI (r7v3 int) = (r7v1 int), (r7v4 int) binds: [B:29:0x0090, B:32:0x00af] A[DONT_GENERATE, DONT_INLINE], TryCatch #3 {all -> 0x0039, blocks: (B:13:0x0035, B:32:0x00af, B:33:0x00b5, B:35:0x00b8, B:36:0x00ca, B:38:0x00d3), top: B:55:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8 A[Catch: all -> 0x0039, TryCatch #3 {all -> 0x0039, blocks: (B:13:0x0035, B:32:0x00af, B:33:0x00b5, B:35:0x00b8, B:36:0x00ca, B:38:0x00d3), top: B:55:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00d3 A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #3 {all -> 0x0039, blocks: (B:13:0x0035, B:32:0x00af, B:33:0x00b5, B:35:0x00b8, B:36:0x00ca, B:38:0x00d3), top: B:55:0x0035 }] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        if (r4 != r8) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ad, code lost:
    
        if (r4 != r8) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00eb, code lost:
    
        if (r4 == r8) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object L(java.lang.String r13, k26.s r14, e32.mx r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.mz.L(java.lang.String, k26.s, e32.mx):java.lang.Object");
    }

    public Object M(String str, k26.s sVar, mw mwVar) {
        Object obj = mwVar.CH;
        boolean z = mwVar.CK;
        ms msVar = ms.CJ;
        try {
            if (z) {
                this = mwVar.CG;
                p51.j.F(obj);
            } else {
                p51.j.F(obj);
                N(ms.CH);
                c9 c9Var = (c9) this.D;
                mwVar.CG = this;
                mwVar.CK = true;
                Object objBK = c9Var.BK(str, sVar, e38.ft.CH, mwVar);
                p59.b bVar = p59.b.CF;
                if (objBK == bVar) {
                    return bVar;
                }
            }
            this.N(msVar);
            return p51.b2.B;
        } catch (Throwable th) {
            this.N(msVar);
            throw th;
        }
    }

    public void N(ms msVar) {
        ((h9.cj) this.F).setValue(msVar);
    }

    public Serializable P(Set set, mt mtVar) {
        c9 c9Var = (c9) this.D;
        Object obj = mtVar.CH;
        p51.j.F(obj);
        if (mtVar.CK) {
            set = mtVar.CG;
        } else {
            if (c9Var.B1().containsAll(set)) {
                return p52.bc_.CF;
            }
            mtVar.CG = set;
            mtVar.CK = true;
            obj = (Serializable) ((e38.cm) c9Var.B).M.H(mtVar);
            p59.b bVar = p59.b.CF;
            if (obj == bVar) {
                return bVar;
            }
        }
        Set set2 = (Set) obj;
        if (set2 == null) {
            set2 = set;
        }
        Set setB1 = c9Var.B1();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj2 : set) {
            String str = (String) obj2;
            if (set2.contains(str) && !setB1.contains(str)) {
                linkedHashSet.add(obj2);
            }
        }
        return linkedHashSet;
    }

    public void Q(e38.h0 h0Var) {
        this.H = h0Var;
    }

    public mz(g21.r rVar, boolean z, p69.g gVar, p69.g gVar2, p69.j jVar, p69.j jVar2) {
        this.C = rVar;
        this.B = z;
        this.D = gVar;
        this.F = gVar2;
        this.G = jVar;
        this.H = jVar2;
    }

    public mz(c09.b6 b6Var, d38.gg ggVar, g62.c cVar, d98.hp hpVar) {
        this.C = b6Var;
        this.D = ggVar;
        this.F = cVar;
        this.G = hpVar;
    }

    public mz(Owner owner) {
        this.C = (m4.b2) owner;
    }
}
