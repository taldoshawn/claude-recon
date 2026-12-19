package j82;

import i97.vh;
import j78.j2;

/* JADX INFO: loaded from: classes2.dex */
public final class bl {
    public static final t5.d K = new t5.d("at");
    public static final t5.d L = new t5.d("links_listed");
    public static final long M;
    public final g12.j B;
    public final g12.z C;
    public final j2 D;
    public final j2 F;
    public final p51.p G;
    public final q00.d H = new q00.d();
    public boolean J;

    static {
        p80.h hVar = p80.j.CG;
        M = p80.l.W(15, p80.m.MINUTES);
    }

    public bl(g79.p pVar, g12.j jVar, g12.z zVar, j2 j2Var, j2 j2Var2) {
        this.B = jVar;
        this.C = zVar;
        this.D = j2Var;
        this.F = j2Var2;
        this.G = p51.j.D(new d70.bb(pVar, (byte) 3));
    }

    public final void B() {
        this.J = false;
        p90.b9.BF(this.C, null, 4, new j50.q((Object) this, (byte) 16), 1);
    }

    public final Object C(int i, j47.b6 b6Var) throws Throwable {
        p70.b7 b7Var;
        p51.j.F(b6Var.CG);
        if (b6Var.CH) {
            b7Var = (p70.b7) b6Var.CJ;
        } else {
            if (this.J) {
                return null;
            }
            boolean zBooleanValue = ((Boolean) this.D.invoke()).booleanValue();
            b7Var = new p70.b7();
            d50.df dfVar = new d50.df(b7Var, this, zBooleanValue, i);
            b6Var.CJ = b7Var;
            b6Var.CH = true;
            Object objD = D(dfVar, new vh(this, b6Var, (byte) 23));
            p59.b bVar = p59.b.CF;
            if (objD == bVar) {
                return bVar;
            }
        }
        return b7Var.CF;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
    
        if (r4 == r5) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D(p69.g r9, i97.vh r10) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.Object r4 = r10.CG
            byte r6 = r10.CH
            p59.b r5 = p59.b.CF
            r0 = 1
            r7 = 0
            if (r6 == 0) goto L1e
            java.lang.Object r3 = r10.CK
            q00.b r3 = (q00.b) r3
            java.lang.Object r9 = r10.CJ
            p69.g r9 = (p69.g) r9
            if (r6 == r0) goto L1a
            p51.j.F(r4)     // Catch: java.lang.Throwable -> L18
            goto L49
        L18:
            r0 = move-exception
            goto L50
        L1a:
            p51.j.F(r4)     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L7b
            goto L2f
        L1e:
            p51.j.F(r4)
            q00.d r3 = r8.H     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L7b
            r10.CJ = r9     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L7b
            r10.CK = r3     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L7b
            r10.CH = r0     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L7b
            java.lang.Object r0 = r3.B(r7, r10)     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L7b
            if (r0 == r5) goto L48
        L2f:
            g12.j r0 = r8.B     // Catch: java.lang.Throwable -> L4f
            p90.b4 r6 = r0.getDefault()     // Catch: java.lang.Throwable -> L4f
            j80.d7 r4 = new j80.d7     // Catch: java.lang.Throwable -> L4f
            r0 = 5
            r4.<init>(r8, r9, r0)     // Catch: java.lang.Throwable -> L4f
            r10.CJ = r7     // Catch: java.lang.Throwable -> L4f
            r10.CK = r3     // Catch: java.lang.Throwable -> L4f
            r0 = 2
            r10.CH = r0     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r4 = p90.b9.BX(r6, r4, r10)     // Catch: java.lang.Throwable -> L4f
            if (r4 != r5) goto L49
        L48:
            return r5
        L49:
            t5.b r4 = (t5.b) r4     // Catch: java.lang.Throwable -> L18
            r3.S(r7)     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L7b
            goto L78
        L4f:
            r0 = move-exception
        L50:
            r3.S(r7)     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L7b
            throw r0     // Catch: java.lang.Exception -> L54 java.util.concurrent.CancellationException -> L7b
        L54:
            r0 = move-exception
            java.lang.String r3 = i3.b.B4(r0)
            java.lang.String r0 = "native_link"
            java.lang.String r1 = "sign_in_left_open"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r3}
            java.util.List r0 = p52.v.T(r0)
            java.lang.String r1 = "The app could not read or write its record on the phone that a person left for their bank's sign-in ("
            java.lang.String r2 = "). It may not show that a bank link did not finish, or may show it of a link that did not fail."
            java.lang.String r2 = d54.ss.N(r1, r3, r2)
            g59.z r1 = g59.z.CG
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 248(0xf8, float:3.48E-43)
            f04.dp.C8(r0, r1, r2, r3, r4, r5, r6, r7)
        L78:
            p51.b2 r0 = p51.b2.B
            return r0
        L7b:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j82.bl.D(p69.g, i97.vh):java.lang.Object");
    }
}
