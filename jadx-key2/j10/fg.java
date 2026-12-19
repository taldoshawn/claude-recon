package j10;

/* JADX INFO: loaded from: classes2.dex */
public final class fg implements g66.b9 {
    public final j01.b2 B;
    public final i14.f C;
    public final g29.d D;
    public final g67.bv F;
    public final g33.n G;
    public final d45.bf H;
    public final g12.z J;

    public fg(j01.b2 b2Var, i14.f fVar, g29.d dVar, g67.bv bvVar, g33.n nVar, d45.bf bfVar, g12.z zVar) {
        this.B = b2Var;
        this.C = fVar;
        this.D = dVar;
        this.F = bvVar;
        this.G = nVar;
        this.H = bfVar;
        this.J = zVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027 A[PHI: r3
      0x0027: PHI (r3v4 p92.q) = (r3v13 p92.q), (r3v14 p92.q), (r3v15 p92.q), (r3v16 p92.q), (r3v17 p92.q) binds: [B:10:0x001e, B:18:0x0068, B:20:0x0076, B:24:0x0095, B:7:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:13:0x0033 A[PHI: r3 r4
      0x0033: PHI (r3v2 p92.q) = (r3v18 p92.q), (r3v19 p92.q) binds: [B:12:0x0031, B:9:0x0019] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r4v1 java.lang.Object) = (r4v5 java.lang.Object), (r4v0 java.lang.Object) binds: [B:12:0x0031, B:9:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:15:0x003b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0062 A[PHI: r3
      0x0062: PHI (r3v1 p92.q) = (r3v20 p92.q), (r3v21 p92.q) binds: [B:16:0x0060, B:6:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0078  */
    /* JADX WARN: Code duplicated, block: B:23:0x0084 A[PHI: r3
      0x0084: PHI (r3v6 p92.q) = (r3v11 p92.q), (r3v12 p92.q) binds: [B:22:0x0082, B:7:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0068 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0076 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0082 -> B:23:0x0084). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object B(c69.h r11) {
        /*
            r10 = this;
            java.lang.Object r4 = r11.CG
            p51.j.F(r4)
            byte r6 = r11.CH
            p59.b r5 = p59.b.CF
            r7 = 1
            r8 = 2
            r9 = 3
            if (r6 == 0) goto L1e
            if (r6 == r7) goto L19
            java.lang.Object r3 = r11.CJ
            p92.q r3 = (p92.q) r3
            if (r6 == r8) goto L62
            if (r6 == r9) goto L84
            goto L27
        L19:
            java.lang.Object r3 = r11.CJ
            p92.q r3 = (p92.q) r3
            goto L33
        L1e:
            i14.f r0 = r10.C
            p92.k r0 = r0.N
            p92.b r3 = new p92.b
            r3.<init>(r0)
        L27:
            r11.CJ = r3
            r11.CH = r7
            p92.b r3 = (p92.b) r3
            java.lang.Object r4 = r3.B(r11)
            if (r4 == r5) goto L97
        L33:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r0 = r4.booleanValue()
            if (r0 == 0) goto L98
            p92.b r3 = (p92.b) r3
            r3.D()
            g67.bv r0 = r10.F
            p93.cf r0 = r0.D
            g29.d r1 = r10.D
            c13.p r1 = r1.CN
            d71.mc r2 = new d71.mc
            r4 = 5
            r2.<init>(r4)
            d54.lp r4 = new d54.lp
            r4.<init>(r0, r1, r2, r9)
            i67.v r0 = new i67.v
            r0.<init>()
            r11.CJ = r3
            r11.CH = r8
            java.lang.Object r0 = p93.v.B7(r4, r0, r11)
            if (r0 == r5) goto L97
        L62:
            g33.n r0 = r10.G
            boolean r0 = r0.C()
            if (r0 != 0) goto L27
            j01.b2 r0 = r10.B
            java.lang.Object r0 = r0.get()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L27
            r11.CJ = r3
            r11.CH = r9
            d45.bf r0 = r10.H
            java.lang.Object r0 = r0.invoke(r11)
            if (r0 == r5) goto L97
        L84:
            p80.h r0 = p80.j.CG
            p80.m r0 = p80.m.MINUTES
            long r0 = p80.l.W(r7, r0)
            r11.CJ = r3
            r2 = 4
            r11.CH = r2
            java.lang.Object r0 = p90.b9.W(r0, r11)
            if (r0 != r5) goto L27
        L97:
            return r5
        L98:
            p51.b2 r0 = p51.b2.B
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.fg.B(c69.h):java.lang.Object");
    }

    @Override // g66.b9
    public final void D() {
        p90.b9.BF(this.J, null, 0, new i36.dn((Object) this, (p58.f) null, (byte) 9), 3);
    }

    @Override // g66.b9
    public final String getName() {
        return "ended-session-recheck";
    }
}
