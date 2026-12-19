package j10;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class m2 extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public m5 CK;
    public byte CL;
    public final /* synthetic */ m5 CM;
    public final /* synthetic */ p69.j CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m2(m5 m5Var, p69.j jVar, byte b) {
        super(2, null);
        this.CJ = b;
        this.CM = m5Var;
        this.CN = jVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CJ;
        p69.j jVar = this.CN;
        m5 m5Var = this.CM;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                j18.q8 q8Var = (j18.q8) this.CH;
                p51.j.F(obj);
                byte b44 = this.CL;
                if (b44 == 0) {
                    this.CH = null;
                    this.CK = m5Var;
                    this.CL = (byte) 1;
                    obj = jVar.invoke(q8Var, this);
                    if (obj != bVar) {
                    }
                    return bVar;
                }
                if (b44 != 1) {
                    return obj;
                }
                m5Var = this.CK;
                this.CH = null;
                this.CK = null;
                this.CL = (byte) 2;
                List list = m5.M;
                m5Var.getClass();
                Object objB = m5Var.B((lx) obj, new lz(m5Var, this, (byte) 0));
                if (objB != bVar) {
                    return objB;
                }
                return bVar;
            default:
                j18.q8 q8Var2 = (j18.q8) this.CH;
                p51.j.F(obj);
                byte b56 = this.CL;
                if (b56 == 0) {
                    this.CH = null;
                    this.CK = m5Var;
                    this.CL = (byte) 1;
                    obj = jVar.invoke(q8Var2, this);
                    if (obj != bVar) {
                    }
                    return bVar;
                }
                if (b56 != 1) {
                    return obj;
                }
                m5Var = this.CK;
                this.CH = null;
                this.CK = null;
                this.CL = (byte) 2;
                List list2 = m5.M;
                m5Var.getClass();
                Object objB2 = m5Var.B((lx) obj, new lz(m5Var, this, (byte) 0));
                if (objB2 != bVar) {
                    return objB2;
                }
                return bVar;
        }
    }
}
