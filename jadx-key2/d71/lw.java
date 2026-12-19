package d71;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class lw implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.k CG;
    public final /* synthetic */ p69.b CH;

    public /* synthetic */ lw(byte b, p69.b bVar, p69.k kVar) {
        this.CF = b;
        this.CG = kVar;
        this.CH = bVar;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p69.b bVar = this.CH;
        p69.k kVar = this.CG;
        h9.m mVar = (h9.m) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                if (g51.d.J9(mVar, num.intValue())) {
                    kVar.invoke(bVar, mVar, 0);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 1:
                if (g51.d.J9(mVar, num.intValue())) {
                    kVar.invoke(bVar, mVar, 0);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            case 2:
                if (g51.d.J9(mVar, num.intValue())) {
                    kVar.invoke(bVar, mVar, 0);
                } else {
                    ((h9.bf) mVar).C4();
                }
                return b2Var;
            default:
                num.getClass();
                h9.bf bfVar = (h9.bf) mVar;
                bfVar.CD(-852963165);
                List list = (List) kVar.invoke(bVar, bfVar, 0);
                bfVar.Z(false);
                return list;
        }
    }
}
