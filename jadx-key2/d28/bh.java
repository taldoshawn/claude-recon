package d28;

/* JADX INFO: loaded from: classes3.dex */
public final class bh implements q09.d {
    public static final bh B = new bh();
    public static final q11.g C = g51.p.B(bj.class).getDescriptor();

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    @Override // q09.c
    public final Object deserialize(q12.f fVar) {
        b9 b5Var;
        bj bjVar = (bj) fVar.B2(g51.p.B(bj.class));
        String str = bjVar.B;
        int iHashCode = str.hashCode();
        if (iHashCode != -1177318867) {
            if (iHashCode != 96619420) {
                if (iHashCode == 98629247 && str.equals("group")) {
                    b5Var = new b7(bjVar.C);
                } else {
                    c92.h hVar = c92.k.B;
                    c92.k.B(c92.j.CF, "SharePersonAccess.kind", null);
                    b5Var = new b8(bjVar.B, bjVar.C);
                }
            } else if (str.equals("email")) {
                b5Var = new b6(bjVar.C);
            } else {
                c92.h hVar2 = c92.k.B;
                c92.k.B(c92.j.CF, "SharePersonAccess.kind", null);
                b5Var = new b8(bjVar.B, bjVar.C);
            }
        } else if (str.equals("account")) {
            b5Var = new b5(bjVar.C);
        } else {
            c92.h hVar3 = c92.k.B;
            c92.k.B(c92.j.CF, "SharePersonAccess.kind", null);
            b5Var = new b8(bjVar.B, bjVar.C);
        }
        return new bg(b5Var, bjVar.D, bjVar.F, bjVar.G, bjVar.H, bjVar.J, bjVar.K);
    }

    @Override // q09.j, q09.c
    public final q11.g getDescriptor() {
        return C;
    }

    @Override // q09.j
    public final void serialize(q12.g gVar, Object obj) {
        p51.k kVar;
        bg bgVar = (bg) obj;
        b9 b9Var = bgVar.B;
        if (b9Var == null) {
            o80.k.X();
            return;
        }
        if (b9Var instanceof b5) {
            kVar = new p51.k("account", ((b5) b9Var).B);
        } else if (b9Var instanceof b6) {
            kVar = new p51.k("email", ((b6) b9Var).B);
        } else if (b9Var instanceof b7) {
            kVar = new p51.k("group", ((b7) b9Var).B);
        } else {
            b8 b8Var = (b8) b9Var;
            kVar = new p51.k(b8Var.B, b8Var.C);
        }
        String str = (String) kVar.CF;
        String str2 = (String) kVar.CG;
        gVar.B7(new bj(str, str2, bgVar.C, bgVar.D, bgVar.F, bgVar.G, bgVar.H, bgVar.J), g51.p.B(bj.class));
    }
}
