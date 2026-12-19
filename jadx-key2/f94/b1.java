package f94;

import f34.m9;
import f53.d4;
import f60.k0;

/* JADX INFO: loaded from: classes.dex */
public final class b1 implements f60.bc_, f60.c0 {
    public final /* synthetic */ bc_ CF;

    public /* synthetic */ b1(bc_ bc_Var) {
        this.CF = bc_Var;
    }

    @Override // f60.c0
    public void B8(String str) {
        this.CF.KN.C(new d4(str, (byte) 23));
    }

    @Override // f60.bc_
    public Object F(k0 k0Var, p58.f fVar) {
        bc_ bc_Var = this.CF;
        return bc_Var.DJ(k0Var, new m9(bc_Var, fVar, (byte) 28));
    }

    @Override // f60.bc_
    public Object M(String str, p58.f fVar) {
        bc_ bc_Var = this.CF;
        return bc_Var.D3(str, new b2(bc_Var, fVar, (byte) 1));
    }
}
