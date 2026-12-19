package f15;

import d98.c38;
import d98.c94;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ft implements hk {
    public final jk CF;
    public final f14.z CG;
    public final fd CH;
    public final ff CJ;
    public final jr CK;
    public final f11.w CL;
    public final mm CM;
    public final h9.cj CN = h9.j.BH(null);

    public ft(jk jkVar, f14.z zVar, fd fdVar, ff ffVar, jr jrVar, f11.w wVar, mm mmVar) {
        this.CF = jkVar;
        this.CG = zVar;
        this.CH = fdVar;
        this.CJ = ffVar;
        this.CK = jrVar;
        this.CL = wVar;
        this.CM = mmVar;
    }

    public static final boolean D(ft ftVar, j7 j7Var) {
        return ((Boolean) ftVar.CK.invoke(new k32.f2(j7Var.F()))).booleanValue() && !j7Var.D().J();
    }

    public static final String F(j7 j7Var, ft ftVar, String str) {
        Object objPrevious;
        List listC;
        Object objPrevious2;
        if (j7Var instanceof j8) {
            f88.dx dxVarB = ftVar.CJ.B(str);
            if (dxVarB == null || (listC = dxVarB.C()) == null) {
                return null;
            }
            ListIterator listIterator = listC.listIterator(listC.size());
            while (true) {
                objPrevious2 = null;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                objPrevious2 = listIterator.previous();
                f88.k3 k3Var = (f88.k3) objPrevious2;
                if (k3Var.C7 != null && k3Var.G) {
                    break;
                }
            }
            f88.k3 k3Var2 = (f88.k3) objPrevious2;
            if (k3Var2 != null) {
                return k3Var2.B;
            }
            return null;
        }
        f60.db dbVarB = ((c94) ((c38) ftVar.CH.B.getValue())).B(str);
        if (dbVarB == null) {
            return null;
        }
        f85.c cVar = dbVarB instanceof f85.c ? (f85.c) dbVarB : null;
        String str2 = null;
        if (cVar != null) {
            List listC2 = dbVarB.BL().C();
            ListIterator listIterator2 = listC2.listIterator(listC2.size());
            while (true) {
                objPrevious = null;
                if (!listIterator2.hasPrevious()) {
                    break;
                }
                objPrevious = listIterator2.previous();
                f88.k3 k3Var3 = (f88.k3) objPrevious;
                if (!k3Var3.BQ && cVar.R(k3Var3.B) != null) {
                    break;
                }
            }
            f88.k3 k3Var4 = (f88.k3) objPrevious;
            if (k3Var4 != null) {
                str2 = k3Var4.B;
            }
        }
        k32.d5 d5Var = str2 != null ? new k32.d5(str2) : null;
        if (d5Var != null) {
            return d5Var.B;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:62:0x0118  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void B(h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        boolean z;
        boolean z8;
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1905655462);
        int iH4 = g51.d.H4(bfVar, this, i, i);
        if (g51.d.J9(bfVar, iH4)) {
            jk jkVar = this.CF;
            final byte b = 0;
            if (((n7) jkVar.G.CG) != null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j(this) { // from class: f15.fr
                        public final /* synthetic */ ft CG;

                        {
                            this.CG = this;
                        }

                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            ft ftVar = this.CG;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b44) {
                                case 0:
                                    ftVar.B(mVar2, h9.j.C2(i24 | 1));
                                    break;
                                case 1:
                                    ftVar.B(mVar2, h9.j.C2(i24 | 1));
                                    break;
                                case 2:
                                    ftVar.B(mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    ftVar.B(mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            } else {
                String str = jkVar.C;
                if (str == null) {
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b44 = 1;
                    jVar = new p69.j(this) { // from class: f15.fr
                        public final /* synthetic */ ft CG;

                        {
                            this.CG = this;
                        }

                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b410 = b44;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            ft ftVar = this.CG;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b410) {
                                case 0:
                                    ftVar.B(mVar2, h9.j.C2(i24 | 1));
                                    break;
                                case 1:
                                    ftVar.B(mVar2, h9.j.C2(i24 | 1));
                                    break;
                                case 2:
                                    ftVar.B(mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    ftVar.B(mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                } else {
                    j7 j7VarB = jkVar.B(bfVar);
                    if (j7VarB != null) {
                        if ((j7VarB instanceof j8) && ((j8) j7VarB).J) {
                            j7VarB = null;
                        }
                        if (j7VarB != null) {
                            bfVar.C8(-1678820888, bfVar.BK(j7VarB, new k32.c7(str)));
                            boolean z11 = j7VarB instanceof j8;
                            h9.bs bsVar = h9.l.B;
                            boolean z12 = true;
                            if (z11) {
                                bfVar.CD(-503700454);
                                bfVar.Z(false);
                            } else {
                                bfVar.CD(-1678815376);
                                Object objBV = bfVar.BV();
                                if (objBV == bsVar) {
                                    objBV = (f14.x) d54.ss.K(j7VarB.F(), (Map) ((f11.bt) this.CG).B2.get());
                                    bfVar.CQ(objBV);
                                }
                                z12 = ((f14.x) objBV) == f14.x.CG;
                                bfVar.Z(false);
                            }
                            if (z12) {
                                bfVar.CD(-503171552);
                                boolean zL = bfVar.L(j7VarB);
                                int i24 = iH4 & 14;
                                if (i24 != 4) {
                                    z8 = false;
                                    if ((iH4 & 8) != 0 && bfVar.N(this)) {
                                        z8 = true;
                                    }
                                } else {
                                    z8 = true;
                                }
                                boolean zL2 = bfVar.L(str) | z8 | zL;
                                Object objBV2 = bfVar.BV();
                                if (zL2 || objBV2 == bsVar) {
                                    objBV2 = new d54.hr((Object) j7VarB, (Object) this, (Object) str, (byte) 7);
                                    bfVar.CQ(objBV2);
                                }
                                p69.b bVar = (p69.b) objBV2;
                                if (i24 != 4) {
                                    z10 = false;
                                    if ((iH4 & 8) != 0 && bfVar.N(this)) {
                                        z10 = true;
                                    }
                                } else {
                                    z10 = true;
                                }
                                g4.B(0, bfVar, bVar, (p69.j) g51.r.C(bfVar, z10 | bfVar.L(j7VarB), new c62.bl((Object) this, (Object) j7VarB, false, (p58.f) null, (byte) 9)));
                                bfVar.Z(false);
                            } else {
                                bfVar.CD(-502948600);
                                bfVar.Z(false);
                            }
                            if ((iH4 & 14) != 4) {
                                z = false;
                                if ((iH4 & 8) != 0 && bfVar.N(this)) {
                                    z = true;
                                }
                            } else {
                                z = true;
                            }
                            l01.m.C(null, (p69.g) g51.r.C(bfVar, bfVar.L(j7VarB) | z | bfVar.M(z12) | bfVar.L(str), new fs(this, z12, j7VarB, str)), bfVar, 0, 1);
                            bfVar.Z(false);
                        }
                    }
                    ctVarB5 = bfVar.B5();
                    if (ctVarB5 == null) {
                        return;
                    }
                    final byte b56 = 2;
                    jVar = new p69.j(this) { // from class: f15.fr
                        public final /* synthetic */ ft CG;

                        {
                            this.CG = this;
                        }

                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b410 = b56;
                            p51.b2 b2Var = p51.b2.B;
                            int i210 = i;
                            ft ftVar = this.CG;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b410) {
                                case 0:
                                    ftVar.B(mVar2, h9.j.C2(i210 | 1));
                                    break;
                                case 1:
                                    ftVar.B(mVar2, h9.j.C2(i210 | 1));
                                    break;
                                case 2:
                                    ftVar.B(mVar2, h9.j.C2(i210 | 1));
                                    break;
                                default:
                                    ftVar.B(mVar2, h9.j.C2(i210 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b78 = 3;
            jVar = new p69.j(this) { // from class: f15.fr
                public final /* synthetic */ ft CG;

                {
                    this.CG = this;
                }

                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b78;
                    p51.b2 b2Var = p51.b2.B;
                    int i210 = i;
                    ft ftVar = this.CG;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            ftVar.B(mVar2, h9.j.C2(i210 | 1));
                            break;
                        case 1:
                            ftVar.B(mVar2, h9.j.C2(i210 | 1));
                            break;
                        case 2:
                            ftVar.B(mVar2, h9.j.C2(i210 | 1));
                            break;
                        default:
                            ftVar.B(mVar2, h9.j.C2(i210 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    @Override // f15.hk
    public final void C(e89.qp qpVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1246380600);
        int iH7 = g51.d.H7(bfVar, this, i, i);
        if (bfVar.C1((iH7 & 17) != 16, iH7 & 1)) {
            B(bfVar, (iH7 >> 3) & 14);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new e99.dx(this, qpVar, i, (byte) 17);
        }
    }
}
