package j18;

import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class fn {
    public int B;
    public final boolean C;

    public /* synthetic */ fn(int i, boolean z) {
        this.B = i;
        this.C = z;
    }

    public static dx B(fn fnVar, q14.n nVar, fm fmVar, int i) {
        boolean z = (i & 2) == 0;
        p69.g xdVar = fmVar;
        if ((i & 4) != 0) {
            xdVar = new i97.xd(1, b68.B, null, "", "36e6626b9145", 0, (byte) 27);
        }
        if (nVar == null || (nVar instanceof q14.b1)) {
            return null;
        }
        q14.b4 b4Var = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
        Object dwVar = null;
        if (p70.q.H(b4Var != null ? P(b4Var, "type") : null, "badge")) {
            fw fwVarQ = fnVar.Q((q14.n) b4Var.get("text"), xdVar);
            if (fwVarQ != null) {
                dwVar = new dv(new dz(fwVarQ, fnVar.S(b4Var)));
            }
        } else {
            if (z) {
                b4Var = null;
            }
            ff ffVarC = fnVar.C(b4Var);
            if (ffVarC != null) {
                dwVar = new dw(ffVarC);
            }
        }
        return (dx) fnVar.J(dwVar, "Accessory");
    }

    public static q14.n F(q14.b4 b4Var, String str) {
        q14.n nVar = (q14.n) b4Var.get(str);
        if (nVar == null || (nVar instanceof q14.b1)) {
            return null;
        }
        return nVar;
    }

    public static Double G(q14.b4 b4Var, String str) {
        Double dK;
        Object obj = b4Var.get(str);
        q14.b9 b9Var = obj instanceof q14.b9 ? (q14.b9) obj : null;
        if (b9Var == null) {
            return null;
        }
        if (b9Var.D()) {
            b9Var = null;
        }
        if (b9Var == null || (dK = q14.p.K(b9Var)) == null || Math.abs(dK.doubleValue()) > Double.MAX_VALUE) {
            return null;
        }
        return dK;
    }

    public static String N(q14.n nVar) {
        q14.b9 b9Var = nVar instanceof q14.b9 ? (q14.b9) nVar : null;
        if (b9Var == null) {
            return null;
        }
        if (!b9Var.D()) {
            b9Var = null;
        }
        if (b9Var != null) {
            return q14.p.J(b9Var);
        }
        return null;
    }

    public static String P(q14.b4 b4Var, String str) {
        return N((q14.n) b4Var.get(str));
    }

    public static q02.z T(q14.b4 b4Var, String str) {
        p79.s sVarG;
        q02.z zVar;
        String strP = P(b4Var, str);
        if (strP != null && (sVarG = g0.K4.G(strP)) != null) {
            String str2 = (String) ((p52.bp) sVarG.C()).get(1);
            String str3 = (String) ((p52.bp) sVarG.C()).get(2);
            String str4 = (String) ((p52.bp) sVarG.C()).get(3);
            String str5 = (String) ((p52.bp) sVarG.C()).get(4);
            String str6 = (String) ((p52.bp) sVarG.C()).get(5);
            q02.w wVar = q02.z.Companion;
            int i = Integer.parseInt(str2);
            int i24 = Integer.parseInt(str3);
            int i39 = Integer.parseInt(str4);
            int i100 = Integer.parseInt(str5);
            int i101 = Integer.parseInt(str6);
            wVar.getClass();
            try {
                zVar = new q02.z(LocalDateTime.of(i, i24, i39, i100, i101, 0, 0));
            } catch (DateTimeException unused) {
                zVar = null;
            }
            if (zVar != null && zVar.CF.getYear() >= 1) {
                return zVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    public ff C(q14.b4 b4Var) {
        String strP;
        String strP2;
        String strB;
        if (b4Var == null) {
            return null;
        }
        if ((b4Var.get("type") != null && !p70.q.H(P(b4Var, "type"), "button")) || (strP = P(b4Var, "id")) == null) {
            return null;
        }
        k32.cm cmVar = k32.cm.B;
        if (!k32.cm.C(strP)) {
            strP = null;
        }
        if (strP == null || (strP2 = P(b4Var, "label")) == null) {
            return null;
        }
        String strB2 = b68.B(strP2);
        if (strB2.length() <= 0) {
            strB2 = null;
        }
        if (strB2 == null) {
            return null;
        }
        String strP3 = P(b4Var, "done_label");
        if (strP3 != null) {
            strB = b68.B(strP3);
            if (strB.length() <= 0) {
                strB = null;
            }
        } else {
            strB = null;
        }
        return new ff(strP, strB2, (fd) V(b4Var, "style", g0.K7, fd.CF, "ButtonStyle"), strB, (fc) V(b4Var, "action", g0.K8, null, "ButtonAction"));
    }

    public ArrayList D(q14.n nVar) {
        q14.f fVar = nVar instanceof q14.f ? (q14.f) nVar : null;
        if (fVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (q14.n nVar2 : fVar.CF) {
            q14.b4 b4Var = nVar2 instanceof q14.b4 ? (q14.b4) nVar2 : null;
            fw fwVar = (fw) J(R(b4Var != null ? (q14.n) b4Var.get("value") : null), "Cell");
            fg fgVar = null;
            if (fwVar != null) {
                String strP = b4Var != null ? P(b4Var, "label") : null;
                if (strP == null) {
                    strP = "";
                }
                fgVar = new fg(K(strP, "CellLabel", new i97.xd(1, b68.B, null, "", "0cdfe1dc66c3", 0, (byte) 29)), fwVar, S(b4Var));
            }
            if (fgVar != null) {
                arrayList.add(fgVar);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public String H(q14.b4 b4Var, String str, String str2, p69.g gVar) {
        String str3;
        if (F(b4Var, str) == null || (str3 = (String) J(P(b4Var, str), str2)) == null) {
            return null;
        }
        String strK = K(str3, str2, gVar);
        if (p79.x.D1(strK)) {
            return null;
        }
        return strK;
    }

    public Object J(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        this.B++;
        c92.k.B(c92.j.CJ, "ChannelCard.".concat(str), null);
        return null;
    }

    public String K(String str, String str2, p69.g gVar) {
        String str3 = (String) gVar.invoke(str);
        if (p79.x.D1(str3) && str.length() > 0) {
            this.B++;
            c92.k.B(c92.j.CJ, "ChannelCard.".concat(str2), null);
        }
        return str3;
    }

    public q14.b4 L(q14.b4 b4Var) {
        Object obj = b4Var.get("said");
        q14.b4 b4Var2 = obj instanceof q14.b4 ? (q14.b4) obj : null;
        if (b4Var2 == null || !this.C) {
            return null;
        }
        return b4Var2;
    }

    public fq M(q14.n nVar) {
        String strP;
        String strP2;
        q14.b4 b4Var = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
        if (b4Var == null || (strP = P(b4Var, "place")) == null) {
            return null;
        }
        if (strP.length() <= 0) {
            strP = null;
        }
        if (strP == null) {
            return null;
        }
        String strC = b68.C(strP);
        q02.z zVarT = T(b4Var, "at");
        if (zVarT == null) {
            return null;
        }
        q02.z zVar = F(b4Var, "was") != null ? (q02.z) J(T(b4Var, "was"), "Was") : null;
        if (p70.q.H(zVar, zVarT)) {
            zVar = null;
        }
        q14.b4 b4VarL = L(b4Var);
        fp fpVar = null;
        if (b4VarL != null && (strP2 = P(b4VarL, "at")) != null) {
            String strP3 = P(b4VarL, "was");
            Double dG = G(b4VarL, "from");
            p76.n nVarX = null;
            if (dG != null) {
                double dDoubleValue = dG.doubleValue();
                Double dG2 = G(b4VarL, "to");
                if (dG2 != null) {
                    nVarX = p76.v.X((int) dDoubleValue, (int) dG2.doubleValue());
                }
            }
            fpVar = new fp(strP2, strP3, nVarX, P(b4VarL, "weekday"), P(b4VarL, "day"), P(b4VarL, "weekday_and_day"));
        }
        return new fq(strC, zVarT, zVar, fpVar);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0054  */
    public fw Q(q14.n nVar, p69.g gVar) {
        Object lVar;
        p80.n nVar2;
        String strP;
        if (nVar != null) {
            if (nVar instanceof q14.b9) {
                if (!((q14.b9) nVar).D()) {
                    nVar = null;
                }
                q14.b9 b9Var = (q14.b9) nVar;
                if (b9Var != null) {
                    return new fs((String) gVar.invoke(b9Var.B()));
                }
            } else {
                if (nVar instanceof q14.b4) {
                    q14.b4 b4Var = (q14.b4) nVar;
                    String strP2 = P(b4Var, "at");
                    if (strP2 != null) {
                        try {
                            p80.n nVar3 = p80.n.CH;
                            lVar = p80.h.F(strP2);
                        } catch (Throwable th) {
                            lVar = new p51.l(th);
                        }
                        if (lVar instanceof p51.l) {
                            lVar = null;
                        }
                        nVar2 = (p80.n) lVar;
                        if (nVar2 != null) {
                            p76.k kVar = g0.K3;
                            kVar.getClass();
                            if (!l36.b.K(kVar, nVar2)) {
                                nVar2 = null;
                            }
                        } else {
                            nVar2 = null;
                        }
                    } else {
                        nVar2 = null;
                    }
                    if (!p70.q.H(P(b4Var, "type"), "time") || nVar2 == null) {
                        return null;
                    }
                    fx fxVar = (fx) V(b4Var, "style", g0.K5, fx.CF, "TimeStyle");
                    q14.b4 b4VarL = L(b4Var);
                    ft ftVar = null;
                    if (b4VarL != null && (strP = P(b4VarL, "day")) != null) {
                        String strP3 = P(b4VarL, "text");
                        if (strP3 == null) {
                            strP3 = strP;
                        }
                        ftVar = new ft(strP, strP3);
                    }
                    return new fv(nVar2, fxVar, ftVar);
                }
                if (!(nVar instanceof q14.f)) {
                    o80.k.X();
                    return null;
                }
            }
        }
        return null;
    }

    public fw R(q14.n nVar) {
        String strP;
        q14.b4 b4Var = nVar instanceof q14.b4 ? (q14.b4) nVar : null;
        if (b4Var != null) {
            if (!p70.q.H(P(b4Var, "type"), "link")) {
                b4Var = null;
            }
            if (b4Var != null) {
                String strP2 = P(b4Var, "text");
                if (strP2 == null || (strP = P(b4Var, "url")) == null) {
                    return null;
                }
                String strV = k33.t.V(strP2);
                fr frVar = strV != null ? new fr(strV, strP, false) : null;
                return (frVar != null && this.C && b4Var.containsKey("listed")) ? new fr(frVar.B, frVar.C, true) : frVar;
            }
        }
        return Q(nVar, new fm(1, b68.B, null, "", "36e6626b9145", 0, (byte) 5));
    }

    public fz S(q14.b4 b4Var) {
        fz fzVar;
        fz fzVar2 = fz.CF;
        return (b4Var == null || (fzVar = (fz) V(b4Var, "tone", g0.K6, fzVar2, "Tone")) == null) ? fzVar2 : fzVar;
    }

    public Object V(q14.b4 b4Var, String str, Map map, Object obj, String str2) {
        String strP = P(b4Var, str);
        if (strP != null) {
            if (strP.length() <= 0) {
                strP = null;
            }
            if (strP != null) {
                Object obj2 = map.get(strP);
                if (obj2 != null) {
                    return obj2;
                }
                c92.k.B(c92.j.CF, "ChannelCard.".concat(str2), null);
                return obj;
            }
        }
        return obj;
    }

    public fn(boolean z) {
        this.C = z;
    }
}
