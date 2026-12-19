package d71;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qb implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ g35.j CG;

    public /* synthetic */ qb(g35.j jVar, byte b) {
        this.CF = b;
        this.CG = jVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        g35.j jVar = this.CG;
        switch (b) {
            case 0:
                return ((g35.b) jVar).C(((g35.h) obj).B);
            case 1:
                return g3.BP(jVar, ((Integer) obj).intValue());
            case 2:
                return ((g35.b) jVar).C(((g35.h) obj).B);
            case 3:
                return ((g35.b) jVar).C(((g35.h) obj).B);
            case 4:
                p51.k kVar = (p51.k) obj;
                int i = ((g35.h) kVar.CF).B;
                List list = (List) kVar.CG;
                String strC = ((g35.b) jVar).C(i);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    strC = p79.b5.C1(strC, "^1", (String) it.next(), false);
                }
                return strC;
            default:
                return ((g35.b) jVar).C(((g35.h) obj).B);
        }
    }
}
