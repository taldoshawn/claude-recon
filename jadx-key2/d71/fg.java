package d71;

import f36.bf7;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fg implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p25.f CG;
    public final /* synthetic */ String CH;
    public final /* synthetic */ m4.dm CJ;

    public /* synthetic */ fg(p25.f fVar, String str, m4.dm dmVar, byte b) {
        this.CF = b;
        this.CG = fVar;
        this.CH = str;
        this.CJ = dmVar;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        String str = this.CH;
        p25.f fVar = this.CG;
        switch (b) {
            case 0:
                fVar.B(str, new d68.h6(1, this.CJ, null, "", "5ff32f32a9ef", 0, (byte) 18));
                break;
            case 1:
                fVar.B(str, new d68.h6(1, this.CJ, null, "", "5ff32f32a9ef", 0, (byte) 19));
                break;
            case 2:
                fVar.B(str, new f34.k6(1, this.CJ, null, "", "5ff32f32a9ef", 0, (byte) 17));
                break;
            case 3:
                fVar.B(str, new f34.k6(1, this.CJ, null, "", "5ff32f32a9ef", 0, (byte) 18));
                break;
            case 4:
                fVar.B(str, new f34.k6(1, this.CJ, null, "", "5ff32f32a9ef", 0, (byte) 20));
                break;
            case 5:
                fVar.B(str, new f34.k6(1, this.CJ, null, "", "5ff32f32a9ef", 0, (byte) 25));
                break;
            default:
                fVar.B(str, new bf7(1, this.CJ, null, "", "5ff32f32a9ef", 0, (byte) 29));
                break;
        }
        return b2Var;
    }
}
