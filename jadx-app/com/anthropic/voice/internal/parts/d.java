package com.anthropic.voice.internal.parts;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import l24.b0;
import l24.b2;
import l24.j;
import l24.l;
import l33.b1;
import l33.v;
import l33.w;
import m90.jm;
import p70.q;
import p80.h;
import p80.m;
import p90.cx;
import p92.k;
import p92.s;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements w, v {
    public static final long M;
    public static final long N;
    public final b1 B;
    public final j C;
    public cx D;
    public volatile boolean J;
    public volatile boolean K;
    public final k F = jm.B(Integer.MAX_VALUE, 0, null, 6);
    public final AtomicBoolean G = new AtomicBoolean(false);
    public final AtomicBoolean H = new AtomicBoolean(false);
    public final l L = new l((byte) 0);

    static {
        h hVar = p80.j.CG;
        M = p80.l.W(250, m.MILLISECONDS);
        N = p80.l.W(60, m.SECONDS);
    }

    public d(b1 b1Var, j jVar) {
        this.B = b1Var;
        this.C = jVar;
    }

    @Override // l33.w
    public final boolean C(String str) {
        if (this.G.get()) {
            return false;
        }
        return !(this.F.G(new b2(str)) instanceof s);
    }

    @Override // l33.w
    public final boolean D(byte[] bArr) {
        if (this.G.get()) {
            return false;
        }
        return !(this.F.G(new b0(bArr)) instanceof s);
    }

    @Override // l33.w
    public final boolean F(int i, String str) {
        if (!this.G.compareAndSet(false, true)) {
            return false;
        }
        boolean z = this.K;
        if (!z) {
            cx cxVar = this.D;
            if (cxVar == null) {
                q.M("job");
                throw null;
            }
            cxVar.J(null);
        }
        boolean z8 = !(this.F.G(new l24.b1(i, str)) instanceof s);
        if (!z) {
            this.F.J(null);
        }
        return z8;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0044 A[PHI: r3
      0x0044: PHI (r3v4 boolean) = (r3v0 boolean), (r3v2 boolean) binds: [B:7:0x001e, B:12:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // l33.v
    public final void H() {
        boolean zTryLock;
        boolean z;
        if (this.J || this.H.get()) {
            return;
        }
        l lVar = this.L;
        j jVar = this.C;
        boolean zInterrupted = Thread.interrupted();
        long jC = p80.s.C();
        if (!lVar.B.tryLock()) {
            try {
                zTryLock = lVar.B.tryLock(p80.j.Q(jVar.H2()), TimeUnit.NANOSECONDS);
            } catch (InterruptedException unused) {
                zTryLock = lVar.B.tryLock();
                zInterrupted = true;
            }
            jVar.H3(p80.v.K(jC));
            z = zTryLock;
        }
        try {
            this.J = true;
        } finally {
            if (z) {
                lVar.B.unlock();
            }
            if (zInterrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @Override // l33.v
    public final boolean J() {
        cx cxVar = this.D;
        if (cxVar != null) {
            return cxVar.S();
        }
        q.M("job");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:63:0x010c  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0122  */
    /* JADX WARN: Code duplicated, block: B:72:0x012d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x012e  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0073, code lost:
    
        if (r5 != r7) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00be, code lost:
    
        if (r5 == r7) goto L39;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v1, types: [l33.b1] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K(l09.ln r12, l09.ct r13, j08.r r14) {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.voice.internal.parts.d.K(l09.ln, l09.ct, j08.r):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003c A[PHI: r3
      0x003c: PHI (r3v4 boolean) = (r3v0 boolean), (r3v2 boolean) binds: [B:5:0x001a, B:10:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // l33.w
    public final void cancel() {
        boolean zTryLock;
        boolean z;
        AtomicBoolean atomicBoolean = this.H;
        if (!atomicBoolean.get()) {
            j jVar = this.C;
            boolean zInterrupted = Thread.interrupted();
            long jC = p80.s.C();
            ReentrantLock reentrantLock = this.L.B;
            if (!reentrantLock.tryLock()) {
                try {
                    zTryLock = reentrantLock.tryLock(p80.j.Q(jVar.H2()), TimeUnit.NANOSECONDS);
                } catch (InterruptedException unused) {
                    zTryLock = reentrantLock.tryLock();
                    zInterrupted = true;
                }
                jVar.H3(p80.v.K(jC));
                z = zTryLock;
            }
            try {
                atomicBoolean.set(true);
                if (z) {
                    reentrantLock.unlock();
                }
                if (zInterrupted) {
                    Thread.currentThread().interrupt();
                }
            } catch (Throwable th) {
                if (z) {
                    reentrantLock.unlock();
                }
                if (zInterrupted) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        this.F.J(null);
        cx cxVar = this.D;
        if (cxVar != null) {
            cxVar.J(null);
        } else {
            q.M("job");
            throw null;
        }
    }
}
