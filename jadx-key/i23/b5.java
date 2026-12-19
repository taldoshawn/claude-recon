package i23;

import java.util.List;
import q20.bh;

/* JADX INFO: loaded from: classes2.dex */
public final class b5 implements bh {
    public final List B;
    public final int C;

    public b5(int i, List list) {
        this.B = list;
        this.C = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        if (r6.T == r1) goto L16;
     */
    @Override // q20.bh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final q20.bx intercept(q20.bg r6) throws java.lang.Exception {
        /*
            r5 = this;
            q27.j r6 = (q27.j) r6
            q20.br r3 = r6.G
            java.util.List r0 = r5.B
            java.util.Iterator r0 = r0.iterator()
            boolean r1 = r0.hasNext()
            r4 = 0
            if (r1 != 0) goto L43
            int r5 = r5.C
            r0 = 1
            if (r5 != r0) goto L3e
            java.lang.String r0 = "Upgrade"
            q20.bc_ r1 = r3.D
            java.lang.String r0 = r1.B(r0)
            java.lang.String r1 = "websocket"
            boolean r0 = p79.b5.BX(r0, r1)
            if (r0 == 0) goto L3e
            q24.q r0 = r6.B
            okhttp3.OkHttpClient r0 = r0.CF
            boolean r0 = r0.K
            if (r0 != 0) goto L38
            q20.c r0 = r6.L
            q20.q r1 = q20.c.JS
            if (r0 != r1) goto L38
            q20.c r0 = r6.T
            if (r0 == r1) goto L3e
        L38:
            java.lang.String r0 = "A WebSocket's handshake was not sent (its URL is not shown): its client follows redirects or has an authenticator, and the request policies would not see where either sends it on. Its client needs followRedirects(false) and no authenticator, for the server or for a proxy"
            p99.d.B7(r0)
            return r4
        L3e:
            q20.bx r0 = r6.C(r3)
            return r0
        L43:
            java.lang.Object r0 = r0.next()
            j7.b.B1(r0)
            throw r4     // Catch: java.lang.Exception -> L4b
        L4b:
            r0 = move-exception
            boolean r1 = r0 instanceof java.io.IOException
            if (r1 != 0) goto L60
            java.lang.String r0 = c68.p.N(r0)
            java.lang.String r1 = "A request policy failed with "
            java.lang.String r2 = ", so the request was not sent"
            java.lang.String r0 = d54.ss.N(r1, r0, r2)
            p99.d.B7(r0)
            return r4
        L60:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: i23.b5.intercept(q20.bg):q20.bx");
    }
}
