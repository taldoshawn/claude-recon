package d71;

import f36.vw;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class hm implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ int CG;
    public final /* synthetic */ p69.b CH;
    public final /* synthetic */ j6.w CJ;
    public final /* synthetic */ int CK;

    public /* synthetic */ hm(int i, int i24, j6.w wVar, p69.b bVar) {
        this.CF = (byte) 0;
        this.CG = i;
        this.CJ = wVar;
        this.CH = bVar;
        this.CK = i24;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CK;
        j6.w wVar = this.CJ;
        p69.b bVar = this.CH;
        int i24 = this.CG;
        h9.m mVar = (h9.m) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                hw.B(wVar, bVar, mVar, i24, h9.j.C2(i | 1));
                break;
            case 1:
                num.getClass();
                com.anthropic.claude.code.remote.devices.c.S(wVar, bVar, mVar, i24, h9.j.C2(i | 1));
                break;
            case 2:
                num.getClass();
                f36.hn.B(wVar, bVar, mVar, i24, h9.j.C2(i | 1));
                break;
            case 3:
                num.getClass();
                vw.BK(wVar, bVar, mVar, i24, h9.j.C2(i | 1));
                break;
            case 4:
                num.getClass();
                f44.n9.N(wVar, bVar, mVar, i24, h9.j.C2(i | 1));
                break;
            case 5:
                num.intValue();
                g01.t.H(wVar, bVar, mVar, i24, h9.j.C2(i | 1));
                break;
            default:
                num.intValue();
                j49.cv.M(wVar, bVar, mVar, i24, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }

    public /* synthetic */ hm(byte b, int i, int i24, j6.w wVar, p69.b bVar) {
        this.CF = b;
        this.CG = i;
        this.CH = bVar;
        this.CJ = wVar;
        this.CK = i24;
    }
}
