package com.anthropic.claude.chat.navigation;

import b7.m;
import com.anthropic.router.model.Destination;
import d03.b0;
import d37.b5;
import d54.ss;
import d98.b50;
import d98.b55;
import d98.c95;
import dalvik.annotation.optimization.NeverInline;
import e32.rs;
import e54.dj;
import e58.bc_;
import e58.c6;
import e58.c8;
import e59.h;
import e59.l;
import g21.k;
import g21.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k32.bp;
import k32.dn;
import l04.bb;
import l04.bf;
import l04.cp;
import l04.fq;
import p52.b2;
import p52.b3;
import p52.v;
import p69.g;
import p70.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean B(h hVar, Chat chat) {
        boolean z = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (!hVar.BB(chat.B.C())) {
            if (!((Map) hVar.Z.get()).containsKey(new bp(chat.B.C())) && !hVar.BF(chat.B.C()) && !hVar.BJ(chat.B.C())) {
                if (chat.B.Q(new c6((Object) hVar, z, (byte) 9))) {
                    return true;
                }
                if (chat.B.BW.B()) {
                    byte b = 10;
                    if (Z(chat, new c6((Object) hVar, (boolean) (objArr3 == true ? 1 : 0), b), new c6((Object) hVar, (byte) 11, (char) (objArr2 == true ? 1 : 0)), new c6((int) (objArr == true ? 1 : 0), (Object) hVar, (byte) 12), new m((byte) 27), new dj(b)) && !P(hVar, chat)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final b50 B0(b55 b55Var) {
        return b50.B(b55.T(b55Var, null, null, false, null, true, false, null, false, null, false, null, null, null, null, null, false, null, false, false, 2097103), null, null, null, false, null, false, false, false, false, false, false, false, false, null, null, false, null, false, null, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, false, null, false, null, false, false, null, false, false, false, false, false, false, false, false, false, false, null, null, null, null, false, false, -32769, -1, 4095);
    }

    public static final Chat C(String str, String str2) {
        return new Chat(new b50(new k26.c(str), str2, false, null, null, null, false, null, false, false, null, false, false, false, false, false, null, null, false, false, null, false, null, null, 0, null, null, null, false, false, null, null, -8, -1, 4095));
    }

    public static final boolean D(h hVar, Chat chat) {
        boolean z = false;
        if (B(hVar, chat)) {
            if (chat.B.Q(new c6((Object) hVar, z, (byte) 13)) || hVar.BH(chat.B.C()) || chat.B.Z) {
                return true;
            }
        }
        return false;
    }

    public static final boolean F(h hVar, Chat chat) {
        return !hVar.G(chat.B.C()) && D(hVar, chat);
    }

    public static final boolean G(h hVar, Chat chat) {
        return hVar.V(chat.B.C()) && hVar.BD(chat.B.C()) && N(chat, new c6((Object) hVar, (byte) 14, (short) 0));
    }

    public static final boolean H(h hVar, String str) {
        return hVar.W(str) || ((Map) hVar.BK.get()).containsKey(new bp(str)) || hVar.BB(str) || hVar.B4(str);
    }

    public static final boolean J(cp cpVar, bf bfVar) {
        bb bbVarM = cpVar.M();
        Destination destination = null;
        if (bbVarM != null) {
            if (!bf.C(bbVarM.B, bfVar)) {
                bbVarM = null;
            }
            if (bbVarM != null) {
                destination = bbVarM.C;
            }
        }
        return destination instanceof ChatListOnTop;
    }

    public static final boolean K(Chat chat) {
        b50 b50Var = chat.B;
        return b50Var.D && b50Var.C == null && (b50Var.B instanceof k26.c);
    }

    public static final boolean L(Chat chat, g gVar, g gVar2) {
        return ((Boolean) b5.P(chat.B.C(), gVar2)).booleanValue() && b5.P(chat.B.C(), gVar) == l.CF;
    }

    @NeverInline
    public static final boolean M(Chat chat, g gVar) {
        return b5.P(chat.B.C(), gVar) == l.CH;
    }

    public static final boolean N(Chat chat, g gVar) {
        b50 b50Var = chat.B;
        return b50Var.D && !((Boolean) b5.P(b50Var.C(), gVar)).booleanValue();
    }

    public static final boolean P(h hVar, Chat chat) {
        if (!hVar.B3(chat.B.C()) && !H(hVar, chat.B.C())) {
            if (N(chat, new c6((Object) hVar, (byte) 15, (short) 0))) {
                if (!hVar.BD(chat.B.C())) {
                    String strC = chat.B.C();
                    if (hVar.BJ(strC)) {
                        if (!hVar.BG(strC)) {
                            Collection collectionValues = ((Map) hVar.H.get()).values();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : collectionValues) {
                                if (q.H(((e59.g) obj).B, strC)) {
                                    arrayList.add(obj);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(b3.B5(arrayList, 10));
                            int size = arrayList.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                String str = ((e59.g) obj2).C;
                                dn dnVar = null;
                                if (str != null) {
                                    dnVar = new dn(str);
                                }
                                arrayList2.add(dnVar);
                            }
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj3 : collectionValues) {
                                String str2 = ((e59.g) obj3).C;
                                if (arrayList2.contains(str2 != null ? new dn(str2) : null)) {
                                    arrayList3.add(obj3);
                                }
                            }
                            ArrayList arrayList4 = new ArrayList(b3.B5(arrayList3, 10));
                            int size2 = arrayList3.size();
                            int i24 = 0;
                            while (i24 < size2) {
                                Object obj4 = arrayList3.get(i24);
                                i24++;
                                arrayList4.add(new bp(((e59.g) obj4).B));
                            }
                            Iterator it = b2.BS(arrayList4).iterator();
                            int i39 = 0;
                            while (it.hasNext()) {
                                Map map = (Map) ss.B6(((bp) it.next()).B, (Map) hVar.B3.get());
                                if (map == null) {
                                    map = p52.bb.CF;
                                }
                                Collection collectionValues2 = map.values();
                                int i100 = 0;
                                if (!(collectionValues2 instanceof Collection) || !collectionValues2.isEmpty()) {
                                    Iterator it2 = collectionValues2.iterator();
                                    while (it2.hasNext()) {
                                        if (((Boolean) it2.next()).booleanValue() && (i100 = i100 + 1) < 0) {
                                            v.B2();
                                            throw null;
                                        }
                                    }
                                }
                                i39 += i100;
                            }
                            if (i39 <= 1) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x0009  */
    public static final b0 Q(h hVar, h70.b2 b2Var, b55 b55Var) {
        boolean z;
        if (b2Var != null) {
            z = b2Var.B39();
        }
        return new b0(z, (Object) b55Var, (Object) hVar, (byte) 14);
    }

    public static final boolean R(cp cpVar, String str, g gVar, g gVar2) {
        b50 b50Var;
        if (((Boolean) b5.P(str, gVar)).booleanValue() || ((Boolean) b5.P(str, gVar2)).booleanValue()) {
            return true;
        }
        List list = cpVar.B;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ArrayList arrayList = ((fq) it.next()).H;
            if (arrayList == null || !arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    Destination destination = ((bb) obj).C;
                    Chat chat = destination instanceof Chat ? (Chat) destination : null;
                    String strC = null;
                    if (chat != null && (b50Var = chat.B) != null) {
                        strC = b50Var.C();
                    }
                    boolean zEquals = false;
                    if (strC != null) {
                        zEquals = strC.equals(str);
                    }
                    if (zEquals) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean S(h hVar, b50 b50Var) {
        String strC = b50Var.C();
        if (hVar.B3(strC)) {
            return true;
        }
        if (!b50Var.D || hVar.Z(strC)) {
            return false;
        }
        return hVar.T(strC) || !hVar.BH(strC) || H(hVar, strC) || hVar.G(strC);
    }

    public static final ChatOpenedForTyping.Pick T(bc_ bc_Var, boolean z) {
        if (!z) {
            return null;
        }
        k kVar = bc_Var.B;
        e58.bb.C.getClass();
        if (p.C(kVar, e58.bb.K())) {
            return new ChatOpenedForTyping.Pick();
        }
        return null;
    }

    public static final boolean V(cp cpVar) {
        if (cpVar.V("chats") == null) {
            return true;
        }
        String str = cpVar.C;
        return str != null ? str.equals("chats") : false;
    }

    public static final b50 W(b55 b55Var, b50 b50Var, boolean z, d98.l lVar) {
        b50 b50VarL = c8.L(b55Var.J(b50Var.B, b50Var.C, b50Var.BT, b50Var.K, z, lVar), b50Var);
        boolean z8 = b50Var.M;
        boolean z10 = b50Var.N;
        boolean z11 = b50Var.BV;
        String str = b50Var.CN;
        boolean z12 = b50Var.R;
        c95 c95Var = b55Var.M;
        k26.b bVar = b50Var.CH;
        if (bVar == null || !c95Var.B(bVar)) {
            bVar = null;
        }
        return b50.B(b50VarL, null, null, null, false, null, z8, z10, false, false, z12, false, false, false, null, null, false, null, false, null, null, null, null, false, false, false, null, null, null, null, null, null, null, null, null, b50Var.BR, null, z11, null, false, false, null, false, false, false, false, false, false, false, false, false, false, null, bVar, str, null, false, false, -9729, -34817, 3963);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0076  */
    public static final boolean X(h hVar, Chat chat, String str) {
        boolean zEquals;
        boolean zEquals2;
        b50 b50Var = chat.B;
        if (b50Var.BW != rs.CF) {
            return false;
        }
        String strC = b50Var.C();
        String strV0 = chat.B.C;
        e59.d dVarB9 = hVar.B9(strC);
        if (dVarB9 != null) {
            strV0 = dVarB9.V0();
        }
        dn dnVar = strV0 != null ? new dn(strV0) : null;
        String str2 = dnVar != null ? dnVar.B : null;
        if (str2 == null) {
            zEquals = true;
            if (str != null) {
                zEquals = false;
            }
        } else if (str != null) {
            zEquals = str2.equals(str);
        } else {
            zEquals = false;
        }
        if (zEquals) {
            return true;
        }
        String strC2 = chat.B.C();
        Collection<e59.g> collectionValues = ((Map) hVar.H.get()).values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        for (e59.g gVar : collectionValues) {
            if (q.H(gVar.B, strC2)) {
                String str3 = gVar.C;
                if (str3 == null) {
                    zEquals2 = true;
                    if (str != null) {
                        zEquals2 = false;
                    }
                } else if (str != null) {
                    zEquals2 = str3.equals(str);
                } else {
                    zEquals2 = false;
                }
                if (zEquals2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean Z(Chat chat, g gVar, g gVar2, g gVar3, p69.b bVar, g gVar4) {
        int iOrdinal = ((l) b5.P(chat.B.C(), gVar)).ordinal();
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal != 2) {
            if (!K(chat)) {
                return false;
            }
            b50 b50Var = chat.B;
            if (b50Var.BQ != null || ((Boolean) b5.P(b50Var.C(), gVar2)).booleanValue() || ((Boolean) b5.P(chat.B.C(), gVar3)).booleanValue() || ((Boolean) gVar4.invoke(chat.B)).booleanValue()) {
                return false;
            }
        } else if (((Boolean) bVar.invoke()).booleanValue()) {
            return false;
        }
        return true;
    }
}
