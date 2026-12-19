package k67;

/* JADX INFO: loaded from: classes.dex */
public abstract class gf {
    public final h39.b0 B;

    public gf(h39.b0 b0Var) {
        this.B = b0Var;
    }

    public abstract void B(Object obj, p69.g gVar, h9.m mVar, int i);

    public final void C(final String str, final p69.g gVar, h9.m mVar, final int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1925311187);
        int iGB = g51.d.GB(bfVar, this, i, g51.d.G7(bfVar, gVar, i, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            boolean zD = g51.r.D(iGB, 4);
            Object objBV = bfVar.BV();
            if (zD || objBV == h9.l.B) {
                objBV = this.B.B4(str);
                bfVar.CQ(objBV);
            }
            if (objBV == null) {
                bfVar.CD(1952431087);
                h9.ct ctVarD = d26.g.D(p51.b2.B, (p69.j) g51.r.C(bfVar, g51.r.D(iGB, 32), new d43.d(gVar, (byte) 12)), bfVar, false);
                if (ctVarD != null) {
                    final byte b = 0;
                    ctVarD.F = new p69.j(this) { // from class: k67.gd
                        public final /* synthetic */ gf CG;

                        {
                            this.CG = this;
                        }

                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            p69.g gVar2 = gVar;
                            String str2 = str;
                            gf gfVar = this.CG;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).intValue();
                            switch (b44) {
                                case 0:
                                    gfVar.C(str2, gVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    gfVar.C(str2, gVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            bfVar.CD(-906850917);
            bfVar.Z(false);
            B(objBV, gVar, bfVar, iGB & 1008);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            ctVarB5.F = new p69.j(this) { // from class: k67.gd
                public final /* synthetic */ gf CG;

                {
                    this.CG = this;
                }

                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    p69.g gVar2 = gVar;
                    String str2 = str;
                    gf gfVar = this.CG;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    switch (b410) {
                        case 0:
                            gfVar.C(str2, gVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            gfVar.C(str2, gVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }
}
