package d44;

import android.content.Intent;
import android.net.Uri;
import c70.rf;
import com.anthropic.claude.app.shell.content.CodeSessionLinkHint;
import com.anthropic.claude.artifact.navigation.ArtifactLinkHint;
import com.anthropic.claude.ui.navigation.TapHint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ct {
    public static final fs B = new fs();
    public static final fs C = new fs();

    /* JADX WARN: Code duplicated, block: B:18:0x0048  */
    public static final w B(Intent intent, LinkedHashMap linkedHashMap) {
        boolean z;
        Uri data = intent.getData();
        String string = data != null ? data.toString() : null;
        String strX = data != null ? g28.c.X(data) : null;
        if (data != null) {
            String string2 = data.toString();
            string2.getClass();
            z = true;
            if (!g65.m.X(string2, "claude", true)) {
                if (g28.n.C(string2)) {
                    Set set = g28.n.B;
                    String host = Uri.parse(string2).getHost();
                    String lowerCase = null;
                    if (host != null) {
                        lowerCase = host.toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    }
                    if (!p52.b2.BQ(set, lowerCase)) {
                        z = false;
                    }
                } else {
                    z = false;
                }
            }
        } else {
            z = false;
        }
        String strK = g28.c.K(intent, "com.anthropic.claude.intent.extra.SOURCE");
        if (strK == null) {
            strK = null;
        }
        return new w(string, strX, z, strK, new b7.j(linkedHashMap, intent, (byte) 19));
    }

    public static final k80.b B0(bg bgVar, String str) {
        return new k80.b(bgVar.K1, bgVar.JX.CF, bgVar.JZ, bgVar.K0, str, bgVar.K3);
    }

    public static final l04.fx B1(h1 h1Var) {
        return new l04.fx(h1Var, h1Var.B28(), h1Var.XH());
    }

    public static final h1 B2(l04.fd fdVar) {
        l04.d0 d0Var = fdVar.D;
        TapHint tapHint = d0Var instanceof TapHint ? (TapHint) d0Var : null;
        k58.dx dxVar = tapHint != null ? tapHint.B : null;
        if (dxVar instanceof h1) {
            return (h1) dxVar;
        }
        return null;
    }

    public static c1 B3(g35.h hVar, String str) {
        return hVar != null ? new bx(hVar.B) : new bz(str);
    }

    public static final rf C(l04.fc fcVar) {
        int iOrdinal = fcVar.ordinal();
        if (iOrdinal == 0) {
            return rf.NO_ACCESS;
        }
        if (iOrdinal == 1) {
            return rf.SECTION_DISABLED;
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? rf.SERVER_REFUSED : rf.ACCOUNT_GONE;
        }
        return rf.NOT_A_MEMBER;
    }

    public static final int D(l04.c5 c5Var) {
        int iOrdinal = c5Var.ordinal();
        if (iOrdinal == 0) {
            return 3;
        }
        if (iOrdinal != 1) {
            return iOrdinal != 3 ? 1 : 2;
        }
        return 4;
    }

    public static final int F(String str) {
        int iX = d2.fn.X(Q(str));
        if (iX == 0) {
            return 3;
        }
        if (iX == 1) {
            return 4;
        }
        if (iX != 2) {
            return iX != 3 ? 1 : 2;
        }
        return 5;
    }

    public static final boolean G(g33.h hVar) {
        int iOrdinal = hVar.ordinal();
        return iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 11;
    }

    public static final Boolean H(bb bbVar) {
        bg bgVar = bbVar.K8;
        if (bgVar == null) {
            return null;
        }
        boolean z = bgVar.K2;
        Boolean boolValueOf = Boolean.valueOf(z);
        if (z) {
            return boolValueOf;
        }
        return null;
    }

    public static final l04.c5 J(w wVar) {
        String str = (String) wVar.F;
        if (!(str != null ? str.equals("Notification") : false)) {
            if (!(str != null ? str.equals("ResearchPush") : false)) {
                return str != null ? str.equals("Widget") : false ? l04.c5.CG : l04.c5.CJ;
            }
        }
        return l04.c5.CF;
    }

    public static final c1 K(g35.h hVar, String str, h1 h1Var) {
        if (hVar != null) {
            return new bx(hVar.B);
        }
        c1 c1VarS5 = h1Var != null ? h1Var.S5() : null;
        return c1VarS5 == null ? new bz(str) : c1VarS5;
    }

    public static final rf L(k58.c4 c4Var) {
        c68.bg bgVar = c4Var instanceof c68.bg ? (c68.bg) c4Var : null;
        return bgVar != null ? bgVar.M3() : rf.CANT_OPEN;
    }

    public static final f6 M(l04.cm cmVar) {
        rf rfVar;
        int iOrdinal = cmVar.ordinal();
        if (iOrdinal != 8) {
            rfVar = iOrdinal != 9 ? rf.CANT_OPEN : rf.SECTION_DISABLED;
        } else {
            rfVar = rf.NO_ACCESS;
        }
        return new f6(rfVar, false);
    }

    public static final g67.k N(String str) {
        return str != null ? str.equals("Widget") : false ? g67.k.CL : g67.k.CK;
    }

    public static final boolean P(b5 b5Var, g74.b1 b1Var) {
        if (b5Var.equals(b1.CH)) {
            return true;
        }
        if (b5Var instanceof b4) {
            return p70.q.H(b1Var, ((b4) b5Var).CF);
        }
        if (b5Var instanceof b3) {
            return p70.q.H(b1Var, ((b3) b5Var).B);
        }
        if (b5Var instanceof b2) {
            return !((b2) b5Var).B.contains(b1Var);
        }
        o80.k.X();
        return false;
    }

    public static final int Q(String str) {
        if (str != null ? str.equals("Notification") : false) {
            return 1;
        }
        if (str != null ? str.equals("ResearchPush") : false) {
            return 1;
        }
        if (str != null ? str.equals("ResearchService") : false) {
            return 1;
        }
        if (str != null ? str.equals("ChatPausedPush") : false) {
            return 1;
        }
        if (str != null ? str.equals("Widget") : false) {
            return 2;
        }
        if (str != null ? str.equals("WidgetTile") : false) {
            return 2;
        }
        if (str != null ? str.equals("Shortcut") : false) {
            return 3;
        }
        return str != null ? str.equals("DeepLink") : false ? 4 : 5;
    }

    public static final boolean R(List list, String str) {
        Object obj;
        Iterator it = list.iterator();
        boolean z = false;
        Object obj2 = null;
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                obj = obj2;
                break;
            }
            Object next = it.next();
            if (p70.q.H(((l04.fp) next).F(), str)) {
                obj2 = next;
                if (z) {
                    break;
                }
                z = true;
            }
        }
        l04.fp fpVar = (l04.fp) obj;
        if (fpVar != null) {
            return fpVar.isOpen();
        }
        return false;
    }

    public static final boolean S(List list, String str) {
        Object obj;
        Iterator it = list.iterator();
        boolean z = false;
        Object obj2 = null;
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                obj = obj2;
                break;
            }
            Object next = it.next();
            if (p70.q.H(((l04.fp) next).F(), str)) {
                obj2 = next;
                if (z) {
                    break;
                }
                z = true;
            }
        }
        l04.fp fpVar = (l04.fp) obj;
        if (fpVar != null) {
            return fpVar.B();
        }
        return false;
    }

    public static final void T(g59.m mVar, l04.fd fdVar) {
        g59.b1 b1Var = g59.b1.B;
        g59.b2 b2VarBC = g04.b.BC("why", mVar);
        String str = fdVar.B;
        g59.b2 b2VarBC2 = g04.b.BC("section", str != null ? new g59.m(str) : null);
        l04.d0 d0Var = fdVar.D;
        String strD = null;
        if (d0Var != null) {
            Set set = c2.B;
            strD = p70.b8.B(d0Var.getClass()).D();
            if (strD == null) {
                strD = "?";
            }
        }
        g59.b1.C("link not opened", new g59.b2[]{b2VarBC, b2VarBC2, g04.b.BC("hint", strD != null ? new g59.m(strD) : null)}, "navigation");
    }

    public static final boolean V(h1 h1Var, l04.g2 g2Var) {
        if (h1Var.XH() != null) {
            String strXH = h1Var.XH();
            if (!(strXH != null ? strXH.equals(g2Var.CF) : false)) {
                return false;
            }
        }
        if (h1Var.B28() == null) {
            return true;
        }
        String strB28 = h1Var.B28();
        return strB28 != null ? strB28.equals(g2Var.CG) : false;
    }

    public static f7 W(l04.fd fdVar, bb bbVar) {
        String str;
        f7 f7Var = new f7(fdVar, bbVar);
        if (!bbVar.K1 || (str = bbVar.K3) == null || k54.b.J(str, k54.b1.CK)) {
            return null;
        }
        l04.d0 d0Var = fdVar.D;
        if (d0Var instanceof CodeSessionLinkHint) {
            return null;
        }
        if (((!(d0Var instanceof ArtifactLinkHint) && !d68.bz.G(str)) || d55.bh.L(str) == null) && bbVar.K9 == null && fdVar.G == null && fdVar.F == null) {
            return f7Var;
        }
        return null;
    }

    public static final int X(bb bbVar, l04.fd fdVar, ArrayList arrayList) {
        Object obj;
        int iHC;
        bq bqVar = bbVar.JZ;
        if (bqVar != null && (iHC = bqVar.HC(fdVar)) != 0) {
            return iHC;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            if (obj2 instanceof bq) {
                arrayList2.add(obj2);
            }
        }
        int size2 = arrayList2.size();
        int i24 = 0;
        boolean z = false;
        Object obj3 = null;
        while (true) {
            obj = null;
            if (i24 >= size2) {
                if (!z) {
                    break;
                }
                obj = obj3;
                break;
            }
            Object obj4 = arrayList2.get(i24);
            i24++;
            bq bqVar2 = (bq) obj4;
            if (p70.q.H(bqVar2.F(), bbVar.JX) && bqVar2.MG() != 1) {
                obj3 = obj4;
                if (z) {
                    break;
                }
                z = true;
            }
        }
        bq bqVar3 = (bq) obj;
        if (bqVar3 != null) {
            return bqVar3.MG();
        }
        return 1;
    }

    public static final gz Z(h1 h1Var) {
        return h1Var.Z1() ? new gw(h1Var) : new gx(h1Var.X9());
    }
}
