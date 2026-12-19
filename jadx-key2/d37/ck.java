package d37;

import f36.rh;
import java.util.ArrayList;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public final class ck {
    public static final ck B = new ck();

    public static h03.bg G(boolean z, p69.b bVar, h9.bf bfVar) {
        bfVar.CD(172130493);
        h03.bg bgVar = new h03.bg(g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142276, bfVar), g98.d.F.L, z, null, false, null, null, null, 0, null, false, null, 0, 0, null, null, bVar, 4194296);
        bfVar.Z(false);
        return bgVar;
    }

    public final void B(ArrayList arrayList, String str, p69.b bVar, p69.b bVar2, p69.b bVar3, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1883069071);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(arrayList) : bfVar.N(arrayList) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.L(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(bVar2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i24 |= bfVar.N(bVar3) ? 16384 : 8192;
        }
        if (bfVar.C1((i24 & 9363) != 9362, i24 & 1)) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList.size();
            int i39 = 0;
            while (i39 < size) {
                Object obj = arrayList.get(i39);
                i39++;
                if (((e81.bc_) obj).B39() == k26.bk.CG) {
                    arrayList2.add(obj);
                } else {
                    arrayList3.add(obj);
                }
            }
            int i100 = 0;
            if (!arrayList.isEmpty()) {
                int size2 = arrayList.size();
                int i101 = 0;
                while (i101 < size2) {
                    Object obj2 = arrayList.get(i101);
                    i101++;
                    e81.bc_ bc_Var = (e81.bc_) obj2;
                    if (p70.q.H(bc_Var.B41(), Boolean.TRUE) && (bc_Var.J() == k26.b3.CG || bc_Var.J() == k26.b3.CF)) {
                        i100++;
                        if (i100 < 0) {
                            p52.v.B2();
                            throw null;
                        }
                    }
                }
            }
            int size3 = arrayList.size();
            e81.bc_ bc_Var2 = (e81.bc_) p52.b2.D9(arrayList);
            f16.jz.B(size3, bc_Var2 != null ? bc_Var2.getTitle() : null, q69.c.M(arrayList2), i100, bVar, bVar2, bVar3, str, arrayList3.size(), q69.c.M(arrayList3), bfVar, ((i24 << 6) & 4186112) | ((i24 << 18) & 29360128), 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new ch((byte) 0, i, (Object) this, (Object) arrayList, (Object) str, (Object) bVar, (Object) bVar2, (Object) bVar3);
        }
    }

    public final void C(String str, p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(848615020);
        int iGB = g51.d.GB(bfVar, bVar2, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            int i24 = iGB << 6;
            f36.jx.M(str, ((g66.bg) g17.b.C(g66.bg.class, bfVar)).J(), false, bVar, bVar2, f44.f3.CF, false, bfVar, (iGB & 14) | 196992 | (i24 & 7168) | (i24 & 57344), 64);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bg((Object) this, (Object) str, bVar, (Object) bVar2, i, (byte) 2);
        }
    }

    public final void D(ArrayList arrayList, int i, String str, p69.b bVar, p69.b bVar2, p69.b bVar3, h9.m mVar, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1772824431);
        int i39 = i24;
        if ((i24 & 6) == 0) {
            i39 = ((i24 & 8) == 0 ? bfVar.L(arrayList) : bfVar.N(arrayList) ? 4 : 2) | i24;
        }
        if ((i24 & 48) == 0) {
            i39 |= bfVar.J(i) ? 32 : 16;
        }
        if ((i24 & 384) == 0) {
            i39 |= bfVar.L(str) ? 256 : 128;
        }
        if ((i24 & 3072) == 0) {
            i39 |= bfVar.N(bVar) ? 2048 : 1024;
        }
        if ((i24 & 24576) == 0) {
            i39 |= bfVar.N(bVar2) ? 16384 : 8192;
        }
        if ((196608 & i24) == 0) {
            i39 |= bfVar.N(bVar3) ? 131072 : 65536;
        }
        if (bfVar.C1((74899 & i39) != 74898, i39 & 1)) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList.size();
            int i100 = 0;
            while (i100 < size) {
                Object obj = arrayList.get(i100);
                i100++;
                if (((e81.bc_) obj).B39() == k26.bk.CG) {
                    arrayList2.add(obj);
                } else {
                    arrayList3.add(obj);
                }
            }
            ArrayList arrayList4 = new ArrayList(p52.b3.B5(arrayList2, 10));
            int size2 = arrayList2.size();
            int i101 = 0;
            while (i101 < size2) {
                Object obj2 = arrayList2.get(i101);
                i101++;
                arrayList4.add(((e81.bc_) obj2).getTitle());
            }
            int iM = q69.c.M(arrayList2);
            boolean zJ = ((g66.bg) g17.b.C(g66.bg.class, bfVar)).J();
            ArrayList arrayList5 = new ArrayList(p52.b3.B5(arrayList3, 10));
            int size3 = arrayList3.size();
            int i102 = 0;
            while (i102 < size3) {
                Object obj3 = arrayList3.get(i102);
                i102++;
                arrayList5.add(((e81.bc_) obj3).getTitle());
            }
            int iM2 = q69.c.M(arrayList3);
            int i103 = i39 << 3;
            f36.jx.N(arrayList4, iM, zJ, 0, bVar, bVar2, bVar3, i, arrayList5, iM2, str, bfVar, (i103 & 3670016) | (57344 & i103) | 3072 | (458752 & i103) | ((i39 << 18) & 29360128), (i39 >> 6) & 14, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cj(this, arrayList, i, str, bVar, bVar2, bVar3, i24);
        }
    }

    public final void F(g90.g1 g1Var, p69.b bVar, p69.g gVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(710970308);
        int iGB = g51.d.GB(bfVar, gVar, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, g1Var, i, i)));
        if (g51.d.JF(bfVar, iGB)) {
            rh.BT(g1Var, bVar, gVar, false, null, bfVar, iGB & 1022, 24);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bg((Object) this, (Object) g1Var, bVar, (Object) gVar, i, (byte) 1);
        }
    }
}
