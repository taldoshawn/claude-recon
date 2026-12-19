package d71;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class lb implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ List CG;
    public final /* synthetic */ p69.b CH;
    public final /* synthetic */ int CJ;

    public /* synthetic */ lb(List list, p69.b bVar, int i, byte b) {
        this.CF = b;
        this.CG = list;
        this.CH = bVar;
        this.CJ = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CJ;
        p69.b bVar = this.CH;
        List list = this.CG;
        h9.m mVar = (h9.m) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                m9.H(list, bVar, mVar, h9.j.C2(i | 1));
                break;
            case 1:
                num.intValue();
                com.anthropic.claude.settings.j.Q(list, bVar, mVar, h9.j.C2(i | 1));
                break;
            case 2:
                num.intValue();
                j36.c.C(list, bVar, mVar, h9.j.C2(i | 1));
                break;
            default:
                num.intValue();
                i93.cc.G(list, bVar, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
