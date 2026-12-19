package p93;

import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes7.dex */
public final class bh implements p {
    public final /* synthetic */ p CF;
    public final /* synthetic */ byte CG;

    /* JADX WARN: Multi-variable type inference failed */
    public bh(p pVar, int i) {
        this.CF = pVar;
        this.CG = i;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p93.p
    public final Object B(q qVar, p58.f fVar) {
        bg bgVar;
        Object obj;
        if (fVar instanceof bg) {
            bgVar = (bg) fVar;
            int i = bgVar.CG;
            if ((i & Integer.MIN_VALUE) != 0) {
                bgVar.CG = i - Integer.MIN_VALUE;
            } else {
                bgVar = new bg(this, fVar);
            }
        } else {
            bgVar = new bg(this, fVar);
        }
        Object obj2 = bgVar.CF;
        int i24 = bgVar.CG;
        if (i24 == 0) {
            p51.j.F(obj2);
            obj = new Object();
            p70.b5 b5Var = new p70.b5();
            try {
                p pVar = this.CF;
                bk bkVar = new bk(b5Var, this.CG, qVar, obj);
                bgVar.CJ = obj;
                bgVar.CG = 1;
                Object objB = pVar.B(bkVar, bgVar);
                p59.b bVar = p59.b.CF;
                if (objB == bVar) {
                    return bVar;
                }
            } catch (AbortFlowException e) {
                e = e;
                if (e.CF != obj) {
                    throw e;
                }
            }
        } else {
            if (i24 != 1) {
                p99.d.Q("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = bgVar.CJ;
            try {
                p51.j.F(obj2);
            } catch (AbortFlowException e14) {
                e = e14;
                if (e.CF != obj) {
                    throw e;
                }
            }
        }
        return p51.b2.B;
    }
}
