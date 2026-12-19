package e32;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gg implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ k0 CG;

    public /* synthetic */ gg(k0 k0Var, byte b) {
        this.CF = b;
        this.CG = k0Var;
    }

    @Override // p69.b
    public final Object invoke() {
        byte b = this.CF;
        Object obj = null;
        boolean z = false;
        k0 k0Var = this.CG;
        switch (b) {
            case 0:
                String str = (String) k0Var.RF.getValue();
                if (str == null) {
                    return null;
                }
                if (k0Var.WC().contains(str) && k0Var.B18() != null) {
                    str = null;
                }
                if (str == null) {
                    return null;
                }
                for (Object obj2 : (List) k0Var.QH.getValue()) {
                    if (p70.q.H(((r4) obj2).B, str)) {
                        obj = obj2;
                        return (r4) obj;
                    }
                }
                return (r4) obj;
            case 1:
                e37.c0 c0Var = k0Var.RX;
                if (c0Var.J() && c0Var.G()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                return k0Var.N3;
            case 3:
                if (!k0Var.SR() || k0Var.Z0()) {
                    return null;
                }
                return new p51.k(Boolean.valueOf(k0Var.XS()), Boolean.valueOf(k0Var.ZC()));
            case 4:
                pp ppVarVB = k0Var.VB();
                if (ppVarVB == null) {
                    return p52.b9.CF;
                }
                List listW = k0Var.RN().W();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : listW) {
                    if (ppVarVB.D.contains(((bn) obj3).B17())) {
                        arrayList.add(obj3);
                    }
                }
                return arrayList;
            case 5:
                List listTG = k0Var.TG();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = listTG.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((bn) it.next()).B17());
                }
                return linkedHashSet;
            case 6:
                return p79.x.FG(k0Var.N3.G().CH);
            case 7:
                String strVZ = k0Var.VZ();
                return (strVZ == null || !strVZ.contentEquals(k0Var.N3.G().CH)) ? c84.cd.CG : c84.cd.CJ;
            case 8:
                if (k0Var.S5().CP() && k0Var.XS()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 9:
                if (k0Var.SR() && ((e38.cm) k0Var.RN().B).C1.size() > 0 && !k0Var.RR && !((Boolean) k0Var.Q5.invoke()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 10:
                return k0Var.TR();
            case 11:
                return Boolean.valueOf(k0Var.XS());
            case 12:
                if (k0Var.SR() && !k0Var.Z0()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 13:
                return k0.PN(k0Var, null, 1);
            default:
                return new p51.k(k0Var.TX().toString(), Integer.valueOf(k0Var.TG().size()));
        }
    }
}
