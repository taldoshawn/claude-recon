package d71;

import j18.cm2;
import j18.cm4;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes6.dex */
public final class q1 extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public boolean CK;
    public final /* synthetic */ p69.j CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q1(p69.j jVar, byte b) {
        super(2, null);
        this.CJ = b;
        this.CL = jVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CJ;
        p69.j jVar = this.CL;
        p59.b bVar = p59.b.CF;
        switch (b) {
            case 0:
                d69.gf gfVar = (d69.gf) this.CH;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                String str = gfVar.ordinal() != 0 ? "android.permission.RECORD_AUDIO" : "android.permission.CAMERA";
                this.CH = null;
                this.CK = true;
                Object objInvoke = jVar.invoke(str, this);
                return objInvoke == bVar ? bVar : objInvoke;
            case 1:
                p90.b8 b8Var = (p90.b8) this.CH;
                try {
                    if (this.CK) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        this.CH = null;
                        this.CK = true;
                        if (jVar.invoke(b8Var, this) == bVar) {
                            return bVar;
                        }
                    }
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception e14) {
                    g59.b1 b1Var = g59.b1.B;
                    g59.b1.L(e14, "A project's send reports failed", null, 12);
                }
                return p51.b2.B;
            case 2:
                cm4 cm4Var = (cm4) this.CH;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                cm2 cm2Var = cm4Var instanceof cm2 ? (cm2) cm4Var : null;
                String str2 = cm2Var != null ? cm2Var.D : null;
                this.CH = null;
                this.CK = true;
                Object objInvoke2 = jVar.invoke(str2, this);
                return objInvoke2 == bVar ? bVar : objInvoke2;
            default:
                l09.cg cgVar = (l09.cg) this.CH;
                p51.j.F(obj);
                if (!this.CK) {
                    this.CH = null;
                    this.CK = true;
                    obj = jVar.invoke(cgVar, this);
                    if (obj == bVar) {
                        return bVar;
                    }
                }
                l09.jr jrVar = (l09.jr) obj;
                if (jrVar != null) {
                    return jrVar.B;
                }
                return null;
        }
    }
}
