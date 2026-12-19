package d37;

import h0.mr;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class kn extends p60.l implements p69.k {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public /* synthetic */ Object CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kn(Object obj, p58.f fVar, byte b) {
        super(3, fVar);
        this.CF = b;
        this.CH = obj;
    }

    @Override // p69.k
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        byte b44 = 3;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                kn knVar = new kn((byte) 0, (int) b44, (p58.f) obj3);
                knVar.CH = (z9.w) obj;
                knVar.CG = zBooleanValue;
                return knVar.invokeSuspend(b2Var);
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                kn knVar2 = new kn((byte) 1, (int) b44, (p58.f) obj3);
                knVar2.CH = (List) obj;
                knVar2.CG = zBooleanValue2;
                return knVar2.invokeSuspend(b2Var);
            case 2:
                ((Number) obj2).floatValue();
                return new kn(this.CH, (p58.f) obj3, (byte) 2).invokeSuspend(b2Var);
            case 3:
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                kn knVar3 = new kn(b44, b44, (p58.f) obj3);
                knVar3.CH = (h34.gs) obj;
                knVar3.CG = zBooleanValue3;
                return knVar3.invokeSuspend(b2Var);
            case 4:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                kn knVar4 = new kn(this.CH, (p58.f) obj3, (byte) 4);
                knVar4.CG = zBooleanValue4;
                return knVar4.invokeSuspend(b2Var);
            default:
                kn knVar5 = new kn((byte) 5, (int) b44, (p58.f) obj3);
                knVar5.CH = (Throwable) obj2;
                return knVar5.invokeSuspend(b2Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00b6  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z8;
        boolean z10;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                z9.w wVar = (z9.w) this.CH;
                boolean z11 = this.CG;
                p51.j.F(obj);
                if (z11) {
                    z = wVar.B(z9.w.CK);
                }
                return Boolean.valueOf(z);
            case 1:
                List list = (List) this.CH;
                boolean z12 = this.CG;
                p51.j.F(obj);
                if (!z12) {
                    list = null;
                }
                return list == null ? p52.b9.CF : list;
            case 2:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                h0.dl dlVar = (h0.dl) this.CH;
                this.CG = true;
                d2.bs bsVar = g82.d4.B;
                mr mrVar = dlVar.B;
                float f = mrVar.B() >= 0.5f ? mrVar.B : 0.0f;
                float fC = mrVar.D.C();
                d3.p pVarB6 = dlVar.C;
                if (pVarB6 == null) {
                    pVarB6 = d3.h.B6(0.0f, 0.0f, null, 7);
                }
                Object objJ = d3.h.J(fC, f, pVarB6, new g78.d(dlVar, (byte) 6), this, 4);
                if (objJ != bVar) {
                    objJ = b2Var;
                }
                return objJ == bVar ? bVar : b2Var;
            case 3:
                h34.gs gsVar = (h34.gs) this.CH;
                boolean z13 = this.CG;
                p51.j.F(obj);
                if (gsVar != null) {
                    z8 = z13;
                }
                return Boolean.valueOf(z8);
            case 4:
                boolean z14 = this.CG;
                p51.j.F(obj);
                if (z14) {
                    z10 = ((i79.d0) this.CH).C() ? false : true;
                }
                return Boolean.valueOf(z10);
            default:
                Throwable th = (Throwable) this.CH;
                p51.j.F(obj);
                if (this.CG) {
                    o80.k.N();
                    return null;
                }
                if (th != null) {
                    return b2Var;
                }
                this.CH = null;
                this.CG = true;
                p90.b9.N(this);
                return bVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kn(byte b) {
        super(3, null);
        this.CF = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kn(byte b, int i, p58.f fVar) {
        super(i, fVar);
        this.CF = b;
    }
}
