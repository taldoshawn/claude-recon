package d71;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f9 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ List CG;
    public final /* synthetic */ p69.b CH;
    public final /* synthetic */ p69.b CJ;
    public final /* synthetic */ int CK;

    public /* synthetic */ f9(List list, p69.b bVar, p69.b bVar2, int i, byte b) {
        this.CF = b;
        this.CG = list;
        this.CH = bVar;
        this.CJ = bVar2;
        this.CK = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CK;
        p69.b bVar = this.CJ;
        p69.b bVar2 = this.CH;
        List list = this.CG;
        h9.m mVar = (h9.m) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                fd.C(list, bVar2, bVar, mVar, h9.j.C2(i | 1));
                break;
            default:
                num.intValue();
                j25.x.B(list, bVar2, bVar, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
