package f60;

import dalvik.annotation.optimization.NeverInline;
import f88.k3;
import f88.k7;
import f88.kj;
import f88.td;
import f88.th;
import f88.tj;
import f88.tk;
import f88.tp;
import f88.tw;
import f88.tx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class gz {
    public static final hc B(f88.dx dxVar, v vVar, h5 h5Var, p69.b bVar) {
        p51.k kVar;
        String strB41 = vVar.B41();
        if (strB41 == null) {
            strB41 = ((k32.d5) bVar.invoke()).B;
        }
        jl jlVarC = C(dxVar, vVar.B44(), vVar.CF(), vVar.N(), vVar.B39());
        t tVarB44 = vVar.B44();
        int iJ = f52.f.J(tVarB44);
        if (iJ == -1) {
            o80.k.X();
            return null;
        }
        boolean zB38 = iJ == 0 ? ((r) tVarB44).B38() : false;
        t tVarB45 = vVar.B44();
        int iJ2 = f52.f.J(tVarB45);
        if (iJ2 == -1) {
            o80.k.X();
            return null;
        }
        if (iJ2 != 0) {
            s sVar = (s) tVarB45;
            k32.d5 d5Var = new k32.d5(sVar.B40());
            Iterator it = dxVar.C().iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (p70.q.H(((k3) it.next()).B, sVar.B40())) {
                    break;
                }
                i++;
            }
            kVar = new p51.k(d5Var, i < 0 ? p52.b9.CF : p52.b2.DJ(dxVar.C(), i + 1));
        } else {
            kVar = new p51.k(null, dxVar.C());
        }
        k32.d5 d5Var2 = (k32.d5) kVar.CF;
        String str = d5Var2 != null ? d5Var2.B : null;
        List list = (List) kVar.CG;
        String str2 = ((k32.d5) bVar.invoke()).B;
        String text = vVar.getText();
        int i24 = 0;
        if (list == null || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((k3) it2.next()).D == c84.d0.CF && (i24 = i24 + 1) < 0) {
                    p52.v.B2();
                    throw null;
                }
            }
        }
        return new hc(jlVarC, str2, strB41, R(strB41, text, jlVarC, h5Var, i24, str, 0, null, vVar.B47(), false, vVar.B42(), 704).B55(vVar.getText(), vVar.B40(), vVar.B38(), vVar.B45()), vVar.getText(), vVar.B40(), vVar.B38(), zB38, vVar.B43(), vVar.B46(), vVar.B45());
    }

    public static final boolean B0(db dbVar, String str) {
        k7 k7VarF;
        Collection<tp> collectionValues = dbVar.BC().values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        for (tp tpVar : collectionValues) {
            k7 k7VarF2 = tpVar.F();
            String strFJ = k7VarF2 != null ? k7VarF2.FJ() : null;
            if ((strFJ != null ? strFJ.equals(str) : false) && (k7VarF = tpVar.F()) != null && k7VarF.B54()) {
                return true;
            }
        }
        return false;
    }

    public static final boolean B1(db dbVar, String str) {
        Collection collectionValues = dbVar.BC().values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            k7 k7VarF = ((tp) it.next()).F();
            if (k7VarF != null && k7VarF.B45() && (p70.q.H(k7VarF.FJ(), str) || p70.q.H(k7VarF.B46(), str))) {
                return true;
            }
        }
        return false;
    }

    public static final boolean B2(db dbVar, String str) {
        k3 k3Var;
        String str2;
        return B1(dbVar, str) || !((k3Var = (k3) d98.fq.H(dbVar.BL().B, str)) == null || (str2 = k3Var.B4) == null || !B1(dbVar, str2));
    }

    public static final jl C(f88.dx dxVar, t tVar, c84.cd cdVar, h6 h6Var, g5 g5Var) {
        jr jpVar;
        int iX = f52.f.X(tVar);
        if (iX == -1) {
            o80.k.X();
            return null;
        }
        if (iX != 0) {
            s sVar = (s) tVar;
            jpVar = new jq(sVar.B40(), sVar.B39(), sVar.B38());
        } else {
            jpVar = new jp(dxVar.C);
        }
        if (h6Var.B47()) {
            g5Var = g5Var != null ? g5.B(g5Var) : null;
        }
        return new jl(jpVar, cdVar, h6Var, g5Var);
    }

    public static final k3 D(f88.dx dxVar, hd hdVar) {
        k3 k3Var;
        String strB38 = hdVar.B38();
        if (strB38 == null || (k3Var = (k3) d98.fq.H(dxVar.B, strB38)) == null || k3Var.M) {
            return null;
        }
        return k3Var;
    }

    public static final dq F(db dbVar, d8 d8Var) {
        k3 k3Var;
        td tdVarB8;
        Object next;
        int iK = f52.f.K(d8Var);
        boolean z = false;
        if (iK == -1) {
            o80.k.X();
            return null;
        }
        if (iK == 0) {
            d4 d4VarDZ = dbVar.DZ();
            if (d4VarDZ != null) {
                return new dw(d4VarDZ);
            }
            String str = ((d4) d8Var).B;
            if (str != null && (k3Var = (k3) d98.fq.H(dbVar.BL().B, str)) != null && (tdVarB8 = b0.c.B8(k3Var)) != null) {
                kj kjVarB = tdVarB8.B();
                return new f0(str, !(kjVarB instanceof f88.cw) ? null : (f88.cw) kjVarB);
            }
        } else if (iK == 1) {
            Iterator it = dbVar.BC().entrySet().iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            } while (((tp) ((Map.Entry) next).getValue()).BJ != d8Var);
            Map.Entry entry = (Map.Entry) next;
            if (entry != null) {
                String str2 = ((k32.d5) entry.getKey()).B;
                d6 d6Var = (d6) d8Var;
                k7 k7VarF = ((tp) entry.getValue()).F();
                if (k7VarF != null && k7VarF.B53()) {
                    z = true;
                }
                return new f5(d6Var, z, str2);
            }
        }
        return null;
    }

    public static final boolean G(com.anthropic.claude.api.errors.b bVar) {
        return p52.b2.BQ(p52.t.D9(new String[]{"chat_start_not_taken", "cowork_session_not_enabled", "chat_conversation_not_found", "chat_conversation_at_ccr", "feature_not_available"}), bVar.D());
    }

    @NeverInline
    public static final boolean H(String str) {
        if (!p79.b5.C4(p79.x.FG(str).toString(), "3ccc", 14, true)) {
            return false;
        }
        k32.cm cmVar = k32.cm.B;
        return k32.cm.H(str) != null;
    }

    public static final boolean J(db dbVar) {
        f88.f1 f1VarM = dbVar.M();
        if ((f1VarM == null || !f1VarM.B) && !p70.q.H(dbVar.BP(), Boolean.TRUE)) {
            Collection collectionValues = dbVar.BC().values();
            if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                return false;
            }
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                k7 k7VarF = ((tp) it.next()).F();
                if (k7VarF == null || !k7VarF.B54()) {
                }
            }
            return false;
        }
        return true;
    }

    public static final boolean K(db dbVar) {
        if (J(dbVar) || dbVar.D3()) {
            return true;
        }
        Boolean boolBP = dbVar.BP();
        if (boolBP == null) {
            f88.f1 f1VarM = dbVar.M();
            boolBP = null;
            if (f1VarM != null) {
                boolBP = Boolean.valueOf(f1VarM.B);
            }
        }
        return !p70.q.H(boolBP, Boolean.FALSE);
    }

    public static final boolean L(db dbVar, String str) {
        p83.l lVarBC = dbVar.BC();
        if (lVarBC.isEmpty()) {
            return false;
        }
        for (Map.Entry entry : lVarBC.entrySet()) {
            String str2 = ((k32.d5) entry.getKey()).B;
            k7 k7VarF = ((tp) entry.getValue()).F();
            String strFJ = k7VarF != null ? k7VarF.FJ() : null;
            if (strFJ != null ? strFJ.equals(str) : false) {
                return true;
            }
            k3 k3Var = (k3) d98.fq.H(dbVar.BL().B, str2);
            String str3 = k3Var != null ? k3Var.C : null;
            boolean zEquals = false;
            if (str3 != null) {
                zEquals = str3.equals(str);
            }
            if (zEquals) {
                return true;
            }
        }
        return false;
    }

    public static final boolean M(db dbVar) {
        return p70.q.H(dbVar.BP(), Boolean.FALSE) && !dbVar.D3();
    }

    public static final boolean N(f88.dx dxVar) {
        k3 k3Var;
        tx txVar;
        String strP = P(dxVar);
        tw twVarB = null;
        if (strP != null && (k3Var = (k3) d98.fq.H(dxVar.B, strP)) != null) {
            k3 k3VarX = X(dxVar, k3Var);
            if (k3VarX == null || k3VarX.B6.B() == tw.CF) {
                k3VarX = null;
            }
            if (k3VarX != null && (txVar = k3VarX.B6) != null) {
                twVarB = txVar.B();
            }
        }
        return twVarB == tw.CJ;
    }

    public static final String P(f88.dx dxVar) {
        k3 k3Var = (k3) p52.b2.CF(dxVar.C());
        if (k3Var == null) {
            return null;
        }
        if (k3Var.D != c84.d0.CG || k3Var.M) {
            k3Var = null;
        }
        if (k3Var != null) {
            return k3Var.B;
        }
        return null;
    }

    public static final k3 Q(f88.dx dxVar, k3 k3Var) {
        k3 k3VarX = X(dxVar, k3Var);
        if (k3VarX == null || k3VarX.B6.B() == tw.CF) {
            k3VarX = null;
        }
        if (k3VarX == null || !k3VarX.B6.C()) {
            return null;
        }
        return k3VarX;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static k7 R(String str, String str2, jn jnVar, h5 h5Var, int i, String str3, int i24, String str4, boolean z, boolean z8, boolean z10, int i39) {
        g5 g5VarB38;
        if ((i39 & 32) != 0) {
            str3 = null;
        }
        if ((i39 & 64) != 0) {
            i24 = 0;
        }
        if ((i39 & 128) != 0) {
            str4 = null;
        }
        if ((i39 & 256) != 0) {
            z = false;
        }
        if ((i39 & 512) != 0) {
            z8 = true;
        }
        if ((i39 & 1024) != 0) {
            z10 = false;
        }
        String strS7 = jnVar.N().S7();
        boolean z11 = jnVar instanceof jm;
        String strB44 = jnVar.N().B44();
        boolean zB44 = h5Var.B44();
        int size = jnVar.N().B46().size();
        int iR = f52.f.R((g51.c) jnVar);
        if (iR == -1) {
            o80.k.X();
            return null;
        }
        c84.cd cdVarCF = iR == 0 ? ((jl) jnVar).CF() : null;
        jl jlVar = jnVar instanceof jl ? (jl) jnVar : null;
        String strF = null;
        if (jlVar != null && (g5VarB38 = jlVar.B38()) != null) {
            strF = g5VarB38.F();
        }
        boolean zB47 = jnVar.N().B47();
        String strB43 = h5Var.B43();
        Long lB45 = h5Var.B45();
        Long lB46 = h5Var.B46();
        f88.l lVarB40 = h5Var.B40();
        return new k7(str, str2, strS7, i, z11, strB44, zB44, size, str3, i24, str4, z, zB47, strB43, lB45, lB46, h5Var.B42(), lVarB40, f04.fx.BD(jnVar) != null, h5Var.B41(), z8, z10, h5Var.B39(), cdVarCF, strF);
    }

    public static final hb S(f88.dx dxVar, hf hfVar, boolean z) {
        int iB7 = f52.f.B7(hfVar);
        if (iB7 == -1) {
            o80.k.X();
            return null;
        }
        if (iB7 != 0) {
            return T(dxVar, ((hc) hfVar).B51(), z);
        }
        h2 h2VarB39 = ((hd) hfVar).B39();
        int iL = f52.f.L(h2VarB39);
        if (iL == -1) {
            o80.k.X();
            return null;
        }
        if (iL != 0) {
            return new h7(((h1) h2VarB39).B38(), 0);
        }
        String strFJ = ((h0) h2VarB39).FJ();
        k3 k3Var = (k3) d98.fq.H(dxVar.B, strFJ);
        return (k3Var == null || !k3Var.M) ? V(strFJ) : h9.CH;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x006f  */
    public static final hb T(f88.dx dxVar, jl jlVar, boolean z) {
        Object next;
        p83.l lVar = dxVar.B;
        jr jrVarB39 = jlVar.B39();
        int iB0 = f52.f.B0(jrVarB39);
        if (iB0 == -1) {
            o80.k.X();
            return null;
        }
        h9 h9Var = h9.CH;
        if (iB0 == 0) {
            String strB = ((jq) jrVarB39).B();
            k3 k3Var = (k3) d98.fq.H(lVar, strB);
            return (k3Var == null || !k3Var.M) ? V(strB) : h9Var;
        }
        if (z) {
            String strJF = ((jp) jrVarB39).JF();
            if (strJF == null || strJF.equals("00000000-0000-4000-8000-000000000000")) {
                return V(strJF);
            }
            k3 k3Var2 = (k3) d98.fq.H(lVar, strJF);
            if (k3Var2 != null && !k3Var2.M) {
                if (k3Var2.D != c84.d0.CF) {
                    return new h7(k3Var2.B, 0);
                }
                Iterator it = new f88.dw(dxVar, strJF, (byte) 0).iterator();
                do {
                    p78.k kVar = (p78.k) it;
                    next = null;
                    if (!kVar.hasNext()) {
                        break;
                    }
                    next = kVar.next();
                } while (((k3) next).D != c84.d0.CG);
                k3 k3Var3 = (k3) next;
                String str = null;
                if (k3Var3 != null) {
                    if (k3Var3.M || k3Var3.H) {
                        k3Var3 = null;
                    } else {
                        Set set = c84.g4.B;
                        if (c84.g4.F(k3Var3.C())) {
                            k3Var3 = null;
                        }
                    }
                    if (k3Var3 != null) {
                        str = k3Var3.B;
                    }
                }
                return V(str);
            }
        }
        return h9Var;
    }

    public static final hb V(String str) {
        if (str == null) {
            return h9.CH;
        }
        return str.equals("00000000-0000-4000-8000-000000000000") ? h8.CH : new h7(str, 0);
    }

    public static final ArrayList W(db dbVar) {
        Set setEntrySet = dbVar.BC().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (((tp) ((Map.Entry) obj).getValue()).B6 != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            Map.Entry entry = (Map.Entry) obj2;
            String str = ((k32.d5) entry.getKey()).B;
            k7 k7VarF = ((tp) entry.getValue()).F();
            p51.k kVar = k7VarF != null ? new p51.k(new k32.d5(str), new k32.d5(k7VarF.FJ())) : null;
            if (kVar != null) {
                arrayList2.add(kVar);
            }
        }
        return arrayList2;
    }

    public static final k3 X(f88.dx dxVar, k3 k3Var) {
        k3 k3Var2;
        String str = k3Var.B;
        dxVar.getClass();
        Iterator it = new f88.dw(dxVar, str, (byte) 0).iterator();
        k3 k3Var3 = null;
        do {
            p78.k kVar = (p78.k) it;
            if (!kVar.hasNext()) {
                return null;
            }
            k3Var2 = (k3) kVar.next();
            if (k3Var2.D != c84.d0.CG) {
                return k3Var3;
            }
            if (k3Var3 != null && !(k3Var2.BK instanceof th)) {
                Set set = c84.g4.B;
                if (c84.g4.B(k3Var2.C())) {
                    return k3Var3;
                }
            }
            k3Var3 = k3Var2;
        } while (k3Var2.B6.B() == tw.CF);
        return k3Var2;
    }

    public static final boolean Z(f88.dx dxVar, String str) {
        k3 k3Var;
        Iterator it = new f88.dw(dxVar, str, (byte) 0).iterator();
        int i = 0;
        do {
            p78.k kVar = (p78.k) it;
            if (!kVar.hasNext()) {
                break;
            }
            int i24 = i + 1;
            k3Var = (k3) kVar.next();
            if (k3Var.D != c84.d0.CG) {
                break;
            }
            tk tkVar = k3Var.BK;
            if (tkVar instanceof tj) {
                break;
            }
            if (i > 0 && !(tkVar instanceof th) && !p70.q.H(k3Var.C(), "error")) {
                Set set = c84.g4.B;
                if (c84.g4.D(k3Var.C())) {
                    return true;
                }
            }
            i = i24;
        } while (!k3Var.B6.C());
        return false;
    }
}
