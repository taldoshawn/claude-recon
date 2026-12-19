package j10;

/* JADX INFO: loaded from: classes4.dex */
public final class m3 extends g51.g implements p69.j {
    public boolean CJ;
    public final /* synthetic */ String CK;
    public final /* synthetic */ char CL;
    public final /* synthetic */ m5 CM;
    public final /* synthetic */ String CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m3(String str, int i, m5 m5Var, String str2) {
        super(2, null);
        this.CK = str;
        this.CL = i;
        this.CM = m5Var;
        this.CN = str2;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        p69.j jVar = (p69.j) this.CH;
        p51.j.F(obj);
        if (this.CJ) {
            return obj;
        }
        m5 m5Var = this.CM;
        byte b = 1;
        m1 m1Var = new m1(m5Var, this.CN, b);
        m2 m2Var = new m2(m5Var, jVar, b);
        this.CH = null;
        this.CJ = true;
        Object objBB = i93.h.BB(this.CK, this.CL, null, m1Var, null, null, m2Var, this, 116);
        p59.b bVar = p59.b.CF;
        return objBB == bVar ? bVar : objBB;
    }
}
