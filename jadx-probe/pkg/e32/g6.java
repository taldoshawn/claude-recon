package e32;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g6 implements p69.b {
    public final /* synthetic */ byte CF = 0;
    public final /* synthetic */ k0 CG;
    public final /* synthetic */ String CH;
    public final /* synthetic */ m7 CJ;
    public final /* synthetic */ List CK;
    public final /* synthetic */ List CL;
    public final /* synthetic */ c84.cd CM;
    public final /* synthetic */ Set CN;
    public final /* synthetic */ Boolean CP;

    public /* synthetic */ g6(k0 k0Var, m7 m7Var, String str, List list, List list2, c84.cd cdVar, Set set, Boolean bool) {
        this.CG = k0Var;
        this.CJ = m7Var;
        this.CH = str;
        this.CK = list;
        this.CL = list2;
        this.CM = cdVar;
        this.CN = set;
        this.CP = bool;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        switch (b) {
            case 0:
                k0 k0Var = this.CG;
                g3.w wVar = k0Var.N3;
                boolean zSW = k0Var.SW();
                m7 m7Var = this.CJ;
                String str = this.CH;
                List list = this.CK;
                List list2 = this.CL;
                c84.cd cdVar = this.CM;
                Set set = this.CN;
                Boolean bool = this.CP;
                if (zSW) {
                    if (!p79.x.D1(str)) {
                        boolean z = !p79.x.D1(wVar.G().CH);
                        k0Var.PM(2);
                        g3.k kVarL = wVar.L();
                        try {
                            d73.l.C3(kVarL, str);
                            wVar.B(kVarL);
                            wVar.D();
                            k0Var.PC.B(2);
                            k0Var.NK.D(str, c00.h.R(cdVar));
                            if (cdVar == c84.cd.K0) {
                                k0Var.BD2(true);
                            }
                            k0Var.BD3(str, cdVar);
                            d54.n9 n9Var = k0Var.NL;
                            if (m7Var != null) {
                                bool = Boolean.FALSE;
                            }
                            n9Var.G(str, bool, z);
                        } catch (Throwable th) {
                            wVar.D();
                            throw th;
                        }
                    }
                    c9.B(k0Var.RN(), list2, list, set, true, null, 16);
                } else {
                    k0Var.ZK(m7Var, str, list, list2, cdVar, set, bool, true);
                }
                return b2Var;
            default:
                k0 k0Var2 = this.CG;
                m7 m7VarW1 = k0Var2.W1();
                j77.c3 c3Var = k0Var2.PC;
                g3.w wVar2 = k0Var2.N3;
                if (m7VarW1 != null && m7VarW1.D) {
                    k0Var2.QX();
                }
                h3 h3Var = k0Var2.MT;
                String string = wVar2.G().CH.toString();
                int length = string.length();
                m7 m7Var2 = this.CJ;
                String str2 = this.CH;
                g6 g6Var = new g6(k0Var2, m7Var2, str2, this.CK, this.CL, this.CM, this.CN, this.CP);
                boolean z8 = c3Var.X;
                c3Var.X = true;
                try {
                    g6Var.invoke();
                    c3Var.X = z8;
                    k0Var2.RC(str2, string);
                    int length2 = wVar2.G().CH.length() - p79.x.FN(string, '\n').length();
                    if (p79.x.D1(string)) {
                        c3Var.B5();
                    } else {
                        int length3 = wVar2.G().CH.length() - length;
                        Iterator it = c3Var.R().iterator();
                        while (it.hasNext()) {
                            ((j77.cj) it.next()).B4(length3, length2);
                        }
                    }
                    if (h3Var != null && k0Var2.W1() == null) {
                        k0Var2.MT = null;
                        k0Var2.WV(h3Var);
                    }
                    return b2Var;
                } catch (Throwable th2) {
                    c3Var.X = z8;
                    throw th2;
                }
        }
    }

    public /* synthetic */ g6(k0 k0Var, String str, m7 m7Var, List list, List list2, c84.cd cdVar, Set set, Boolean bool) {
        this.CG = k0Var;
        this.CH = str;
        this.CJ = m7Var;
        this.CK = list;
        this.CL = list2;
        this.CM = cdVar;
        this.CN = set;
        this.CP = bool;
    }
}
