package n95;

import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
final class fs implements o83.d {
    static final fs B = new fs();
    private static final o83.c C;
    private static final o83.c D;
    private static final o83.c F;
    private static final o83.c G;

    static {
        r rVarP = n31.c.P(1);
        HashMap map = new HashMap();
        map.put(rVarP.annotationType(), rVarP);
        C = new o83.c("inferenceCommonLogEvent", n31.c.M(map));
        r rVarP2 = n31.c.P(2);
        HashMap map2 = new HashMap();
        map2.put(rVarP2.annotationType(), rVarP2);
        D = new o83.c("options", n31.c.M(map2));
        r rVarP3 = n31.c.P(3);
        HashMap map3 = new HashMap();
        map3.put(rVarP3.annotationType(), rVarP3);
        F = new o83.c("identifyLanguageResult", n31.c.M(map3));
        r rVarP4 = n31.c.P(4);
        HashMap map4 = new HashMap();
        map4.put(rVarP4.annotationType(), rVarP4);
        G = new o83.c("identifyPossibleLanguagesResult", n31.c.M(map4));
    }

    private fs() {
    }

    @Override // o83.b
    public final /* bridge */ /* synthetic */ void B(Object obj, Object obj2) {
        kk kkVar = (kk) obj;
        o83.f fVar = (o83.f) obj2;
        fVar.C(C, kkVar.B());
        fVar.C(D, kkVar.C());
        fVar.C(F, kkVar.D());
        o83.c cVar = G;
        kkVar.F();
        fVar.C(cVar, null);
    }
}
