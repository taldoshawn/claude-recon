package f94;

import c61.cc8;
import c61.dp0;
import c61.f26;
import d98.dj6;
import f33.cb2;
import f44.dp;
import f60.g4;
import java.util.List;
import java.util.Map;
import p93.d1;

/* JADX INFO: loaded from: classes.dex */
public final class cm {
    public final d2.cn B;
    public final String C;
    public final q00.d D = new q00.d();
    public final d1 F = p93.v.D(p52.bb.CF);
    public boolean G;
    public volatile List H;

    public cm(d2.cn cnVar, String str) {
        this.B = cnVar;
        this.C = str;
    }

    public final f64.x B() {
        d2.cn cnVar = this.B;
        if (!((Boolean) ((dj6) cnVar.CH).invoke()).booleanValue()) {
            cnVar = null;
        }
        if (cnVar != null) {
            return (f64.x) cnVar.CG;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005f  */
    /* JADX WARN: Code duplicated, block: B:17:0x0061  */
    /* JADX WARN: Code duplicated, block: B:19:0x0065  */
    /* JADX WARN: Code duplicated, block: B:23:0x0083  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object C(g4 g4Var, dp dpVar) {
        d27.g gVar;
        d27.f fVar;
        Boolean bool;
        Object value;
        Object objB = dpVar.CG;
        p51.j.F(objB);
        boolean z = dpVar.CH;
        d1 d1Var = this.F;
        if (!z) {
            Boolean bool2 = (Boolean) ((Map) d1Var.getValue()).get(g4Var);
            if (bool2 != null) {
                return bool2;
            }
            f64.x xVarB = B();
            gVar = null;
            if (xVarB != null) {
                dpVar.CJ = g4Var;
                dpVar.CH = true;
                cc8 cc8Var = new cc8(g4Var.B, g4Var.C);
                objB = xVarB.B(new f26((String) null, (dp0) (0 == true ? 1 : 0), cc8Var, 11), new f64.v((byte) 2), new f64.v((byte) 3), new cb2(xVarB, dpVar, (byte) 16));
                p59.b bVar = p59.b.CF;
                if (objB == bVar) {
                    return bVar;
                }
            }
            if (gVar instanceof d27.f) {
                fVar = (d27.f) gVar;
            } else {
                fVar = null;
            }
            if (fVar != null) {
                return Boolean.FALSE;
            }
            bool = (Boolean) fVar.CG;
            bool.getClass();
            do {
                value = d1Var.getValue();
            } while (!d1Var.P(value, p52.bk.BL((Map) value, new p51.k(g4Var, bool))));
            return bool;
        }
        g4Var = (g4) dpVar.CJ;
        gVar = (d27.g) objB;
        if (gVar instanceof d27.f) {
            fVar = null;
        } else {
            fVar = (d27.f) gVar;
        }
        if (fVar != null) {
            return Boolean.FALSE;
        }
        bool = (Boolean) fVar.CG;
        bool.getClass();
        do {
            value = d1Var.getValue();
        } while (!d1Var.P(value, p52.bk.BL((Map) value, new p51.k(g4Var, bool))));
        return bool;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008e A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:28:0x0084, B:31:0x0089, B:33:0x008e, B:35:0x0092, B:37:0x0096, B:40:0x00ae, B:22:0x0066, B:24:0x006c, B:26:0x0071), top: B:59:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0091  */
    /* JADX WARN: Code duplicated, block: B:37:0x0096 A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:28:0x0084, B:31:0x0089, B:33:0x008e, B:35:0x0092, B:37:0x0096, B:40:0x00ae, B:22:0x0066, B:24:0x006c, B:26:0x0071), top: B:59:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae A[Catch: all -> 0x0087, TRY_LEAVE, TryCatch #1 {all -> 0x0087, blocks: (B:28:0x0084, B:31:0x0089, B:33:0x008e, B:35:0x0092, B:37:0x0096, B:40:0x00ae, B:22:0x0066, B:24:0x006c, B:26:0x0071), top: B:59:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00dc A[Catch: all -> 0x002a, PHI: r2 r3 r12
      0x00dc: PHI (r2v7 q00.b) = (r2v4 q00.b), (r2v13 q00.b) binds: [B:41:0x00da, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x00dc: PHI (r3v12 java.lang.Object) = (r3v8 java.lang.Object), (r3v0 java.lang.Object) binds: [B:41:0x00da, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE]
      0x00dc: PHI (r12v4 p69.j) = (r12v14 p69.j), (r12v15 p69.j) binds: [B:41:0x00da, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x002a, blocks: (B:12:0x002d, B:42:0x00dc, B:44:0x00e0, B:47:0x00e6, B:49:0x00ec, B:52:0x00fc, B:9:0x0025), top: B:60:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0 A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:12:0x002d, B:42:0x00dc, B:44:0x00e0, B:47:0x00e6, B:49:0x00ec, B:52:0x00fc, B:9:0x0025), top: B:60:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e6 A[Catch: all -> 0x002a, TryCatch #2 {all -> 0x002a, blocks: (B:12:0x002d, B:42:0x00dc, B:44:0x00e0, B:47:0x00e6, B:49:0x00ec, B:52:0x00fc, B:9:0x0025), top: B:60:0x000b }] */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
    
        if (r3 != r5) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f9, code lost:
    
        if (r12.invoke(r3, r13) == r5) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D(f34.tv r12, f66.b r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.cm.D(f34.tv, f66.b):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0075 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0077 A[Catch: all -> 0x001d, TryCatch #1 {all -> 0x001d, blocks: (B:7:0x0019, B:29:0x009a, B:10:0x0020, B:22:0x006c, B:25:0x0077, B:26:0x007f, B:32:0x00a0, B:33:0x00a5), top: B:37:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x007f A[Catch: all -> 0x001d, TRY_LEAVE, TryCatch #1 {all -> 0x001d, blocks: (B:7:0x0019, B:29:0x009a, B:10:0x0020, B:22:0x006c, B:25:0x0077, B:26:0x007f, B:32:0x00a0, B:33:0x00a5), top: B:37:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a0 A[Catch: all -> 0x001d, TRY_ENTER, TryCatch #1 {all -> 0x001d, blocks: (B:7:0x0019, B:29:0x009a, B:10:0x0020, B:22:0x006c, B:25:0x0077, B:26:0x007f, B:32:0x00a0, B:33:0x00a5), top: B:37:0x0009 }] */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0097, code lost:
    
        if (r10.invoke(r5, r11) == r4) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object F(java.util.List r9, f34.tv r10, f66.b r11) {
        /*
            r8 = this;
            java.lang.Object r3 = r11.CG
            p59.b r4 = p59.b.CF
            byte r5 = r11.CH
            r1 = 2
            r6 = 0
            r7 = 1
            if (r5 == 0) goto L36
            if (r5 == r7) goto L24
            java.lang.Object r2 = r11.CL
            q00.b r2 = (q00.b) r2
            java.lang.Object r10 = r11.CK
            p69.j r10 = (p69.j) r10
            p69.j r10 = (p69.j) r10
            if (r5 == r1) goto L20
            p51.j.F(r3)     // Catch: java.lang.Throwable -> L1d
            goto L9a
        L1d:
            r0 = move-exception
            goto La6
        L20:
            p51.j.F(r3)     // Catch: java.lang.Throwable -> L1d
            goto L6c
        L24:
            java.lang.Object r2 = r11.CL
            q00.b r2 = (q00.b) r2
            java.lang.Object r10 = r11.CK
            p69.j r10 = (p69.j) r10
            p69.j r10 = (p69.j) r10
            java.lang.Object r9 = r11.CJ
            java.util.List r9 = (java.util.List) r9
            p51.j.F(r3)
            goto L49
        L36:
            p51.j.F(r3)
            q00.d r2 = r8.D
            r11.CJ = r9
            r11.CK = r10
            r11.CL = r2
            r11.CH = r7
            java.lang.Object r0 = r2.B(r6, r11)
            if (r0 == r4) goto L99
        L49:
            f64.x r3 = r8.B()     // Catch: java.lang.Throwable -> L55
            if (r3 != 0) goto L57
            f60.dg r4 = new f60.dg     // Catch: java.lang.Throwable -> L55
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L55
            goto L9c
        L55:
            r0 = move-exception
            goto La6
        L57:
            r8.H = r6     // Catch: java.lang.Throwable -> L55
            java.lang.String r8 = r8.C     // Catch: java.lang.Throwable -> L55
            r11.CJ = r6     // Catch: java.lang.Throwable -> L55
            r0 = r10
            p69.j r0 = (p69.j) r0     // Catch: java.lang.Throwable -> L55
            r11.CK = r0     // Catch: java.lang.Throwable -> L55
            r11.CL = r2     // Catch: java.lang.Throwable -> L55
            r11.CH = r1     // Catch: java.lang.Throwable -> L55
            java.lang.Object r3 = r3.C(r8, r9, r11)     // Catch: java.lang.Throwable -> L55
            if (r3 == r4) goto L99
        L6c:
            d27.g r3 = (d27.g) r3     // Catch: java.lang.Throwable -> L1d
            int r0 = c68.p.B2(r3)     // Catch: java.lang.Throwable -> L1d
            r1 = -1
            if (r0 == r1) goto La0
            if (r0 == 0) goto L7f
            f60.dg r4 = new f60.dg     // Catch: java.lang.Throwable -> L1d
            d27.d r3 = (d27.d) r3     // Catch: java.lang.Throwable -> L1d
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L1d
            goto L9c
        L7f:
            f60.hh r5 = new f60.hh     // Catch: java.lang.Throwable -> L1d
            d27.f r3 = (d27.f) r3     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r0 = r3.CG     // Catch: java.lang.Throwable -> L1d
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L1d
            r5.<init>(r7, r0)     // Catch: java.lang.Throwable -> L1d
            r11.CJ = r6     // Catch: java.lang.Throwable -> L1d
            r11.CK = r6     // Catch: java.lang.Throwable -> L1d
            r11.CL = r2     // Catch: java.lang.Throwable -> L1d
            r0 = 3
            r11.CH = r0     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r11 = r10.invoke(r5, r11)     // Catch: java.lang.Throwable -> L1d
            if (r11 != r4) goto L9a
        L99:
            return r4
        L9a:
            f60.df r4 = f60.df.CH     // Catch: java.lang.Throwable -> L1d
        L9c:
            r2.S(r6)
            return r4
        La0:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Throwable -> L1d
            r0.<init>()     // Catch: java.lang.Throwable -> L1d
            throw r0     // Catch: java.lang.Throwable -> L1d
        La6:
            r2.S(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: f94.cm.F(java.util.List, f34.tv, f66.b):java.lang.Object");
    }
}
