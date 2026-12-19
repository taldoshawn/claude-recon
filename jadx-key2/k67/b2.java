package k67;

import j84.c98;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b2 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p69.b CG;
    public final /* synthetic */ p69.b CH;
    public final /* synthetic */ int CJ;

    public /* synthetic */ b2(p69.b bVar, p69.b bVar2, int i, byte b) {
        this.CF = b;
        this.CG = bVar;
        this.CH = bVar2;
        this.CJ = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CJ;
        p69.b bVar = this.CH;
        p69.b bVar2 = this.CG;
        h9.m mVar = (h9.m) obj;
        ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                fq.D(bVar2, bVar, mVar, h9.j.C2(i | 1));
                break;
            default:
                c98.F(bVar2, bVar, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
