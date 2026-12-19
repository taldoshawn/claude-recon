package i22;

/* JADX INFO: loaded from: classes2.dex */
public final class q {
    public final g65.c B;

    public q(String str) {
        g65.c cVarB3 = io.sentry.util.k.B3(str);
        this.B = cVarB3;
        if (p79.x.CG(cVarB3.K1, '?')) {
            p99.d.B3("A base URL must not have a query");
            throw null;
        }
        if (p79.x.CK(cVarB3.B38(), '/')) {
            return;
        }
        p99.d.B3("A base URL's path must end in /");
        throw null;
    }
}
