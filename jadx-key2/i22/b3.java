package i22;

import d89.cj;
import h24.ch;
import h94.ck;
import java.util.List;
import m90.kb;
import p90.cx;

/* JADX INFO: loaded from: classes5.dex */
public final class b3 implements bf {
    public final /* synthetic */ byte B;
    public final bf C;
    public final Object D;

    public /* synthetic */ b3(bf bfVar, Object obj, byte b) {
        this.B = b;
        this.C = bfVar;
        this.D = obj;
    }

    @Override // i22.bf
    public final Object B(bk bkVar, p69.g gVar, p58.f fVar) {
        byte b = this.B;
        Object obj = this.D;
        switch (b) {
            case 0:
                p58.k kVarBV = fVar.getContext().B4(p90.b5.CG).BV((p90.b4) obj);
                p90.s sVar = new p90.s(1, kb.Z(fVar));
                sVar.B0();
                cx cxVarBF = p90.b9.BF(p90.b9.D(kVarBV), null, 2, new cj(sVar, this, bkVar, gVar, (p58.f) null), 1);
                sVar.B2(new ck(cxVarBF, false, (byte) 2));
                cxVarBF.C4();
                return sVar.V();
            default:
                ch chVar = (ch) obj;
                g65.c cVar = bkVar.C;
                String string = null;
                if (cVar.B39().equals((String) chVar.B)) {
                    List<q20.w> listJ = ((q20.z) ((f34.g) chVar.C).CF).J(f89.t.C0(cVar));
                    if (!listJ.isEmpty()) {
                        StringBuilder sb = new StringBuilder();
                        int i = 0;
                        for (q20.w wVar : listJ) {
                            int i24 = i + 1;
                            if (i > 0) {
                                sb.append("; ");
                            }
                            sb.append(wVar.B);
                            sb.append('=');
                            sb.append(wVar.C);
                            i = i24;
                        }
                        string = sb.toString();
                    }
                }
                i20.z zVar = (i20.z) this.C;
                bk bkVarB = bkVar;
                if (string != null) {
                    bkVarB = bkVar.B("Cookie", b9.G("Cookie", string, bkVar.J));
                }
                return zVar.B(bkVarB, new h50.bj((Object) this, (Object) bkVar, (Object) string, (Object) gVar, (byte) 15), fVar);
        }
    }
}
