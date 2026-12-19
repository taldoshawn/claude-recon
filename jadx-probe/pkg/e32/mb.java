package e32;

/* JADX INFO: loaded from: classes.dex */
public final class mb implements e81.gm {
    public final m3 B;
    public final g12.j C;

    public mb(m3 m3Var, g12.j jVar) {
        this.B = m3Var;
        this.C = jVar;
    }

    @Override // e81.gm
    public final Object C(String str, p58.f fVar) {
        Object objBX = p90.b9.BX(this.C.B(), new c8(this, str, (byte) 2), fVar);
        return objBX == p59.b.CF ? objBX : p51.b2.B;
    }
}
