package j10;

import j18.d59;
import j18.d61;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class lp extends p60.d {
    public p69.j CF;
    public d27.g CG;
    public d59 CH;
    public String CJ;
    public d61 CK;
    public List CL;
    public p70.b5 CM;
    public p70.b7 CN;
    public String CP;
    public p70.b7 JX;
    public d27.g JZ;
    public int K0;
    public int K1;
    public /* synthetic */ Object K2;
    public final /* synthetic */ lr K3;
    public byte K4;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp(lr lrVar, p58.f fVar) {
        super(fVar);
        this.K3 = lrVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.K2 = obj;
        return this.K3.C(null, this);
    }
}
