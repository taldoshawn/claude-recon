package i50;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class bm {
    public static final p79.v B = new p79.v("[a-z]+[?][A-Za-z0-9_=&.]*");

    public static final void B(int i, int i24, boolean z, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-629548972);
        int iS = g51.d.S(bfVar, i, i24, g51.d.G(bfVar, z, i24, i24));
        if (g51.d.J6(bfVar, iS)) {
            gg ggVar = (gg) bfVar.Q(dj.B);
            p80.n nVarB = k55.p.B(bfVar);
            List listT = p52.v.T(new p51.k("t5", "waiting"), new p51.k("t6", "working"), new p51.k("t7", "done"));
            ArrayList arrayList = new ArrayList(p52.b3.B5(listT, 10));
            int i39 = 0;
            for (Object obj : listT) {
                int i100 = i39 + 1;
                if (i39 < 0) {
                    p52.v.B3();
                    throw null;
                }
                p51.k kVar = (p51.k) obj;
                String str = (String) kVar.CF;
                String str2 = (String) kVar.CG;
                ArrayList arrayListCZ = p52.b2.CZ(p79.x.DQ(ggVar.F(str), new char[]{'|'}, 0, 6), p52.v.T("", ""));
                String str3 = (String) arrayListCZ.get(0);
                String str4 = (String) arrayListCZ.get(1);
                String str5 = (String) arrayListCZ.get(2);
                p80.h hVar = p80.j.CG;
                arrayList.add(new fs.b(str2, str3, p52.v.S(new fs.c(str, str4, str5, nVarB.D(p80.j.B4(p80.l.W(12, p80.m.MINUTES), i100))))));
                i39 = i100;
            }
            int i101 = iS << 9;
            b9.B("t", new d5(bf.B(new fs(arrayList))), null, z, i, (fh) g51.r.C(bfVar, false, new bk()), (p69.b) g51.r.C(bfVar, false, new i06.n((byte) 15)), bfVar, (i101 & 7168) | 1769862 | (i101 & 57344));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bl(i, i24, z);
        }
    }
}
