package e32;

import c70.tl;
import d54.bs9;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class c4 extends p60.l implements p69.l {
    public boolean CF;
    public /* synthetic */ String CG;
    public /* synthetic */ p69.b CH;
    public /* synthetic */ p69.b CJ;
    public final /* synthetic */ c9 CK;
    public final /* synthetic */ String CL;
    public final /* synthetic */ p69.j CM;
    public final /* synthetic */ p69.g CN;
    public final /* synthetic */ p70.b2 CP;
    public final /* synthetic */ p69.g JX;
    public final /* synthetic */ p69.b JZ;
    public final /* synthetic */ ArrayList K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(c9 c9Var, String str, p69.j jVar, p69.g gVar, p70.b2 b2Var, p69.g gVar2, p69.b bVar, ArrayList arrayList, p58.f fVar) {
        super(4, fVar);
        this.CK = c9Var;
        this.CL = str;
        this.CM = jVar;
        this.CN = gVar;
        this.CP = b2Var;
        this.JX = gVar2;
        this.JZ = bVar;
        this.K0 = arrayList;
    }

    @Override // p69.l
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        String str = ((g25.v) obj).B;
        p69.b bVar = this.JZ;
        ArrayList arrayList = this.K0;
        c4 c4Var = new c4(this.CK, this.CL, this.CM, this.CN, this.CP, this.JX, bVar, arrayList, (p58.f) obj4);
        c4Var.CG = str;
        c4Var.CH = (p69.b) obj2;
        c4Var.CJ = (p69.b) obj3;
        return c4Var.invokeSuspend(p51.b2.B);
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        String str = this.CG;
        p69.b bVar = this.CH;
        p69.b bVar2 = this.CJ;
        p51.j.F(obj);
        if (!this.CF) {
            p70.b2 b2Var = new p70.b2();
            c9 c9Var = this.CK;
            e38.bt btVar = c9Var.B;
            bs9 bs9Var = new bs9(b2Var, this.CM, this.CN, str, this.CP);
            e00.gd gdVar = new e00.gd(b2Var, this.JX, str, bVar, (byte) 16);
            d77.bd bdVar = new d77.bd(str, this.CN, this.JZ, c9Var, this.K0, (byte) 21);
            this.CG = null;
            this.CH = null;
            this.CJ = null;
            this.CF = true;
            Object objB = e38.bt.B(btVar, str, this.CL, c70.df.RESTORED_SHARE, tl.CHAT_SCREEN, bs9Var, null, gdVar, bVar2, bdVar, null, null, null, true, null, null, this, 28192);
            p59.b bVar3 = p59.b.CF;
            if (objB == bVar3) {
                return bVar3;
            }
        }
        return p51.b2.B;
    }
}
