package p92;

import dalvik.annotation.optimization.NeverInline;
import h0.ct;
import i13.cb;
import i97.c8;
import j84.cf1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.internal.UndeliveredElementException;
import m90.kb;
import p70.bb;
import p90.b9;
import p90.d8;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public class k implements p {
    public static final /* synthetic */ AtomicLongFieldUpdater CJ = AtomicLongFieldUpdater.newUpdater(k.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater CK;
    public static final /* synthetic */ AtomicLongFieldUpdater CL;
    public static final /* synthetic */ AtomicLongFieldUpdater CM;
    public static final /* synthetic */ AtomicReferenceFieldUpdater CN;
    public static final /* synthetic */ AtomicReferenceFieldUpdater CP;
    public static final /* synthetic */ long JX;
    public static final /* synthetic */ long JZ;
    public static final /* synthetic */ long K0;
    public static final /* synthetic */ long K1;
    public static final /* synthetic */ long K2;
    public static final /* synthetic */ long K3;
    public static final /* synthetic */ long K4;
    public static final /* synthetic */ long K5;
    public static final /* synthetic */ long K6;
    public final int CF;
    public final p69.g CG;
    public final p90.r CH;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    static {
        Unsafe unsafe = b0.b.B;
        K6 = unsafe.objectFieldOffset(k.class.getDeclaredField("sendersAndCloseStatus$volatile"));
        CK = AtomicLongFieldUpdater.newUpdater(k.class, "receivers$volatile");
        K4 = unsafe.objectFieldOffset(k.class.getDeclaredField("receivers$volatile"));
        CL = AtomicLongFieldUpdater.newUpdater(k.class, "bufferEnd$volatile");
        JZ = unsafe.objectFieldOffset(k.class.getDeclaredField("bufferEnd$volatile"));
        CM = AtomicLongFieldUpdater.newUpdater(k.class, "completedExpandBuffersAndPauseFlag$volatile");
        K2 = unsafe.objectFieldOffset(k.class.getDeclaredField("completedExpandBuffersAndPauseFlag$volatile"));
        CN = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "sendSegment$volatile");
        K5 = unsafe.objectFieldOffset(k.class.getDeclaredField("sendSegment$volatile"));
        CP = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "receiveSegment$volatile");
        K3 = unsafe.objectFieldOffset(k.class.getDeclaredField("receiveSegment$volatile"));
        K0 = unsafe.objectFieldOffset(k.class.getDeclaredField("bufferEndSegment$volatile"));
        JX = unsafe.objectFieldOffset(k.class.getDeclaredField("_closeCause$volatile"));
        K1 = unsafe.objectFieldOffset(k.class.getDeclaredField("closeHandler$volatile"));
    }

    public k(int i, p69.g gVar) {
        this.CF = i;
        this.CG = gVar;
        if (i < 0) {
            p99.d.B5(e8.l.P(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        v vVar = m.B;
        long j = 0;
        if (i != 0) {
            j = Long.MAX_VALUE;
            if (i != Integer.MAX_VALUE) {
                j = i;
            }
        }
        this.bufferEnd$volatile = j;
        this.completedExpandBuffersAndPauseFlag$volatile = V();
        v vVar2 = new v(0L, null, this, 3);
        this.sendSegment$volatile = vVar2;
        this.receiveSegment$volatile = vVar2;
        if (BC()) {
            vVar2 = m.B;
            vVar2.getClass();
        }
        this.bufferEndSegment$volatile = vVar2;
        this.CH = gVar != null ? new p90.r(this, (byte) 1) : null;
        this._closeCause$volatile = m.X;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object BH(k kVar, p58.f fVar) {
        h hVar;
        if (fVar instanceof h) {
            hVar = (h) fVar;
            int i = hVar.CH;
            if ((i & Integer.MIN_VALUE) != 0) {
                hVar.CH = i - Integer.MIN_VALUE;
            } else {
                hVar = new h(kVar, fVar);
            }
        } else {
            hVar = new h(kVar, fVar);
        }
        Object obj = hVar.CF;
        int i24 = hVar.CH;
        if (i24 != 0) {
            if (i24 == 1) {
                p51.j.F(obj);
                return ((t) obj).B;
            }
            p99.d.Q("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        p51.j.F(obj);
        if (kVar == null) {
            o80.k.T();
            return null;
        }
        v vVar = (v) b0.b.B.getObjectVolatile(kVar, K3);
        while (!kVar.B7()) {
            long andIncrement = CK.getAndIncrement(kVar);
            long j = m.C;
            long j30 = andIncrement / j;
            int i39 = (int) (andIncrement % j);
            v vVarS = vVar;
            if (vVar.CJ == j30 || (vVarS = kVar.S(j30, vVar)) != null) {
                Object objBP = kVar.BP(vVarS, i39, andIncrement, null);
                if (objBP == m.Q) {
                    p99.d.Q("unexpected");
                    return null;
                }
                if (objBP != m.S) {
                    if (objBP != m.R) {
                        vVarS.C();
                        return objBP;
                    }
                    hVar.CH = 1;
                    Object objBJ = kVar.BJ(vVarS, i39, andIncrement, hVar);
                    Object obj2 = p59.b.CF;
                    return objBJ == obj2 ? obj2 : objBJ;
                }
                if (andIncrement < kVar.B1()) {
                    vVarS.C();
                }
                vVar = vVarS;
            }
        }
        return new r(kVar.W());
    }

    public final boolean B(long j) {
        return j < V() || j < Z() + ((long) this.CF);
    }

    public final Throwable B0() {
        Throwable thW = W();
        return thW == null ? new ClosedSendChannelException("Channel was closed") : thW;
    }

    public final long B1() {
        return b0.b.B.getLongVolatile(this, K6) & 1152921504606846975L;
    }

    public final boolean B2() {
        while (true) {
            Unsafe unsafe = b0.b.B;
            long j = K3;
            v vVarS = (v) unsafe.getObjectVolatile(this, j);
            long jZ = Z();
            if (B1() <= jZ) {
                return false;
            }
            int i = m.C;
            long j30 = jZ / ((long) i);
            if (vVarS.CJ == j30 || (vVarS = S(j30, vVarS)) != null) {
                vVarS.C();
                int i24 = (int) (jZ % ((long) i));
                while (true) {
                    Object objP = vVarS.P(i24);
                    if (objP != null && objP != m.G) {
                        if (objP == m.F) {
                            return true;
                        }
                        if (objP == m.M || objP == m.P || objP == m.L || objP == m.K) {
                            break;
                            break;
                            break;
                            break;
                        }
                        if (objP == m.J) {
                            return true;
                        }
                        if (objP == m.H || jZ != Z()) {
                            break;
                            break;
                        }
                        return true;
                    }
                    if (vVarS.N(i24, objP, m.K)) {
                        R();
                        break;
                    }
                }
                b0.b.B.compareAndSwapLong(this, K4, jZ, 1 + jZ);
            } else if (((v) b0.b.B.getObjectVolatile(this, j)).CJ < j30) {
                return false;
            }
        }
    }

    public final void B3(long j) {
        if ((CM.addAndGet(this, j) & 4611686018427387904L) != 0) {
            while ((b0.b.B.getLongVolatile(this, K2) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final void B5(p69.g gVar) {
        Unsafe unsafe;
        long j;
        Unsafe unsafe2;
        do {
            unsafe = b0.b.B;
            if (unsafe.compareAndSwapObject(this, K1, (Object) null, gVar)) {
                return;
            } else {
                j = K1;
            }
        } while (unsafe.getObjectVolatile(this, j) == null);
        while (true) {
            Object objectVolatile = b0.b.B.getObjectVolatile(this, j);
            cb cbVar = m.V;
            if (objectVolatile != cbVar) {
                if (objectVolatile == m.W) {
                    p99.d.Q("Another handler was already registered and successfully invoked");
                    return;
                } else {
                    p99.d.Q(ct.S(objectVolatile, "Another handler is already registered: "));
                    return;
                }
            }
            cb cbVar2 = m.W;
            do {
                unsafe2 = b0.b.B;
                if (unsafe2.compareAndSwapObject(this, K1, cbVar, cbVar2)) {
                    gVar.invoke(W());
                    return;
                }
            } while (unsafe2.getObjectVolatile(this, j) == cbVar);
        }
    }

    public final boolean B6(long j, boolean z) {
        int i = (int) (j >> 60);
        if (i != 0 && i != 1) {
            if (i != 2) {
                if (i != 3) {
                    p99.d.L(z7.d.R("unexpected close status: ", i));
                    return false;
                }
                v vVarF = F(j & 1152921504606846975L);
                UndeliveredElementException undeliveredElementExceptionK = null;
                Object objG = null;
                loop0: do {
                    AtomicReferenceArray atomicReferenceArray = vVarF.CN;
                    for (int i24 = m.C - 1; -1 < i24; i24--) {
                        long j30 = ((long) i24) + (vVarF.CJ * ((long) m.C));
                        while (true) {
                            Object objP = vVarF.P(i24);
                            if (objP == m.L) {
                                break loop0;
                            }
                            cb cbVar = m.F;
                            p69.g gVar = this.CG;
                            if (objP != cbVar) {
                                if (objP != m.G && objP != null) {
                                    if (!(objP instanceof d8) && !(objP instanceof b3)) {
                                        cb cbVar2 = m.J;
                                        if (objP == cbVar2 || objP == m.H) {
                                            break loop0;
                                        }
                                        if (objP != cbVar2) {
                                            break;
                                        }
                                    } else {
                                        if (j30 < Z()) {
                                            break loop0;
                                        }
                                        d8 d8Var = objP instanceof b3 ? ((b3) objP).B : (d8) objP;
                                        if (vVarF.N(i24, objP, m.P)) {
                                            if (gVar != null) {
                                                undeliveredElementExceptionK = l43.z.K(gVar, atomicReferenceArray.get(i24 * 2), undeliveredElementExceptionK);
                                            }
                                            objG = p96.c.G(objG, d8Var);
                                            vVarF.R(i24, null);
                                            vVarF.L();
                                            break;
                                        }
                                    }
                                } else {
                                    if (vVarF.N(i24, objP, m.P)) {
                                        vVarF.L();
                                        break;
                                    }
                                }
                            } else {
                                if (j30 < Z()) {
                                    break loop0;
                                }
                                if (vVarF.N(i24, objP, m.P)) {
                                    if (gVar != null) {
                                        undeliveredElementExceptionK = l43.z.K(gVar, atomicReferenceArray.get(i24 * 2), undeliveredElementExceptionK);
                                    }
                                    vVarF.R(i24, null);
                                    vVarF.L();
                                    break;
                                }
                            }
                        }
                    }
                    vVarF = (v) ((p96.d) b0.b.B.getObjectVolatile(vVarF, p96.d.CH));
                } while (vVarF != null);
                if (objG != null) {
                    if (objG instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) objG;
                        for (int size = arrayList.size() - 1; -1 < size; size--) {
                            BL((d8) arrayList.get(size), false);
                        }
                    } else {
                        BL((d8) objG, false);
                    }
                }
                if (undeliveredElementExceptionK != null) {
                    throw undeliveredElementExceptionK;
                }
                return true;
            }
            F(j & 1152921504606846975L);
            if (!z || !B2()) {
                return true;
            }
        }
        return false;
    }

    public final boolean B7() {
        return B6(b0.b.B.getLongVolatile(this, K6), true);
    }

    public final boolean B8() {
        return B6(b0.b.B.getLongVolatile(this, K6), false);
    }

    public boolean B9() {
        return false;
    }

    public final boolean BB() {
        if (B7() || B2()) {
            return false;
        }
        return !B7();
    }

    public final boolean BC() {
        long jV = V();
        return jV == 0 || jV == Long.MAX_VALUE;
    }

    public final void BD(long j, v vVar) {
        Unsafe unsafe;
        v vVar2;
        v vVar3;
        while (vVar.CJ < j && (vVar3 = (v) vVar.D()) != null) {
            vVar = vVar3;
        }
        while (true) {
            if (!vVar.F() || (vVar2 = (v) vVar.D()) == null) {
                while (true) {
                    Unsafe unsafe2 = b0.b.B;
                    long j30 = K0;
                    p96.w wVar = (p96.w) unsafe2.getObjectVolatile(this, j30);
                    if (wVar.CJ >= vVar.CJ) {
                        return;
                    }
                    if (!vVar.M()) {
                        break;
                    }
                    do {
                        unsafe = b0.b.B;
                        if (unsafe.compareAndSwapObject(this, K0, wVar, vVar)) {
                            if (wVar.H()) {
                                wVar.G();
                                return;
                            }
                            return;
                        }
                    } while (unsafe.getObjectVolatile(this, j30) == wVar);
                    if (vVar.H()) {
                        vVar.G();
                    }
                }
            } else {
                vVar = vVar2;
            }
        }
    }

    public final Object BF(Object obj, p58.f fVar) {
        UndeliveredElementException undeliveredElementExceptionK;
        p90.s sVar = new p90.s(1, kb.Z(fVar));
        sVar.B0();
        p69.g gVar = this.CG;
        if (gVar == null || (undeliveredElementExceptionK = l43.z.K(gVar, obj, null)) == null) {
            sVar.resumeWith(new p51.l(B0()));
        } else {
            l58.b.C(undeliveredElementExceptionK, B0());
            sVar.resumeWith(new p51.l(undeliveredElementExceptionK));
        }
        Object objV = sVar.V();
        return objV == p59.b.CF ? objV : p51.b2.B;
    }

    public final void BG(Object obj, p90.q qVar) {
        p69.g gVar = this.CG;
        if (gVar != null) {
            l43.z.J(gVar, obj, ((p90.s) qVar).CK);
        }
        ((p90.s) qVar).resumeWith(new p51.l(B0()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object BJ(v vVar, int i, long j, p58.f fVar) {
        j jVar;
        t tVar;
        if (fVar instanceof j) {
            jVar = (j) fVar;
            int i24 = jVar.CH;
            if ((i24 & Integer.MIN_VALUE) != 0) {
                jVar.CH = i24 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, fVar);
            }
        } else {
            jVar = new j(this, fVar);
        }
        Object objV = jVar.CF;
        int i39 = jVar.CH;
        if (i39 == 0) {
            p51.j.F(objV);
            jVar.CH = 1;
            p90.s sVarB6 = b9.B6(kb.Z(jVar));
            try {
                b1 b1Var = new b1(sVarB6);
                Object objBP = BP(vVar, i, j, b1Var);
                if (objBP != m.Q) {
                    Object obj = m.S;
                    p69.g gVar = this.CG;
                    c8 c8Var = null;
                    if (objBP == obj) {
                        if (j < B1()) {
                            vVar.C();
                        }
                        v vVar2 = (v) b0.b.B.getObjectVolatile(this, K3);
                        while (true) {
                            if (B7()) {
                                sVarB6.resumeWith(new t(new r(W())));
                                break;
                            }
                            long andIncrement = CK.getAndIncrement(this);
                            long j30 = m.C;
                            long j60 = andIncrement / j30;
                            int i100 = (int) (andIncrement % j30);
                            v vVarS = vVar2;
                            if (vVar2.CJ == j60 || (vVarS = S(j60, vVarS)) != null) {
                                Object objBP2 = BP(vVarS, i100, andIncrement, b1Var);
                                if (objBP2 == m.Q) {
                                    b1Var.C(vVarS, i100);
                                    break;
                                }
                                if (objBP2 == m.S) {
                                    if (andIncrement < B1()) {
                                        vVarS.C();
                                    }
                                    vVar2 = vVarS;
                                } else {
                                    if (objBP2 == m.R) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    vVarS.C();
                                    tVar = new t(objBP2);
                                    if (gVar != null) {
                                        c8Var = new c8(this, (byte) 21);
                                    }
                                }
                            }
                        }
                    } else {
                        vVar.C();
                        tVar = new t(objBP);
                        if (gVar != null) {
                            c8Var = new c8(this, (byte) 21);
                        }
                    }
                    sVarB6.X(tVar, c8Var);
                    break;
                }
                b1Var.C(vVar, i);
                objV = sVarB6.V();
                p59.b bVar = p59.b.CF;
                if (objV == bVar) {
                    return bVar;
                }
            } catch (Throwable th) {
                sVarB6.B7();
                throw th;
            }
        } else {
            if (i39 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            p51.j.F(objV);
        }
        return ((t) objV).B;
    }

    public final void BK(p99.h hVar) {
        v vVar = (v) b0.b.B.getObjectVolatile(this, K3);
        while (!B7()) {
            long andIncrement = CK.getAndIncrement(this);
            long j = m.C;
            long j30 = andIncrement / j;
            int i = (int) (andIncrement % j);
            v vVarS = vVar;
            if (vVar.CJ == j30 || (vVarS = S(j30, vVar)) != null) {
                Object objBP = BP(vVarS, i, andIncrement, hVar);
                if (objBP == m.Q) {
                    p99.h hVar2 = hVar instanceof d8 ? hVar : null;
                    if (hVar2 != null) {
                        hVar2.C(vVarS, i);
                        return;
                    }
                    return;
                }
                if (objBP != m.S) {
                    if (objBP == m.R) {
                        p99.d.Q("unexpected");
                        return;
                    } else {
                        vVarS.C();
                        hVar.CK = objBP;
                        return;
                    }
                }
                if (andIncrement < B1()) {
                    vVarS.C();
                }
                vVar = vVarS;
            }
        }
        hVar.CK = m.P;
    }

    public final void BL(d8 d8Var, boolean z) {
        if (d8Var instanceof p90.q) {
            ((p58.f) d8Var).resumeWith(new p51.l(z ? X() : B0()));
            return;
        }
        if (d8Var instanceof b1) {
            ((b1) d8Var).CF.resumeWith(new t(new r(W())));
            return;
        }
        if (!(d8Var instanceof b)) {
            if (d8Var instanceof p99.h) {
                ((p99.h) d8Var).M(this, m.P);
                return;
            } else {
                o80.k.Z(d8Var, "Unexpected waiter: ");
                return;
            }
        }
        b bVar = (b) d8Var;
        p90.s sVar = bVar.CG;
        sVar.getClass();
        bVar.CG = null;
        bVar.CF = m.P;
        Throwable thW = bVar.CH.W();
        if (thW == null) {
            sVar.resumeWith(Boolean.FALSE);
        } else {
            sVar.resumeWith(new p51.l(thW));
        }
    }

    public final boolean BM(Object obj, Object obj2) {
        p69.k c8Var;
        if (obj instanceof p99.h) {
            return ((p99.h) obj).M(this, obj2);
        }
        boolean z = obj instanceof b1;
        p69.g gVar = this.CG;
        if (z) {
            p90.s sVar = ((b1) obj).CF;
            t tVar = new t(obj2);
            c8Var = gVar != null ? new c8(this, (byte) 21) : null;
            v vVar = m.B;
            cb cbVarQ = sVar.Q(tVar, c8Var);
            if (cbVarQ == null) {
                return false;
            }
            sVar.Z(cbVarQ);
            return true;
        }
        if (!(obj instanceof b)) {
            if (!(obj instanceof p90.q)) {
                p99.d.Q(ct.S(obj, "Unexpected receiver type: "));
                return false;
            }
            p90.q qVar = (p90.q) obj;
            c8Var = gVar != null ? new c8(this, (byte) 20) : null;
            v vVar2 = m.B;
            cb cbVarQ2 = qVar.Q(obj2, c8Var);
            if (cbVarQ2 == null) {
                return false;
            }
            qVar.Z(cbVarQ2);
            return true;
        }
        b bVar = (b) obj;
        p90.s sVar2 = bVar.CG;
        sVar2.getClass();
        bVar.CG = null;
        bVar.CF = obj2;
        Boolean bool = Boolean.TRUE;
        p69.g gVar2 = bVar.CH.CG;
        c8Var = gVar2 != null ? new cf1(gVar2, obj2, (byte) 28) : null;
        v vVar3 = m.B;
        cb cbVarQ3 = sVar2.Q(bool, c8Var);
        if (cbVarQ3 == null) {
            return false;
        }
        sVar2.Z(cbVarQ3);
        return true;
    }

    public final boolean BN(Object obj, v vVar, int i) {
        boolean z = obj instanceof p90.q;
        p51.b2 b2Var = p51.b2.B;
        if (z) {
            p90.q qVar = (p90.q) obj;
            v vVar2 = m.B;
            cb cbVarQ = qVar.Q(b2Var, null);
            if (cbVarQ == null) {
                return false;
            }
            qVar.Z(cbVarQ);
            return true;
        }
        if (!(obj instanceof p99.h)) {
            p99.d.Q(ct.S(obj, "Unexpected waiter: "));
            return false;
        }
        int iN = ((p99.h) obj).N(this, b2Var);
        char c = 1;
        if (iN != 0) {
            c = 2;
            if (iN != 1) {
                c = 3;
                if (iN != 2) {
                    c = 4;
                    if (iN != 3) {
                        p99.d.X(iN, "Unexpected internal result: ");
                        return false;
                    }
                }
            }
        }
        if (c == 2) {
            vVar.R(i, null);
        }
        return c == 1;
    }

    public final Object BP(v vVar, int i, long j, Object obj) {
        Object objP = vVar.P(i);
        AtomicReferenceArray atomicReferenceArray = vVar.CN;
        long j30 = K6;
        if (objP == null) {
            if (j >= (b0.b.B.getLongVolatile(this, j30) & 1152921504606846975L)) {
                if (obj == null) {
                    return m.R;
                }
                if (vVar.N(i, objP, obj)) {
                    R();
                    return m.Q;
                }
            }
        } else if (objP == m.F && vVar.N(i, objP, m.L)) {
            R();
            Object obj2 = atomicReferenceArray.get(i * 2);
            vVar.R(i, null);
            return obj2;
        }
        while (true) {
            Object objP2 = vVar.P(i);
            if (objP2 == null || objP2 == m.G) {
                if (j < (b0.b.B.getLongVolatile(this, j30) & 1152921504606846975L)) {
                    if (vVar.N(i, objP2, m.K)) {
                        R();
                        return m.S;
                    }
                } else {
                    if (obj == null) {
                        return m.R;
                    }
                    if (vVar.N(i, objP2, obj)) {
                        R();
                        return m.Q;
                    }
                }
            } else {
                if (objP2 != m.F) {
                    cb cbVar = m.M;
                    if (objP2 != cbVar && objP2 != m.K) {
                        if (objP2 == m.P) {
                            R();
                            return m.S;
                        }
                        if (objP2 != m.J && vVar.N(i, objP2, m.H)) {
                            boolean z = objP2 instanceof b3;
                            if (z) {
                                objP2 = ((b3) objP2).B;
                            }
                            if (BN(objP2, vVar, i)) {
                                vVar.S(i, m.L);
                                R();
                                Object obj3 = atomicReferenceArray.get(i * 2);
                                vVar.R(i, null);
                                return obj3;
                            }
                            vVar.S(i, cbVar);
                            vVar.L();
                            if (z) {
                                R();
                            }
                            return m.S;
                        }
                    }
                    return m.S;
                }
                if (vVar.N(i, objP2, m.L)) {
                    R();
                    Object obj4 = atomicReferenceArray.get(i * 2);
                    vVar.R(i, null);
                    return obj4;
                }
            }
        }
    }

    public final int BQ(v vVar, int i, Object obj, long j, Object obj2, boolean z) {
        vVar.R(i, obj);
        if (z) {
            return BR(vVar, i, obj, j, obj2, z);
        }
        Object objP = vVar.P(i);
        if (objP == null) {
            if (B(j)) {
                if (vVar.N(i, null, m.F)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (vVar.N(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (objP instanceof d8) {
            vVar.R(i, null);
            if (BM(objP, obj)) {
                vVar.S(i, m.L);
                return 0;
            }
            cb cbVar = m.N;
            if (vVar.CN.getAndSet((i * 2) + 1, cbVar) == cbVar) {
                return 5;
            }
            vVar.Q(i, true);
            return 5;
        }
        return BR(vVar, i, obj, j, obj2, z);
    }

    public final int BR(v vVar, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object objP = vVar.P(i);
            if (objP == null) {
                if (!B(j) || z) {
                    if (z) {
                        if (vVar.N(i, null, m.M)) {
                            vVar.L();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (vVar.N(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (vVar.N(i, null, m.F)) {
                    break;
                }
            } else {
                if (objP != m.G) {
                    cb cbVar = m.N;
                    if (objP == cbVar) {
                        vVar.R(i, null);
                        return 5;
                    }
                    if (objP == m.K) {
                        vVar.R(i, null);
                        return 5;
                    }
                    if (objP == m.P) {
                        vVar.R(i, null);
                        B8();
                        return 4;
                    }
                    vVar.R(i, null);
                    if (objP instanceof b3) {
                        objP = ((b3) objP).B;
                    }
                    if (BM(objP, obj)) {
                        vVar.S(i, m.L);
                        return 0;
                    }
                    if (vVar.CN.getAndSet((i * 2) + 1, cbVar) != cbVar) {
                        vVar.Q(i, true);
                    }
                    return 5;
                }
                if (vVar.N(i, objP, m.F)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void BS(long j) {
        Unsafe unsafe;
        long longVolatile;
        Unsafe unsafe2;
        long longVolatile2;
        if (BC()) {
            return;
        }
        while (V() <= j) {
        }
        int i = m.D;
        int i24 = 0;
        while (true) {
            long j30 = K2;
            if (i24 >= i) {
                do {
                    unsafe = b0.b.B;
                    longVolatile = unsafe.getLongVolatile(this, j30);
                } while (!unsafe.compareAndSwapLong(this, K2, longVolatile, (longVolatile & 4611686018427387903L) + 4611686018427387904L));
                while (true) {
                    long jV = V();
                    Unsafe unsafe3 = b0.b.B;
                    long longVolatile3 = unsafe3.getLongVolatile(this, j30);
                    long j60 = 4611686018427387903L & longVolatile3;
                    boolean z = (4611686018427387904L & longVolatile3) != 0;
                    if (jV == j60 && jV == V()) {
                        break;
                    } else if (!z) {
                        unsafe3.compareAndSwapLong(this, K2, longVolatile3, 4611686018427387904L + j60);
                    }
                }
                do {
                    unsafe2 = b0.b.B;
                    longVolatile2 = unsafe2.getLongVolatile(this, j30);
                } while (!unsafe2.compareAndSwapLong(this, K2, longVolatile2, 4611686018427387903L & longVolatile2));
                return;
            }
            long jV2 = V();
            if (jV2 == (b0.b.B.getLongVolatile(this, j30) & 4611686018427387903L) && jV2 == V()) {
                return;
            } else {
                i24++;
            }
        }
    }

    @Override // p92.p
    public final Object C(p58.f fVar) {
        return BH(this, fVar);
    }

    public final boolean D(Throwable th, boolean z) {
        Unsafe unsafe;
        long j;
        boolean z8;
        Unsafe unsafe2;
        long j30;
        long longVolatile;
        long j60;
        Object objectVolatile;
        Unsafe unsafe3;
        Unsafe unsafe4;
        long j68;
        long longVolatile2;
        Unsafe unsafe5;
        long j90;
        long longVolatile3;
        if (z) {
            do {
                unsafe5 = b0.b.B;
                j90 = K6;
                longVolatile3 = unsafe5.getLongVolatile(this, j90);
                if (((int) (longVolatile3 >> 60)) != 0) {
                    break;
                }
                v vVar = m.B;
            } while (!unsafe5.compareAndSwapLong(this, j90, longVolatile3, (longVolatile3 & 1152921504606846975L) + 1152921504606846976L));
        }
        cb cbVar = m.X;
        do {
            unsafe = b0.b.B;
            j = JX;
            z8 = true;
            if (unsafe.compareAndSwapObject(this, j, cbVar, th)) {
                break;
            }
            z8 = false;
        } while (unsafe.getObjectVolatile(this, j) == cbVar);
        if (z) {
            do {
                unsafe4 = b0.b.B;
                j68 = K6;
                longVolatile2 = unsafe4.getLongVolatile(this, j68);
            } while (!unsafe4.compareAndSwapLong(this, j68, longVolatile2, (longVolatile2 & 1152921504606846975L) + 3458764513820540928L));
        } else {
            do {
                unsafe2 = b0.b.B;
                j30 = K6;
                longVolatile = unsafe2.getLongVolatile(this, j30);
                int i = (int) (longVolatile >> 60);
                if (i == 0) {
                    j60 = (longVolatile & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j60 = (longVolatile & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!unsafe2.compareAndSwapLong(this, j30, longVolatile, j60));
        }
        B8();
        if (z8) {
            loop3: while (true) {
                Unsafe unsafe6 = b0.b.B;
                long j100 = K1;
                objectVolatile = unsafe6.getObjectVolatile(this, j100);
                cb cbVar2 = objectVolatile == null ? m.V : m.W;
                do {
                    unsafe3 = b0.b.B;
                    if (unsafe3.compareAndSwapObject(this, K1, objectVolatile, cbVar2)) {
                        break loop3;
                    }
                } while (unsafe3.getObjectVolatile(this, j100) == objectVolatile);
            }
            if (objectVolatile != null) {
                bb.F(objectVolatile, 1);
                ((p69.g) objectVolatile).invoke(W());
                return z8;
            }
        }
        return z8;
    }

    public final v F(long j) {
        long j30;
        Unsafe unsafe;
        long j60;
        Unsafe unsafe2 = b0.b.B;
        Object objectVolatile = unsafe2.getObjectVolatile(this, K0);
        v vVar = (v) unsafe2.getObjectVolatile(this, K5);
        if (vVar.CJ > ((v) objectVolatile).CJ) {
            objectVolatile = vVar;
        }
        v vVar2 = (v) unsafe2.getObjectVolatile(this, K3);
        if (vVar2.CJ > ((v) objectVolatile).CJ) {
            objectVolatile = vVar2;
        }
        p96.d dVar = (p96.d) objectVolatile;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p96.d.CF;
            dVar.getClass();
            Object objectVolatile2 = b0.b.B.getObjectVolatile(dVar, p96.d.CG);
            cb cbVar = p96.c.B;
            if (objectVolatile2 == cbVar) {
                break;
            }
            p96.d dVar2 = (p96.d) objectVolatile2;
            if (dVar2 == null) {
                do {
                    unsafe = b0.b.B;
                    j60 = p96.d.CG;
                    if (unsafe.compareAndSwapObject(dVar, j60, (Object) null, cbVar)) {
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(dVar, j60) == null);
            } else {
                dVar = dVar2;
            }
        }
        v vVar3 = (v) dVar;
        v vVar4 = vVar3;
        if (B9()) {
            loop2: while (true) {
                int i = m.C - 1;
                while (true) {
                    if (-1 >= i) {
                        vVar4 = (v) ((p96.d) b0.b.B.getObjectVolatile(vVar4, p96.d.CH));
                        if (vVar4 == null) {
                        }
                    } else {
                        j30 = (vVar4.CJ * ((long) m.C)) + ((long) i);
                        if (j30 >= Z()) {
                            while (true) {
                                Object objP = vVar4.P(i);
                                if (objP != null && objP != m.G) {
                                    if (objP != m.F) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (vVar4.N(i, objP, m.P)) {
                                    vVar4.L();
                                    break;
                                }
                            }
                            i--;
                        }
                    }
                    j30 = -1;
                    break;
                }
            }
            if (j30 != -1) {
                Q(j30);
            }
        }
        Object objG = null;
        loop5: for (v vVar5 = vVar3; vVar5 != null; vVar5 = (v) ((p96.d) b0.b.B.getObjectVolatile(vVar5, p96.d.CH))) {
            for (int i24 = m.C - 1; -1 < i24; i24--) {
                if ((vVar5.CJ * ((long) m.C)) + ((long) i24) < j) {
                    break loop5;
                }
                while (true) {
                    Object objP2 = vVar5.P(i24);
                    if (objP2 != null && objP2 != m.G) {
                        if (!(objP2 instanceof b3)) {
                            if (!(objP2 instanceof d8)) {
                                break;
                            }
                            if (vVar5.N(i24, objP2, m.P)) {
                                objG = p96.c.G(objG, objP2);
                                vVar5.Q(i24, true);
                                break;
                            }
                        } else {
                            if (vVar5.N(i24, objP2, m.P)) {
                                objG = p96.c.G(objG, ((b3) objP2).B);
                                vVar5.Q(i24, true);
                                break;
                            }
                        }
                    } else {
                        if (vVar5.N(i24, objP2, m.P)) {
                            vVar5.L();
                            break;
                        }
                    }
                }
            }
        }
        if (objG != null) {
            if (!(objG instanceof ArrayList)) {
                BL((d8) objG, true);
                return vVar3;
            }
            ArrayList arrayList = (ArrayList) objG;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                BL((d8) arrayList.get(size), true);
            }
        }
        return vVar3;
    }

    @Override // p92.b2
    public Object G(Object obj) {
        Unsafe unsafe = b0.b.B;
        long longVolatile = unsafe.getLongVolatile(this, K6);
        boolean z = B6(longVolatile, false) ? false : !B(longVolatile & 1152921504606846975L);
        s sVar = t.C;
        if (z) {
            return sVar;
        }
        Object obj2 = m.M;
        v vVar = (v) unsafe.getObjectVolatile(this, K5);
        while (true) {
            long andIncrement = CJ.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean zB6 = B6(andIncrement, false);
            int i = m.C;
            long j30 = i;
            long j60 = j / j30;
            int i24 = (int) (j % j30);
            if (vVar.CJ != j60) {
                v vVarT = T(j60, vVar);
                if (vVarT != null) {
                    vVar = vVarT;
                } else if (zB6) {
                    return new r(B0());
                }
            }
            int iBQ = BQ(vVar, i24, obj, j, obj2, zB6);
            p51.b2 b2Var = p51.b2.B;
            if (iBQ == 0) {
                vVar.C();
                return b2Var;
            }
            if (iBQ == 1) {
                return b2Var;
            }
            if (iBQ == 2) {
                if (zB6) {
                    vVar.L();
                    return new r(B0());
                }
                d8 d8Var = !(obj2 instanceof d8) ? null : (d8) obj2;
                if (d8Var != null) {
                    d8Var.C(vVar, i24 + i);
                }
                vVar.L();
                return sVar;
            }
            if (iBQ == 3) {
                p99.d.Q("unexpected");
                return null;
            }
            if (iBQ == 4) {
                if (j < Z()) {
                    vVar.C();
                }
                return new r(B0());
            }
            if (iBQ == 5) {
                vVar.C();
            }
        }
    }

    @Override // p92.p
    public final g12.s H() {
        c cVar = c.CF;
        bb.F(cVar, 3);
        d dVar = d.CF;
        bb.F(dVar, 3);
        return new g12.s((Object) this, (Object) cVar, (Object) dVar, (Object) this.CH, (byte) 26);
    }

    @Override // p92.p
    public final void J(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        D(cancellationException, true);
    }

    @Override // p92.p
    public final g12.s K() {
        f fVar = f.CF;
        bb.F(fVar, 3);
        g gVar = g.CF;
        bb.F(gVar, 3);
        return new g12.s((Object) this, (Object) fVar, (Object) gVar, (Object) this.CH, (byte) 26);
    }

    @Override // p92.p
    public final Object L() {
        Unsafe unsafe = b0.b.B;
        long longVolatile = unsafe.getLongVolatile(this, K4);
        long longVolatile2 = unsafe.getLongVolatile(this, K6);
        if (B6(longVolatile2, true)) {
            return new r(W());
        }
        long j = longVolatile2 & 1152921504606846975L;
        s sVar = t.C;
        if (longVolatile >= j) {
            return sVar;
        }
        Object obj = m.N;
        v vVar = (v) unsafe.getObjectVolatile(this, K3);
        while (!B7()) {
            long andIncrement = CK.getAndIncrement(this);
            long j30 = m.C;
            long j60 = andIncrement / j30;
            int i = (int) (andIncrement % j30);
            v vVarS = vVar;
            if (vVar.CJ == j60 || (vVarS = S(j60, vVar)) != null) {
                Object objBP = BP(vVarS, i, andIncrement, obj);
                if (objBP == m.Q) {
                    d8 d8Var = !(obj instanceof d8) ? null : (d8) obj;
                    if (d8Var != null) {
                        d8Var.C(vVarS, i);
                    }
                    BS(andIncrement);
                    vVarS.L();
                    return sVar;
                }
                if (objBP != m.S) {
                    if (objBP != m.R) {
                        vVarS.C();
                        return objBP;
                    }
                    p99.d.Q("unexpected");
                    return null;
                }
                if (andIncrement < B1()) {
                    vVarS.C();
                }
                vVar = vVarS;
            }
        }
        return new r(W());
    }

    @Override // p92.b2
    public final boolean M(Throwable th) {
        return D(th, false);
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0138  */
    /* JADX WARN: Code duplicated, block: B:90:0x013b A[RETURN] */
    @Override // p92.b2
    public Object N(Object obj, p58.f fVar) {
        Object obj2;
        Object objV;
        Unsafe unsafe = b0.b.B;
        long j = K5;
        v vVar = (v) unsafe.getObjectVolatile(this, j);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = CJ;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j30 = andIncrement & 1152921504606846975L;
            boolean zB6 = B6(andIncrement, false);
            int i = m.C;
            long j60 = i;
            long j68 = j30 / j60;
            int i24 = (int) (j30 % j60);
            long j90 = vVar.CJ;
            obj2 = p51.b2.B;
            Object obj3 = p59.b.CF;
            if (j90 != j68) {
                v vVarT = T(j68, vVar);
                if (vVarT != null) {
                    vVar = vVarT;
                } else if (zB6) {
                    Object objBF = BF(obj, fVar);
                    if (objBF == obj3) {
                        return objBF;
                    }
                }
            }
            v vVar2 = vVar;
            int iBQ = BQ(vVar2, i24, obj, j30, null, zB6);
            if (iBQ == 0) {
                vVar.C();
                return obj2;
            }
            if (iBQ != 1) {
                if (iBQ == 2) {
                    if (!zB6) {
                        break;
                    }
                    vVar.L();
                    Object objBF2 = BF(obj, fVar);
                    if (objBF2 == obj3) {
                        return objBF2;
                    }
                } else if (iBQ == 3) {
                    p90.s sVarB6 = b9.B6(kb.Z(fVar));
                    try {
                        int iBQ2 = BQ(vVar2, i24, obj, j30, sVarB6, false);
                        if (iBQ2 != 0) {
                            if (iBQ2 == 1) {
                                sVarB6.resumeWith(obj2);
                            } else if (iBQ2 == 2) {
                                sVarB6.C(vVar, i24 + i);
                            } else if (iBQ2 == 4) {
                                if (j30 < Z()) {
                                    vVar.C();
                                }
                                BG(obj, sVarB6);
                            } else {
                                if (iBQ2 != 5) {
                                    throw new IllegalStateException("unexpected");
                                }
                                vVar.C();
                                v vVar3 = (v) b0.b.B.getObjectVolatile(this, j);
                                while (true) {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                    long j100 = andIncrement2 & 1152921504606846975L;
                                    boolean zB7 = B6(andIncrement2, false);
                                    int i39 = m.C;
                                    long j101 = i39;
                                    long j102 = j100 / j101;
                                    int i100 = (int) (j100 % j101);
                                    v vVarT2 = vVar3;
                                    if (vVar3.CJ == j102 || (vVarT2 = T(j102, vVar3)) != null) {
                                        int iBQ3 = BQ(vVarT2, i100, obj, j100, sVarB6, zB7);
                                        if (iBQ3 != 0) {
                                            if (iBQ3 == 1) {
                                                sVarB6.resumeWith(obj2);
                                                break;
                                            }
                                            if (iBQ3 == 2) {
                                                if (!zB7) {
                                                    sVarB6.C(vVarT2, i100 + i39);
                                                    break;
                                                }
                                                vVarT2.L();
                                            } else {
                                                if (iBQ3 == 3) {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                                if (iBQ3 != 4) {
                                                    if (iBQ3 == 5) {
                                                        vVarT2.C();
                                                    }
                                                    vVar3 = vVarT2;
                                                } else if (j100 < Z()) {
                                                    vVarT2.C();
                                                }
                                            }
                                            BG(obj, sVarB6);
                                            break;
                                        }
                                        vVarT2.C();
                                    } else if (zB7) {
                                        BG(obj, sVarB6);
                                        break;
                                    }
                                }
                            }
                            objV = sVarB6.V();
                            if (objV != obj3) {
                                objV = obj2;
                            }
                            if (objV == obj3) {
                                return objV;
                            }
                        } else {
                            vVar.C();
                        }
                        sVarB6.resumeWith(obj2);
                        objV = sVarB6.V();
                        if (objV != obj3) {
                            objV = obj2;
                        }
                        if (objV == obj3) {
                            return objV;
                        }
                    } catch (Throwable th) {
                        sVarB6.B7();
                        throw th;
                    }
                } else if (iBQ == 4) {
                    if (j30 < Z()) {
                        vVar.C();
                    }
                    Object objBF3 = BF(obj, fVar);
                    if (objBF3 == obj3) {
                        return objBF3;
                    }
                } else if (iBQ == 5) {
                    vVar.C();
                }
            } else {
                break;
            }
        }
        return obj2;
    }

    @Override // p92.p
    public final Object P(p58.f fVar) throws Throwable {
        Unsafe unsafe = b0.b.B;
        long j = K3;
        v vVar = (v) unsafe.getObjectVolatile(this, j);
        while (!B7()) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = CK;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j30 = m.C;
            long j60 = andIncrement / j30;
            int i = (int) (andIncrement % j30);
            v vVarS = vVar;
            if (vVar.CJ == j60 || (vVarS = S(j60, vVar)) != null) {
                Object objBP = BP(vVarS, i, andIncrement, null);
                Object obj = m.Q;
                if (objBP == obj) {
                    p99.d.Q("unexpected");
                    return null;
                }
                Object obj2 = m.S;
                if (objBP == obj2) {
                    if (andIncrement < B1()) {
                        vVarS.C();
                    }
                    vVar = vVarS;
                } else {
                    if (objBP != m.R) {
                        vVarS.C();
                        return objBP;
                    }
                    p90.s sVarB6 = b9.B6(kb.Z(fVar));
                    try {
                        Object objBP2 = BP(vVarS, i, andIncrement, sVarB6);
                        if (objBP2 != obj) {
                            p69.g gVar = this.CG;
                            c8 c8Var = null;
                            if (objBP2 == obj2) {
                                if (andIncrement < B1()) {
                                    vVarS.C();
                                }
                                v vVar2 = (v) b0.b.B.getObjectVolatile(this, j);
                                while (true) {
                                    if (B7()) {
                                        sVarB6.resumeWith(new p51.l(X()));
                                        break;
                                    }
                                    try {
                                        long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                        long j68 = m.C;
                                        long j90 = andIncrement2 / j68;
                                        int i24 = (int) (andIncrement2 % j68);
                                        v vVarS2 = vVar2;
                                        if (vVar2.CJ != j90) {
                                            try {
                                                vVarS2 = S(j90, vVar2);
                                                if (vVarS2 == null) {
                                                    continue;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                sVarB6.B7();
                                                throw th;
                                            }
                                        }
                                        objBP2 = BP(vVarS2, i24, andIncrement2, sVarB6);
                                        if (objBP2 == m.Q) {
                                            sVarB6.C(vVarS2, i24);
                                            break;
                                        }
                                        if (objBP2 == m.S) {
                                            if (andIncrement2 < B1()) {
                                                vVarS2.C();
                                            }
                                            vVar2 = vVarS2;
                                        } else {
                                            if (objBP2 == m.R) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            vVarS2.C();
                                            if (gVar != null) {
                                                c8Var = new c8(this, (byte) 20);
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                }
                            } else {
                                vVarS.C();
                                if (gVar != null) {
                                    c8Var = new c8(this, (byte) 20);
                                }
                            }
                            sVarB6.X(objBP2, c8Var);
                            break;
                        }
                        sVarB6.C(vVarS, i);
                        return sVarB6.V();
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            }
        }
        Throwable thX = X();
        int i39 = p96.x.B;
        throw thX;
    }

    public final void Q(long j) {
        UndeliveredElementException undeliveredElementExceptionK;
        v vVar = (v) b0.b.B.getObjectVolatile(this, K3);
        while (true) {
            Unsafe unsafe = b0.b.B;
            long j30 = K4;
            long longVolatile = unsafe.getLongVolatile(this, j30);
            if (j < Math.max(((long) this.CF) + longVolatile, V())) {
                return;
            }
            if (unsafe.compareAndSwapLong(this, j30, longVolatile, 1 + longVolatile)) {
                long j60 = m.C;
                long j68 = longVolatile / j60;
                int i = (int) (longVolatile % j60);
                if (vVar.CJ != j68) {
                    v vVarS = S(j68, vVar);
                    if (vVarS != null) {
                        vVar = vVarS;
                    } else {
                        continue;
                    }
                }
                Object objBP = BP(vVar, i, longVolatile, null);
                if (objBP != m.S) {
                    vVar.C();
                    p69.g gVar = this.CG;
                    if (gVar != null && (undeliveredElementExceptionK = l43.z.K(gVar, objBP, null)) != null) {
                        throw undeliveredElementExceptionK;
                    }
                } else if (longVolatile < B1()) {
                    vVar.C();
                }
            }
        }
    }

    public final void R() {
        Object objC;
        v vVar;
        Unsafe unsafe;
        if (BC()) {
            return;
        }
        Unsafe unsafe2 = b0.b.B;
        long j = K0;
        v vVar2 = (v) unsafe2.getObjectVolatile(this, j);
        while (true) {
            long andIncrement = CL.getAndIncrement(this);
            long j30 = andIncrement / ((long) m.C);
            if (B1() <= andIncrement) {
                if (vVar2.CJ < j30 && vVar2.D() != null) {
                    BD(j30, vVar2);
                }
                B3(1L);
                return;
            }
            if (vVar2.CJ != j30) {
                l lVar = l.CF;
                while (true) {
                    objC = p96.c.C(vVar2, j30, lVar);
                    if (p96.c.F(objC)) {
                        break;
                    }
                    p96.w wVarD = p96.c.D(objC);
                    while (true) {
                        p96.w wVar = (p96.w) b0.b.B.getObjectVolatile(this, j);
                        if (wVar.CJ >= wVarD.CJ) {
                            break;
                        }
                        if (wVarD.M()) {
                            do {
                                unsafe = b0.b.B;
                                if (unsafe.compareAndSwapObject(this, K0, wVar, wVarD)) {
                                    if (!wVar.H()) {
                                        break;
                                    }
                                    wVar.G();
                                    break;
                                }
                            } while (unsafe.getObjectVolatile(this, j) == wVar);
                            if (wVarD.H()) {
                                wVarD.G();
                            }
                        }
                    }
                }
                if (p96.c.F(objC)) {
                    B8();
                    BD(j30, vVar2);
                    B3(1L);
                    vVar = null;
                } else {
                    vVar = (v) p96.c.D(objC);
                    long j60 = vVar.CJ;
                    if (j60 > j30) {
                        long j68 = ((long) m.C) * j60;
                        vVar = null;
                        if (b0.b.B.compareAndSwapLong(this, JZ, 1 + andIncrement, j68)) {
                            B3(j68 - andIncrement);
                        } else {
                            B3(1L);
                        }
                    }
                }
                if (vVar != null) {
                    vVar2 = vVar;
                } else {
                    continue;
                }
            }
            int i = (int) (andIncrement % ((long) m.C));
            Object objP = vVar2.P(i);
            boolean z = objP instanceof d8;
            long j90 = K4;
            if (!z || andIncrement < b0.b.B.getLongVolatile(this, j90) || !vVar2.N(i, objP, m.J)) {
                while (true) {
                    Object objP2 = vVar2.P(i);
                    if (objP2 instanceof d8) {
                        if (andIncrement < b0.b.B.getLongVolatile(this, j90)) {
                            if (vVar2.N(i, objP2, new b3((d8) objP2))) {
                                B3(1L);
                                return;
                            }
                        } else if (vVar2.N(i, objP2, m.J)) {
                            if (!BN(objP2, vVar2, i)) {
                                vVar2.S(i, m.M);
                                vVar2.L();
                                break;
                            } else {
                                vVar2.S(i, m.F);
                                B3(1L);
                                return;
                            }
                        }
                    } else {
                        if (objP2 == m.M) {
                            break;
                        }
                        if (objP2 == null) {
                            if (vVar2.N(i, objP2, m.G)) {
                                B3(1L);
                                return;
                            }
                        } else if (objP2 == m.F || objP2 == m.K || objP2 == m.L || objP2 == m.N || objP2 == m.P) {
                            B3(1L);
                            return;
                        } else if (objP2 != m.H) {
                            p99.d.Q(ct.S(objP2, "Unexpected cell state: "));
                            return;
                        }
                    }
                }
                B3(1L);
            } else if (BN(objP, vVar2, i)) {
                vVar2.S(i, m.F);
                B3(1L);
                return;
            } else {
                vVar2.S(i, m.M);
                vVar2.L();
                B3(1L);
            }
        }
    }

    public final v S(long j, v vVar) {
        Object objC;
        Unsafe unsafe;
        long j30;
        long longVolatile;
        Unsafe unsafe2;
        Unsafe unsafe3;
        v vVar2 = m.B;
        l lVar = l.CF;
        loop0: while (true) {
            objC = p96.c.C(vVar, j, lVar);
            if (p96.c.F(objC)) {
                break;
            }
            p96.w wVarD = p96.c.D(objC);
            while (true) {
                Unsafe unsafe4 = b0.b.B;
                long j60 = K3;
                p96.w wVar = (p96.w) unsafe4.getObjectVolatile(this, j60);
                if (wVar.CJ >= wVarD.CJ) {
                    break loop0;
                }
                if (wVarD.M()) {
                    do {
                        unsafe3 = b0.b.B;
                        if (unsafe3.compareAndSwapObject(this, K3, wVar, wVarD)) {
                            if (!wVar.H()) {
                                break loop0;
                            }
                            wVar.G();
                            break loop0;
                        }
                    } while (unsafe3.getObjectVolatile(this, j60) == wVar);
                    if (wVarD.H()) {
                        wVarD.G();
                    }
                }
            }
        }
        if (p96.c.F(objC)) {
            B8();
            if (vVar.CJ * ((long) m.C) >= B1()) {
                return null;
            }
            vVar.C();
            return null;
        }
        v vVar3 = (v) p96.c.D(objC);
        long j68 = vVar3.CJ;
        if (!BC() && j <= V() / ((long) m.C)) {
            loop3: while (true) {
                Unsafe unsafe5 = b0.b.B;
                long j90 = K0;
                p96.w wVar2 = (p96.w) unsafe5.getObjectVolatile(this, j90);
                if (wVar2.CJ >= j68 || !vVar3.M()) {
                    break;
                }
                do {
                    unsafe2 = b0.b.B;
                    if (unsafe2.compareAndSwapObject(this, K0, wVar2, vVar3)) {
                        if (!wVar2.H()) {
                            break loop3;
                        }
                        wVar2.G();
                        break loop3;
                    }
                } while (unsafe2.getObjectVolatile(this, j90) == wVar2);
                if (vVar3.H()) {
                    vVar3.G();
                }
            }
        }
        if (j68 <= j) {
            return vVar3;
        }
        long j100 = ((long) m.C) * j68;
        do {
            unsafe = b0.b.B;
            j30 = K4;
            longVolatile = unsafe.getLongVolatile(this, j30);
            if (longVolatile >= j100) {
                break;
            }
        } while (!unsafe.compareAndSwapLong(this, j30, longVolatile, j100));
        if (((long) m.C) * j68 >= B1()) {
            return null;
        }
        vVar3.C();
        return null;
    }

    public final v T(long j, v vVar) {
        Object objC;
        Unsafe unsafe;
        long j30;
        long longVolatile;
        long j60;
        Unsafe unsafe2;
        v vVar2 = m.B;
        l lVar = l.CF;
        loop0: while (true) {
            objC = p96.c.C(vVar, j, lVar);
            if (p96.c.F(objC)) {
                break;
            }
            p96.w wVarD = p96.c.D(objC);
            while (true) {
                Unsafe unsafe3 = b0.b.B;
                long j68 = K5;
                p96.w wVar = (p96.w) unsafe3.getObjectVolatile(this, j68);
                if (wVar.CJ >= wVarD.CJ) {
                    break loop0;
                }
                if (wVarD.M()) {
                    do {
                        unsafe2 = b0.b.B;
                        if (unsafe2.compareAndSwapObject(this, K5, wVar, wVarD)) {
                            if (!wVar.H()) {
                                break loop0;
                            }
                            wVar.G();
                            break loop0;
                        }
                    } while (unsafe2.getObjectVolatile(this, j68) == wVar);
                    if (wVarD.H()) {
                        wVarD.G();
                    }
                }
            }
        }
        if (p96.c.F(objC)) {
            B8();
            if (vVar.CJ * ((long) m.C) >= Z()) {
                return null;
            }
            vVar.C();
            return null;
        }
        v vVar3 = (v) p96.c.D(objC);
        long j90 = vVar3.CJ;
        if (j90 <= j) {
            return vVar3;
        }
        long j100 = ((long) m.C) * j90;
        do {
            unsafe = b0.b.B;
            j30 = K6;
            longVolatile = unsafe.getLongVolatile(this, j30);
            j60 = 1152921504606846975L & longVolatile;
            if (j60 >= j100) {
                break;
            }
        } while (!unsafe.compareAndSwapLong(this, j30, longVolatile, j60 + (((long) ((int) (longVolatile >> 60))) << 60)));
        if (((long) m.C) * j90 >= Z()) {
            return null;
        }
        vVar3.C();
        return null;
    }

    public final long V() {
        return b0.b.B.getLongVolatile(this, JZ);
    }

    @NeverInline
    public final Throwable W() {
        return (Throwable) b0.b.B.getObjectVolatile(this, JX);
    }

    public final Throwable X() {
        Throwable thW = W();
        return thW == null ? new ClosedReceiveChannelException() : thW;
    }

    public final long Z() {
        return b0.b.B.getLongVolatile(this, K4);
    }

    @Override // p92.p
    public final q iterator() {
        return new b(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        Unsafe unsafe = b0.b.B;
        int longVolatile = (int) (unsafe.getLongVolatile(this, K6) >> 60);
        if (longVolatile == 2) {
            sb.append("closed,");
        } else if (longVolatile == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.CF + ',');
        sb.append("data=[");
        List listT = p52.v.T(unsafe.getObjectVolatile(this, K3), unsafe.getObjectVolatile(this, K5), unsafe.getObjectVolatile(this, K0));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listT) {
            if (((v) obj) != m.B) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            o80.k.B1();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j = ((v) next).CJ;
            do {
                Object next2 = it.next();
                long j30 = ((v) next2).CJ;
                if (j > j30) {
                    next = next2;
                    j = j30;
                }
            } while (it.hasNext());
        }
        v vVar = (v) next;
        long jZ = Z();
        long jB1 = B1();
        loop2: do {
            int i = m.C;
            for (int i24 = 0; i24 < i; i24++) {
                long j60 = (((long) m.C) * vVar.CJ) + ((long) i24);
                if (j60 >= jB1 && j60 >= jZ) {
                    break loop2;
                }
                Object objP = vVar.P(i24);
                Object obj2 = vVar.CN.get(i24 * 2);
                if (objP instanceof p90.q) {
                    string = (jB1 > j60 || j60 >= jZ) ? (jZ > j60 || j60 >= jB1) ? "cont" : "send" : "receive";
                } else if (objP instanceof p99.h) {
                    string = (jB1 > j60 || j60 >= jZ) ? (jZ > j60 || j60 >= jB1) ? "select" : "onSend" : "onReceive";
                } else if (objP instanceof b1) {
                    string = "receiveCatching";
                } else if (objP instanceof b3) {
                    string = "EB(" + objP + ')';
                } else if (p70.q.H(objP, m.H) || p70.q.H(objP, m.J)) {
                    string = "resuming_sender";
                } else {
                    if (objP != null && !objP.equals(m.G) && !objP.equals(m.L) && !objP.equals(m.K) && !objP.equals(m.N) && !objP.equals(m.M) && !objP.equals(m.P)) {
                        string = objP.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            vVar = (v) vVar.D();
        } while (vVar != null);
        if (p79.x.D2(sb) == ',') {
            sb.deleteCharAt(sb.length() - 1).getClass();
        }
        sb.append("]");
        return sb.toString();
    }
}
