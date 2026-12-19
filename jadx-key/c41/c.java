package c41;

import c38.k;
import c38.w;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements k {
    public final OkHttpClient B;

    public /* synthetic */ c(q20.k kVar) {
        this.B = (OkHttpClient) kVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a6, code lost:
    
        if (r4 == r6) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object C(q20.k r9, c38.w r10, p69.j r11, p58.f r12) {
        /*
            boolean r0 = r12 instanceof c41.b
            if (r0 == 0) goto L13
            r3 = r12
            c41.b r3 = (c41.b) r3
            int r0 = r3.CJ
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r0 & r2
            if (r1 == 0) goto L13
            int r0 = r0 - r2
            r3.CJ = r0
            goto L18
        L13:
            c41.b r3 = new c41.b
            r3.<init>(r12)
        L18:
            java.lang.Object r4 = r3.CH
            int r0 = r3.CJ
            p59.b r6 = p59.b.CF
            r1 = 1
            r2 = 2
            r7 = 0
            r8 = 3
            if (r0 == 0) goto L52
            if (r0 == r1) goto L46
            if (r0 == r2) goto L3e
            if (r0 != r8) goto L38
            java.lang.Object r5 = r3.CG
            java.io.Closeable r5 = (java.io.Closeable) r5
            p69.j r0 = r3.CF
            p69.j r0 = (p69.j) r0
            p51.j.F(r4)     // Catch: java.lang.Throwable -> L36
            goto La9
        L36:
            r0 = move-exception
            goto Lae
        L38:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            p99.d.Q(r0)
            return r7
        L3e:
            p69.j r11 = r3.CF
            p69.j r11 = (p69.j) r11
            p51.j.F(r4)
            goto L92
        L46:
            java.lang.Object r9 = r3.CG
            q20.k r9 = (q20.k) r9
            p69.j r11 = r3.CF
            p69.j r11 = (p69.j) r11
            p51.j.F(r4)
            goto L61
        L52:
            p51.j.F(r4)
            r3.CF = r11
            r3.CG = r9
            r3.CJ = r1
            q20.br r4 = c00.h.BF(r10, r3)
            if (r4 == r6) goto La8
        L61:
            q20.br r4 = (q20.br) r4
            q20.l r5 = r9.B(r4)
            r0 = r11
            p69.j r0 = (p69.j) r0
            r3.CF = r0
            r3.CG = r7
            r3.CJ = r2
            p90.s r4 = new p90.s
            p58.f r0 = m90.kb.Z(r3)
            r4.<init>(r1, r0)
            r4.B0()
            c41.f r0 = new c41.f
            r0.<init>(r5, r7)
            r4.B2(r0)
            c41.h r0 = new c41.h
            r0.<init>(r4, r7)
            r5.C4(r0)
            java.lang.Object r4 = r4.V()
            if (r4 == r6) goto La8
        L92:
            r5 = r4
            java.io.Closeable r5 = (java.io.Closeable) r5
            r0 = r5
            q20.bx r0 = (q20.bx) r0     // Catch: java.lang.Throwable -> Lad
            c38.x r4 = c00.h.BD(r0)     // Catch: java.lang.Throwable -> Lad
            r3.CF = r7     // Catch: java.lang.Throwable -> Lad
            r3.CG = r5     // Catch: java.lang.Throwable -> Lad
            r3.CJ = r8     // Catch: java.lang.Throwable -> Lad
            java.lang.Object r4 = r11.invoke(r4, r3)     // Catch: java.lang.Throwable -> Lad
            if (r4 != r6) goto La9
        La8:
            return r6
        La9:
            p65.b.B(r5, r7)
            return r4
        Lad:
            r0 = move-exception
        Lae:
            throw r0     // Catch: java.lang.Throwable -> Laf
        Laf:
            r1 = move-exception
            p65.b.B(r5, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: c41.c.C(q20.k, c38.w, p69.j, p58.f):java.lang.Object");
    }

    @Override // c38.k
    public final Object B(w wVar, p69.j jVar, p58.f fVar) {
        return C(this.B, wVar, jVar, fVar);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.B == ((c) obj).B;
        }
        return false;
    }

    public final int hashCode() {
        return this.B.hashCode();
    }

    public final String toString() {
        return "CallFactoryNetworkClient(callFactory=" + this.B + ")";
    }
}
