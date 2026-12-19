package j10;

import j18.bl1;

/* JADX INFO: loaded from: classes4.dex */
public final class m0 extends p60.d {
    public String CF;
    public String CG;
    public bl1 CH;
    public p69.j CJ;
    public int CK;
    public boolean CL;
    public boolean CM;
    public boolean CN;
    public long CP;
    public /* synthetic */ Object JX;
    public final /* synthetic */ m5 JZ;
    public byte K0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(m5 m5Var, p58.f fVar) {
        super(fVar);
        this.JZ = m5Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        this.JX = obj;
        return this.JZ.K(null, null, null, 0, false, false, false, null, this);
    }
}
