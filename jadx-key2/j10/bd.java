package j10;

import j18.b20;

/* JADX INFO: loaded from: classes5.dex */
public final class bd extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public boolean CK;
    public final /* synthetic */ bj CL;
    public final /* synthetic */ String CM;
    public final /* synthetic */ String CN;
    public final /* synthetic */ long CP;
    public final /* synthetic */ int JX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bd(bj bjVar, String str, String str2, long j, int i, byte b) {
        super(2, null);
        this.CJ = b;
        this.CL = bjVar;
        this.CM = str;
        this.CN = str2;
        this.CP = j;
        this.JX = i;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CJ;
        int i = this.JX;
        long j = this.CP;
        String str = this.CN;
        String str2 = this.CM;
        bj bjVar = this.CL;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p69.g gVar = (p69.g) this.CH;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                i22.k kVar = bjVar.B;
                i22.n nVarG = bj.G(str2, str, null, new Long(j), new Integer(i));
                this.CH = null;
                this.CK = true;
                Object objG = kVar.G(nVarG, gVar, this);
                return objG == bVar ? bVar : objG;
            default:
                p69.g gVar2 = (p69.g) this.CH;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                i22.k kVar2 = bjVar.B;
                i22.n nVarJ = bj.J(str2, new b20(str, new Long(j), new Long(i)));
                this.CH = null;
                this.CK = true;
                Object objG2 = kVar2.G(nVarJ, gVar2, this);
                return objG2 == bVar ? bVar : objG2;
        }
    }
}
