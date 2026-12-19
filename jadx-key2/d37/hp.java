package d37;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hp implements p69.j {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ List CG;
    public final /* synthetic */ p69.g CH;
    public final /* synthetic */ p69.b CJ;
    public final /* synthetic */ int CK;

    public /* synthetic */ hp(List list, p69.b bVar, p69.g gVar, int i) {
        this.CG = list;
        this.CJ = bVar;
        this.CH = gVar;
        this.CK = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CK;
        p69.b bVar = this.CJ;
        p69.g gVar = this.CH;
        List list = this.CG;
        h9.m mVar = (h9.m) obj;
        ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                com.anthropic.claude.app.w.C(h9.j.C2(i | 1), mVar, list, bVar, gVar);
                break;
            default:
                i93.b7.H(h9.j.C2(i | 1), mVar, list, bVar, gVar);
                break;
        }
        return b2Var;
    }

    public /* synthetic */ hp(List list, p69.g gVar, p69.b bVar, int i) {
        this.CG = list;
        this.CH = gVar;
        this.CJ = bVar;
        this.CK = i;
    }
}
