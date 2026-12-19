package d71;

import android.content.Context;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes3.dex */
public final class rr extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public boolean CK;
    public final /* synthetic */ boolean CL;
    public final /* synthetic */ Object CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr(h9.c6 c6Var, boolean z, boolean z8) {
        super(2, null);
        this.CJ = (byte) 4;
        this.CK = z;
        this.CL = z8;
        this.CM = c6Var;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        d27.d dVar;
        float fB;
        byte b = this.CJ;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        Object obj2 = this.CM;
        boolean z = this.CL;
        switch (b) {
            case 0:
                p69.b bVar2 = (p69.b) this.CH;
                p51.j.F(obj);
                if (this.CK) {
                    return b2Var;
                }
                Context context = (Context) obj2;
                context.getClass();
                this.CH = null;
                this.CK = true;
                return rs.C(context, z, bVar2, new rn(this)) == bVar ? bVar : b2Var;
            case 1:
                e81.h7 h7Var = (e81.h7) this.CH;
                p51.j.F(obj);
                if (this.CK) {
                    return obj;
                }
                this.CH = null;
                this.CK = true;
                Object objM = h7Var.M((c84.m) obj2, z, this);
                return objM == bVar ? bVar : objM;
            case 2:
                e81.bg bgVar = (e81.bg) this.CH;
                p51.j.F(obj);
                boolean z8 = true;
                if (this.CK) {
                    if (((Boolean) obj).booleanValue()) {
                        z8 = false;
                    }
                } else if (!z && (dVar = bgVar.B) != null && d27.n.C(dVar)) {
                    this.CH = null;
                    this.CK = true;
                    obj = ((p90.bf) obj2).V(this);
                    if (obj == bVar) {
                        return bVar;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        z8 = false;
                    }
                }
                return Boolean.valueOf(z8);
            case 3:
                f62.dm dmVar = (f62.dm) obj2;
                p90.b8 b8Var = (p90.b8) this.CH;
                try {
                    if (this.CK) {
                        p51.j.F(obj);
                    } else {
                        p51.j.F(obj);
                        dmVar.P2 = (p90.c7) b8Var.CG().F0(p90.b5.CG);
                        g04.h hVar = dmVar.LH.N;
                        e92.bb bbVar = dmVar.K1;
                        this.CH = null;
                        this.CK = true;
                        obj = f07.b5.C9(hVar, z, bbVar, new f71.l(this));
                        if (obj == bVar) {
                            return bVar;
                        }
                    }
                    if (((Boolean) obj).booleanValue()) {
                        return b2Var;
                    }
                    dmVar.B0();
                    return b2Var;
                } catch (CancellationException e) {
                    throw e;
                } catch (Throwable th) {
                    dmVar.getClass();
                    f62.dm.FG("archive statement watch", th);
                    return b2Var;
                }
            default:
                e0.f4 f4Var = (e0.f4) this.CH;
                p51.j.F(obj);
                h9.c6 c6Var = (h9.c6) obj2;
                if (this.CK) {
                    k51.h9 h9Var = k51.kn.B;
                    fB = ((k51.jl) c6Var.getValue()).B();
                    if (!z) {
                        fB = -fB;
                    }
                } else {
                    k51.h9 h9Var2 = k51.kn.B;
                    fB = k51.kn.B((k51.jl) c6Var.getValue(), z);
                }
                f4Var.K(fB);
                return b2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rr(Object obj, boolean z, byte b) {
        super(2, null);
        this.CJ = b;
        this.CM = obj;
        this.CL = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr(boolean z, p90.bf bfVar) {
        super(2, null);
        this.CJ = (byte) 2;
        this.CL = z;
        this.CM = bfVar;
    }
}
