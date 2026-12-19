package e32;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b9 extends g51.l implements p69.j {
    public k61.cm CF;
    public p70.b7 CG;
    public boolean CH;
    public byte CJ;
    public final /* synthetic */ m9[] CK;
    public final /* synthetic */ k61.h CL;
    public final /* synthetic */ boolean CM;
    public final /* synthetic */ m4.dt CN;
    public final /* synthetic */ bf CP;
    public final /* synthetic */ h9.c6 JX;
    public final /* synthetic */ Set JZ;
    public final /* synthetic */ h9.c6 K0;
    public final /* synthetic */ List K1;
    public final /* synthetic */ h9.c6 K2;
    public final /* synthetic */ boolean[] K3;
    public final /* synthetic */ p69.b K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9(m9[] m9VarArr, k61.h hVar, boolean z, m4.dt dtVar, bf bfVar, h9.c6 c6Var, Set set, h9.c6 c6Var2, List list, h9.c6 c6Var3, boolean[] zArr, p69.b bVar, p58.f fVar) {
        super(2, fVar);
        this.CK = m9VarArr;
        this.CL = hVar;
        this.CM = z;
        this.CN = dtVar;
        this.CP = bfVar;
        this.JX = c6Var;
        this.JZ = set;
        this.K0 = c6Var2;
        this.K1 = list;
        this.K2 = c6Var3;
        this.K3 = zArr;
        this.K4 = bVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        return new b9(this.CK, this.CL, this.CM, this.CN, this.CP, this.JX, this.JZ, this.K0, this.K1, this.K2, this.K3, this.K4, fVar);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009a A[DONT_INVERT, PHI: r9 r11
      0x009a: PHI (r9v5 boolean) = (r9v1 boolean), (r9v6 boolean) binds: [B:27:0x0082, B:31:0x0098] A[DONT_GENERATE, DONT_INLINE]
      0x009a: PHI (r11v4 k61.cm) = (r11v1 k61.cm), (r11v5 k61.cm) binds: [B:27:0x0082, B:31:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x009c  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b2 A[PHI: r9 r11 r30
      0x00b2: PHI (r9v4 boolean) = (r9v5 boolean), (r9v9 boolean) binds: [B:34:0x00b0, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x00b2: PHI (r11v3 k61.cm) = (r11v4 k61.cm), (r11v6 k61.cm) binds: [B:34:0x00b0, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x00b2: PHI (r30v5 java.lang.Object) = (r30v6 java.lang.Object), (r30v0 java.lang.Object) binds: [B:34:0x00b0, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3 A[DONT_INVERT, PHI: r9 r11
      0x00d3: PHI (r9v3 boolean) = (r9v4 boolean), (r9v5 boolean) binds: [B:36:0x00ba, B:32:0x009a] A[DONT_GENERATE, DONT_INLINE]
      0x00d3: PHI (r11v2 k61.cm) = (r11v3 k61.cm), (r11v4 k61.cm) binds: [B:36:0x00ba, B:32:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x0121 A[PHI: r9 r13
      0x0121: PHI (r9v7 boolean) = (r9v3 boolean), (r9v12 boolean) binds: [B:45:0x011f, B:14:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0121: PHI (r13v2 p70.b7) = (r13v1 p70.b7), (r13v5 p70.b7) binds: [B:45:0x011f, B:14:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0129  */
    /* JADX WARN: Code duplicated, block: B:50:0x012c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:54:0x0138  */
    /* JADX WARN: Code duplicated, block: B:57:0x0160 A[PHI: r9
      0x0160: PHI (r9v8 boolean) = (r9v7 boolean), (r9v7 boolean), (r9v13 boolean) binds: [B:47:0x0125, B:56:0x015e, B:13:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:60:0x0179 A[PHI: r9
      0x0179: PHI (r9v2 boolean) = (r9v1 boolean), (r9v6 boolean) binds: [B:26:0x0080, B:31:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x018e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x018f A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0090, code lost:
    
        if (r30 != r10) goto L30;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:52:0x0130, please report this as an issue */
    @Override // p60.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e32.b9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
