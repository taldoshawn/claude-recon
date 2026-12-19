package d37;

import org.chromium.net.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class dl {
    public static final long B;
    public static final /* synthetic */ int C = 0;

    static {
        p80.h hVar = p80.j.CG;
        B = p80.l.W(60, p80.m.SECONDS);
    }

    public static Object B(p69.g gVar, p69.g gVar2, c67.bq bqVar) {
        p51.j.F(bqVar.CG);
        if (!bqVar.CH) {
            dj djVar = new dj(gVar, (byte) 0);
            bqVar.CH = true;
            Object objT = p90.b9.T(new d44.x(gVar2, d44.z.C, djVar), bqVar);
            p59.b bVar = p59.b.CF;
            if (objT == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }

    public static final boolean C(g20.b bVar) {
        return H(bVar, d01.c.CHAT);
    }

    public static final g35.h D(g20.b bVar) {
        int iOrdinal;
        c78.ch chVarC = bVar.C(d01.c.CHAT);
        if (chVarC == null || (iOrdinal = chVarC.ordinal()) == 0) {
            return null;
        }
        return iOrdinal != 2 ? new g35.h(R.string._0_resource_name_obfuscated_res_0x7f141851) : new g35.h(R.string._0_resource_name_obfuscated_res_0x7f141850);
    }

    public static Object F(g20.b bVar, h34.kf kfVar, bh bhVar) {
        p51.j.F(bhVar.CG);
        if (bhVar.CH) {
            bVar = (g20.b) bhVar.CJ;
        } else if (H(bVar, d01.c.CHAT)) {
            dk dkVar = new dk(kfVar, (byte) 0);
            d2.w wVar = new d2.w((byte) 4);
            bhVar.CJ = bVar;
            bhVar.CH = true;
            Object objB = B(dkVar, wVar, new c67.bq(bhVar, (byte) 5));
            p59.b bVar2 = p59.b.CF;
            if (objB == bVar2) {
                return bVar2;
            }
        }
        return D(bVar);
    }

    public static final long G() {
        return B;
    }

    public static final boolean H(g20.b bVar, d01.c cVar) {
        c78.ch chVarC = bVar.C(cVar);
        if (chVarC == null) {
            return false;
        }
        int iOrdinal = chVarC.ordinal();
        return iOrdinal == 2 || iOrdinal == 3;
    }
}
