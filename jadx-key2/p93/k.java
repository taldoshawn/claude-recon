package p93;

import java.util.Iterator;
import m90.jm;

/* JADX INFO: loaded from: classes2.dex */
public class k extends p94.f {
    public final /* synthetic */ byte CJ;
    public final Object CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Object obj, p58.k kVar, int i, int i24, byte b) {
        super(kVar, i, i24);
        this.CJ = b;
        this.CK = obj;
    }

    @Override // p94.f
    public Object K(p92.b0 b0Var, p58.f fVar) {
        byte b = this.CJ;
        p51.b2 b2Var = p51.b2.B;
        Object obj = this.CK;
        switch (b) {
            case 0:
                Object objInvoke = ((p69.j) obj).invoke(b0Var, fVar);
                return objInvoke == p59.b.CF ? objInvoke : b2Var;
            default:
                p94.b1 b1Var = new p94.b1(b0Var);
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    p90.b9.BF(b0Var, null, 0, new b70.bs(it.next(), (Object) b1Var, (p58.f) null, (byte) 23), 3);
                }
                return b2Var;
        }
    }

    @Override // p94.f
    public p94.f L(p58.k kVar, int i, int i24) {
        byte b = this.CJ;
        Object obj = this.CK;
        switch (b) {
            case 0:
                return new k((p69.j) obj, kVar, i, i24, (byte) 0);
            default:
                return new k((Iterable) obj, kVar, i, i24, (byte) 1);
        }
    }

    @Override // p94.f
    public p92.p N(p90.b8 b8Var) {
        switch (this.CJ) {
            case 1:
                p69.j bsVar = new b70.bs((Object) this, (p58.f) null, (byte) 22);
                p92.z zVar = new p92.z(p90.b9.BG(b8Var, this.CF), jm.B(this.CG, 1, null, 4));
                zVar.CR(1, zVar, bsVar);
                return zVar;
            default:
                return super.N(b8Var);
        }
    }

    @Override // p94.f
    public String toString() {
        switch (this.CJ) {
            case 0:
                return "block[" + ((p69.j) this.CK) + "] -> " + super.toString();
            default:
                return super.toString();
        }
    }
}
