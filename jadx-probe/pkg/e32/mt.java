package e32;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class mt extends p60.d {
    public final /* synthetic */ byte CF;
    public Set CG;
    public /* synthetic */ Object CH;
    public final /* synthetic */ mz CJ;
    public boolean CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mt(mz mzVar, p58.f fVar, byte b) {
        super(fVar);
        this.CF = b;
        this.CJ = mzVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        mz mzVar = this.CJ;
        switch (b) {
            case 0:
                this.CH = obj;
                return mzVar.B(this);
            default:
                this.CH = obj;
                return mzVar.P(null, this);
        }
    }
}
