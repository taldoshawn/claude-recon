package d98;

/* JADX INFO: loaded from: classes.dex */
public final class ln extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public /* synthetic */ String CH;
    public final /* synthetic */ mm CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln(mm mmVar, String str, p58.f fVar) {
        super(2, fVar);
        this.CF = (byte) 2;
        this.CJ = mmVar;
        this.CH = str;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        mm mmVar = this.CJ;
        switch (b) {
            case 0:
                ln lnVar = new ln(mmVar, fVar, (byte) 0);
                lnVar.CH = ((k32.c2) obj).D();
                return lnVar;
            case 1:
                ln lnVar2 = new ln(mmVar, fVar, (byte) 1);
                lnVar2.CH = ((k32.cz) obj).B;
                return lnVar2;
            default:
                return new ln(mmVar, this.CH, fVar);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        mm mmVar = this.CJ;
        p59.b bVar = p59.b.CF;
        byte b44 = 1;
        switch (b) {
            case 0:
                String str = this.CH;
                p51.j.F(obj);
                if (!this.CG) {
                    c84.c cVar = mmVar.K2;
                    String str2 = mmVar.CK.F;
                    String str3 = mmVar.RP;
                    this.CH = null;
                    this.CG = true;
                    i22.k kVar = ((c84.f) cVar).B;
                    i22.m mVar = new i22.m(i22.bh.CF, "organizations/{organization}/chat_conversations/{chat}/serving");
                    mVar.N("organization", str2);
                    mVar.N("chat", str3);
                    mVar.S("for", "artifact");
                    mVar.S("artifact", str);
                    mVar.R = true;
                    mVar.H("Cache-Control", "no-cache, no-store");
                    obj = kVar.C(mVar.C(), j69.l.B3(), this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                return d27.n.Z((d27.g) obj);
            case 1:
                String str4 = this.CH;
                p51.j.F(obj);
                if (this.CG) {
                    return obj;
                }
                e62.m mVar2 = mmVar.QK;
                boolean zV2 = mmVar.V2();
                this.CH = null;
                this.CG = true;
                mVar2.getClass();
                Object objK = mVar2.K(str4, zV2, new e32.j9(mVar2, this, b44));
                return objK == bVar ? bVar : objK;
            default:
                p51.j.F(obj);
                if (this.CG) {
                    o80.k.N();
                    return null;
                }
                g39.b7 b7Var = mmVar.L5;
                String str5 = this.CH;
                this.CG = true;
                d37.db dbVar = new d37.db((byte) 26);
                b7Var.getClass();
                b7Var.G(str5, dbVar, new g09.d(b7Var, this, (byte) 19));
                return bVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ln(mm mmVar, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CJ = mmVar;
    }
}
