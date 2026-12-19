package e32;

/* JADX INFO: loaded from: classes4.dex */
public final class gq extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public /* synthetic */ boolean CG;
    public final /* synthetic */ k0 CH;
    public final /* synthetic */ String CJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gq(k0 k0Var, String str, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = k0Var;
        this.CJ = str;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        String str = this.CJ;
        k0 k0Var = this.CH;
        switch (b) {
            case 0:
                gq gqVar = new gq(k0Var, str, fVar, (byte) 0);
                gqVar.CG = ((Boolean) obj).booleanValue();
                return gqVar;
            default:
                gq gqVar2 = new gq(k0Var, str, fVar, (byte) 1);
                gqVar2.CG = ((Boolean) obj).booleanValue();
                return gqVar2;
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        String str = this.CJ;
        k0 k0Var = this.CH;
        boolean z = this.CG;
        switch (b) {
            case 0:
                p51.j.F(obj);
                e59.h hVar = k0Var.KG.B;
                if (hVar != null) {
                    j4.b4 b4Var = hVar.S;
                    if (!z) {
                        b4Var.remove(new k32.bp(str));
                    } else {
                        b4Var.add(new k32.bp(str));
                    }
                }
                break;
            default:
                p51.j.F(obj);
                e59.h hVar2 = k0Var.KG.B;
                if (hVar2 != null) {
                    hVar2.BT(hVar2.T, str, z, false);
                }
                break;
        }
        return b2Var;
    }
}
