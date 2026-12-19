package p93;

import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes2.dex */
public final class bs implements q {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p70.b7 CG;

    public /* synthetic */ bs(p70.b7 b7Var, byte b) {
        this.CF = b;
        this.CG = b7Var;
    }

    @Override // p93.q
    public final Object emit(Object obj, p58.f fVar) {
        byte b = this.CF;
        p70.b7 b7Var = this.CG;
        switch (b) {
            case 0:
                b7Var.CF = obj;
                throw new AbortFlowException(this);
            default:
                b7Var.CF = obj;
                throw new AbortFlowException(this);
        }
    }
}
