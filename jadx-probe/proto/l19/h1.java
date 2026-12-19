package l19;

import com.anthropic.voice.internal.support.SilentException;
import d98.d63;
import j84.bs2;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class h1 {
    public final j9 B;
    public final j83.s6 C;
    public final p69.g D;
    public boolean F;
    public boolean G;
    public volatile boolean H;
    public volatile long J;
    public volatile Long K;
    public volatile boolean L;
    public volatile boolean M;
    public volatile boolean P;
    public volatile boolean Q;
    public volatile boolean R;
    public volatile gt S;
    public volatile boolean T;
    public volatile boolean W;
    public final AtomicLong N = new AtomicLong(0);
    public final q00.d V = new q00.d();
    public volatile int X = 1;

    public h1(j9 j9Var, j83.s6 s6Var, p69.g gVar) {
        this.B = j9Var;
        this.C = s6Var;
        this.D = gVar;
    }

    public static /* synthetic */ boolean BS(h1 h1Var, gs gsVar, int i) {
        boolean z = (i & 1) != 0;
        if ((i & 2) != 0) {
            gsVar = new gs((byte) 6);
        }
        return h1Var.BR(z, gsVar, new l10.f((byte) 18));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0023  */
    public static void F(h1 h1Var, boolean z, boolean z8, int i) {
        boolean z10;
        b91 b91Var;
        boolean z11 = (i & 2) == 0;
        boolean z12 = (i & 4) != 0;
        if ((i & 8) != 0) {
            z8 = false;
        }
        j9 j9Var = h1Var.B;
        h1Var.P = false;
        if (z11) {
            z10 = true;
        } else {
            z10 = false;
            if (!z && j9Var.JJ().K7) {
                z10 = true;
            }
        }
        boolean z13 = ((r5) j9Var.LF).B3 == r2.CG;
        if (z) {
            h1Var.B(z8);
            j9Var.MW(new d63(z10, z13, (byte) 8), false);
            ((r5) j9Var.LF).R(z10);
        } else {
            j9Var.MW(new k14.c((byte) 11, z13), false);
            r5 r5Var = (r5) j9Var.LF;
            if (z12) {
                r5Var.X(z10);
            } else {
                r5Var.R(z10);
            }
        }
        j9Var.L9.setEnabled(false);
        gq gqVar = j9Var.CM.B;
        synchronized (gqVar) {
            if (gqVar.H4() && !j9Var.K4()) {
                j9Var.B5(true);
            }
        }
        if (z12) {
            j9Var.MR(1);
            if ((!z10 && !j9Var.K4()) || (j9Var.J4() instanceof g9) || (b91Var = j9Var.M0) == null) {
                return;
            }
            b91Var.HF();
        }
    }

    public static Object L(h1 h1Var, p80.j jVar, g51.f fVar) {
        return h1Var.K(jVar, false, false, new l10.f((byte) 20), new e37.b8(h1Var, fVar, (byte) 3));
    }

    public final void B(boolean z) {
        j9 j9Var = this.B;
        this.W = true;
        j9Var.HF();
        ((p92.k) j9Var.LZ.CH).G(k0.CH);
        if (z || this.X == 3) {
            return;
        }
        j9Var.K7.P(l20.v.INSTANCE);
    }

    public final boolean B1(long j) {
        if (this.F) {
            return false;
        }
        j9 j9Var = this.B;
        return j9Var.JJ().K2 && !j9Var.J5() && j9Var.KJ.B() - j <= 10000;
    }

    public final boolean B2() {
        j9 j9Var = this.B;
        return ((!j9Var.JJ().K4 && !this.P) || j9Var.JJ().JX || j9Var.JJ().JZ || j9Var.JJ().K1) ? false : true;
    }

    public final boolean B3() {
        j9 j9Var = this.B;
        return j9Var.JJ().JZ && j9Var.JJ().K0 && !j9Var.JJ().K1;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e4, code lost:
    
        if (J(new l19.gx(r14, r16, (byte) 0)) == r8) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f2, code lost:
    
        if (r0.B(r16) == r8) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B4(l20.d5 r15, j84.bs2 r16) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.h1.B4(l20.d5, j84.bs2):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    public final Object B5(l20.cf cfVar, k01.t tVar) {
        q00.d dVar;
        boolean z;
        Object obj = tVar.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        try {
            if (!tVar.CH) {
                if (this.S != null) {
                    dVar = this.V;
                    tVar.CJ = cfVar;
                    tVar.CK = dVar;
                    tVar.CH = true;
                    if (dVar.B(null, tVar) == bVar) {
                        return bVar;
                    }
                }
                return Boolean.valueOf(z);
            }
            dVar = (q00.d) tVar.CK;
            cfVar = (l20.cf) tVar.CJ;
            gt gtVar = this.S;
            if (gtVar != null) {
                z = gtVar.C.add(cfVar);
            }
            dVar.S(null);
            boolean z8 = z;
            return Boolean.valueOf(z8);
        } catch (Throwable th) {
            dVar.S(null);
            throw th;
        }
    }

    public final Object B6(l20.cf cfVar, p58.f fVar) {
        return B5(cfVar, new k01.t(this, fVar, (byte) 12));
    }

    public final void B7(l20.bd bdVar) {
        l35.b7 b7Var = l35.b7.ServerFatal;
        j9 j9Var = this.B;
        l20.c4 c4Var = bdVar.B;
        if (c4Var == null) {
            SilentException.C(new SilentException("Voice call: Unknown error type (" + c4Var + ") from the server"), 0, 3);
            j9.KN(j9Var, f1.C("server_error_unknown", null), "server_error_unknown", b7Var, null, null, null, 56);
            return;
        }
        if (!(c4Var instanceof l20.c3)) {
            l20.c2 c2Var = (l20.c2) c4Var;
            String str = c2Var.B;
            j9.KN(j9Var, str.equals("auth_error") ? f0.CH : f1.C(str, c2Var.C), str, b7Var, null, null, null, 56);
            return;
        }
        this.M = true;
        l20.c3 c3Var = (l20.c3) c4Var;
        if (bd6.BN(c3Var.B) == 1) {
            this.P = false;
        }
        j9Var.MW(new gs((byte) 5), false);
        if (this.N.getAndSet(0L) != 0) {
            p90.cx cxVar = j9Var.N9;
            if (cxVar != null) {
                cxVar.J(null);
            }
            j9Var.N9 = null;
            BF();
        }
        Set set = jn.C;
        j9Var.KP(bd6.K(c3Var.B, c3Var.C), c3Var.B, l35.b7.ServerTemporary, true);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:20:0x006e  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0087, code lost:
    
        if (r5.S(r13, new k51.h1(r5, r14, (byte) 2)) == r6) goto L23;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x0062, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B8(l20.bq r13, k51.hl r14) {
        /*
            r12 = this;
            l19.r2 r7 = l19.r2.CG
            p51.b2 r8 = p51.b2.B
            java.lang.Object r0 = r14.CH
            p59.b r6 = p59.b.CF
            p51.j.F(r0)
            byte r0 = r14.CJ
            r9 = 1
            r10 = 0
            if (r0 == 0) goto L1e
            if (r0 == r9) goto La9
            boolean r4 = r14.CG
            java.lang.Object r3 = r14.CL
            l19.j9 r3 = (l19.j9) r3
            java.lang.Object r13 = r14.CK
            l20.bq r13 = (l20.bq) r13
            goto L8a
        L1e:
            l19.j9 r3 = r12.B
            l20.br r0 = r13.B
            java.lang.String r0 = r0.B
            java.lang.String r1 = "conversation_ready"
            boolean r0 = p70.q.H(r0, r1)
            r11 = 2
            if (r0 != 0) goto L62
            p70.b2 r4 = new p70.b2
            r4.<init>()
            boolean r0 = r12.Z()
            r2 = 0
            if (r0 == 0) goto L46
            java.util.Set r0 = l19.h2.D
            l20.br r1 = r13.B
            java.lang.String r1 = r1.B
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L46
            r2 = 1
        L46:
            f71.d r0 = new f71.d
            r0.<init>(r2, r4, r11)
            r3.MW(r0, r10)
            boolean r0 = r4.CF
            if (r0 == 0) goto L62
            l19.wv r0 = r3.LF
            r14.CK = r10
            r14.CL = r10
            r14.CJ = r9
            l19.r5 r0 = (l19.r5) r0
            r0.T(r13)
            if (r8 != r6) goto La9
            goto L89
        L62:
            r12.X()
            l19.wv r0 = r3.LF
            l19.r5 r0 = (l19.r5) r0
            l19.r2 r0 = r0.B3
            r4 = 0
            if (r0 != r7) goto L6f
            r4 = 1
        L6f:
            l19.wv r5 = r3.LF
            r14.CK = r13
            r14.CL = r3
            r14.CG = r4
            r14.CJ = r11
            l19.r5 r5 = (l19.r5) r5
            r5.getClass()
            k51.h1 r0 = new k51.h1
            r0.<init>(r5, r14, r11)
            java.lang.Object r0 = r5.S(r13, r0)
            if (r0 != r6) goto L8a
        L89:
            return r6
        L8a:
            l19.wv r0 = r3.LF
            l19.r5 r0 = (l19.r5) r0
            l19.r2 r0 = r0.B3
            if (r0 != r7) goto L9b
            if (r4 != 0) goto L9b
            r12.L = r10
            r12.M = r10
            r12.H()
        L9b:
            l20.br r0 = r13.B
            java.lang.String r0 = r0.B
            java.lang.String r1 = "message_start"
            boolean r0 = p70.q.H(r0, r1)
            if (r0 == 0) goto La9
            r12.R = r9
        La9:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.h1.B8(l20.bq, k51.hl):java.lang.Object");
    }

    public final Object B9(l20.bq bqVar, p58.f fVar) {
        return B8(bqVar, new k51.hl(this, fVar, (byte) 5));
    }

    public final void BB() {
        j9 j9Var = this.B;
        if (this.Q && !this.P && BS(this, new gs((byte) 8), 4)) {
            j9Var.M1.H2();
            b91 b91Var = j9Var.M0;
            if (b91Var != null) {
                b91Var.H2();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0079 A[PHI: r3
      0x0079: PHI (r3v5 l19.j9) = (r3v1 l19.j9), (r3v6 l19.j9) binds: [B:17:0x004f, B:30:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x007c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00da  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:71:0x010f  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        if (r4.B(null, r12) != r6) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0097, code lost:
    
        if (r3 != r6) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0100, code lost:
    
        if (r3.B(null, r12) == r6) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BC(k51.hl r12) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.h1.BC(k51.hl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0288 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:106:0x028a A[Catch: all -> 0x0230, TryCatch #0 {all -> 0x0230, blocks: (B:126:0x02f9, B:55:0x0196, B:59:0x01a9, B:61:0x01b0, B:63:0x01b4, B:65:0x01bc, B:67:0x01c4, B:74:0x01d4, B:76:0x01db, B:78:0x01e2, B:81:0x01fe, B:83:0x0204, B:85:0x020b, B:88:0x0220, B:90:0x0224, B:93:0x022c, B:97:0x0235, B:98:0x0243, B:100:0x024b, B:101:0x024c, B:107:0x0290, B:109:0x02af, B:111:0x02b6, B:120:0x02ce, B:122:0x02d0, B:123:0x02d1, B:124:0x02d2, B:127:0x02fe, B:103:0x0286, B:104:0x0287, B:106:0x028a, B:53:0x016a, B:99:0x0244, B:112:0x02b7, B:114:0x02bb, B:116:0x02c1), top: B:192:0x016a, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x02af A[Catch: all -> 0x0230, TryCatch #0 {all -> 0x0230, blocks: (B:126:0x02f9, B:55:0x0196, B:59:0x01a9, B:61:0x01b0, B:63:0x01b4, B:65:0x01bc, B:67:0x01c4, B:74:0x01d4, B:76:0x01db, B:78:0x01e2, B:81:0x01fe, B:83:0x0204, B:85:0x020b, B:88:0x0220, B:90:0x0224, B:93:0x022c, B:97:0x0235, B:98:0x0243, B:100:0x024b, B:101:0x024c, B:107:0x0290, B:109:0x02af, B:111:0x02b6, B:120:0x02ce, B:122:0x02d0, B:123:0x02d1, B:124:0x02d2, B:127:0x02fe, B:103:0x0286, B:104:0x0287, B:106:0x028a, B:53:0x016a, B:99:0x0244, B:112:0x02b7, B:114:0x02bb, B:116:0x02c1), top: B:192:0x016a, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x02b6 A[Catch: all -> 0x0230, TRY_LEAVE, TryCatch #0 {all -> 0x0230, blocks: (B:126:0x02f9, B:55:0x0196, B:59:0x01a9, B:61:0x01b0, B:63:0x01b4, B:65:0x01bc, B:67:0x01c4, B:74:0x01d4, B:76:0x01db, B:78:0x01e2, B:81:0x01fe, B:83:0x0204, B:85:0x020b, B:88:0x0220, B:90:0x0224, B:93:0x022c, B:97:0x0235, B:98:0x0243, B:100:0x024b, B:101:0x024c, B:107:0x0290, B:109:0x02af, B:111:0x02b6, B:120:0x02ce, B:122:0x02d0, B:123:0x02d1, B:124:0x02d2, B:127:0x02fe, B:103:0x0286, B:104:0x0287, B:106:0x028a, B:53:0x016a, B:99:0x0244, B:112:0x02b7, B:114:0x02bb, B:116:0x02c1), top: B:192:0x016a, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x02bb A[Catch: all -> 0x02cc, TryCatch #3 {, blocks: (B:112:0x02b7, B:114:0x02bb, B:116:0x02c1), top: B:196:0x02b7, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x02fe A[Catch: all -> 0x0230, TRY_LEAVE, TryCatch #0 {all -> 0x0230, blocks: (B:126:0x02f9, B:55:0x0196, B:59:0x01a9, B:61:0x01b0, B:63:0x01b4, B:65:0x01bc, B:67:0x01c4, B:74:0x01d4, B:76:0x01db, B:78:0x01e2, B:81:0x01fe, B:83:0x0204, B:85:0x020b, B:88:0x0220, B:90:0x0224, B:93:0x022c, B:97:0x0235, B:98:0x0243, B:100:0x024b, B:101:0x024c, B:107:0x0290, B:109:0x02af, B:111:0x02b6, B:120:0x02ce, B:122:0x02d0, B:123:0x02d1, B:124:0x02d2, B:127:0x02fe, B:103:0x0286, B:104:0x0287, B:106:0x028a, B:53:0x016a, B:99:0x0244, B:112:0x02b7, B:114:0x02bb, B:116:0x02c1), top: B:192:0x016a, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0309  */
    /* JADX WARN: Code duplicated, block: B:132:0x031d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0329  */
    /* JADX WARN: Code duplicated, block: B:136:0x033a  */
    /* JADX WARN: Code duplicated, block: B:137:0x0349  */
    /* JADX WARN: Code duplicated, block: B:138:0x034b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x034d  */
    /* JADX WARN: Code duplicated, block: B:143:0x0372  */
    /* JADX WARN: Code duplicated, block: B:147:0x0397  */
    /* JADX WARN: Code duplicated, block: B:156:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:160:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:162:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:164:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:168:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:170:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:172:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:174:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:176:0x0400  */
    /* JADX WARN: Code duplicated, block: B:178:0x0423  */
    /* JADX WARN: Code duplicated, block: B:181:0x0436  */
    /* JADX WARN: Code duplicated, block: B:182:0x0451  */
    /* JADX WARN: Code duplicated, block: B:184:0x0454  */
    /* JADX WARN: Code duplicated, block: B:194:0x0244 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x02b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x0398 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x012b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0141  */
    /* JADX WARN: Code duplicated, block: B:55:0x0196 A[Catch: all -> 0x0230, PHI: r3 r4 r5 r9 r11 r12 r13 r14 r15 r27
      0x0196: PHI (r3v7 q00.b) = (r3v5 q00.b), (r3v20 q00.b) binds: [B:54:0x0194, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0196: PHI (r4v9 l19.nf) = (r4v8 l19.nf), (r4v15 l19.nf) binds: [B:54:0x0194, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0196: PHI (r5v2 p70.b2) = (r5v1 p70.b2), (r5v17 p70.b2) binds: [B:54:0x0194, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0196: PHI (r9v3 l19.gv) = (r9v19 l19.gv), (r9v20 l19.gv) binds: [B:54:0x0194, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0196: PHI (r11v4 l19.nf) = (r11v3 l19.nf), (r11v10 l19.nf) binds: [B:54:0x0194, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0196: PHI (r12v2 l20.d4) = (r12v1 l20.d4), (r12v7 l20.d4) binds: [B:54:0x0194, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0196: PHI (r13v2 boolean) = (r13v1 boolean), (r13v6 boolean) binds: [B:54:0x0194, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0196: PHI (r14v2 boolean) = (r14v1 boolean), (r14v8 boolean) binds: [B:54:0x0194, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0196: PHI (r15v2 java.lang.String) = (r15v1 java.lang.String), (r15v8 java.lang.String) binds: [B:54:0x0194, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE]
      0x0196: PHI (r27v2 java.lang.Integer) = (r27v1 java.lang.Integer), (r27v8 java.lang.Integer) binds: [B:54:0x0194, B:19:0x006d] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0230, blocks: (B:126:0x02f9, B:55:0x0196, B:59:0x01a9, B:61:0x01b0, B:63:0x01b4, B:65:0x01bc, B:67:0x01c4, B:74:0x01d4, B:76:0x01db, B:78:0x01e2, B:81:0x01fe, B:83:0x0204, B:85:0x020b, B:88:0x0220, B:90:0x0224, B:93:0x022c, B:97:0x0235, B:98:0x0243, B:100:0x024b, B:101:0x024c, B:107:0x0290, B:109:0x02af, B:111:0x02b6, B:120:0x02ce, B:122:0x02d0, B:123:0x02d1, B:124:0x02d2, B:127:0x02fe, B:103:0x0286, B:104:0x0287, B:106:0x028a, B:53:0x016a, B:99:0x0244, B:112:0x02b7, B:114:0x02bb, B:116:0x02c1), top: B:192:0x016a, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x01a3 A[Catch: all -> 0x0054, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0054, blocks: (B:14:0x004f, B:19:0x006d, B:57:0x01a3), top: B:193:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01a9 A[Catch: all -> 0x0230, TRY_ENTER, TryCatch #0 {all -> 0x0230, blocks: (B:126:0x02f9, B:55:0x0196, B:59:0x01a9, B:61:0x01b0, B:63:0x01b4, B:65:0x01bc, B:67:0x01c4, B:74:0x01d4, B:76:0x01db, B:78:0x01e2, B:81:0x01fe, B:83:0x0204, B:85:0x020b, B:88:0x0220, B:90:0x0224, B:93:0x022c, B:97:0x0235, B:98:0x0243, B:100:0x024b, B:101:0x024c, B:107:0x0290, B:109:0x02af, B:111:0x02b6, B:120:0x02ce, B:122:0x02d0, B:123:0x02d1, B:124:0x02d2, B:127:0x02fe, B:103:0x0286, B:104:0x0287, B:106:0x028a, B:53:0x016a, B:99:0x0244, B:112:0x02b7, B:114:0x02bb, B:116:0x02c1), top: B:192:0x016a, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01b0 A[Catch: all -> 0x0230, TryCatch #0 {all -> 0x0230, blocks: (B:126:0x02f9, B:55:0x0196, B:59:0x01a9, B:61:0x01b0, B:63:0x01b4, B:65:0x01bc, B:67:0x01c4, B:74:0x01d4, B:76:0x01db, B:78:0x01e2, B:81:0x01fe, B:83:0x0204, B:85:0x020b, B:88:0x0220, B:90:0x0224, B:93:0x022c, B:97:0x0235, B:98:0x0243, B:100:0x024b, B:101:0x024c, B:107:0x0290, B:109:0x02af, B:111:0x02b6, B:120:0x02ce, B:122:0x02d0, B:123:0x02d1, B:124:0x02d2, B:127:0x02fe, B:103:0x0286, B:104:0x0287, B:106:0x028a, B:53:0x016a, B:99:0x0244, B:112:0x02b7, B:114:0x02bb, B:116:0x02c1), top: B:192:0x016a, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:83:0x0204 A[Catch: all -> 0x0230, TryCatch #0 {all -> 0x0230, blocks: (B:126:0x02f9, B:55:0x0196, B:59:0x01a9, B:61:0x01b0, B:63:0x01b4, B:65:0x01bc, B:67:0x01c4, B:74:0x01d4, B:76:0x01db, B:78:0x01e2, B:81:0x01fe, B:83:0x0204, B:85:0x020b, B:88:0x0220, B:90:0x0224, B:93:0x022c, B:97:0x0235, B:98:0x0243, B:100:0x024b, B:101:0x024c, B:107:0x0290, B:109:0x02af, B:111:0x02b6, B:120:0x02ce, B:122:0x02d0, B:123:0x02d1, B:124:0x02d2, B:127:0x02fe, B:103:0x0286, B:104:0x0287, B:106:0x028a, B:53:0x016a, B:99:0x0244, B:112:0x02b7, B:114:0x02bb, B:116:0x02c1), top: B:192:0x016a, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0224 A[Catch: all -> 0x0230, TryCatch #0 {all -> 0x0230, blocks: (B:126:0x02f9, B:55:0x0196, B:59:0x01a9, B:61:0x01b0, B:63:0x01b4, B:65:0x01bc, B:67:0x01c4, B:74:0x01d4, B:76:0x01db, B:78:0x01e2, B:81:0x01fe, B:83:0x0204, B:85:0x020b, B:88:0x0220, B:90:0x0224, B:93:0x022c, B:97:0x0235, B:98:0x0243, B:100:0x024b, B:101:0x024c, B:107:0x0290, B:109:0x02af, B:111:0x02b6, B:120:0x02ce, B:122:0x02d0, B:123:0x02d1, B:124:0x02d2, B:127:0x02fe, B:103:0x0286, B:104:0x0287, B:106:0x028a, B:53:0x016a, B:99:0x0244, B:112:0x02b7, B:114:0x02bb, B:116:0x02c1), top: B:192:0x016a, inners: #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x022a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x0235 A[Catch: all -> 0x0230, TryCatch #0 {all -> 0x0230, blocks: (B:126:0x02f9, B:55:0x0196, B:59:0x01a9, B:61:0x01b0, B:63:0x01b4, B:65:0x01bc, B:67:0x01c4, B:74:0x01d4, B:76:0x01db, B:78:0x01e2, B:81:0x01fe, B:83:0x0204, B:85:0x020b, B:88:0x0220, B:90:0x0224, B:93:0x022c, B:97:0x0235, B:98:0x0243, B:100:0x024b, B:101:0x024c, B:107:0x0290, B:109:0x02af, B:111:0x02b6, B:120:0x02ce, B:122:0x02d0, B:123:0x02d1, B:124:0x02d2, B:127:0x02fe, B:103:0x0286, B:104:0x0287, B:106:0x028a, B:53:0x016a, B:99:0x0244, B:112:0x02b7, B:114:0x02bb, B:116:0x02c1), top: B:192:0x016a, inners: #2, #3 }] */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02f7, code lost:
    
        if (r1.HB(new l19.hk(r1, r30, (byte) 1)) != r16) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x036c, code lost:
    
        if (r3.B(r30) != r16) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0476, code lost:
    
        if (BP(r3, new l19.gx(r25, r30, (byte) 2)) == r16) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c5, code lost:
    
        if (BP(r3, new l19.gx(r25, r30, (byte) 2)) == r16) goto L187;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:176:0x0400, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:182:0x0451, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v121 */
    /* JADX WARN: Type inference failed for: r0v132 */
    /* JADX WARN: Type inference failed for: r0v135 */
    /* JADX WARN: Type inference failed for: r9v13, types: [l19.gv] */
    /* JADX WARN: Type inference failed for: r9v5, types: [l19.gv, l19.j9] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BD(l20.d4 r26, java.lang.Integer r27, boolean r28, java.lang.String r29, l19.gz r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.h1.BD(l20.d4, java.lang.Integer, boolean, java.lang.String, l19.gz):java.lang.Object");
    }

    public final void BF() {
        j9 j9Var = this.B;
        if (j9Var.JJ().JX || j9Var.JJ().JZ || j9Var.JJ().K1 || j9Var.JJ().K4 || this.P) {
            return;
        }
        l28.bf bfVar = l28.bc_.B;
        l28.bc_.B("Voice call: no reply after an ignored transcript_empty, turn rewound", new l28.bd[0], "Log");
        BS(this, null, 7);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006a, code lost:
    
        if (r3.B(null, r12) == r6) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [l19.gv] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, l19.j9] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BG(boolean r11, k51.hl r12) {
        /*
            r10 = this;
            java.lang.Object r0 = r12.CH
            p59.b r6 = p59.b.CF
            p51.j.F(r0)
            byte r0 = r12.CJ
            r7 = 1
            r8 = 0
            r9 = 2
            if (r0 == 0) goto L20
            boolean r11 = r12.CG
            if (r0 == r7) goto L1b
            java.lang.Object r3 = r12.CL
            q00.d r3 = (q00.d) r3
            java.lang.Object r0 = r12.CK
            l19.gv r0 = (l19.gv) r0
            goto L6d
        L1b:
            java.lang.Object r0 = r12.CK
            l19.gv r0 = (l19.gv) r0
            goto L5c
        L20:
            l19.j9 r0 = r10.B
            if (r11 == 0) goto L36
            l19.b91 r3 = r0.M0
            if (r3 == 0) goto L39
            monitor-enter(r3)
            l19.b43 r1 = r3.KF     // Catch: java.lang.Throwable -> L33
            boolean r1 = r1.B0()     // Catch: java.lang.Throwable -> L33
            monitor-exit(r3)
            if (r1 != r7) goto L39
            goto L36
        L33:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L36:
            r0.MR(r9)
        L39:
            l19.wf r3 = r0.LR
            if (r3 == 0) goto L47
            if (r11 == 0) goto L42
            l19.w0 r1 = l19.w0.CH
            goto L44
        L42:
            l19.w0 r1 = l19.w0.CG
        L44:
            r3.H2(r1)
        L47:
            r12.CK = r0
            r12.CG = r11
            r12.CJ = r7
            r4 = r12
            r1 = 0
            r2 = 0
            r3 = 0
            r5 = 6
            java.lang.Object r1 = l19.j9.JT(r0, r1, r2, r3, r4, r5)
            if (r1 == r6) goto L5a
            p51.b2 r1 = p51.b2.B
        L5a:
            if (r1 == r6) goto L6c
        L5c:
            q00.d r3 = r10.V
            r12.CK = r0
            r12.CL = r3
            r12.CG = r11
            r12.CJ = r9
            java.lang.Object r12 = r3.B(r8, r12)
            if (r12 != r6) goto L6d
        L6c:
            return r6
        L6d:
            r10.N()     // Catch: java.lang.Throwable -> La7
            r3.S(r8)
            r10.P = r8
            r1 = r0
            l19.j9 r1 = (l19.j9) r1
            j84.b52 r1 = r1.KH
            l19.j9 r0 = (l19.j9) r0
            l19.k4 r2 = r0.JJ()
            boolean r2 = r2.K1
            r2 = r2 ^ r7
            r1.B0(r2)
            l19.gs r1 = new l19.gs
            r1.<init>(r8)
            r0.MW(r1, r8)
            l19.wv r1 = r0.LF
            l19.r5 r1 = (l19.r5) r1
            r1.X(r7)
            l19.gg r1 = r0.J4()
            boolean r1 = r1 instanceof l19.g9
            if (r1 != 0) goto La4
            l19.b91 r0 = r0.M0
            if (r0 == 0) goto La4
            r0.HF()
        La4:
            p51.b2 r0 = p51.b2.B
            return r0
        La7:
            r0 = move-exception
            r3.S(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.h1.BG(boolean, k51.hl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01be A[PHI: r14
      0x01be: PHI (r14v3 l20.c9) = (r14v2 l20.c9), (r14v2 l20.c9), (r14v4 l20.c9) binds: [B:98:0x0197, B:100:0x01a1, B:104:0x01b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:110:0x01d2 A[PHI: r5 r14
      0x01d2: PHI (r5v7 java.lang.Object) = (r5v6 java.lang.Object), (r5v0 java.lang.Object) binds: [B:109:0x01d0, B:13:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x01d2: PHI (r14v5 l20.c9) = (r14v3 l20.c9), (r14v14 l20.c9) binds: [B:109:0x01d0, B:13:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x01da  */
    /* JADX WARN: Code duplicated, block: B:172:0x031b A[PHI: r5 r14
      0x031b: PHI (r5v14 boolean) = (r5v12 boolean), (r5v15 boolean) binds: [B:171:0x0319, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE]
      0x031b: PHI (r14v6 l20.c9) = (r14v5 l20.c9), (r14v16 l20.c9) binds: [B:171:0x0319, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:176:0x0328 A[Catch: all -> 0x0358, TRY_LEAVE, TryCatch #1 {, blocks: (B:174:0x0322, B:176:0x0328), top: B:203:0x0322 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0335  */
    /* JADX WARN: Code duplicated, block: B:203:0x0322 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b0, code lost:
    
        if (r3.B(null, r15) != r4) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0246, code lost:
    
        if (r0.CF != false) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0352, code lost:
    
        if (p51.b2.B == r4) goto L183;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BH(l20.c9 r14, k51.hl r15) {
        /*
            Method dump skipped, instruction units count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.h1.BH(l20.c9, k51.hl):java.lang.Object");
    }

    public final void BJ(boolean z) {
        j9 j9Var = this.B;
        if (!j9Var.JJ().K4 || j9Var.JJ().K1) {
            return;
        }
        if (z) {
            F(this, false, false, 14);
        } else {
            this.P = true;
            j9Var.MW(new l04.fl((byte) 28), false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007b  */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        if (P(new j83.qb(r9, r10, r1)) == r4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0068, code lost:
    
        if (BZ(new l19.h0(r9, r10, (byte) 1)) == r4) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BK(l19.h0 r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r10.CG
            p59.b r4 = p59.b.CF
            p51.j.F(r0)
            byte r0 = r10.CJ
            r1 = 29
            r2 = 1
            r6 = 0
            if (r0 == 0) goto L16
            java.lang.Object r3 = r10.CK
            l19.j9 r3 = (l19.j9) r3
            if (r0 == r2) goto La9
            goto L6b
        L16:
            l19.j9 r3 = r9.B
            l19.k4 r0 = r3.JJ()
            boolean r0 = r0.K1
            if (r0 != 0) goto La9
            r9.H()
            r9.P = r6
            r7 = 0
            r9.J = r7
            r9.K = r6
            l19.k4 r0 = r3.JJ()
            boolean r0 = r0.K0
            if (r0 == 0) goto L52
            l19.b91 r3 = r3.M0
            if (r3 == 0) goto L42
            monitor-enter(r3)
            l19.b43 r0 = r3.KF     // Catch: java.lang.Throwable -> L3f
            r0.V()     // Catch: java.lang.Throwable -> L3f
            monitor-exit(r3)
            goto L42
        L3f:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        L42:
            r10.CK = r6
            r10.CJ = r2
            j83.qb r0 = new j83.qb
            r0.<init>(r9, r10, r1)
            java.lang.Object r9 = r9.P(r0)
            if (r9 != r4) goto La9
            goto L6a
        L52:
            l19.k4 r0 = r3.JJ()
            boolean r0 = r0.JZ
            if (r0 == 0) goto L6b
            r10.CK = r3
            r0 = 2
            r10.CJ = r0
            l19.h0 r0 = new l19.h0
            r0.<init>(r9, r10, r2)
            java.lang.Object r9 = r9.BZ(r0)
            if (r9 != r4) goto L6b
        L6a:
            return r4
        L6b:
            l04.fl r0 = new l04.fl
            r0.<init>(r1)
            r3.MW(r0, r6)
            l19.k4 r0 = r3.JJ()
            boolean r0 = r0.K1
            if (r0 != 0) goto La9
            l19.b91 r4 = r3.M0
            if (r4 == 0) goto L96
            monitor-enter(r4)
            l19.b43 r5 = r4.KF     // Catch: java.lang.Throwable -> L93
            l19.fk r0 = r4.CP     // Catch: java.lang.Throwable -> L93
            java.lang.Object r0 = r0.invoke()     // Catch: java.lang.Throwable -> L93
            java.lang.Number r0 = (java.lang.Number) r0     // Catch: java.lang.Throwable -> L93
            long r0 = r0.longValue()     // Catch: java.lang.Throwable -> L93
            r5.W(r0)     // Catch: java.lang.Throwable -> L93
            monitor-exit(r4)
            goto L96
        L93:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L96:
            r3.KX(r6)
            r3.KV()
            l19.b91 r0 = r3.M0
            if (r0 == 0) goto La9
            l09.b r1 = r3.HR()
            l19.x2 r2 = l19.x2.CH
            r0.HW(r1, r2)
        La9:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.h1.BK(l19.h0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    public final void BL() {
        boolean z;
        b91 b91Var;
        j9 j9Var = this.B;
        this.G = false;
        if (Z()) {
            l28.bf bfVar = l28.bc_.B;
            l28.bc_.B("voice: dropped a TranscriptEmpty, taken to be about the turn that the SDK gave back to the user", new l28.bd[0], "Log");
            if (!j9Var.JJ().JX || (b91Var = j9Var.M0) == null) {
                return;
            }
            synchronized (b91Var) {
                b91Var.KF.G();
            }
            return;
        }
        k4 k4VarJJ = this.B.JJ();
        if (k4VarJJ.JZ && !k4VarJJ.K0) {
            z = k4VarJJ.K1 ? false : true;
        }
        if (z || B3() || B2()) {
            D();
            if (z) {
                l28.bf bfVar2 = l28.bc_.B;
                l28.bc_.B("Voice call: dropped a TranscriptEmpty while the reply plays out", new l28.bd[0], "Log");
                return;
            } else {
                l28.bf bfVar3 = l28.bc_.B;
                l28.bc_.B("Voice call: dropped a TranscriptEmpty that contradicts the live reply", new l28.bd[0], "Log");
                return;
            }
        }
        j9 j9Var2 = this.B;
        if (j9Var2.JJ().JX || j9Var2.JJ().JZ || j9Var2.JJ().K1 || ((r5) j9Var2.LF).B3 != r2.CG || this.L || this.M || j9Var2.J5() || !j9Var2.CM.L) {
            long jB = j9Var.KJ.B();
            jm jmVar = jm.D;
            this.J = jB + 3000;
            BS(this, null, 7);
            return;
        }
        D();
        l28.bf bfVar4 = l28.bc_.B;
        l28.bc_.B("Voice call: transcript_empty ignored mid-reply", new l28.bd[0], "Log");
        j9 j9Var3 = this.B;
        if (this.N.getAndSet(j9Var3.KJ.B() + p80.j.P(h2.C)) == 0) {
            gw gwVar = new gw(this, j9Var3);
            p90.cx cxVar = j9Var3.N9;
            if (cxVar != null) {
                cxVar.J(null);
            }
            j9Var3.N9 = p90.b9.BF(j9Var3.CJ, null, 0, gwVar, 3);
        }
    }

    public final void BM() {
        if (Z()) {
            this.J = 0L;
        }
        gt gtVar = this.S;
        if (gtVar != null) {
            gtVar.F = true;
        }
        this.H = true;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.L = false;
        this.M = false;
        H();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Code duplicated, block: B:18:0x003e  */
    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    /* JADX WARN: Code duplicated, block: B:6:0x0015 A[PHI: r4
      0x0015: PHI (r4v1 boolean) = (r4v0 boolean), (r4v3 boolean) binds: [B:3:0x0009, B:5:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    public final void BN(l20.cz czVar) {
        String str;
        int iHashCode;
        int i;
        l20.g6 g6Var;
        String str2 = czVar.B;
        boolean z = true;
        if (p70.q.H(str2, "text")) {
            str = czVar.C;
            iHashCode = str.hashCode();
            if (iHashCode != -1357712437) {
                i = 2;
                if (!str.equals("client")) {
                    i = 4;
                }
            } else if (iHashCode != 3237136) {
                i = 1;
                if (!str.equals("init")) {
                    i = 4;
                }
            } else if (iHashCode == 3565976) {
                i = 3;
                if (!str.equals("tool")) {
                    i = 4;
                }
            } else {
                i = 4;
            }
            g6Var = new l20.g6(z, i);
        } else {
            g6Var = null;
            z = false;
            if (p70.q.H(str2, "speech")) {
                str = czVar.C;
                iHashCode = str.hashCode();
                if (iHashCode != -1357712437) {
                    i = 2;
                    if (!str.equals("client")) {
                        i = 4;
                    }
                } else if (iHashCode != 3237136) {
                    i = 1;
                    if (!str.equals("init")) {
                        i = 4;
                    }
                } else if (iHashCode == 3565976) {
                    i = 3;
                    if (!str.equals("tool")) {
                        i = 4;
                    }
                } else {
                    i = 4;
                }
                g6Var = new l20.g6(z, i);
            }
        }
        if (g6Var == null) {
            SilentException.C(new SilentException("Voice call: voice_output_mode_changed with an unknown mode"), 2, 2);
            return;
        }
        if (g6Var.JZ == 4) {
            l28.bf bfVar = l28.bc_.B;
            l28.bc_.B("Voice call: voice_output_mode_changed from an unknown source, ignored", new l28.bd[0], "Log");
        }
        j9 j9Var = this.B;
        if (j9Var.QJ == 1 && g6Var.JX && j9Var.JJ().JZ && this.X == 1) {
            this.X = 2;
        }
        j84.b52 b52Var = this.B.LG;
        b52Var.getClass();
        if (d2.fn.X(g6Var.JZ) != 2 || g6Var.JX == ((Boolean) ((d9) b52Var.CH).invoke()).booleanValue()) {
            return;
        }
        j9 j9Var2 = this.B;
        boolean z8 = g6Var.JX;
        gq gqVar = j9Var2.CN;
        if (z8 != gqVar.H3()) {
            c42.w wVar = gqVar.JZ;
            p77.h hVar = gq.K0[6];
            Boolean boolValueOf = Boolean.valueOf(z8);
            p93.d1 d1Var = l28.bb.B;
            wVar.K(boolValueOf);
            p90.b9.BF(j9Var2.CJ, j9Var2.CK.B, 0, new hj(j9Var2, z8), 2);
        }
    }

    public final Object BP(boolean z, gx gxVar) {
        Object obj = gxVar.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        if (!gxVar.CJ) {
            if (this.F) {
                l28.bf bfVar = l28.bc_.B;
                l28.bc_.B("Voice call: dropped a PlaybackStart while interrupted", new l28.bd[0], "Log");
            }
            if (z) {
                gxVar.CJ = true;
                if (J(new gx(this, gxVar, (byte) 0)) == bVar) {
                    return bVar;
                }
            }
        }
        j83.s6 s6Var = this.C;
        s6Var.CH = null;
        s6Var.CJ = (Long) ((fk) s6Var.CG).invoke();
        this.X = 1;
        return p51.b2.B;
    }

    public final boolean BQ() {
        j9 j9Var = this.B;
        k4 k4VarJJ = j9Var.JJ();
        return (!k4VarJJ.JZ || k4VarJJ.K0 || k4VarJJ.K1 || j9Var.JJ().K5 || (j9Var.J4() instanceof g9) || j9Var.J5()) ? false : true;
    }

    public final boolean BR(boolean z, p69.g gVar, p69.b bVar) {
        b91 b91Var;
        j9 j9Var = this.B;
        H();
        if (z) {
            j9Var.KP(jm.D, "client_transcript_empty", null, false);
        }
        p70.b2 b2Var = new p70.b2();
        j9Var.MW(new k73.gn(gVar, b2Var, bVar, this), false);
        if (!b2Var.CF) {
            return false;
        }
        ((r5) j9Var.LF).X(false);
        j9Var.L9.setEnabled(false);
        if (!z || (b91Var = j9Var.M0) == null) {
            return true;
        }
        synchronized (b91Var) {
            b91Var.KF.G();
        }
        return true;
    }

    public final void BT() {
        gs gsVar = new gs((byte) 1);
        j9 j9Var = this.B;
        j9Var.MW(gsVar, false);
        wf wfVar = j9Var.LR;
        if (wfVar != null) {
            wfVar.H2(w0.CK);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b0  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b1, code lost:
    
        if (r0 == r4) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BV(j97.bd r12) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.h1.BV(j97.bd):java.lang.Object");
    }

    public final void BW(gt gtVar) {
        j9 j9Var = this.B;
        j9Var.M1.H2();
        j9Var.HF();
        l20.d4 d4Var = gtVar.B;
        j9 j9Var2 = this.B;
        b16.j jVar = j9Var2.LN;
        jVar.G();
        b58.dv dvVar = j9Var2.LZ;
        dvVar.CJ = 0L;
        ((AtomicInteger) dvVar.CK).addAndGet(1);
        ((tp) jVar.F).H5(d4Var, 0L);
        if (!gtVar.F) {
            ArrayList arrayList = gtVar.C;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                j9Var.L1((l20.cf) obj);
            }
        }
        j9Var.LL();
        if (gtVar.D) {
            ((l17.bm) j9Var.LN.D).G();
        }
        this.S = null;
    }

    public final void BX() {
        j9 j9Var = this.B;
        if (!this.F || j9Var.J5() || (j9Var.J4() instanceof g9)) {
            return;
        }
        boolean z = j9Var.MN;
        j9Var.MN = false;
        if (z) {
            l28.bf bfVar = l28.bc_.B;
            l28.bc_.B("Voice call: stopped waiting for a ManualInputEnd echo when new speech began", new l28.bd[0], "Log");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (Q(false, new d70.t(r6, r7, 5)) == r1) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object BZ(l19.h0 r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r7.CG
            p59.b r1 = p59.b.CF
            byte r2 = r7.CJ
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L1a
            java.lang.Object r5 = r7.CK
            q00.b r5 = (q00.b) r5
            if (r2 == r3) goto L16
            p51.j.F(r0)     // Catch: java.lang.Throwable -> L14
            goto L4b
        L14:
            r6 = move-exception
            goto L51
        L16:
            p51.j.F(r0)
            goto L2a
        L1a:
            p51.j.F(r0)
            q00.d r5 = r6.V
            r7.CK = r5
            r7.CJ = r3
            java.lang.Object r0 = r5.B(r4, r7)
            if (r0 != r1) goto L2a
            goto L4a
        L2a:
            l19.j9 r0 = r6.B     // Catch: java.lang.Throwable -> L14
            l19.k4 r0 = r0.JJ()     // Catch: java.lang.Throwable -> L14
            boolean r0 = r0.JZ     // Catch: java.lang.Throwable -> L14
            if (r0 == 0) goto L4b
            boolean r0 = r6.W     // Catch: java.lang.Throwable -> L14
            if (r0 != 0) goto L4b
            r7.CK = r5     // Catch: java.lang.Throwable -> L14
            r0 = 2
            r7.CJ = r0     // Catch: java.lang.Throwable -> L14
            d70.t r0 = new d70.t     // Catch: java.lang.Throwable -> L14
            r2 = 5
            r0.<init>(r6, r7, r2)     // Catch: java.lang.Throwable -> L14
            r7 = 0
            java.lang.Object r6 = r6.Q(r7, r0)     // Catch: java.lang.Throwable -> L14
            if (r6 != r1) goto L4b
        L4a:
            return r1
        L4b:
            p51.b2 r6 = p51.b2.B     // Catch: java.lang.Throwable -> L14
            r5.S(r4)
            return r6
        L51:
            r5.S(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.h1.BZ(l19.h0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    public final void C() {
        Long lValueOf;
        if (this.B.JJ().KH) {
            this.B.MW(new gs((byte) 3), false);
        }
        if (!this.B.JJ().JZ && !this.B.JJ().K4 && !this.B.JJ().K2) {
            lValueOf = this.K != null ? Long.valueOf(this.B.KJ.B()) : null;
        }
        this.K = lValueOf;
    }

    public final Object C0(l20.d5 d5Var, p58.f fVar) {
        j9 j9Var = this.B;
        boolean z = j9Var.LJ;
        if (z && !j9Var.JJ().JZ) {
            return B4(d5Var, new bs2(this, fVar, (byte) 29));
        }
        boolean z8 = false;
        if (!j9Var.JJ().K5) {
            if (z ? j9Var.JJ().JZ : j9Var.JJ().K0) {
                z8 = true;
            }
        }
        return Boolean.valueOf(z8);
    }

    public final void D() {
        j9 j9Var = this.B;
        ((r5) j9Var.LF).D();
        j9Var.MW(new gs((byte) 7), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0097, code lost:
    
        if (Q(true, new d70.t(r10, r12, 5)) == r4) goto L27;
     */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x009e: INVOKE (r2 I:q00.b), (r8 I:java.lang.Object) INTERFACE call: q00.b.S(java.lang.Object):void A[MD:(java.lang.Object):void (m)], block:B:30:0x009e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object G(l09.j4 r11, j97.bd r12) {
        /*
            r10 = this;
            p51.b2 r5 = p51.b2.B
            java.lang.Object r3 = r12.CG
            p59.b r4 = p59.b.CF
            byte r0 = r12.CH
            r8 = 0
            r9 = 1
            if (r0 == 0) goto L22
            java.lang.Object r2 = r12.CK
            q00.b r2 = (q00.b) r2
            java.lang.Object r11 = r12.CJ
            l09.j4 r11 = (l09.j4) r11
            if (r0 == r9) goto L1e
            p51.j.F(r3)     // Catch: java.lang.Throwable -> L1b
            goto L9a
        L1b:
            r0 = move-exception
            goto L9e
        L1e:
            p51.j.F(r3)
            goto L47
        L22:
            p51.j.F(r3)
            boolean r0 = r10.BQ()
            if (r0 == 0) goto La2
            l19.j9 r0 = r10.B
            p51.h r0 = r0.LQ
            java.lang.Object r0 = r0.getValue()
            l09.gd r0 = (l09.gd) r0
            l09.j4 r0 = r0.B
            if (r0 != r11) goto La2
            q00.d r2 = r10.V
            r12.CJ = r11
            r12.CK = r2
            r12.CH = r9
            java.lang.Object r0 = r2.B(r8, r12)
            if (r0 == r4) goto L99
        L47:
            boolean r0 = r10.BQ()     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L9a
            l28.bf r0 = l28.bc_.B     // Catch: java.lang.Throwable -> L1b
            java.lang.String r6 = "voice: dropped the rest of a reply still playing after its playback_end, because the user spoke"
            java.lang.String r7 = "at_speech_start"
            l09.j4 r0 = l09.j4.CG     // Catch: java.lang.Throwable -> L1b
            r1 = 0
            if (r11 != r0) goto L59
            r1 = 1
        L59:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L1b
            l28.bd r3 = new l28.bd     // Catch: java.lang.Throwable -> L1b
            r3.<init>(r7, r0)     // Catch: java.lang.Throwable -> L1b
            java.lang.String r7 = "from_earlier_connection"
            boolean r0 = r10.T     // Catch: java.lang.Throwable -> L1b
            r0 = r0 ^ r9
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L1b
            l28.bd r1 = new l28.bd     // Catch: java.lang.Throwable -> L1b
            r1.<init>(r7, r0)     // Catch: java.lang.Throwable -> L1b
            l28.bd[] r0 = new l28.bd[]{r3, r1}     // Catch: java.lang.Throwable -> L1b
            l28.bc_.C(r6, r0)     // Catch: java.lang.Throwable -> L1b
            int r0 = r11.ordinal()     // Catch: java.lang.Throwable -> L1b
            if (r0 != r9) goto L86
            l19.j9 r0 = r10.B     // Catch: java.lang.Throwable -> L1b
            l19.wv r0 = r0.LF     // Catch: java.lang.Throwable -> L1b
            l19.r5 r0 = (l19.r5) r0     // Catch: java.lang.Throwable -> L1b
            r0.D()     // Catch: java.lang.Throwable -> L1b
        L86:
            r12.CJ = r8     // Catch: java.lang.Throwable -> L1b
            r12.CK = r2     // Catch: java.lang.Throwable -> L1b
            r0 = 2
            r12.CH = r0     // Catch: java.lang.Throwable -> L1b
            d70.t r0 = new d70.t     // Catch: java.lang.Throwable -> L1b
            r1 = 5
            r0.<init>(r10, r12, r1)     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r10 = r10.Q(r9, r0)     // Catch: java.lang.Throwable -> L1b
            if (r10 != r4) goto L9a
        L99:
            return r4
        L9a:
            r2.S(r8)
            return r5
        L9e:
            r2.S(r8)
            throw r0
        La2:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.h1.G(l09.j4, j97.bd):java.lang.Object");
    }

    public final void H() {
        if (this.N.getAndSet(0L) != 0) {
            j9 j9Var = this.B;
            p90.cx cxVar = j9Var.N9;
            if (cxVar != null) {
                cxVar.J(null);
            }
            j9Var.N9 = null;
        }
    }

    public final Object J(gx gxVar) {
        p51.j.F(gxVar.CG);
        boolean z = gxVar.CJ;
        j9 j9Var = this.B;
        if (!z) {
            b16.j jVar = j9Var.LN;
            gxVar.CJ = true;
            Object objB = jVar.B(gxVar);
            p59.b bVar = p59.b.CF;
            if (objB == bVar) {
                return bVar;
            }
        }
        j9Var.HH();
        return p51.b2.B;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003f  */
    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    /* JADX WARN: Code duplicated, block: B:18:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082 A[PHI: r3 r12 r13 r14
      0x0082: PHI (r3v3 l19.gv) = (r3v2 l19.gv), (r3v2 l19.gv), (r3v4 l19.gv), (r3v7 l19.gv) binds: [B:21:0x007d, B:22:0x007f, B:16:0x005c, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r12v2 boolean) = (r12v1 boolean), (r12v1 boolean), (r12v3 boolean), (r12v5 boolean) binds: [B:21:0x007d, B:22:0x007f, B:16:0x005c, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r13v2 boolean) = (r13v1 boolean), (r13v1 boolean), (r13v3 boolean), (r13v5 boolean) binds: [B:21:0x007d, B:22:0x007f, B:16:0x005c, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r14v2 p69.b) = (r14v1 p69.b), (r14v1 p69.b), (r14v3 p69.b), (r14v6 p69.b) binds: [B:21:0x007d, B:22:0x007f, B:16:0x005c, B:10:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0079, code lost:
    
        if (r5 != r6) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0095, code lost:
    
        if (r0 == r6) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [q00.b] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0095 -> B:26:0x0098). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K(p80.j r11, boolean r12, boolean r13, p69.b r14, e37.b8 r15) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.h1.K(p80.j, boolean, boolean, p69.b, e37.b8):java.lang.Object");
    }

    public final Object M(gx gxVar) {
        p51.j.F(gxVar.CG);
        boolean z = gxVar.CJ;
        j83.s6 s6Var = this.C;
        if (!z && ((ng) s6Var.CH) != null) {
            gxVar.CJ = true;
            Object objJ = J(new gx(this, gxVar, (byte) 0));
            p59.b bVar = p59.b.CF;
            if (objJ == bVar) {
                return bVar;
            }
        }
        s6Var.CH = null;
        s6Var.CJ = (Long) ((fk) s6Var.CG).invoke();
        return p51.b2.B;
    }

    public final void N() {
        if (this.S == null) {
            return;
        }
        this.S = null;
        this.B.HH();
    }

    public final Object P(j83.qb qbVar) {
        q00.d dVar;
        p51.b2 b2Var = p51.b2.B;
        Object obj = qbVar.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        byte b = qbVar.CH;
        try {
            if (b != 0) {
                if (b == 1) {
                    dVar = (q00.d) qbVar.CJ;
                }
            }
            if (this.B.QJ != 1) {
                return b2Var;
            }
            dVar = this.V;
            qbVar.CJ = dVar;
            qbVar.CH = (byte) 1;
            if (dVar.B(null, qbVar) != bVar) {
            }
            if (this.B.JJ().JZ && !this.B.JJ().K1 && !this.W && this.X != 3) {
                l28.bf bfVar = l28.bc_.B;
                l28.bc_.B("voice: dropped the audio still held of a reply at a text_reply_start before its playback_end (keeps_early_audio)", new l28.bd[0], "Log");
                this.X = 3;
                BT();
                this.B.LM.G();
            }
            dVar.S(null);
            qbVar.CJ = null;
            qbVar.CH = (byte) 2;
            return BV(new j97.bd(this, qbVar, (byte) 17)) == bVar ? bVar : b2Var;
        } catch (Throwable th) {
            dVar.S(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0076, code lost:
    
        if (r0.B(r10) == r6) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Q(boolean r9, d70.t r10) {
        /*
            r8 = this;
            java.lang.Object r0 = r10.CJ
            p59.b r6 = p59.b.CF
            p51.j.F(r0)
            byte r0 = r10.CK
            r2 = 1
            r7 = 0
            if (r0 == 0) goto L1d
            boolean r4 = r10.CH
            boolean r9 = r10.CG
            if (r0 == r2) goto L18
            java.lang.Object r3 = r10.CL
            l19.j9 r3 = (l19.j9) r3
            goto L79
        L18:
            java.lang.Object r3 = r10.CL
            l19.j9 r3 = (l19.j9) r3
            goto L34
        L1d:
            l19.j9 r3 = r8.B
            boolean r4 = r8.T
            r10.CL = r3
            r10.CG = r9
            r10.CH = r4
            r10.CK = r2
            l19.hk r0 = new l19.hk
            r0.<init>(r3, r10, r2)
            java.lang.Object r0 = r3.HB(r0)
            if (r0 == r6) goto L78
        L34:
            if (r9 == 0) goto L5c
            l28.n r0 = r3.KJ
            long r0 = r0.B()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.Q8 = r0
            l19.b91 r5 = r3.M0
            if (r5 == 0) goto L51
            monitor-enter(r5)
            l19.b43 r0 = r5.KF     // Catch: java.lang.Throwable -> L4e
            r0.J()     // Catch: java.lang.Throwable -> L4e
            monitor-exit(r5)
            goto L51
        L4e:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        L51:
            l19.kj r0 = r3.M1
            r0.H2()
            r0 = 12
            F(r8, r2, r7, r0)
            goto L62
        L5c:
            r8.B(r7)
            r3.MR(r2)
        L62:
            r8.S = r7
            r3.HH()
            b16.j r0 = r3.LN
            r10.CL = r3
            r10.CG = r9
            r10.CH = r4
            r1 = 2
            r10.CK = r1
            java.lang.Object r10 = r0.B(r10)
            if (r10 != r6) goto L79
        L78:
            return r6
        L79:
            if (r9 != 0) goto L7e
            l19.w0 r0 = l19.w0.CK
            goto L85
        L7e:
            if (r4 == 0) goto L83
            l19.w0 r0 = l19.w0.CL
            goto L85
        L83:
            l19.w0 r0 = l19.w0.CM
        L85:
            l19.j9 r8 = r8.B
            l19.wf r1 = r8.LR
            if (r1 == 0) goto L8e
            r1.H2(r0)
        L8e:
            b16.j r0 = r3.LN
            r0.G()
            l09.k3 r0 = r3.L9
            r0.setEnabled(r7)
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.h1.Q(boolean, d70.t):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0098 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:37:0x00ae, B:39:0x00b6, B:10:0x001e, B:32:0x0091, B:34:0x0098, B:17:0x003f, B:19:0x004a, B:21:0x0054, B:23:0x0058, B:25:0x005c, B:27:0x0066, B:29:0x0072, B:30:0x007e), top: B:46:0x000a }] */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ab, code lost:
    
        if (r4.B(r11) == r5) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object R(e32.jb r11) {
        /*
            r10 = this;
            java.lang.Object r4 = r11.CH
            p59.b r5 = p59.b.CF
            byte r0 = r11.CJ
            r6 = 0
            r7 = 3
            r8 = 1
            r9 = 2
            if (r0 == 0) goto L2a
            if (r0 == r8) goto L22
            boolean r3 = r11.CG
            java.lang.Object r2 = r11.CK
            q00.b r2 = (q00.b) r2
            if (r0 == r9) goto L1e
            p51.j.F(r4)     // Catch: java.lang.Throwable -> L1b
            goto Lae
        L1b:
            r0 = move-exception
            goto Lbe
        L1e:
            p51.j.F(r4)     // Catch: java.lang.Throwable -> L1b
            goto L91
        L22:
            java.lang.Object r2 = r11.CK
            q00.b r2 = (q00.b) r2
            p51.j.F(r4)
            goto L3f
        L2a:
            p51.j.F(r4)
            l19.j9 r0 = r10.B
            int r0 = r0.QJ
            if (r0 != r8) goto Lc2
            q00.d r2 = r10.V
            r11.CK = r2
            r11.CJ = r8
            java.lang.Object r0 = r2.B(r6, r11)
            if (r0 == r5) goto Lad
        L3f:
            l19.j9 r0 = r10.B     // Catch: java.lang.Throwable -> L1b
            l19.k4 r0 = r0.JJ()     // Catch: java.lang.Throwable -> L1b
            boolean r0 = r0.JZ     // Catch: java.lang.Throwable -> L1b
            r1 = 0
            if (r0 == 0) goto Lb6
            l19.j9 r0 = r10.B     // Catch: java.lang.Throwable -> L1b
            l19.k4 r0 = r0.JJ()     // Catch: java.lang.Throwable -> L1b
            boolean r0 = r0.K1     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto Lb6
            boolean r0 = r10.W     // Catch: java.lang.Throwable -> L1b
            if (r0 != 0) goto Lb6
            int r0 = r10.X     // Catch: java.lang.Throwable -> L1b
            if (r0 != r8) goto L66
            l19.j9 r0 = r10.B     // Catch: java.lang.Throwable -> L1b
            l19.k4 r0 = r0.JJ()     // Catch: java.lang.Throwable -> L1b
            boolean r0 = r0.K5     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto Lb6
        L66:
            l19.j9 r0 = r10.B     // Catch: java.lang.Throwable -> L1b
            l19.k4 r0 = r0.JJ()     // Catch: java.lang.Throwable -> L1b
            boolean r3 = r0.K5     // Catch: java.lang.Throwable -> L1b
            int r0 = r10.X     // Catch: java.lang.Throwable -> L1b
            if (r0 == r7) goto L7e
            l28.bf r0 = l28.bc_.B     // Catch: java.lang.Throwable -> L1b
            java.lang.String r0 = "voice: dropped the audio still held of a reply at its playback_end, after a switch to text or a mute (keeps_early_audio)"
            l28.bd[] r1 = new l28.bd[r6]     // Catch: java.lang.Throwable -> L1b
            l28.bc_.C(r0, r1)     // Catch: java.lang.Throwable -> L1b
            r10.BT()     // Catch: java.lang.Throwable -> L1b
        L7e:
            l19.j9 r4 = r10.B     // Catch: java.lang.Throwable -> L1b
            r11.CK = r2     // Catch: java.lang.Throwable -> L1b
            r11.CG = r3     // Catch: java.lang.Throwable -> L1b
            r11.CJ = r9     // Catch: java.lang.Throwable -> L1b
            l19.hk r0 = new l19.hk     // Catch: java.lang.Throwable -> L1b
            r0.<init>(r4, r11, r8)     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r0 = r4.HB(r0)     // Catch: java.lang.Throwable -> L1b
            if (r0 == r5) goto Lad
        L91:
            r0 = 14
            F(r10, r8, r6, r0)     // Catch: java.lang.Throwable -> L1b
            if (r3 != 0) goto Lb5
            l19.j9 r0 = r10.B     // Catch: java.lang.Throwable -> L1b
            r0.HH()     // Catch: java.lang.Throwable -> L1b
            l19.j9 r0 = r10.B     // Catch: java.lang.Throwable -> L1b
            b16.j r4 = r0.LN     // Catch: java.lang.Throwable -> L1b
            r11.CK = r2     // Catch: java.lang.Throwable -> L1b
            r11.CG = r3     // Catch: java.lang.Throwable -> L1b
            r11.CJ = r7     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r11 = r4.B(r11)     // Catch: java.lang.Throwable -> L1b
            if (r11 != r5) goto Lae
        Lad:
            return r5
        Lae:
            l19.j9 r10 = r10.B     // Catch: java.lang.Throwable -> L1b
            b16.j r0 = r10.LN     // Catch: java.lang.Throwable -> L1b
            r0.G()     // Catch: java.lang.Throwable -> L1b
        Lb5:
            r1 = 1
        Lb6:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L1b
            r2.S(r6)
            return r0
        Lbe:
            r2.S(r6)
            throw r0
        Lc2:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.h1.R(e32.jb):java.lang.Object");
    }

    public final void S() {
        j9 j9Var = this.B;
        if (W()) {
            SilentException.C(new SilentException("Voice call: ended a reply whose PlaybackStart the server never sent: after its PlaybackEnd the app sent no PlaybackComplete and gave the turn back to the user."), 2, 2);
            j77.cc.C9(j9Var, new l10.f((byte) 19));
            this.X = 1;
            j9Var.LZ.Z();
            F(this, false, false, 10);
        }
    }

    public final Object T(k88.db dbVar) {
        q00.d dVar;
        Object obj = dbVar.CG;
        p59.b bVar = p59.b.CF;
        p51.j.F(obj);
        if (dbVar.CH) {
            dVar = (q00.d) dbVar.CJ;
        } else {
            dVar = this.V;
            dbVar.CJ = dVar;
            dbVar.CH = true;
            if (dVar.B(null, dbVar) == bVar) {
                return bVar;
            }
        }
        try {
            j9 j9Var = this.B;
            k4 k4VarJJ = j9Var.JJ();
            if (!k4VarJJ.JX && !k4VarJJ.JZ && !k4VarJJ.B39() && !k4VarJJ.K4 && this.R) {
                H();
                if (!this.G) {
                    j9Var.MW(new gs((byte) 2), false);
                }
                j9Var.LZ.Z();
                F(this, false, false, 10);
                if (!j9Var.K4()) {
                    j9Var.M1.H2();
                    b91 b91Var = j9Var.M0;
                    if (b91Var != null) {
                        b91Var.H2();
                    }
                }
            }
            return p51.b2.B;
        } finally {
            dVar.S(null);
        }
    }

    public final Object V(p58.f fVar) {
        return T(new k88.db(this, false, fVar, (byte) 17));
    }

    public final boolean W() {
        j9 j9Var = this.B;
        if (!j9Var.JJ().KH || j9Var.JJ().K7 || j9Var.JJ().K1 || !this.W) {
            return false;
        }
        return !j9Var.J5() || (j9Var.J4() instanceof g9);
    }

    public final void X() {
        AtomicLong atomicLong = this.N;
        long j = atomicLong.get();
        if (j != 0) {
            atomicLong.compareAndSet(j, this.B.KJ.B() + p80.j.P(h2.C));
        }
    }

    public final boolean Z() {
        return this.J == Long.MAX_VALUE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:131:0x021c  */
    /* JADX WARN: Code duplicated, block: B:191:0x033e  */
    /* JADX WARN: Code duplicated, block: B:240:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:242:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:251:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:253:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:255:0x0402  */
    /* JADX WARN: Code duplicated, block: B:256:0x0419  */
    /* JADX WARN: Code duplicated, block: B:258:0x041f  */
    /* JADX WARN: Code duplicated, block: B:260:0x0427  */
    /* JADX WARN: Code duplicated, block: B:262:0x0430  */
    /* JADX WARN: Code duplicated, block: B:264:0x0442  */
    /* JADX WARN: Code duplicated, block: B:266:0x0449  */
    /* JADX WARN: Code duplicated, block: B:268:0x044c  */
    /* JADX WARN: Code duplicated, block: B:270:0x044f  */
    /* JADX WARN: Code duplicated, block: B:276:0x0462  */
    /* JADX WARN: Code duplicated, block: B:278:0x0465  */
    /* JADX WARN: Code duplicated, block: B:280:0x046e  */
    /* JADX WARN: Code duplicated, block: B:282:0x0478  */
    /* JADX WARN: Code duplicated, block: B:312:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:371:0x0633  */
    /* JADX WARN: Code duplicated, block: B:427:0x077a A[PHI: r6
      0x077a: PHI (r6v41 l20.d0) = (r6v38 l20.d0), (r6v44 l20.d0) binds: [B:426:0x0778, B:6:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:429:0x0784  */
    /* JADX WARN: Code duplicated, block: B:574:0x09ef  */
    /* JADX WARN: Code duplicated, block: B:591:0x03de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0109  */
    /* JADX WARN: Code duplicated, block: B:75:0x0120  */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0504, code lost:
    
        if (G(r0, new j97.bd(r13, r15, r5)) != r7) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x05a1, code lost:
    
        if (BD(r1, r2, r3, r4, new l19.gz(r13, r15)) != r7) goto L344;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x05bd, code lost:
    
        if (BC(new k51.hl(r13, r15, r4)) != r7) goto L350;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x05e8, code lost:
    
        if (BK(new l19.h0(r13, r15, (byte) 0)) != r7) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0624, code lost:
    
        if (BG(r4, new k51.hl(r13, r15, r14)) != r7) goto L368;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x06a3, code lost:
    
        if (B9((l20.bq) r6, r15) != r7) goto L388;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x06bf, code lost:
    
        if (p51.b2.B != r7) goto L392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:397:0x06df, code lost:
    
        if (p51.b2.B != r7) goto L398;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x078e, code lost:
    
        if (V(r15) != r7) goto L431;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x07e7, code lost:
    
        if (G(r0, new j97.bd(r13, r15, r5)) != r7) goto L454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x0835, code lost:
    
        if (r3 != r7) goto L471;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x08d4, code lost:
    
        if (r13.L6(r0, r15) != r7) goto L501;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x08f1, code lost:
    
        if (r13.KS(r0, r1, r15) == r7) goto L507;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00ed, code lost:
    
        if (r0 != r7) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0122, code lost:
    
        if (r0 != r7) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0144, code lost:
    
        if (BH((l20.c9) r6, new k51.hl(r13, r15, r3)) != r7) goto L83;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:251:0x03f2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:264:0x0442, please report this as an issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B0(l20.d5 r14, j08.r r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 2612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l19.h1.B0(l20.d5, j08.r):java.lang.Object");
    }
}
