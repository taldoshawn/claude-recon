package k08;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements q09.d {
    public static final c B = new c();
    public static final q11.g C = new q13.c1(c77.c.C);

    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        q11.g gVar = C;
        c92.j jVar = c92.j.CJ;
        q15.bh bhVar = fVar instanceof q15.bh ? (q15.bh) fVar : null;
        if (bhVar == null) {
            return (p80.n) fVar.B2(c77.c.B);
        }
        q14.n nVarF = bhVar.F();
        if (nVarF instanceof q14.b1) {
            return null;
        }
        if (!(nVarF instanceof q14.b9) || !((q14.b9) nVarF).D()) {
            c92.h hVar = c92.k.B;
            c92.k.B(jVar, gVar.DG(), "not a string");
            return null;
        }
        try {
            q14.c cVarD = bhVar.D();
            c77.c cVar = c77.c.B;
            cVarD.getClass();
            return (p80.n) q15.b1.B0(cVarD, nVarF, cVar, null);
        } catch (Exception e) {
            c92.h hVar2 = c92.k.B;
            z7.d.B1(e, jVar, gVar.DG());
            return null;
        }
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        p80.n nVar = (p80.n) obj;
        if (nVar == null) {
            gVar.V();
        } else {
            gVar.B7(nVar, c77.c.B);
        }
    }
}
