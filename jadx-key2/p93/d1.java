package p93;

import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class d1 extends p94.b implements cc, f, p94.t {
    public static final /* synthetic */ long CL = b0.b.B.objectFieldOffset(d1.class.getDeclaredField("_state$volatile"));
    public int CK;
    private volatile /* synthetic */ Object _state$volatile;

    public d1(Object obj) {
        this._state$volatile = obj;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00dd A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:16:0x0032, B:34:0x007c, B:36:0x0086, B:38:0x008b, B:45:0x00ab, B:47:0x00ba, B:48:0x00d7, B:50:0x00dd, B:52:0x00e3, B:53:0x00e6, B:40:0x0091, B:43:0x0097, B:23:0x0047, B:26:0x004f, B:33:0x006f, B:29:0x005c, B:31:0x0060), top: B:60:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:? A[LOOP:0: B:48:0x00d7->B:65:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, p93.d1, p94.b] */
    /* JADX WARN: Type inference failed for: r15v0, types: [p58.f] */
    /* JADX WARN: Type inference failed for: r15v1, types: [p94.d] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5, types: [p93.d2] */
    /* JADX WARN: Type inference failed for: r15v6, types: [p93.d2] */
    /* JADX WARN: Type inference failed for: r15v9, types: [p93.d2] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00b8 -> B:34:0x007c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // p93.p
    public final java.lang.Object B(p93.q r14, p58.f r15) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p93.d1.B(p93.q, p58.f):java.lang.Object");
    }

    @Override // p93.cb
    public final boolean C(Object obj) {
        Q(obj);
        return true;
    }

    @Override // p94.t
    public final p D(p58.k kVar, int i, int i24) {
        return (((i < 0 || i >= 2) && i != -2) || i24 != 2) ? v.BC(this, kVar, i, i24) : this;
    }

    @Override // p93.ch
    public final List F() {
        return p52.v.S(getValue());
    }

    @Override // p93.cb
    public final void G() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @NeverInline
    public final boolean P(Object obj, Object obj2) {
        i13.cb cbVar = p94.c.C;
        if (obj == null) {
            obj = cbVar;
        }
        if (obj2 == null) {
            obj2 = cbVar;
        }
        return R(obj, obj2);
    }

    public final void Q(Object obj) {
        if (obj == null) {
            obj = p94.c.C;
        }
        R(null, obj);
    }

    public final boolean R(Object obj, Object obj2) {
        int i;
        i13.cb cbVar;
        synchronized (this) {
            Unsafe unsafe = b0.b.B;
            long j = CL;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !p70.q.H(objectVolatile, obj)) {
                return false;
            }
            if (p70.q.H(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i24 = this.CK;
            if ((i24 & 1) != 0) {
                this.CK = i24 + 2;
                return true;
            }
            int i39 = i24 + 1;
            this.CK = i39;
            p94.d[] dVarArr = this.CF;
            while (true) {
                d2[] d2VarArr = (d2[]) dVarArr;
                if (d2VarArr != null) {
                    for (d2 d2Var : d2VarArr) {
                        if (d2Var != null) {
                            AtomicReference atomicReference = d2Var.B;
                            while (true) {
                                Object obj3 = atomicReference.get();
                                if (obj3 == null || obj3 == (cbVar = v.G)) {
                                    break;
                                }
                                i13.cb cbVar2 = v.F;
                                if (obj3 != cbVar2) {
                                    do {
                                        if (atomicReference.compareAndSet(obj3, cbVar2)) {
                                            ((p90.s) obj3).resumeWith(p51.b2.B);
                                            break;
                                        }
                                    } while (atomicReference.get() == obj3);
                                } else {
                                    do {
                                        if (atomicReference.compareAndSet(obj3, cbVar)) {
                                            break;
                                        }
                                    } while (atomicReference.get() == obj3);
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i = this.CK;
                    if (i == i39) {
                        this.CK = i39 + 1;
                        return true;
                    }
                    dVarArr = this.CF;
                }
                i39 = i;
            }
        }
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        Q(obj);
        return p51.b2.B;
    }

    @Override // p93.cz
    public final Object getValue() {
        i13.cb cbVar = p94.c.C;
        Object objectVolatile = b0.b.B.getObjectVolatile(this, CL);
        if (objectVolatile == cbVar) {
            return null;
        }
        return objectVolatile;
    }
}
