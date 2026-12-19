package d71;

import java.util.List;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public final class fj implements p25.bd {
    public final b61.b B;
    public final d56.k C;

    public fj(b61.b bVar, d56.k kVar) {
        this.B = bVar;
        this.C = kVar;
    }

    @Override // p25.bd
    public final boolean G(String str) {
        return this.B.invoke(str) != null;
    }

    @Override // p25.bd
    public final void H(final String str, final String str2, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        String strT;
        String strT2;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1427327264);
        int iBB = g51.d.BB(bfVar, this, i, g51.d.V(bfVar, str2, i, g51.d.F(bfVar, str, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            boolean zD = g51.r.D(iBB, 4);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (zD || objBV == bsVar) {
                objBV = (d68.bm) this.B.invoke(str);
                bfVar.CQ(objBV);
            }
            d68.bm bmVar = (d68.bm) objBV;
            if (bmVar == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j(this) { // from class: d71.fh
                    public final /* synthetic */ fj CG;

                    {
                        this.CG = this;
                    }

                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i24 = i;
                        String str3 = str2;
                        String str4 = str;
                        fj fjVar = this.CG;
                        h9.m mVar2 = (h9.m) obj;
                        ((Integer) obj2).getClass();
                        switch (b44) {
                            case 0:
                                fjVar.H(str4, str3, mVar2, h9.j.C2(i24 | 1));
                                break;
                            default:
                                fjVar.H(str4, str3, mVar2, h9.j.C2(i24 | 1));
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                List list = (List) this.C.invoke();
                boolean zL = bfVar.L(list) | bfVar.L(bmVar);
                Object objBV2 = bfVar.BV();
                if (zL || objBV2 == bsVar) {
                    objBV2 = j69.l.BC(list, bmVar);
                    bfVar.CQ(objBV2);
                }
                String str3 = (String) objBV2;
                p25.f fVar = (p25.f) bfVar.Q(p25.g.D);
                m4.dm dmVar = (m4.dm) bfVar.Q(m4.cm.V);
                if (str2 != null) {
                    String str4 = null;
                    if (!p79.x.D1(str2) && !str2.equals(str)) {
                        str4 = str2;
                    }
                    if (str4 != null) {
                        str3 = str4;
                    }
                }
                g98.d dVar = g98.d.F.B3;
                if (str3 == null) {
                    bfVar.CD(-1566917495);
                    strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1403aa, new Object[]{p79.x.F8(bmVar.JX, 8)}, bfVar);
                    bfVar.Z(false);
                } else {
                    bfVar.CD(-1566917774);
                    bfVar.Z(false);
                    strT = str3;
                }
                if (str3 == null) {
                    bfVar.CD(-1329588033);
                    strT2 = null;
                } else {
                    bfVar.CD(-1329588032);
                    strT2 = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f1403a9, new Object[]{str3}, bfVar);
                }
                bfVar.Z(false);
                h04.h.D(dVar, strT, strT2, (p69.b) g51.r.C(bfVar, bfVar.N(fVar) | g51.r.D(iBB, 4) | bfVar.N(dmVar), new fg(fVar, str, dmVar, (byte) 1)), null, 0L, 0, ((Boolean) bfVar.Q(p25.bf.B)).booleanValue(), null, null, bfVar, 0, 880);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j(this) { // from class: d71.fh
                public final /* synthetic */ fj CG;

                {
                    this.CG = this;
                }

                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    String str5 = str2;
                    String str6 = str;
                    fj fjVar = this.CG;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            fjVar.H(str6, str5, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            fjVar.H(str6, str5, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }
}
