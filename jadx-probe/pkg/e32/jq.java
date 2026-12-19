package e32;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class jq extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ k0 CK;
    public final /* synthetic */ h3 CL;
    public final /* synthetic */ ArrayList CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jq(k0 k0Var, h3 h3Var, ArrayList arrayList, byte b) {
        super(2, null);
        this.CH = b;
        this.CK = k0Var;
        this.CL = h3Var;
        this.CM = arrayList;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = 0;
        switch (this.CH) {
            case 0:
                p59.b bVar = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ && !this.CK.XS() && !((Boolean) this.CK.PZ.getValue()).booleanValue()) {
                    e37.j jVarBC4 = this.CL.C;
                    if (jVarBC4 == null) {
                        k0 k0Var = this.CK;
                        jVarBC4 = k0Var.BC4("", null, false, false, null, k0Var.S5().D6());
                    }
                    ArrayList arrayList = this.CM;
                    e37.j jVarB = e37.j.B(jVarBC4, null, null, null, p52.b2.CZ(jVarBC4.F, e38.b3.J(arrayList)), p52.b2.CZ(jVarBC4.G, e38.b3.B(arrayList)), null, null, p52.b2.CZ(jVarBC4.M, e38.b3.F(arrayList)), null, null, false, false, false, null, null, false, false, null, null, false, null, 536870375);
                    k0 k0Var2 = this.CK;
                    h3 h3Var = this.CL;
                    h3 h3Var2 = new h3(h3Var.B, jVarB, h3Var.D, h3Var.F);
                    h3Var2.H = h3Var.H;
                    k0Var2.MT = h3Var2;
                    this.CJ = true;
                    if (k0Var2.B48(this) == bVar) {
                        return bVar;
                    }
                }
                c9 c9VarRN = this.CK.RN();
                String str = this.CK.S0().C;
                ArrayList arrayList2 = this.CM;
                k0 k0Var3 = this.CK;
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    e38.bq bqVar = (e38.bq) obj2;
                    Iterator it = p78.t.BZ(k0Var3.KT, new e29.v((byte) 17)).iterator();
                    do {
                        if (!it.hasNext()) {
                            arrayList3.add(obj2);
                        }
                        break;
                    } while (!k0.ZX((e37.j) it.next(), bqVar));
                }
                ArrayList arrayList4 = new ArrayList(p52.b3.B5(arrayList3, 10));
                int size2 = arrayList3.size();
                int i24 = 0;
                while (i24 < size2) {
                    Object obj3 = arrayList3.get(i24);
                    i24++;
                    arrayList4.add(((e38.bq) obj3).B17());
                }
                c9.R(c9VarRN, str, p52.b2.DZ(arrayList4), null, 4);
                return p51.b2.B;
            default:
                p59.b bVar2 = p59.b.CF;
                p51.j.F(obj);
                if (!this.CJ) {
                    p90.cr crVar = p90.cr.CG;
                    jq jqVar = new jq(this.CK, this.CL, this.CM, b);
                    this.CJ = true;
                    if (p90.b9.BX(crVar, jqVar, this) == bVar2) {
                        return bVar2;
                    }
                }
                return p51.b2.B;
        }
    }
}
