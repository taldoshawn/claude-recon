package q24;

import d54.r3;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import okhttp3.OkHttpClient;
import p52.b7;
import q20.b0;
import q20.b5;
import q20.b6;
import q20.b8;
import q20.br;
import q20.bx;
import q41.bs;

/* JADX INFO: loaded from: classes2.dex */
public final class q implements q20.l, Cloneable {
    public static final AtomicReferenceFieldUpdater KB = AtomicReferenceFieldUpdater.newUpdater(q.class, b8.class, "CK");
    public final OkHttpClient CF;
    public final br CG;
    public final boolean CH;
    public final s CJ;
    public volatile b8 CK;
    public final p CL;
    public final AtomicBoolean CM;
    public Object CN;
    public j CP;
    public r JX;
    public boolean JZ;
    public r3 K0;
    public boolean K1;
    public boolean K2;
    public boolean K3;
    public boolean K4;
    public boolean K5;
    public volatile boolean K6;
    public volatile r3 K7;
    public final CopyOnWriteArrayList K8;
    public final AtomicReference K9;

    public q(OkHttpClient okHttpClient, br brVar, boolean z) {
        this.CF = okHttpClient;
        this.CG = brVar;
        this.CH = z;
        this.CJ = okHttpClient.BB.B;
        this.CK = okHttpClient.F.B();
        p pVar = new p(this);
        pVar.L(okHttpClient.B1, TimeUnit.MILLISECONDS);
        this.CL = pVar;
        this.CM = new AtomicBoolean();
        this.K5 = true;
        this.K8 = new CopyOnWriteArrayList();
        this.K9 = new AtomicReference(brVar.G);
    }

    public final void C(r rVar) {
        TimeZone timeZone = q21.l.B;
        if (this.JX != null) {
            p99.d.Q("Check failed.");
        } else {
            this.JX = rVar;
            rVar.V.add(new n(this, this.CN));
        }
    }

    @Override // q20.l
    public final void C4(q20.m mVar) {
        if (!this.CM.compareAndSet(false, true)) {
            p99.d.Q("Already Executed");
            return;
        }
        q32.g gVar = q32.g.B;
        this.CN = q32.g.B.K();
        this.CK.H(this);
        b0 b0Var = this.CF.B;
        m mVar2 = new m(this, mVar);
        b0Var.getClass();
        b0.F(b0Var, mVar2, null, null, 6);
    }

    @Override // q20.l
    public final boolean CG() {
        return this.K6;
    }

    public final void D(b8 b8Var) {
        while (true) {
            b8 b8Var2 = this.CK;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = KB;
            b8Var2.getClass();
            b6 b6Var = b8.B;
            b8 b5Var = b8Var;
            if (b8Var2 != b6Var) {
                b8[] b8VarArrBF = b8Var2 instanceof b5 ? ((b5) b8Var2).BF() : new b8[]{b8Var2};
                b5Var = b8Var2;
                if (b8Var != b6Var) {
                    b8[] b8VarArrBF2 = b8Var instanceof b5 ? ((b5) b8Var).BF() : new b8[]{b8Var};
                    int length = b8VarArrBF.length;
                    int length2 = b8VarArrBF2.length;
                    Object[] objArrCopyOf = Arrays.copyOf(b8VarArrBF, length + length2);
                    System.arraycopy(b8VarArrBF2, 0, objArrCopyOf, length, length2);
                    b5Var = new b5((b8[]) objArrCopyOf);
                }
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, b8Var2, b5Var)) {
                if (atomicReferenceFieldUpdater.get(this) != b8Var2) {
                }
            }
            return;
        }
    }

    public final IOException F(IOException iOException) {
        IOException interruptedIOException;
        Socket socketM;
        TimeZone timeZone = q21.l.B;
        r rVar = this.JX;
        if (rVar != null) {
            synchronized (rVar) {
                socketM = M();
            }
            if (this.JX == null) {
                if (socketM != null) {
                    q21.l.F(socketM);
                }
                this.CK.P(this, rVar);
            } else if (socketM != null) {
                p99.d.Q("Check failed.");
                return null;
            }
        }
        if (this.JZ || !this.CL.P()) {
            interruptedIOException = iOException;
        } else {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        }
        b8 b8Var = this.CK;
        if (iOException == null) {
            b8Var.F(this);
            return interruptedIOException;
        }
        interruptedIOException.getClass();
        b8Var.G(this, interruptedIOException);
        return interruptedIOException;
    }

    public final void G(boolean z) {
        r3 r3Var;
        synchronized (this) {
            if (!this.K5) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (r3Var = this.K7) != null) {
            ((q27.g) r3Var.CJ).cancel();
            ((q) r3Var.CG).K(r3Var, true, true, true, true, null);
        }
        this.K0 = null;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00a3  */
    public final bx H() throws Throwable {
        boolean z;
        ArrayList arrayList = new ArrayList();
        b7.BB(arrayList, this.CF.C);
        arrayList.add(new q27.c((byte) 2));
        arrayList.add(new q27.c((byte) 1));
        arrayList.add(new q22.c());
        arrayList.add(b.B);
        if (!this.CH) {
            b7.BB(arrayList, this.CF.D);
        }
        arrayList.add(q27.c.C);
        br brVar = this.CG;
        OkHttpClient okHttpClient = this.CF;
        try {
            bx bxVarC = new q27.j(this, arrayList, 0, null, brVar, okHttpClient.B2, okHttpClient.B3, okHttpClient.B4, okHttpClient.J, null, okHttpClient.Z, okHttpClient.BB, okHttpClient.M, okHttpClient.N, okHttpClient.X, null, okHttpClient.Q, okHttpClient.P, okHttpClient.G, okHttpClient.R, okHttpClient.S, okHttpClient.T, okHttpClient.B0).C(brVar);
            if (this.K6) {
                q21.j.C(bxVarC);
                throw new IOException("Canceled");
            }
            L(null);
            return bxVarC;
        } catch (IOException e) {
            try {
                IOException iOExceptionL = L(e);
                iOExceptionL.getClass();
                throw iOExceptionL;
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    L(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z = false;
            if (!z) {
                L(null);
            }
            throw th;
        }
    }

    @Override // q20.l
    public final bx J() {
        if (!this.CM.compareAndSet(false, true)) {
            p99.d.Q("Already Executed");
            return null;
        }
        this.CL.N();
        q32.g gVar = q32.g.B;
        this.CN = q32.g.B.K();
        this.CK.H(this);
        try {
            b0 b0Var = this.CF.B;
            synchronized (b0Var) {
                b0Var.H.add(this);
            }
            bx bxVarH = H();
            b0 b0Var2 = this.CF.B;
            b0Var2.getClass();
            b0.F(b0Var2, null, this, null, 5);
            return bxVarH;
        } catch (Throwable th) {
            b0 b0Var3 = this.CF.B;
            b0Var3.getClass();
            b0.F(b0Var3, null, this, null, 5);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0027 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0029 A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:7:0x000e, B:22:0x0029, B:24:0x002d, B:26:0x0031, B:28:0x0035, B:29:0x0037, B:31:0x003b, B:33:0x003f, B:35:0x0043, B:39:0x004a, B:13:0x0017, B:16:0x001d, B:19:0x0023), top: B:59:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:24:0x002d A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:7:0x000e, B:22:0x0029, B:24:0x002d, B:26:0x0031, B:28:0x0035, B:29:0x0037, B:31:0x003b, B:33:0x003f, B:35:0x0043, B:39:0x004a, B:13:0x0017, B:16:0x001d, B:19:0x0023), top: B:59:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0031 A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:7:0x000e, B:22:0x0029, B:24:0x002d, B:26:0x0031, B:28:0x0035, B:29:0x0037, B:31:0x003b, B:33:0x003f, B:35:0x0043, B:39:0x004a, B:13:0x0017, B:16:0x001d, B:19:0x0023), top: B:59:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0035 A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:7:0x000e, B:22:0x0029, B:24:0x002d, B:26:0x0031, B:28:0x0035, B:29:0x0037, B:31:0x003b, B:33:0x003f, B:35:0x0043, B:39:0x004a, B:13:0x0017, B:16:0x001d, B:19:0x0023), top: B:59:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:31:0x003b A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:7:0x000e, B:22:0x0029, B:24:0x002d, B:26:0x0031, B:28:0x0035, B:29:0x0037, B:31:0x003b, B:33:0x003f, B:35:0x0043, B:39:0x004a, B:13:0x0017, B:16:0x001d, B:19:0x0023), top: B:59:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:39:0x004a A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #0 {all -> 0x0013, blocks: (B:7:0x000e, B:22:0x0029, B:24:0x002d, B:26:0x0031, B:28:0x0035, B:29:0x0037, B:31:0x003b, B:33:0x003f, B:35:0x0043, B:39:0x004a, B:13:0x0017, B:16:0x001d, B:19:0x0023), top: B:59:0x000e }] */
    public final IOException K(r3 r3Var, boolean z, boolean z8, boolean z10, boolean z11, IOException iOException) {
        boolean z12;
        boolean z13;
        if (r3Var.equals(this.K7)) {
            synchronized (this) {
                z12 = false;
                z13 = false;
                if (z) {
                    try {
                        if (this.K1) {
                            if (z) {
                                this.K1 = false;
                            }
                            if (z8) {
                                this.K2 = false;
                            }
                            if (z11) {
                                this.K3 = false;
                            }
                            if (z10) {
                                this.K4 = false;
                            }
                            if (!this.K1) {
                                z12 = true;
                            }
                            if (z12) {
                                z13 = true;
                            }
                        } else if ((z8 && this.K2) || ((z11 && this.K3) || (z10 && this.K4))) {
                            if (z) {
                                this.K1 = false;
                            }
                            if (z8) {
                                this.K2 = false;
                            }
                            if (z11) {
                                this.K3 = false;
                            }
                            if (z10) {
                                this.K4 = false;
                            }
                            if (!this.K1 && !this.K2 && !this.K3 && !this.K4) {
                                z12 = true;
                            }
                            if (z12 && !this.K5) {
                                z13 = true;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } else if (z8) {
                    if (z) {
                        this.K1 = false;
                    }
                    if (z8) {
                        this.K2 = false;
                    }
                    if (z11) {
                        this.K3 = false;
                    }
                    if (z10) {
                        this.K4 = false;
                    }
                    if (!this.K1) {
                        z12 = true;
                    }
                    if (z12) {
                        z13 = true;
                    }
                } else {
                    if (z) {
                        this.K1 = false;
                    }
                    if (z8) {
                        this.K2 = false;
                    }
                    if (z11) {
                        this.K3 = false;
                    }
                    if (z10) {
                        this.K4 = false;
                    }
                    if (!this.K1) {
                        z12 = true;
                    }
                    if (z12) {
                        z13 = true;
                    }
                }
            }
            if (z12) {
                this.K7 = null;
                r rVar = this.JX;
                if (rVar != null) {
                    synchronized (rVar) {
                        rVar.R++;
                    }
                }
            }
            if (z13) {
                return F(iOException);
            }
        }
        return iOException;
    }

    public final IOException L(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.K5) {
                this.K5 = false;
                if (!this.K1 && !this.K2 && !this.K3 && !this.K4) {
                    z = true;
                }
            }
        }
        return z ? F(iOException) : iOException;
    }

    public final Socket M() {
        r rVar = this.JX;
        rVar.getClass();
        TimeZone timeZone = q21.l.B;
        ArrayList arrayList = rVar.V;
        int size = arrayList.size();
        int i = 0;
        int i24 = 0;
        while (true) {
            if (i24 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayList.get(i24);
            i24++;
            if (p70.q.H(((Reference) obj).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            p99.d.Q("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.JX = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        rVar.W = System.nanoTime();
        s sVar = this.CJ;
        ConcurrentLinkedQueue concurrentLinkedQueue = sVar.G;
        q23.d dVar = sVar.D;
        TimeZone timeZone2 = q21.l.B;
        if (!rVar.N && sVar.B != 0) {
            dVar.F(sVar.F, 0L);
            return null;
        }
        rVar.N = true;
        concurrentLinkedQueue.remove(rVar);
        if (concurrentLinkedQueue.isEmpty()) {
            dVar.B();
        }
        return rVar.G;
    }

    @Override // q20.l
    public final bs T() {
        return this.CL;
    }

    @Override // q20.l
    public final void cancel() {
        if (this.K6) {
            return;
        }
        this.K6 = true;
        r3 r3Var = this.K7;
        if (r3Var != null) {
            ((q27.g) r3Var.CJ).cancel();
        }
        Iterator it = this.K8.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((x) it.next()).cancel();
        }
        this.CK.J(this);
    }

    public final Object clone() {
        return new q(this.CF, this.CG, this.CH);
    }
}
