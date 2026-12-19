package d27;

import p51.b2;
import p90.bf;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends g51.f implements p69.j {
    public final /* synthetic */ byte CH = 0;
    public byte CJ;
    public final /* synthetic */ bf CK;
    public final /* synthetic */ p69.g CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(bf bfVar, p69.g gVar) {
        super(2, null);
        this.CK = bfVar;
        this.CL = gVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        b2 b2Var = b2.B;
        p69.g gVar = this.CL;
        bf bfVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                byte b44 = this.CJ;
                if (b44 == 0) {
                    this.CJ = (byte) 1;
                    if (gVar.invoke(this) != bVar) {
                    }
                    return bVar;
                }
                if (b44 != 1) {
                    return b2Var;
                }
                this.CJ = (byte) 2;
                if (bfVar.V(this) != bVar) {
                    return b2Var;
                }
                return bVar;
            default:
                p51.j.F(obj);
                byte b56 = this.CJ;
                if (b56 == 0) {
                    this.CJ = (byte) 1;
                    obj = bfVar.V(this);
                    if (obj != bVar) {
                    }
                    return bVar;
                }
                if (b56 != 1) {
                    return b2Var;
                }
                if (((Boolean) obj).booleanValue()) {
                    return b2Var;
                }
                this.CJ = (byte) 2;
                if (gVar.invoke(this) != bVar) {
                    return b2Var;
                }
                return bVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(p69.g gVar, bf bfVar) {
        super(2, null);
        this.CL = gVar;
        this.CK = bfVar;
    }
}
