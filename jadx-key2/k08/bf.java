package k08;

import android.webkit.WebView;
import d72.j6;
import java.util.LinkedHashMap;
import java.util.Map;
import k67.cd;
import k67.fb;
import k88.cg;
import k88.f4;
import k88.h7;
import l19.b85;
import l19.cq;
import l19.h3;
import l19.j9;
import l19.mt;
import l19.n0;
import l19.n1;
import l19.n4;
import l19.r8;
import l19.r9;

/* JADX INFO: loaded from: classes6.dex */
public final class bf extends g51.g implements p69.j {
    public final /* synthetic */ byte CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bf(Object obj, Object obj2, byte b) {
        super(2, null);
        this.CJ = b;
        this.CK = obj;
        this.CL = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x016c  */
    /* JADX WARN: Code duplicated, block: B:79:0x01df  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z8;
        r8 r8Var;
        switch (this.CJ) {
            case 0:
                bd bdVar = (bd) this.CH;
                p51.j.F(obj);
                if (bdVar.G) {
                    z = true;
                } else {
                    z zVarQ = ((bk) this.CK).Q();
                    p69.g gVar = (p69.g) this.CL;
                    z = false;
                    if (zVarQ.C() && ((Boolean) gVar.invoke(zVarQ.B)).booleanValue()) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 1:
                p90.b8 b8Var = (p90.b8) this.CH;
                p51.j.F(obj);
                for (Map.Entry entry : ((LinkedHashMap) this.CK).entrySet()) {
                    p90.b9.BF(b8Var, null, 0, new j6((k65.b) this.CL, (WebView) entry.getKey(), ((Number) entry.getValue()).intValue(), (byte) 6), 3);
                }
                return p51.b2.B;
            case 2:
                p70.b7 b7Var = (p70.b7) this.CK;
                p51.k kVar = (p51.k) this.CH;
                p51.j.F(obj);
                e6.s sVar = (e6.s) kVar.CF;
                fb fbVar = (fb) kVar.CG;
                if (sVar != null && sVar.C() == ((e6.s) b7Var.CF).C() && !cd.F(sVar, (e6.s) b7Var.CF)) {
                    z8 = cd.N(fbVar, (fb) ((p70.b7) this.CL).CF) ? false : true;
                }
                return Boolean.valueOf(z8);
            case 3:
                t5.b bVar = (t5.b) this.CH;
                p51.j.F(obj);
                Integer num = ((k88.bb) ((k88.bc_) this.CK)).B;
                if (num != null) {
                    bVar.J(cg.G, Integer.valueOf(num.intValue()));
                }
                Boolean bool = (Boolean) this.CL;
                if (bool != null) {
                    bVar.J(h7.C, bool);
                }
                return p51.b2.B;
            case 4:
                p90.b8 b8Var2 = (p90.b8) this.CH;
                p51.j.F(obj);
                p90.b9.BF(b8Var2, null, 4, new f4(this.CK, this.CL, (byte) 9), 1).J(null);
                return p51.b2.B;
            case 5:
                h3 h3Var = (h3) this.CH;
                p51.j.F(obj);
                ((p69.j) this.CK).invoke(h3Var, ((mt) this.CL).BR.C());
                return p51.b2.B;
            case 6:
                h3 h3Var2 = (h3) this.CH;
                p51.j.F(obj);
                mt.BL(h3Var2, (n0) this.CL, ((mt) this.CK).BR.C());
                return p51.b2.B;
            case 7:
                h3 h3Var3 = (h3) this.CH;
                p51.j.F(obj);
                p70.b2 b2Var = (p70.b2) this.CK;
                n4 n4Var = (n4) this.CL;
                j9 j9Var = (j9) h3Var3;
                j9Var.getClass();
                n1 n1Var = n4Var.JZ;
                String str = n1Var.B;
                boolean zP = false;
                if (str != null) {
                    j9Var.KG(str);
                    j9Var.H5();
                    cq cqVar = j9Var.K7;
                    int i = n4Var.JX;
                    String str2 = n1Var.C;
                    if (str2 == null || str2.length() == 0) {
                        str2 = null;
                    }
                    String str3 = n1Var.D;
                    String str4 = null;
                    if (str3 != null && str3.length() != 0) {
                        str4 = str3;
                    }
                    zP = cqVar.P(new l20.r(new l20.r.b(i, str, str2, str4)));
                }
                b2Var.CF = zP;
                return p51.b2.B;
            default:
                p90.b8 b8Var3 = (p90.b8) this.CH;
                p51.j.F(obj);
                r9 r9Var = (r9) this.CK;
                l28.m mVar = r9Var.M;
                b85 b85Var = (b85) this.CL;
                synchronized (mVar) {
                    if (!p90.b9.BC(b8Var3) || r9Var.L.get() != null || ((Boolean) r9Var.J.invoke()).booleanValue()) {
                        return p51.b2.B;
                    }
                    r9Var.L.set(r9Var.D(b85Var, true));
                    if (!p90.b9.BC(b8Var3) && (r8Var = (r8) r9Var.L.getAndSet(null)) != null) {
                        r8Var.B();
                    }
                    return p51.b2.B;
                }
        }
    }
}
