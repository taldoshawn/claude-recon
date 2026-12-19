package d08;

/* JADX INFO: loaded from: classes4.dex */
public abstract class p {
    public static final long B;
    public static final /* synthetic */ int C = 0;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(3, p80.m.SECONDS);
    }

    public static Object B(p69.g gVar, c67.bq bqVar) {
        Object objC2 = bqVar.CG;
        try {
            if (bqVar.CH) {
                p51.j.F(objC2);
            } else {
                p51.j.F(objC2);
                long j = B;
                c86.s sVar = new c86.s(gVar, (byte) 1);
                bqVar.CH = true;
                objC2 = p90.b9.C2(j, sVar, bqVar);
                p59.b bVar = p59.b.CF;
                if (objC2 == bVar) {
                    return bVar;
                }
            }
            k32.k kVar = (k32.k) objC2;
            if (kVar != null) {
                return kVar.B;
            }
            return null;
        } catch (Exception unused) {
            p90.b9.X(bqVar.getContext());
            return null;
        }
    }
}
