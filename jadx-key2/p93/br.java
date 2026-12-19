package p93;

import dalvik.annotation.optimization.NeverInline;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class br {
    public static final int B = (int) p96.c.M("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, 2147483647L);

    /* JADX WARN: Multi-variable type inference failed */
    public static final p94.m B(p pVar, p69.j jVar) {
        return D(pVar, new bq((p51.d) jVar, (p58.f) null, (byte) (0 == true ? 1 : 0)));
    }

    @NeverInline
    public static final k C(p... pVarArr) {
        return new k(pVarArr.length == 0 ? p52.b9.CF : new p52.x(pVarArr, (byte) 0), p58.l.CF, -2, 1, (byte) 1);
    }

    @NeverInline
    public static final p94.m D(p pVar, p69.k kVar) {
        return new p94.m(kVar, pVar, p58.l.CF, -2, 1);
    }
}
