package d71;

/* JADX INFO: loaded from: classes3.dex */
public final class rp extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ p90.z CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rp(p90.z zVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = zVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        p90.z zVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return ((p90.b0) zVar).V(this) == bVar ? bVar : b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objV = ((p90.b0) zVar).V(this);
                return objV == bVar ? bVar : objV;
            case 2:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objV2 = ((p90.b0) zVar).V(this);
                return objV2 == bVar ? bVar : objV2;
            case 3:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objV3 = ((p90.b0) zVar).V(this);
                return objV3 == bVar ? bVar : objV3;
            case 4:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return ((p90.b0) zVar).V(this) == bVar ? bVar : b2Var;
            case 5:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objV4 = ((p90.b0) zVar).V(this);
                return objV4 == bVar ? bVar : objV4;
            case 6:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objV5 = ((p90.b0) zVar).V(this);
                return objV5 == bVar ? bVar : objV5;
            case 7:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objV6 = ((p90.b0) zVar).V(this);
                return objV6 == bVar ? bVar : objV6;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objV7 = ((p90.b0) zVar).V(this);
                return objV7 == bVar ? bVar : objV7;
        }
    }
}
