package d37;

import f16.ch4;

/* JADX INFO: loaded from: classes5.dex */
public final class k7 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ p69.b CK;
    public final /* synthetic */ ch4 CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k7(p69.b bVar, ch4 ch4Var, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = bVar;
        this.CL = ch4Var;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        ch4 ch4Var = this.CL;
        p69.b bVar = this.CK;
        p59.b bVar2 = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                boolean z = false;
                if (this.CJ) {
                    if (((Boolean) obj).booleanValue()) {
                        z = true;
                    }
                } else if (((Boolean) bVar.invoke()).booleanValue()) {
                    this.CJ = true;
                    ch4Var.getClass();
                    obj = ch4Var.B(bVar, new d70.v(ch4Var, this, (byte) 17));
                    if (obj == bVar2) {
                        return bVar2;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objBX = p90.b9.BX(p90.cr.CG, new k7(bVar, ch4Var, (byte) 0), this);
                return objBX == bVar2 ? bVar2 : objBX;
        }
    }
}
