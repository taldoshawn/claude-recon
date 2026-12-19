package p93;

import d98.fq;
import dalvik.annotation.optimization.NeverInline;
import f34.dq;
import f34.rq;
import java.io.Serializable;
import java.util.concurrent.CancellationException;
import k73.fw;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class v {
    public static final n4.b9 B = new n4.b9(22);
    public static final p90.b3 C = new p90.b3(1);
    public static final i13.cb D;
    public static final i13.cb F;
    public static final i13.cb G;

    static {
        byte b = 28;
        D = new i13.cb("NO_VALUE", b);
        F = new i13.cb("NONE", b);
        G = new i13.cb("PENDING", b);
    }

    public static final cl B(int i, int i24, int i39) {
        if (i < 0) {
            p99.d.B5(z7.d.R("replay cannot be negative, but was ", i));
            return null;
        }
        if (i24 < 0) {
            p99.d.B5(z7.d.R("extraBufferCapacity cannot be negative, but was ", i24));
            return null;
        }
        if (i <= 0 && i24 <= 0 && i39 != 1) {
            p99.d.B5("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ".concat(j7.b.B7(i39)));
            return null;
        }
        int i100 = i24 + i;
        if (i100 < 0) {
            i100 = Integer.MAX_VALUE;
        }
        return new cl(i, i100, i39);
    }

    @NeverInline
    public static final p B0(p pVar) {
        return pVar instanceof cz ? pVar : B1(pVar, B, C);
    }

    public static final m B1(p pVar, p69.g gVar, p69.j jVar) {
        if (pVar instanceof m) {
            m mVar = (m) pVar;
            if (mVar.CG == gVar && mVar.CH == jVar) {
                return mVar;
            }
        }
        return new m(pVar, gVar, jVar);
    }

    @NeverInline
    public static final k58.bd B2(p pVar, int i) {
        if (i >= 0) {
            return new k58.bd(pVar, i, (byte) 1);
        }
        p99.d.B5(z7.d.R("Drop count should be non-negative, but had ", i));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void B3(q qVar, Object obj, Object obj2, p58.f fVar) {
        bf bfVar;
        if (fVar instanceof bf) {
            bfVar = (bf) fVar;
            int i = bfVar.CH;
            if ((i & Integer.MIN_VALUE) != 0) {
                bfVar.CH = i - Integer.MIN_VALUE;
            } else {
                bfVar = new bf(fVar);
            }
        } else {
            bfVar = new bf(fVar);
        }
        Object obj3 = bfVar.CG;
        int i24 = bfVar.CH;
        if (i24 == 0) {
            p51.j.F(obj3);
            bfVar.CF = obj2;
            bfVar.CH = 1;
            if (qVar.emit(obj, bfVar) == p59.b.CF) {
                return;
            }
        } else if (i24 != 1) {
            p99.d.Q("call to 'resume' before 'invoke' with coroutine");
            return;
        } else {
            obj2 = bfVar.CF;
            p51.j.F(obj3);
        }
        throw new AbortFlowException(obj2);
    }

    public static final Object B4(q qVar, p pVar, p58.f fVar) throws Throwable {
        if (qVar instanceof d7) {
            throw ((d7) qVar).CF;
        }
        Object objB = pVar.B(qVar, fVar);
        return objB == p59.b.CF ? objB : p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0052 A[Catch: all -> 0x0033, PHI: r4 r9 r10 r11
      0x0052: PHI (r4v3 p92.q) = (r4v7 p92.q), (r4v8 p92.q), (r4v9 p92.q) binds: [B:24:0x004e, B:30:0x0080, B:13:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r9v3 p93.q) = (r9v0 p93.q), (r9v2 p93.q), (r9v5 p93.q) binds: [B:24:0x004e, B:30:0x0080, B:13:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r10v3 p92.p) = (r10v0 p92.p), (r10v2 p92.p), (r10v5 p92.p) binds: [B:24:0x004e, B:30:0x0080, B:13:0x002f] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r11v3 boolean) = (r11v0 boolean), (r11v2 boolean), (r11v5 boolean) binds: [B:24:0x004e, B:30:0x0080, B:13:0x002f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:25:0x0052, B:27:0x0064, B:29:0x006c, B:20:0x0043, B:24:0x004e), top: B:43:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[Catch: all -> 0x0033, PHI: r4 r5 r9 r10 r11
      0x0064: PHI (r4v1 p92.q) = (r4v10 p92.q), (r4v11 p92.q) binds: [B:26:0x0062, B:20:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x0064: PHI (r5v1 java.lang.Object) = (r5v4 java.lang.Object), (r5v0 java.lang.Object) binds: [B:26:0x0062, B:20:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x0064: PHI (r9v2 p93.q) = (r9v3 p93.q), (r9v4 p93.q) binds: [B:26:0x0062, B:20:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x0064: PHI (r10v2 p92.p) = (r10v3 p92.p), (r10v4 p92.p) binds: [B:26:0x0062, B:20:0x0043] A[DONT_GENERATE, DONT_INLINE]
      0x0064: PHI (r11v2 boolean) = (r11v3 boolean), (r11v4 boolean) binds: [B:26:0x0062, B:20:0x0043] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:25:0x0052, B:27:0x0064, B:29:0x006c, B:20:0x0043, B:24:0x004e), top: B:43:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x006c A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:13:0x002f, B:25:0x0052, B:27:0x0064, B:29:0x006c, B:20:0x0043, B:24:0x004e), top: B:43:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0080 -> B:25:0x0052). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public static final java.lang.Object B5(p93.q r9, p92.p r10, boolean r11, p58.f r12) throws java.lang.Throwable {
        /*
            boolean r0 = r12 instanceof p93.t
            if (r0 == 0) goto L13
            r3 = r12
            p93.t r3 = (p93.t) r3
            int r0 = r3.CL
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r0 & r2
            if (r1 == 0) goto L13
            int r0 = r0 - r2
            r3.CL = r0
            goto L18
        L13:
            p93.t r3 = new p93.t
            r3.<init>(r12)
        L18:
            java.lang.Object r5 = r3.CK
            int r0 = r3.CL
            p59.b r12 = p59.b.CF
            r6 = 0
            r7 = 1
            r8 = 2
            if (r0 == 0) goto L47
            if (r0 == r7) goto L3b
            if (r0 != r8) goto L35
            boolean r11 = r3.CJ
            p92.q r4 = r3.CH
            p92.p r10 = r3.CG
            p93.q r9 = r3.CF
            p51.j.F(r5)     // Catch: java.lang.Throwable -> L33
            goto L52
        L33:
            r0 = move-exception
            goto L8b
        L35:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p99.d.Q(r0)
            return r6
        L3b:
            boolean r11 = r3.CJ
            p92.q r4 = r3.CH
            p92.p r10 = r3.CG
            p93.q r9 = r3.CF
            p51.j.F(r5)     // Catch: java.lang.Throwable -> L33
            goto L64
        L47:
            p51.j.F(r5)
            boolean r0 = r9 instanceof p93.d7
            if (r0 != 0) goto L93
            p92.q r4 = r10.iterator()     // Catch: java.lang.Throwable -> L33
        L52:
            r3.CF = r9     // Catch: java.lang.Throwable -> L33
            r3.CG = r10     // Catch: java.lang.Throwable -> L33
            r3.CH = r4     // Catch: java.lang.Throwable -> L33
            r3.CJ = r11     // Catch: java.lang.Throwable -> L33
            r3.CL = r7     // Catch: java.lang.Throwable -> L33
            p92.b r4 = (p92.b) r4     // Catch: java.lang.Throwable -> L33
            java.lang.Object r5 = r4.B(r3)     // Catch: java.lang.Throwable -> L33
            if (r5 == r12) goto L82
        L64:
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Throwable -> L33
            boolean r0 = r5.booleanValue()     // Catch: java.lang.Throwable -> L33
            if (r0 == 0) goto L83
            p92.b r4 = (p92.b) r4     // Catch: java.lang.Throwable -> L33
            java.lang.Object r5 = r4.D()     // Catch: java.lang.Throwable -> L33
            r3.CF = r9     // Catch: java.lang.Throwable -> L33
            r3.CG = r10     // Catch: java.lang.Throwable -> L33
            r3.CH = r4     // Catch: java.lang.Throwable -> L33
            r3.CJ = r11     // Catch: java.lang.Throwable -> L33
            r3.CL = r8     // Catch: java.lang.Throwable -> L33
            java.lang.Object r0 = r9.emit(r5, r3)     // Catch: java.lang.Throwable -> L33
            if (r0 != r12) goto L52
        L82:
            return r12
        L83:
            if (r11 == 0) goto L88
            r10.J(r6)
        L88:
            p51.b2 r0 = p51.b2.B
            return r0
        L8b:
            throw r0     // Catch: java.lang.Throwable -> L8c
        L8c:
            r1 = move-exception
            if (r11 == 0) goto L92
            m90.kb.G(r0, r10)
        L92:
            throw r1
        L93:
            p93.d7 r9 = (p93.d7) r9
            java.lang.Throwable r0 = r9.CF
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p93.v.B5(p93.q, p92.p, boolean, p58.f):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object B6(p pVar, p58.f fVar) {
        bv bvVar;
        p70.b7 b7VarT;
        bs bsVar;
        i13.cb cbVar = p94.c.C;
        if (fVar instanceof bv) {
            bvVar = (bv) fVar;
            int i = bvVar.CJ;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvVar.CJ = i - Integer.MIN_VALUE;
            } else {
                bvVar = new bv(fVar);
            }
        } else {
            bvVar = new bv(fVar);
        }
        Object obj = bvVar.CH;
        int i24 = bvVar.CJ;
        byte b = 0;
        if (i24 == 0) {
            b7VarT = fq.T(obj);
            b7VarT.CF = cbVar;
            bsVar = new bs(b7VarT, b);
            try {
                bvVar.CF = b7VarT;
                bvVar.CG = bsVar;
                bvVar.CJ = 1;
                Object objB = pVar.B(bsVar, bvVar);
                Object obj2 = p59.b.CF;
                if (objB == obj2) {
                    return obj2;
                }
            } catch (AbortFlowException e) {
                e = e;
                if (e.CF == bsVar) {
                    throw e;
                }
                p90.b9.X(bvVar.getContext());
            }
        } else {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bsVar = bvVar.CG;
            b7VarT = bvVar.CF;
            try {
                p51.j.F(obj);
            } catch (AbortFlowException e14) {
                e = e14;
                if (e.CF == bsVar) {
                    throw e;
                }
                p90.b9.X(bvVar.getContext());
            }
        }
        Object obj3 = b7VarT.CF;
        if (obj3 != cbVar) {
            return obj3;
        }
        o80.k.B0("Expected at least one element");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object B7(p pVar, p69.j jVar, p58.f fVar) {
        bw bwVar;
        p70.b7 b7VarT;
        dq dqVar;
        i13.cb cbVar = p94.c.C;
        if (fVar instanceof bw) {
            bwVar = (bw) fVar;
            int i = bwVar.CJ;
            if ((i & Integer.MIN_VALUE) != 0) {
                bwVar.CJ = i - Integer.MIN_VALUE;
            } else {
                bwVar = new bw(fVar);
            }
        } else {
            bwVar = new bw(fVar);
        }
        Object obj = bwVar.CH;
        int i24 = bwVar.CJ;
        if (i24 == 0) {
            b7VarT = fq.T(obj);
            b7VarT.CF = cbVar;
            dqVar = new dq((Object) jVar, (Object) b7VarT, (byte) 24);
            try {
                bwVar.CF = b7VarT;
                bwVar.CG = dqVar;
                bwVar.CJ = 1;
                Object objB = pVar.B(dqVar, bwVar);
                Object obj2 = p59.b.CF;
                if (objB == obj2) {
                    return obj2;
                }
            } catch (AbortFlowException e) {
                e = e;
                if (e.CF == dqVar) {
                    throw e;
                }
                p90.b9.X(bwVar.getContext());
            }
        } else {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            dqVar = bwVar.CG;
            b7VarT = bwVar.CF;
            try {
                p51.j.F(obj);
            } catch (AbortFlowException e14) {
                e = e14;
                if (e.CF == dqVar) {
                    throw e;
                }
                p90.b9.X(bwVar.getContext());
            }
        }
        Object obj3 = b7VarT.CF;
        if (obj3 != cbVar) {
            return obj3;
        }
        o80.k.B0("Expected at least one element matching the predicate");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object B8(p pVar, p58.f fVar) {
        bz bzVar;
        p70.b7 b7VarT;
        bs bsVar;
        if (fVar instanceof bz) {
            bzVar = (bz) fVar;
            int i = bzVar.CJ;
            if ((i & Integer.MIN_VALUE) != 0) {
                bzVar.CJ = i - Integer.MIN_VALUE;
            } else {
                bzVar = new bz(fVar);
            }
        } else {
            bzVar = new bz(fVar);
        }
        Object obj = bzVar.CH;
        int i24 = bzVar.CJ;
        byte b = 1;
        if (i24 == 0) {
            b7VarT = fq.T(obj);
            bsVar = new bs(b7VarT, b);
            try {
                bzVar.CF = b7VarT;
                bzVar.CG = bsVar;
                bzVar.CJ = 1;
                Object objB = pVar.B(bsVar, bzVar);
                Object obj2 = p59.b.CF;
                if (objB == obj2) {
                    return obj2;
                }
            } catch (AbortFlowException e) {
                e = e;
                if (e.CF == bsVar) {
                    throw e;
                }
                p90.b9.X(bzVar.getContext());
            }
        } else {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bsVar = bzVar.CG;
            b7VarT = bzVar.CF;
            try {
                p51.j.F(obj);
            } catch (AbortFlowException e14) {
                e = e14;
                if (e.CF == bsVar) {
                    throw e;
                }
                p90.b9.X(bzVar.getContext());
            }
        }
        return b7VarT.CF;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object B9(p pVar, p69.j jVar, p58.f fVar) {
        c0 c0Var;
        p70.b7 b7VarT;
        fw fwVar;
        if (fVar instanceof c0) {
            c0Var = (c0) fVar;
            int i = c0Var.CJ;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0Var.CJ = i - Integer.MIN_VALUE;
            } else {
                c0Var = new c0(fVar);
            }
        } else {
            c0Var = new c0(fVar);
        }
        Object obj = c0Var.CH;
        int i24 = c0Var.CJ;
        if (i24 == 0) {
            b7VarT = fq.T(obj);
            fwVar = new fw((Object) jVar, (Object) b7VarT, (byte) 21);
            try {
                c0Var.CF = b7VarT;
                c0Var.CG = fwVar;
                c0Var.CJ = 1;
                Object objB = pVar.B(fwVar, c0Var);
                Object obj2 = p59.b.CF;
                if (objB == obj2) {
                    return obj2;
                }
            } catch (AbortFlowException e) {
                e = e;
                if (e.CF == fwVar) {
                    throw e;
                }
                p90.b9.X(c0Var.getContext());
            }
        } else {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fwVar = c0Var.CG;
            b7VarT = c0Var.CF;
            try {
                p51.j.F(obj);
            } catch (AbortFlowException e14) {
                e = e14;
                if (e.CF == fwVar) {
                    throw e;
                }
                p90.b9.X(c0Var.getContext());
            }
        }
        return b7VarT.CF;
    }

    public static final p BB(p pVar, p58.k kVar) {
        if (kVar.F0(p90.b5.CG) != null) {
            p99.d.B6(kVar, "Flow context cannot contain job in it. Had ");
            return null;
        }
        if (kVar.equals(p58.l.CF)) {
            return pVar;
        }
        return pVar instanceof p94.t ? p94.t.H((p94.t) pVar, kVar, 0, 0, 6) : new p94.j(pVar, kVar, 0, 0, 12);
    }

    public static final p BC(ch chVar, p58.k kVar, int i, int i24) {
        return ((i == 0 || i == -3) && i24 == 1) ? chVar : new p94.j(i, i24, kVar, chVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object BD(q qVar, p69.k kVar, Throwable th, p58.f fVar) {
        b1 b1Var;
        if (fVar instanceof b1) {
            b1Var = (b1) fVar;
            int i = b1Var.CH;
            if ((i & Integer.MIN_VALUE) != 0) {
                b1Var.CH = i - Integer.MIN_VALUE;
            } else {
                b1Var = new b1(fVar);
            }
        } else {
            b1Var = new b1(fVar);
        }
        Object obj = b1Var.CG;
        int i24 = b1Var.CH;
        try {
            if (i24 == 0) {
                p51.j.F(obj);
                b1Var.CF = th;
                b1Var.CH = 1;
                Object objInvoke = kVar.invoke(qVar, th, b1Var);
                Object obj2 = p59.b.CF;
                if (objInvoke == obj2) {
                    return obj2;
                }
            } else {
                if (i24 != 1) {
                    p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = b1Var.CF;
                p51.j.F(obj);
            }
            return p51.b2.B;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                l58.b.C(th2, th);
            }
            throw th2;
        }
    }

    @NeverInline
    public static final p90.cx BF(p pVar, p90.b8 b8Var) {
        return p90.b9.BF(b8Var, null, 0, new b70.j(pVar, null, (byte) 10), 3);
    }

    public static final b5 BG(p pVar, p69.j jVar) {
        return new b5(pVar, jVar, (byte) 3);
    }

    public static final j BH(p92.p pVar) {
        return new j(pVar, false);
    }

    public static final void BJ(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object BK(p pVar, p90.b8 b8Var, p58.f fVar) {
        c2 c2Var;
        if (fVar instanceof c2) {
            c2Var = (c2) fVar;
            int i = c2Var.CG;
            if ((i & Integer.MIN_VALUE) != 0) {
                c2Var.CG = i - Integer.MIN_VALUE;
            } else {
                c2Var = new c2(fVar);
            }
        } else {
            c2Var = new c2(fVar);
        }
        Object objV = c2Var.CF;
        int i24 = c2Var.CG;
        if (i24 == 0) {
            p51.j.F(objV);
            cp cpVarS = S(pVar, 1);
            p90.b0 b0Var = new p90.b0((p90.c7) b8Var.CG().F0(p90.b5.CG));
            p90.b9.BF(b8Var, cpVarS.F, 0, new g4.h(cpVarS.B, b0Var, null), 2);
            c2Var.CG = 1;
            objV = b0Var.V(c2Var);
            p59.b bVar = p59.b.CF;
            if (objV == bVar) {
                return bVar;
            }
        } else {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            p51.j.F(objV);
        }
        Object obj = ((p51.m) objV).CF;
        p51.j.F(obj);
        return obj;
    }

    public static final cf BL(p pVar, p90.b8 b8Var, cr crVar, Object obj) {
        cp cpVarS = S(pVar, 1);
        d1 d1VarD = D(obj);
        return new cf(d1VarD, p90.b9.BD(b8Var, cpVarS.F, crVar.equals(cq.B) ? 1 : 4, new b70.bq(crVar, cpVarS.B, d1VarD, obj, null)));
    }

    public static final bh BM(p pVar, int i) {
        if (i > 0) {
            return new bh(pVar, i);
        }
        p99.d.B5(e8.l.P(i, "Requested element count ", " should be positive"));
        return null;
    }

    public static final cg BN(p pVar, p69.k kVar) {
        return new cg(new g4.h(pVar, kVar, null, (byte) 4));
    }

    @NeverInline
    public static /* synthetic */ cl C(int i, int i24, int i39, int i100) {
        if ((i100 & 1) != 0) {
            i = 0;
        }
        if ((i100 & 2) != 0) {
            i24 = 0;
        }
        if ((i100 & 4) != 0) {
            i39 = 1;
        }
        return B(i, i24, i39);
    }

    @NeverInline
    public static final d1 D(Object obj) {
        if (obj == null) {
            obj = p94.c.C;
        }
        return new d1(obj);
    }

    public static final cd F(cb cbVar) {
        return new cd(cbVar, null);
    }

    public static final cf G(cc ccVar) {
        return new cf(ccVar, null);
    }

    public static p H(p pVar, int i) {
        if (i < 0 && i != -2 && i != -1) {
            p99.d.B5(z7.d.R("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ", i));
            return null;
        }
        int i24 = 1;
        if (i == -1) {
            i24 = 2;
            i = 0;
        }
        return pVar instanceof p94.t ? p94.t.H((p94.t) pVar, null, i, i24, 1) : new p94.j(pVar, null, i, i24, 2);
    }

    public static final d J(p69.j jVar) {
        return new d(jVar, p58.l.CF, -2, 1);
    }

    public static final f K(p pVar) {
        return pVar instanceof f ? (f) pVar : new h(pVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Serializable L(p pVar, q qVar, p58.f fVar) throws Throwable {
        b7 b7Var;
        p70.b7 b7VarT;
        p90.c7 c7Var;
        CancellationException cancellationExceptionBG;
        if (fVar instanceof b7) {
            b7Var = (b7) fVar;
            int i = b7Var.CH;
            if ((i & Integer.MIN_VALUE) != 0) {
                b7Var.CH = i - Integer.MIN_VALUE;
            } else {
                b7Var = new b7(fVar);
            }
        } else {
            b7Var = new b7(fVar);
        }
        Object obj = b7Var.CG;
        int i24 = b7Var.CH;
        if (i24 == 0) {
            b7VarT = fq.T(obj);
            try {
                q dqVar = new dq((Object) qVar, (Object) b7VarT, (byte) 22);
                b7Var.CF = b7VarT;
                b7Var.CH = 1;
                Object objB = pVar.B(dqVar, b7Var);
                p59.b bVar = p59.b.CF;
                if (objB == bVar) {
                    return bVar;
                }
                return null;
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b7VarT = b7Var.CF;
            try {
                p51.j.F(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) b7VarT.CF;
        if ((th3 != null && th3.equals(th)) || ((c7Var = (p90.c7) b7Var.getContext().F0(p90.b5.CG)) != null && c7Var.isCancelled() && (cancellationExceptionBG = c7Var.BG()) != null && cancellationExceptionBG.equals(th))) {
            throw th;
        }
        if (th3 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            l58.b.C(th3, th);
            throw th3;
        }
        l58.b.C(th, th3);
        throw th;
    }

    public static final k M(p69.j jVar) {
        return new k(jVar, p58.l.CF, -2, 1, (byte) 0);
    }

    public static final Object N(p pVar, p58.f fVar) {
        Object objB = pVar.B(p94.w.CF, fVar);
        return objB == p59.b.CF ? objB : p51.b2.B;
    }

    @NeverInline
    public static final Object P(p pVar, p69.j jVar, p58.f fVar) {
        Object objN = N(H(br.B(pVar, jVar), 0), fVar);
        return objN == p59.b.CF ? objN : p51.b2.B;
    }

    public static final d54.d1 Q(p pVar, p pVar2, p pVar3, p69.l lVar) {
        return new d54.d1(new p[]{pVar, pVar2, pVar3}, lVar, (byte) 22);
    }

    public static final d54.d1 R(p pVar, p pVar2, p pVar3, p pVar4, p69.m mVar) {
        return new d54.d1(new p[]{pVar, pVar2, pVar3, pVar4}, mVar, (byte) 23);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d  */
    public static final cp S(p pVar, int i) {
        p92.p.JR.getClass();
        int i24 = p92.n.C;
        if (i >= i24) {
            i24 = i;
        }
        int i39 = i24 - i;
        if (pVar instanceof p94.f) {
            p94.f fVar = (p94.f) pVar;
            int i100 = fVar.CH;
            p pVarM = fVar.M();
            if (pVarM != null) {
                int i101 = fVar.CG;
                if (i101 == -3 || i101 == -2 || i101 == 0) {
                    if (i100 != 1) {
                        i101 = 1;
                        if (i != 0) {
                            i101 = 0;
                        }
                    } else if (i101 != 0) {
                        i101 = i39;
                    } else {
                        i101 = 0;
                    }
                }
                return new cp(i101, i100, fVar.CF, pVarM);
            }
        }
        return new cp(i39, 1, p58.l.CF, pVar);
    }

    public static final j T(p92.p pVar) {
        return new j(pVar, true);
    }

    public static final p V(p pVar, long j) {
        if (j >= 0) {
            return j == 0 ? pVar : X(pVar, new rq(j, (byte) 3));
        }
        p99.d.B3("Debounce timeout should not be negative");
        return null;
    }

    public static final p W(p pVar, long j) {
        return V(pVar, p90.b9.BT(j));
    }

    public static final c13.p X(p pVar, p69.g gVar) {
        return new c13.p(new b0(gVar, pVar, null));
    }

    @NeverInline
    public static final m Z(p pVar, p69.j jVar) {
        p70.bb.F(jVar, 2);
        return B1(pVar, B, jVar);
    }
}
