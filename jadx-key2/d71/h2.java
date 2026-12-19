package d71;

import j84.bl2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h2 implements p69.j {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ String CG;
    public final /* synthetic */ String CH;
    public final /* synthetic */ String CJ;
    public final /* synthetic */ int CK;

    public /* synthetic */ h2(String str, String str2, String str3, int i, byte b) {
        this.CF = b;
        this.CG = str;
        this.CH = str2;
        this.CJ = str3;
        this.CK = i;
    }

    @Override // p69.j
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        int i = this.CK;
        String str = this.CJ;
        String str2 = this.CH;
        String str3 = this.CG;
        h9.m mVar = (h9.m) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                hb.H(str3, str2, str, mVar, h9.j.C2(i | 1));
                break;
            case 1:
                num.getClass();
                f44.q7.F(str3, str2, str, mVar, h9.j.C2(i | 1));
                break;
            case 2:
                num.intValue();
                g90.fg.H(str3, str2, str, mVar, h9.j.C2(i | 1));
                break;
            case 3:
                num.getClass();
                j25.x.C(str3, str2, str, mVar, h9.j.C2(i | 1));
                break;
            case 4:
                num.getClass();
                bl2.R(str3, str2, str, mVar, h9.j.C2(i | 1));
                break;
            case 5:
                num.getClass();
                bl2.W(str3, str2, str, mVar, h9.j.C2(i | 1));
                break;
            case 6:
                num.intValue();
                j78.k.S(str3, str2, str, mVar, h9.j.C2(i | 1));
                break;
            default:
                num.intValue();
                j78.k.S(str3, str2, str, mVar, h9.j.C2(i | 1));
                break;
        }
        return b2Var;
    }
}
