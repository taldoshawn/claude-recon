package p93;

import d2.fn;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import m90.kb;

/* JADX INFO: loaded from: classes2.dex */
public class cl extends p94.b implements cb, f, p94.t {
    public final int CK;
    public final int CL;
    public final int CM;
    public Object[] CN;
    public long CP;
    public long JX;
    public int JZ;
    public int K0;

    public cl(int i, int i24, int i39) {
        this.CK = i;
        this.CL = i24;
        this.CM = i39;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static void R(cl clVar, q qVar, p58.f fVar) throws Throwable {
        ck ckVar;
        cm cmVar;
        p90.c7 c7Var;
        if (fVar instanceof ck) {
            ckVar = (ck) fVar;
            int i = ckVar.CM;
            if ((i & Integer.MIN_VALUE) != 0) {
                ckVar.CM = i - Integer.MIN_VALUE;
            } else {
                ckVar = new ck(clVar, fVar);
            }
        } else {
            ckVar = new ck(clVar, fVar);
        }
        Object obj = ckVar.CK;
        int i24 = ckVar.CM;
        p59.b bVar = p59.b.CF;
        if (i24 != 0) {
            if (i24 == 1) {
                cmVar = ckVar.CH;
                qVar = ckVar.CG;
                clVar = ckVar.CF;
                try {
                    p51.j.F(obj);
                    try {
                        c7Var = (p90.c7) ckVar.getContext().F0(p90.b5.CG);
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                if (i24 != 2 && i24 != 3) {
                    p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                    return;
                }
                c7Var = ckVar.CJ;
                cmVar = ckVar.CH;
                qVar = ckVar.CG;
                clVar = ckVar.CF;
                try {
                    p51.j.F(obj);
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            clVar.M(cmVar);
            throw th;
        }
        p51.j.F(obj);
        cmVar = (cm) clVar.J();
        try {
            if (qVar instanceof d4) {
                ckVar.CF = clVar;
                ckVar.CG = qVar;
                ckVar.CH = cmVar;
                ckVar.CM = 1;
                if (((d4) qVar).B(ckVar) == bVar) {
                    return;
                }
            }
            c7Var = (p90.c7) ckVar.getContext().F0(p90.b5.CG);
        } catch (Throwable th4) {
            th = th4;
        }
        while (true) {
            Object objB1 = clVar.B1(cmVar);
            if (objB1 == v.D) {
                ckVar.CF = clVar;
                ckVar.CG = qVar;
                ckVar.CH = cmVar;
                ckVar.CJ = c7Var;
                ckVar.CM = 2;
                if (clVar.P(cmVar, ckVar) == bVar) {
                    return;
                }
            } else {
                if (c7Var != null) {
                    p90.b9.B0(c7Var);
                }
                ckVar.CF = clVar;
                ckVar.CG = qVar;
                ckVar.CH = cmVar;
                ckVar.CJ = c7Var;
                ckVar.CM = 3;
                if (qVar.emit(objB1, ckVar) == bVar) {
                    return;
                }
            }
        }
    }

    @Override // p93.p
    public final Object B(q qVar, p58.f fVar) {
        R(this, qVar, fVar);
        return p59.b.CF;
    }

    public final long B0(cm cmVar) {
        long j = cmVar.B;
        if (j < W() + ((long) this.JZ) || (this.CL <= 0 && j <= W() && this.K0 != 0)) {
            return j;
        }
        return -1L;
    }

    public final Object B1(cm cmVar) {
        Object obj;
        p58.f[] fVarArrB3 = p94.c.B;
        synchronized (this) {
            try {
                long jB0 = B0(cmVar);
                if (jB0 < 0) {
                    obj = v.D;
                } else {
                    long j = cmVar.B;
                    Object[] objArr = this.CN;
                    objArr.getClass();
                    obj = objArr[((int) jB0) & (objArr.length - 1)];
                    if (obj instanceof cj) {
                        obj = ((cj) obj).CH;
                    }
                    cmVar.B = jB0 + 1;
                    fVarArrB3 = B3(j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (p58.f fVar : fVarArrB3) {
            if (fVar != null) {
                fVar.resumeWith(p51.b2.B);
            }
        }
        return obj;
    }

    public final void B2(long j, long j30, long j60, long j68) {
        long jMin = Math.min(j30, j);
        for (long jW = W(); jW < jMin; jW++) {
            Object[] objArr = this.CN;
            objArr.getClass();
            v.BJ(objArr, jW, null);
        }
        this.CP = j;
        this.JX = j30;
        this.JZ = (int) (j60 - jMin);
        this.K0 = (int) (j68 - j60);
    }

    public final p58.f[] B3(long j) {
        p94.d[] dVarArr;
        i13.cb cbVar = v.D;
        p58.f[] fVarArr = p94.c.B;
        if (j <= this.JX) {
            long jW = W();
            long j30 = ((long) this.JZ) + jW;
            int i = this.CL;
            if (i == 0 && this.K0 > 0) {
                j30++;
            }
            if (this.CG != 0 && (dVarArr = this.CF) != null) {
                for (p94.d dVar : dVarArr) {
                    if (dVar != null) {
                        long j60 = ((cm) dVar).B;
                        if (0 <= j60 && j60 < j30) {
                            j30 = j60;
                        }
                    }
                }
            }
            if (j30 > this.JX) {
                long jW2 = W() + ((long) this.JZ);
                int i24 = this.CG;
                int iMin = this.K0;
                if (i24 > 0) {
                    iMin = Math.min(iMin, i - ((int) (jW2 - j30)));
                }
                long j68 = ((long) this.K0) + jW2;
                if (iMin > 0) {
                    fVarArr = new p58.f[iMin];
                    Object[] objArr = this.CN;
                    objArr.getClass();
                    long j90 = jW2;
                    int i39 = 0;
                    while (j90 < j68) {
                        Object obj = objArr[((int) j90) & (objArr.length - 1)];
                        int i100 = i39;
                        if (obj != cbVar) {
                            obj.getClass();
                            cj cjVar = (cj) obj;
                            i100 = i39 + 1;
                            fVarArr[i39] = cjVar.CJ;
                            v.BJ(objArr, j90, cbVar);
                            v.BJ(objArr, jW2, cjVar.CH);
                            jW2++;
                            if (i100 >= iMin) {
                                break;
                            }
                        }
                        j90++;
                        i39 = i100;
                    }
                }
                long jMax = Math.max(this.CP, Math.max(jW, jW2 - ((long) this.CK)));
                if (i == 0 && jMax < j68) {
                    Object[] objArr2 = this.CN;
                    objArr2.getClass();
                    if (p70.q.H(objArr2[((int) jMax) & (objArr2.length - 1)], cbVar)) {
                        jW2++;
                        jMax++;
                    }
                }
                if (this.CG == 0) {
                    j30 = jW2;
                }
                B2(jMax, j30, jW2, j68);
                Q();
                return fVarArr.length == 0 ? fVarArr : V(fVarArr);
            }
        }
        return fVarArr;
    }

    @Override // p93.cb
    public final boolean C(Object obj) {
        boolean z;
        p58.f[] fVarArrV = p94.c.B;
        synchronized (this) {
            boolean Z = Z(obj);
            z = false;
            if (Z) {
                fVarArrV = V(fVarArrV);
                z = true;
            }
        }
        for (p58.f fVar : fVarArrV) {
            if (fVar != null) {
                fVar.resumeWith(p51.b2.B);
            }
        }
        return z;
    }

    @Override // p94.t
    public final p D(p58.k kVar, int i, int i24) {
        return v.BC(this, kVar, i, i24);
    }

    @Override // p93.ch
    public final List F() {
        synchronized (this) {
            int iW = (int) ((W() + ((long) this.JZ)) - this.CP);
            if (iW == 0) {
                return p52.b9.CF;
            }
            ArrayList arrayList = new ArrayList(iW);
            Object[] objArr = this.CN;
            objArr.getClass();
            for (int i = 0; i < iW; i++) {
                arrayList.add(objArr[((int) (this.CP + ((long) i))) & (objArr.length - 1)]);
            }
            return arrayList;
        }
    }

    @Override // p93.cb
    public final void G() throws Throwable {
        synchronized (this) {
            try {
                try {
                    B2(W() + ((long) this.JZ), this.JX, W() + ((long) this.JZ), W() + ((long) this.JZ) + ((long) this.K0));
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // p94.b
    public final p94.d K() {
        cm cmVar = new cm();
        cmVar.B = -1L;
        return cmVar;
    }

    @Override // p94.b
    public final p94.d[] L() {
        return new cm[2];
    }

    public final Object P(cm cmVar, p58.f fVar) {
        p90.s sVar = new p90.s(1, kb.Z(fVar));
        sVar.B0();
        synchronized (this) {
            try {
                if (B0(cmVar) < 0) {
                    cmVar.C = sVar;
                } else {
                    sVar.resumeWith(p51.b2.B);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objV = sVar.V();
        return objV == p59.b.CF ? objV : p51.b2.B;
    }

    public final void Q() {
        if (this.CL != 0 || this.K0 > 1) {
            Object[] objArr = this.CN;
            objArr.getClass();
            while (this.K0 > 0) {
                long jW = W();
                int i = this.JZ;
                int i24 = this.K0;
                if (objArr[((int) ((jW + ((long) (i + i24))) - 1)) & (objArr.length - 1)] != v.D) {
                    return;
                }
                this.K0 = i24 - 1;
                v.BJ(objArr, W() + ((long) (this.JZ + this.K0)), null);
            }
        }
    }

    public final void S() {
        p94.d[] dVarArr;
        Object[] objArr = this.CN;
        objArr.getClass();
        v.BJ(objArr, W(), null);
        this.JZ--;
        long jW = W() + 1;
        if (this.CP < jW) {
            this.CP = jW;
        }
        if (this.JX < jW) {
            if (this.CG != 0 && (dVarArr = this.CF) != null) {
                for (p94.d dVar : dVarArr) {
                    if (dVar != null) {
                        cm cmVar = (cm) dVar;
                        long j = cmVar.B;
                        if (0 <= j && j < jW) {
                            cmVar.B = jW;
                        }
                    }
                }
            }
            this.JX = jW;
        }
    }

    public final void T(Object obj) {
        int i = this.JZ + this.K0;
        Object[] objArrX = this.CN;
        if (objArrX == null) {
            objArrX = X(null, 0, 2);
        } else if (i >= objArrX.length) {
            objArrX = X(objArrX, i, objArrX.length * 2);
        }
        v.BJ(objArrX, W() + ((long) i), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r11v0, types: [p58.f[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    public final p58.f[] V(p58.f[] fVarArr) {
        p94.d[] dVarArr;
        cm cmVar;
        p90.s sVar;
        int length = fVarArr.length;
        if (this.CG != 0 && (dVarArr = this.CF) != null) {
            int length2 = dVarArr.length;
            int i = 0;
            fVarArr = fVarArr;
            while (i < length2) {
                p94.d dVar = dVarArr[i];
                if (dVar != null && (sVar = (cmVar = (cm) dVar).C) != null && B0(cmVar) >= 0) {
                    int length3 = fVarArr.length;
                    fVarArr = fVarArr;
                    if (length >= length3) {
                        fVarArr = Arrays.copyOf((Object[]) fVarArr, Math.max(2, fVarArr.length * 2));
                    }
                    ((p58.f[]) fVarArr)[length] = sVar;
                    cmVar.C = null;
                    length++;
                }
                i++;
                fVarArr = fVarArr;
            }
        }
        return (p58.f[]) fVarArr;
    }

    public final long W() {
        return Math.min(this.JX, this.CP);
    }

    public final Object[] X(Object[] objArr, int i, int i24) {
        if (i24 <= 0) {
            p99.d.Q("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i24];
        this.CN = objArr2;
        if (objArr != null) {
            long jW = W();
            for (int i39 = 0; i39 < i; i39++) {
                long j = ((long) i39) + jW;
                v.BJ(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    public final boolean Z(Object obj) {
        int i;
        long jW;
        long j;
        int i24 = this.CG;
        int i39 = this.CK;
        if (i24 != 0) {
            int i100 = this.JZ;
            int i101 = this.CL;
            if (i100 < i101 || this.JX > this.CP) {
                T(obj);
                i = this.JZ + 1;
                this.JZ = i;
                if (i > i101) {
                    S();
                }
                jW = W() + ((long) this.JZ);
                j = this.CP;
                if (((int) (jW - j)) > i39) {
                    B2(1 + j, this.JX, W() + ((long) this.JZ), W() + ((long) this.JZ) + ((long) this.K0));
                }
            } else {
                int iX = fn.X(this.CM);
                if (iX == 0) {
                    return false;
                }
                if (iX == 1) {
                    T(obj);
                    i = this.JZ + 1;
                    this.JZ = i;
                    if (i > i101) {
                        S();
                    }
                    jW = W() + ((long) this.JZ);
                    j = this.CP;
                    if (((int) (jW - j)) > i39) {
                        B2(1 + j, this.JX, W() + ((long) this.JZ), W() + ((long) this.JZ) + ((long) this.K0));
                    }
                } else if (iX != 2) {
                    o80.k.X();
                    return false;
                }
            }
        } else if (i39 != 0) {
            T(obj);
            int i102 = this.JZ + 1;
            this.JZ = i102;
            if (i102 > i39) {
                S();
            }
            this.JX = W() + ((long) this.JZ);
            return true;
        }
        return true;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        cj cjVar;
        if (C(obj)) {
            return p51.b2.B;
        }
        byte b = 1;
        p90.s sVar = new p90.s(1, kb.Z(fVar));
        sVar.B0();
        p58.f[] fVarArrV = p94.c.B;
        synchronized (this) {
            try {
                if (Z(obj)) {
                    try {
                        sVar.resumeWith(p51.b2.B);
                        fVarArrV = V(fVarArrV);
                        cjVar = null;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } else {
                    try {
                        try {
                            cjVar = new cj(this, W() + ((long) (this.JZ + this.K0)), obj, sVar);
                            T(cjVar);
                            this.K0++;
                            if (this.CL == 0) {
                                fVarArrV = V(fVarArrV);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
                if (cjVar != null) {
                    p90.b9.B8(sVar, new p90.n(cjVar, b));
                }
                for (p58.f fVar2 : fVarArrV) {
                    if (fVar2 != null) {
                        fVar2.resumeWith(p51.b2.B);
                    }
                }
                Object objV = sVar.V();
                p59.b bVar = p59.b.CF;
                if (objV != bVar) {
                    objV = p51.b2.B;
                }
                return objV == bVar ? objV : p51.b2.B;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }
}
