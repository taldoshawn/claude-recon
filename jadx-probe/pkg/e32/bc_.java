package e32;

import j84.bm9;

/* JADX INFO: loaded from: classes6.dex */
public final class bc_ extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ k61.cc CK;
    public final /* synthetic */ m4.dt CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bc_(k61.cc ccVar, m4.dt dtVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = ccVar;
        this.CL = dtVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        bm9 bm9Var;
        p58.k kVar;
        byte b = this.CH;
        p51.b2 b2Var = p51.b2.B;
        m4.dt dtVar = this.CL;
        k61.cc ccVar = this.CK;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                d45.cb cbVar = new d45.cb(dtVar, (byte) 2);
                this.CJ = true;
                Object objP = k61.w.P(ccVar, cbVar, this);
                return objP == bVar ? bVar : objP;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                d45.cb cbVar2 = new d45.cb(dtVar, (byte) 2);
                this.CJ = true;
                Object objP2 = k61.w.P(ccVar, cbVar2, this);
                return objP2 == bVar ? bVar : objP2;
            case 2:
                p51.j.F(obj);
                boolean z = this.CJ;
                while (dtVar.C() && !ccVar.F()) {
                    j84.p1 p1Var = new j84.p1((byte) 29);
                    this.CJ = true;
                    p58.k kVar2 = this.CG;
                    kVar2.getClass();
                    if (h9.j.B7(kVar2).BT(p1Var, this) == bVar) {
                        return bVar;
                    }
                }
                return b2Var;
            case 3:
                p51.j.F(obj);
                boolean z8 = this.CJ;
                do {
                    if (dtVar.C() && ccVar.F()) {
                        return b2Var;
                    }
                    bm9Var = new bm9((byte) 10);
                    this.CJ = true;
                    kVar = this.CG;
                    kVar.getClass();
                } while (h9.j.B7(kVar).BT(bm9Var, this) != bVar);
                return bVar;
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                d71.m mVar = new d71.m(dtVar, (byte) 26);
                this.CJ = true;
                Object objP3 = k61.w.P(ccVar, mVar, this);
                return objP3 == bVar ? bVar : objP3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bc_(m4.dt dtVar, k61.cc ccVar, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = dtVar;
        this.CK = ccVar;
    }
}
