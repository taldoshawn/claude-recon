package p93;

import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes2.dex */
public final class bn implements q {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ q CG;
    public final /* synthetic */ p69.j CH;

    public bn(p69.j jVar, q qVar) {
        this.CH = jVar;
        this.CG = qVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        bm bmVar;
        int i;
        c4 c4Var;
        int i24;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p69.j jVar = this.CH;
        q qVar = this.CG;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                if (fVar instanceof bm) {
                    bmVar = (bm) fVar;
                    int i39 = bmVar.CG;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        bmVar.CG = i39 - Integer.MIN_VALUE;
                    } else {
                        bmVar = new bm(this, fVar);
                    }
                } else {
                    bmVar = new bm(this, fVar);
                }
                Object objInvoke = bmVar.CF;
                int i100 = bmVar.CG;
                if (i100 == 0) {
                    p51.j.F(objInvoke);
                    bmVar.CJ = obj;
                    bmVar.CK = 0;
                    bmVar.CG = 1;
                    objInvoke = jVar.invoke(obj, bmVar);
                    i = 0;
                    if (objInvoke != bVar) {
                    }
                    return bVar;
                }
                if (i100 != 1) {
                    if (i100 == 2) {
                        p51.j.F(objInvoke);
                        return b2Var;
                    }
                    p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = bmVar.CK;
                obj = bmVar.CJ;
                p51.j.F(objInvoke);
                if (!((Boolean) objInvoke).booleanValue()) {
                    throw new AbortFlowException(this);
                }
                bmVar.CJ = null;
                bmVar.CK = i;
                bmVar.CG = 2;
                if (qVar.emit(obj, bmVar) != bVar) {
                    return b2Var;
                }
                return bVar;
            default:
                if (fVar instanceof c4) {
                    c4Var = (c4) fVar;
                    int i101 = c4Var.CG;
                    if ((i101 & Integer.MIN_VALUE) != 0) {
                        c4Var.CG = i101 - Integer.MIN_VALUE;
                    } else {
                        c4Var = new c4(this, fVar);
                    }
                } else {
                    c4Var = new c4(this, fVar);
                }
                Object obj2 = c4Var.CF;
                int i102 = c4Var.CG;
                if (i102 == 0) {
                    p51.j.F(obj2);
                    c4Var.CJ = obj;
                    c4Var.CK = qVar;
                    c4Var.CL = 0;
                    c4Var.CG = 1;
                    Object objInvoke2 = jVar.invoke(obj, c4Var);
                    i24 = 0;
                    if (objInvoke2 != bVar) {
                    }
                    return bVar;
                }
                if (i102 != 1) {
                    if (i102 == 2) {
                        p51.j.F(obj2);
                        return b2Var;
                    }
                    p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i24 = c4Var.CL;
                qVar = c4Var.CK;
                obj = c4Var.CJ;
                p51.j.F(obj2);
                c4Var.CJ = null;
                c4Var.CK = null;
                c4Var.CL = i24;
                c4Var.CG = 2;
                if (qVar.emit(obj, c4Var) != bVar) {
                    return b2Var;
                }
                return bVar;
        }
    }

    public bn(q qVar, p69.j jVar) {
        this.CG = qVar;
        this.CH = jVar;
    }
}
