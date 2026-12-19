package d37;

import d98.x9;
import kotlin.KotlinNothingValueException;

/* JADX INFO: loaded from: classes3.dex */
public final class g4 extends g51.f implements p69.g {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ h9.c6 CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g4(h9.c6 c6Var, byte b) {
        super(1, null);
        this.CH = b;
        this.CK = c6Var;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        byte b = this.CH;
        p58.f fVar = null;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        h9.c6 c6Var = this.CK;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p69.g gVar = (p69.g) c6Var.getValue();
                this.CJ = true;
                return gVar.invoke(this) == bVar ? bVar : b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p69.g gVar2 = (p69.g) c6Var.getValue();
                this.CJ = true;
                return gVar2.invoke(this) == bVar ? bVar : b2Var;
            case 2:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p69.g gVar3 = (p69.g) c6Var.getValue();
                this.CJ = true;
                return gVar3.invoke(this) == bVar ? bVar : b2Var;
            case 3:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                p93.cg cgVarBX = h9.j.BX(new x9(c6Var, (byte) 11));
                d98.kd kdVar = new d98.kd((byte) 10, 2, fVar);
                this.CJ = true;
                return p93.v.B7(cgVarBX, kdVar, this) == bVar ? bVar : b2Var;
            case 4:
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                        throw new KotlinNothingValueException();
                    }
                    p51.j.F(obj);
                    c6Var.setValue(Boolean.TRUE);
                    this.CJ = true;
                    p90.b9.N(this);
                    return bVar;
                } catch (Throwable th) {
                    c6Var.setValue(Boolean.FALSE);
                    throw th;
                }
            case 5:
                try {
                    if (!this.CJ) {
                        p51.j.F(obj);
                        p90.b0 b0VarC = p90.b9.C();
                        c6Var.setValue(b0VarC);
                        this.CJ = true;
                        obj = b0VarC.V(this);
                        if (obj == bVar) {
                            obj2 = bVar;
                        }
                        return obj2;
                    }
                    p51.j.F(obj);
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    c6Var.setValue(null);
                    obj2 = bool;
                    return obj2;
                } catch (Throwable th2) {
                    c6Var.setValue(null);
                    throw th2;
                }
            default:
                try {
                    if (this.CJ) {
                        p51.j.F(obj);
                        throw new KotlinNothingValueException();
                    }
                    p51.j.F(obj);
                    c6Var.setValue(Boolean.TRUE);
                    this.CJ = true;
                    p90.b9.N(this);
                    return bVar;
                } catch (Throwable th3) {
                    c6Var.setValue(Boolean.FALSE);
                    throw th3;
                }
        }
    }
}
