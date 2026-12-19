package j10;

import i97.vh;

/* JADX INFO: loaded from: classes2.dex */
public final class mr implements mq {
    public final jv B;
    public final j11.c7 C;
    public final q14.c D;
    public final g12.j F;
    public final g73.b G;
    public final g62.c H;

    public mr(jv jvVar, j11.c7 c7Var, q14.c cVar, g12.j jVar, g73.b bVar, g62.c cVar2) {
        this.B = jvVar;
        this.C = c7Var;
        this.D = cVar;
        this.F = jVar;
        this.G = bVar;
        this.H = cVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0060, code lost:
    
        if (r3 == r7) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(java.lang.String r9, java.lang.String r10, i97.vh r11) {
        /*
            r8 = this;
            java.lang.Object r3 = r11.CG
            p51.j.F(r3)
            byte r0 = r11.CH
            g12.j r4 = r8.F
            p59.b r7 = p59.b.CF
            r1 = 1
            if (r0 == 0) goto L1a
            if (r0 == r1) goto L15
            java.lang.Object r5 = r11.CK
            d27.f r5 = (d27.f) r5
            goto L63
        L15:
            java.lang.Object r10 = r11.CJ
            java.lang.String r10 = (java.lang.String) r10
            goto L2d
        L1a:
            r11.CJ = r10
            r11.CH = r1
            j10.jv r0 = r8.B
            q14.c r3 = r8.D
            j11.c7 r5 = r8.C
            r1 = r9
            r2 = r10
            r6 = r11
            java.lang.Object r3 = i93.b3.B0(r0, r1, r2, r3, r4, r5, r6)
            if (r3 == r7) goto L62
        L2d:
            d27.g r3 = (d27.g) r3
            int r0 = c68.p.B2(r3)
            r1 = -1
            r6 = 0
            if (r0 == r1) goto L6d
            if (r0 == 0) goto L3a
            return r3
        L3a:
            r5 = r3
            d27.f r5 = (d27.f) r5
            java.lang.Object r0 = r5.CG
            j10.x r0 = (j10.x) r0
            if (r0 != 0) goto L4b
            d27.f r0 = new d27.f
            int r1 = r5.CF
            r0.<init>(r1, r6)
            return r0
        L4b:
            p90.b4 r1 = r4.getDefault()
            i98.dq r2 = new i98.dq
            r3 = 5
            r2.<init>(r8, r0, r10, r3)
            r11.CJ = r6
            r11.CK = r5
            r0 = 2
            r11.CH = r0
            java.lang.Object r3 = p90.b9.BX(r1, r2, r11)
            if (r3 != r7) goto L63
        L62:
            return r7
        L63:
            j10.fx r3 = (j10.fx) r3
            d27.f r0 = new d27.f
            int r1 = r5.CF
            r0.<init>(r1, r3)
            return r0
        L6d:
            o80.k.X()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: j10.mr.B(java.lang.String, java.lang.String, i97.vh):java.lang.Object");
    }

    @Override // j10.mq
    public final Object D2(String str, String str2, g51.f fVar) {
        return B(str, str2, new vh(this, fVar, (byte) 7));
    }
}
