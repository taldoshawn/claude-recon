package e32;

import c70.tl;

/* JADX INFO: loaded from: classes4.dex */
public final class bv extends p60.l implements p69.l {
    public boolean CF;
    public /* synthetic */ p51.k CG;
    public /* synthetic */ p69.b CH;
    public /* synthetic */ p69.b CJ;
    public final /* synthetic */ c9 CK;
    public final /* synthetic */ String CL;
    public final /* synthetic */ c70.df CM;
    public final /* synthetic */ tl CN;
    public final /* synthetic */ p69.j CP;
    public final /* synthetic */ p69.b JX;
    public final /* synthetic */ p69.b JZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bv(c9 c9Var, String str, c70.df dfVar, tl tlVar, p69.j jVar, p69.b bVar, p69.b bVar2, p58.f fVar) {
        super(4, fVar);
        this.CK = c9Var;
        this.CL = str;
        this.CM = dfVar;
        this.CN = tlVar;
        this.CP = jVar;
        this.JX = bVar;
        this.JZ = bVar2;
    }

    @Override // p69.l
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        p69.b bVar = this.JX;
        p69.b bVar2 = this.JZ;
        bv bvVar = new bv(this.CK, this.CL, this.CM, this.CN, this.CP, bVar, bVar2, (p58.f) obj4);
        bvVar.CG = (p51.k) obj;
        bvVar.CH = (p69.b) obj2;
        bvVar.CJ = (p69.b) obj3;
        return bvVar.invokeSuspend(p51.b2.B);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p51.k kVar = this.CG;
        p69.b bVar = this.CH;
        p69.b bVar2 = this.CJ;
        p51.j.F(obj);
        if (!this.CF) {
            String str = ((g25.v) kVar.CF).B;
            e38.bt btVar = this.CK.B;
            d45.c1 c1Var = new d45.c1(bVar, this.JZ, (byte) 9);
            this.CG = null;
            this.CH = null;
            this.CJ = null;
            this.CF = true;
            Object objB = e38.bt.B(btVar, str, this.CL, this.CM, this.CN, this.CP, null, c1Var, bVar2, this.JX, null, null, null, false, null, null, this, 28192);
            p59.b bVar3 = p59.b.CF;
            if (objB == bVar3) {
                return bVar3;
            }
        }
        return p51.b2.B;
    }
}
