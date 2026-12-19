package f92;

import d98.bb5;
import f34.kp;
import f88.hp;
import f88.jl;
import f88.jm;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes5.dex */
public final class ct extends q {
    public final f78.b2 CH;
    public final HashSet CJ;
    public final h9.cj CK;
    public boolean CL;
    public p51.k CM;
    public int CN;
    public Long CP;
    public f78.bm JX;
    public Long JZ;
    public boolean K0;
    public boolean K1;
    public final h9.cj K2;

    public ct(cj cjVar) {
        super(cjVar);
        this.CH = cjVar.H.V.C(cjVar.D);
        this.CJ = new HashSet();
        this.CK = h9.j.BH(null);
        this.K2 = h9.j.BH(Boolean.FALSE);
    }

    public static Object Z(String str, p69.g gVar, e82.b bVar) {
        Object obj = bVar.CH;
        try {
            if (bVar.CJ) {
                String str2 = bVar.CG;
                p51.j.F(obj);
                return obj;
            }
            p51.j.F(obj);
            bVar.CG = str;
            bVar.CJ = true;
            Object objInvoke = gVar.invoke(bVar);
            p59.b bVar2 = p59.b.CF;
            return objInvoke == bVar2 ? bVar2 : objInvoke;
        } catch (Throwable th) {
            p90.b9.X(bVar.getContext());
            if (th instanceof CancellationException) {
                return null;
            }
            f75.h.L("hub chat: " + str + " failed", th, p52.v.T("hub_background_job_fault", str));
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    public final Object B0(dl dlVar, f72.x xVar) {
        p51.k kVar;
        String str;
        boolean z;
        Object objZ = xVar.CG;
        p51.j.F(objZ);
        if (!xVar.CH) {
            if (dlVar != null && (kVar = dlVar.G) != null && (str = (String) kVar.CF) != null) {
                if (!cv.C.contains(str) || !V()) {
                    str = null;
                }
                if (str != null) {
                    boolean zC5 = p79.b5.C5(str, "cowork_", false);
                    hp hpVar = cv.B.contains(str) ? hp.CF : hp.CG;
                    if (zC5) {
                        b58.dv dvVar = dlVar.D;
                        z = p70.q.H(dvVar != null ? (String) dvVar.CK : null, "token_absent");
                    }
                    kp kpVar = new kp(this, new jm(hpVar, jl.CF, zC5, z), (byte) 19);
                    xVar.CH = true;
                    objZ = Z("a step-up", kpVar, new e82.b(this, xVar, (byte) 4));
                    p59.b bVar = p59.b.CF;
                    if (objZ == bVar) {
                        return bVar;
                    }
                }
            }
            return Boolean.FALSE;
        }
        return Boolean.valueOf(objZ == f78.bm.CF);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007d A[PHI: r2 r3 r7
      0x007d: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v2 java.lang.String) binds: [B:22:0x0061, B:26:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x007d: PHI (r3v1 long) = (r3v0 long), (r3v2 long) binds: [B:22:0x0061, B:26:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x007d: PHI (r7v4 int) = (r7v2 int), (r7v6 int) binds: [B:22:0x0061, B:26:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0080  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e7 A[PHI: r3 r14
      0x00e7: PHI (r3v4 long) = (r3v3 long), (r3v6 long) binds: [B:50:0x00e5, B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x00e7: PHI (r14v2 f88.jm) = (r14v1 f88.jm), (r14v4 f88.jm) binds: [B:50:0x00e5, B:11:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
    
        if (r6 != r11) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a2, code lost:
    
        if (r15 != r11) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f5, code lost:
    
        if (r6 == r11) goto L53;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:27:0x007d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x00bc, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B1(long r11, java.lang.String r13, f88.jm r14, d67.z r15) {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.ct.B1(long, java.lang.String, f88.jm, d67.z):java.lang.Object");
    }

    public final void B2(long j) {
        cj cjVar = (cj) this.CF;
        long j30 = cjVar.K().F - j;
        if (j30 > 0) {
            bm bmVar = new bm();
            bmVar.M(29);
            bmVar.P(j30);
            f88.g6.H(40, 0L, bmVar.L(), cjVar);
        }
    }

    @Override // f92.q
    public final void C() {
        Long l = ((cj) this.CF).H.T.C;
        if (!this.CL || l == null) {
            return;
        }
        long jLongValue = l.longValue();
        Long l52 = this.JZ;
        if (l52 == null || jLongValue != l52.longValue()) {
            this.JZ = l;
            cj cjVar = (cj) this.CF;
            long jLongValue2 = cjVar.K().F - l.longValue();
            if (jLongValue2 < 0) {
                jLongValue2 = 0;
            }
            cj cjVar2 = (cj) this.CF;
            int i = 0;
            if (cjVar2.J && ((Boolean) cjVar2.H.X.invoke()).booleanValue()) {
                i = 1;
            }
            bm bmVar = new bm();
            bmVar.M(20);
            bmVar.P(jLongValue2);
            bmVar.M(i);
            f88.g6.H(40, 0L, bmVar.L(), cjVar);
        }
    }

    @Override // f92.q
    public final void Q() {
        this.CL = true;
        cj cjVar = (cj) this.CF;
        int i = cjVar.F.MW() ? 2 : 1;
        bm bmVar = new bm();
        bmVar.M(0);
        bmVar.M(1);
        bmVar.M(d2.fn.X(i));
        f88.g6.H(40, 0L, bmVar.L(), cjVar);
        C();
        p90.b9.BF(cjVar.P, null, 0, new f43.q((Object) this, (byte) 11), 3);
    }

    public final boolean T() {
        return ((Boolean) this.K2.getValue()).booleanValue();
    }

    public final boolean V() {
        cj cjVar = (cj) this.CF;
        return ((f75.q) ((b64.q) cjVar.G.H).CH).BF() && ((Boolean) ((bb5) cjVar.G.K).invoke()).booleanValue();
    }

    public final void W() {
        gf gfVar = (gf) this.CG;
        f89.p.BV(gfVar, new f91.db((byte) 29));
        ListIterator listIterator = ((p84.b) gfVar.D()).listIterator(0);
        while (listIterator.hasNext()) {
            k kVar = (k) listIterator.next();
            boolean z = true;
            if (kVar.Z == null) {
                z = false;
            }
            kVar.Q = z;
        }
    }
}
