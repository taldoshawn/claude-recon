package j10;

import android.content.Context;
import d98.c07;
import j84.c70;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class q7 extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public final /* synthetic */ Object CH;
    public Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;
    public final /* synthetic */ Object CP;
    public final /* synthetic */ Object JX;
    public final /* synthetic */ Object JZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q7(p93.b3 b3Var, p58.f fVar, AtomicBoolean atomicBoolean, n0 n0Var, q8 q8Var, p70.b2 b2Var, List list, ArrayList arrayList, p69.b bVar) {
        super(2, fVar);
        this.CF = (byte) 0;
        this.CK = b3Var;
        this.CL = atomicBoolean;
        this.CM = n0Var;
        this.CN = q8Var;
        this.CP = b2Var;
        this.CH = list;
        this.JX = arrayList;
        this.JZ = bVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        Object obj2 = this.JZ;
        Object obj3 = this.JX;
        Object obj4 = this.CH;
        Object obj5 = this.CP;
        Object obj6 = this.CN;
        Object obj7 = this.CM;
        Object obj8 = this.CL;
        Object obj9 = this.CK;
        switch (b) {
            case 0:
                q7 q7Var = new q7((p93.b3) obj9, fVar, (AtomicBoolean) obj8, (n0) obj7, (q8) obj6, (p70.b2) obj5, (List) obj4, (ArrayList) obj3, (p69.b) obj2);
                q7Var.CJ = obj;
                return q7Var;
            case 1:
                return new q7((m3.cf) obj9, (k39.g) obj8, (String) obj7, (String) obj6, (k39.b8) obj5, (List) obj4, (List) obj3, (h9.cf) obj2, fVar, (byte) 1);
            default:
                q7 q7Var2 = new q7((k88.w) obj9, (k88.d3) obj8, (k88.k3) obj7, (h9.dq) obj6, (k88.jt) obj5, (Context) obj4, (k88.d9) obj3, (Integer) obj2, fVar, (byte) 2);
                q7Var2.CJ = obj;
                return q7Var2;
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        m3.cf cfVar;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CK;
        Object obj3 = this.JZ;
        Object obj4 = this.JX;
        Object obj5 = this.CH;
        Object obj6 = this.CP;
        Object obj7 = this.CN;
        Object obj8 = this.CM;
        Object obj9 = this.CL;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                p93.q qVar = (p93.q) this.CJ;
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                c07 c07Var = new c07(qVar, (AtomicBoolean) obj9, (n0) obj8, (q8) obj7, (p70.b2) obj6, (List) obj5, (ArrayList) obj4, (p69.b) obj3);
                this.CJ = null;
                this.CG = true;
                return ((p93.b3) obj2).B(c07Var, this) == bVar ? bVar : b2Var;
            case 1:
                h9.cf cfVar2 = (h9.cf) obj3;
                p51.j.F(obj);
                if (this.CG) {
                    cfVar = (m3.cf) this.CJ;
                } else {
                    cfVar = (m3.cf) obj2;
                    k39.g gVar = (k39.g) obj9;
                    String str = (String) obj8;
                    String str2 = (String) obj7;
                    k39.b8 b8Var = (k39.b8) obj6;
                    d94.bh bhVar = b8Var != null ? b8Var.D : null;
                    c70 c70Var = new c70(str, (List) obj5, b8Var, (List) obj4, (byte) 22);
                    this.CJ = cfVar;
                    this.CG = true;
                    obj = ((k39.bl) gVar).D(str, str2, bhVar, c70Var, this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                cfVar.B = obj;
                d37.b5.X(1, cfVar2);
                return b2Var;
            default:
                h9.dq dqVar = (h9.dq) this.CJ;
                p51.j.F(obj);
                if (this.CG) {
                    o80.k.N();
                    return null;
                }
                i9.d dVar = new i9.d(2089316526, new k88.r((k88.d3) obj9, (k88.k3) obj8, (h9.dq) obj7, (k88.jt) obj6, (Context) obj5, dqVar, (k88.d9) obj4, (Integer) obj3, (byte) 0), true);
                this.CJ = null;
                this.CG = true;
                u6.b6.B4(dVar, this);
                return bVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CK = obj;
        this.CL = obj2;
        this.CM = obj3;
        this.CN = obj4;
        this.CP = obj5;
        this.CH = obj6;
        this.JX = obj7;
        this.JZ = obj8;
    }
}
