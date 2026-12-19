package f92;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes5.dex */
public final class b8 extends g51.g implements p69.j {
    public p69.b CJ;
    public p70.b6 CK;
    public p70.b7 CL;
    public p70.b7 CM;
    public p90.bd CN;
    public f60.dj CP;
    public long JX;
    public int JZ;
    public byte K0;
    public final /* synthetic */ bb K1;
    public final /* synthetic */ boolean K2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(bb bbVar, boolean z) {
        super(2, null);
        this.K1 = bbVar;
        this.K2 = z;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    public static final boolean K(p70.b7 b7Var, p70.b7 b7Var2, bb bbVar) {
        boolean z;
        d dVar = (d) b7Var.CF;
        if (dVar.C) {
            return true;
        }
        if (dVar.B <= 0) {
            return false;
        }
        dl dlVar = (dl) b7Var2.CF;
        if (dlVar == null) {
            z = bbVar.B.B2.K0;
        } else if (dlVar.D() || dlVar.B.equals("withdrawn")) {
            z = true;
        } else {
            LinkedHashSet linkedHashSet = cv.C;
            p51.k kVar = dlVar.G;
            z = false;
            if (p52.b2.BQ(linkedHashSet, kVar != null ? (String) kVar.CF : null)) {
                z = true;
            }
        }
        return !z;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00eb A[Catch: all -> 0x012c, TryCatch #4 {all -> 0x012c, blocks: (B:34:0x00e7, B:36:0x00eb, B:41:0x00f9), top: B:97:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f9 A[Catch: all -> 0x012c, TRY_LEAVE, TryCatch #4 {all -> 0x012c, blocks: (B:34:0x00e7, B:36:0x00eb, B:41:0x00f9), top: B:97:0x00e7 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x012f A[DONT_INVERT, PHI: r7 r10 r11 r12 r13 r14 r18 r32
      0x012f: PHI (r7v5 p90.bd) = (r7v1 p90.bd), (r7v6 p90.bd) binds: [B:40:0x00f7, B:46:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x012f: PHI (r10v5 f60.dj) = (r10v1 f60.dj), (r10v7 f60.dj) binds: [B:40:0x00f7, B:46:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x012f: PHI (r11v3 p69.b) = (r11v1 p69.b), (r11v4 p69.b) binds: [B:40:0x00f7, B:46:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x012f: PHI (r12v5 p70.b7) = (r12v2 p70.b7), (r12v6 p70.b7) binds: [B:40:0x00f7, B:46:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x012f: PHI (r13v4 p70.b7) = (r13v1 p70.b7), (r13v5 p70.b7) binds: [B:40:0x00f7, B:46:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x012f: PHI (r14v4 long) = (r14v2 long), (r14v5 long) binds: [B:40:0x00f7, B:46:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x012f: PHI (r18v4 p70.b6) = (r18v1 p70.b6), (r18v5 p70.b6) binds: [B:40:0x00f7, B:46:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x012f: PHI (r32v6 f60.dj) = (r32v4 f60.dj), (r32v8 f60.dj) binds: [B:40:0x00f7, B:46:0x0123] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x0131  */
    /* JADX WARN: Code duplicated, block: B:56:0x0134  */
    /* JADX WARN: Code duplicated, block: B:59:0x014d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0156  */
    /* JADX WARN: Code duplicated, block: B:66:0x0162  */
    /* JADX WARN: Code duplicated, block: B:68:0x0174 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x0175  */
    /* JADX WARN: Code duplicated, block: B:71:0x019a A[PHI: r3 r10 r11 r14
      0x019a: PHI (r3v8 int) = (r3v6 int), (r3v10 int) binds: [B:70:0x0198, B:10:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x019a: PHI (r10v8 f60.dj) = (r10v4 f60.dj), (r10v12 f60.dj) binds: [B:70:0x0198, B:10:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x019a: PHI (r11v5 p69.b) = (r11v2 p69.b), (r11v8 p69.b) binds: [B:70:0x0198, B:10:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x019a: PHI (r14v6 long) = (r14v3 long), (r14v9 long) binds: [B:70:0x0198, B:10:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0121, code lost:
    
        if (r32 != r23) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01c0, code lost:
    
        if (r32 == r23) goto L73;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:36:0x00eb, please report this as an issue */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f92.b8.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
