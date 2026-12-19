package j10;

import j18.d59;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class g7 implements lg {
    public final j11.c7 B;
    public final g6 C;
    public final p51.p D;
    public final g36.r F;
    public final g12.z G;
    public final g12.j H;
    public final g62.c J;
    public final HashMap K = new HashMap();
    public final AtomicReference L = new AtomicReference(null);

    public g7(j11.c7 c7Var, g6 g6Var, p51.p pVar, g36.r rVar, g12.z zVar, g12.j jVar, g62.c cVar) {
        this.B = c7Var;
        this.C = g6Var;
        this.D = pVar;
        this.F = rVar;
        this.G = zVar;
        this.H = jVar;
        this.J = cVar;
    }

    @Override // j10.lg
    public final Object B(d59 d59Var, boolean z, f16.gw gwVar) {
        return C(d59Var, z, new i88.cf(this, gwVar, (byte) 5));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x015d, code lost:
    
        if (p90.b9.V(r3, r15) == r7) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C(j18.d59 r13, boolean r14, i88.cf r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.g7.C(j18.d59, boolean, i88.cf):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    public final ft D(String str) {
        ft ftVar;
        ft ftVar2 = (ft) this.L.getAndSet(null);
        if (ftVar2 == null) {
            return null;
        }
        if (str != null ? p70.q.H(ftVar2.D(), str) : false) {
            ftVar = ftVar2;
            if (!ftVar2.G()) {
                ftVar = null;
            }
        } else {
            ftVar = null;
        }
        if (ftVar != null) {
            return ftVar;
        }
        ftVar2.B();
        return null;
    }
}
