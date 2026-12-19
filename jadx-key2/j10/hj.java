package j10;

/* JADX INFO: loaded from: classes6.dex */
public abstract class hj {
    public static final long B;
    public static final long C;
    public static final long D;
    public static final /* synthetic */ int F = 0;

    static {
        p80.h hVar = p80.j.CG;
        p80.m mVar = p80.m.SECONDS;
        B = p80.l.W(2, mVar);
        C = p80.l.W(60, mVar);
        D = p80.l.W(5, mVar);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0071  */
    /* JADX WARN: Code duplicated, block: B:13:0x0088  */
    /* JADX WARN: Code duplicated, block: B:16:0x00e1 A[PHI: r2 r4 r8 r9 r10 r11 r12 r13 r14 r19 r21 r22
      0x00e1: PHI (r2v0 p70.b2) = (r2v5 p70.b2), (r2v8 p70.b2) binds: [B:15:0x00df, B:7:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x00e1: PHI (r4v1 java.lang.String) = (r4v2 java.lang.String), (r4v4 java.lang.String) binds: [B:15:0x00df, B:7:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x00e1: PHI (r8v1 p70.b6) = (r8v2 p70.b6), (r8v5 p70.b6) binds: [B:15:0x00df, B:7:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x00e1: PHI (r9v1 p69.g) = (r9v2 p69.g), (r9v4 p69.g) binds: [B:15:0x00df, B:7:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x00e1: PHI (r10v1 p69.g) = (r10v2 p69.g), (r10v4 p69.g) binds: [B:15:0x00df, B:7:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x00e1: PHI (r11v1 p69.k) = (r11v2 p69.k), (r11v4 p69.k) binds: [B:15:0x00df, B:7:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x00e1: PHI (r12v1 p69.g) = (r12v2 p69.g), (r12v4 p69.g) binds: [B:15:0x00df, B:7:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x00e1: PHI (r13v0 p70.b7) = (r13v1 p70.b7), (r13v2 p70.b7) binds: [B:15:0x00df, B:7:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x00e1: PHI (r14v1 p69.b) = (r14v2 p69.b), (r14v4 p69.b) binds: [B:15:0x00df, B:7:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x00e1: PHI (r19v1 long) = (r19v2 long), (r19v3 long) binds: [B:15:0x00df, B:7:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x00e1: PHI (r21v2 p69.g) = (r21v3 p69.g), (r21v5 p69.g) binds: [B:15:0x00df, B:7:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x00e1: PHI (r22v2 p74.f) = (r22v3 p74.f), (r22v5 p74.f) binds: [B:15:0x00df, B:7:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:20:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:22:0x0105  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x014c, code lost:
    
        if (r3 == r15) goto L25;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:11:0x0071, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x014c -> B:26:0x014f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object B(p69.b r14, java.lang.String r15, p69.g r16, p69.g r17, p74.f r18, p69.k r19, p69.g r20, p69.g r21, j10.hf r22) {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.hj.B(p69.b, java.lang.String, p69.g, p69.g, p74.f, p69.k, p69.g, p69.g, j10.hf):java.lang.Object");
    }

    public static Object C(p69.b bVar, String str, p69.g gVar, p69.g gVar2, g5.b9 b9Var, p69.g gVar3, p69.g gVar4, p58.f fVar, int i) {
        if ((i & 4) != 0) {
            gVar = new l((byte) 6);
        }
        if ((i & 8) != 0) {
            gVar2 = new d38.bv((byte) 28);
        }
        p74.d dVar = p74.f.CF;
        p69.k hgVar = b9Var;
        if ((i & 32) != 0) {
            hgVar = new hg(3, null);
        }
        return B(bVar, str, gVar, gVar2, dVar, hgVar, gVar3, gVar4, new hf(fVar));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    public static final g5.b9 D(g36.r rVar) {
        boolean z;
        p70.b2 b2Var = new p70.b2();
        byte b = 1;
        if (rVar != null) {
            z = g36.s.H(rVar);
        }
        b2Var.CF = z;
        return new g5.b9(rVar, b2Var, null, b);
    }
}
