package h29;

import d54.d1;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class b2 extends g51.l implements p69.j {
    public final /* synthetic */ byte CF;
    public boolean CG;
    public final /* synthetic */ b7 CH;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b2(b7 b7Var, p58.f fVar, byte b) {
        super(2, fVar);
        this.CF = b;
        this.CH = b7Var;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        byte b = this.CF;
        b7 b7Var = this.CH;
        switch (b) {
            case 0:
                return new b2(b7Var, fVar, (byte) 0);
            default:
                return new b2(b7Var, fVar, (byte) 1);
        }
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p59.b bVar = p59.b.CF;
        b7 b7Var = this.CH;
        byte b44 = 1;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                this.CG = true;
                Set set = b7.C5;
                return b7Var.BR(new d38.q(b7Var, this, (byte) 3)) == bVar ? bVar : b2Var;
            default:
                p51.j.F(obj);
                if (this.CG) {
                    return b2Var;
                }
                d1 d1VarF = g10.b.F(new e30.c(b7Var, b44));
                g4.j jVar = new g4.j(b7Var, (byte) 6);
                this.CG = true;
                return d1VarF.B(jVar, this) == bVar ? bVar : b2Var;
        }
    }
}
