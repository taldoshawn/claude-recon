package j83;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class j7 {
    public final j81.ld B;
    public final h9.cj B0;
    public final h9.cf B1;
    public final h9.cj B2;
    public final h9.cj B3;
    public p90.cx B4;
    public int B5;
    public boolean B6;
    public final h9.cj B7;
    public final e81.jk C;
    public final hv D;
    public final j40.d F;
    public final j78.j8 G;
    public final j59.s H;
    public final p90.b8 J;
    public final p69.b K;
    public final h9.cj L = h9.j.BH(p52.b9.CF);
    public final h9.cj M = h9.j.BH(p52.bc_.CF);
    public final HashSet N = new HashSet();
    public final h9.b3 P;
    public final h9.b3 Q;
    public final p92.k R;
    public final p90.b0 S;
    public final p92.k T;
    public final h9.cj V;
    public final g3.w W;
    public final h9.b3 X;
    public final h9.b3 Z;

    public j7(j81.ld ldVar, e81.jk jkVar, hv hvVar, j40.d dVar, j78.j8 j8Var, j59.s sVar, p90.b8 b8Var, p69.b bVar) {
        this.B = ldVar;
        this.C = jkVar;
        this.D = hvVar;
        this.F = dVar;
        this.G = j8Var;
        this.H = sVar;
        this.J = b8Var;
        this.K = bVar;
        h9.bs bsVar = h9.bs.CL;
        final byte b = 0;
        p69.b bVar2 = new p69.b(this) { // from class: j83.hw
            public final /* synthetic */ j7 CG;

            {
                this.CG = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, p52.b9] */
            /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Collection] */
            /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
            @Override // p69.b
            public final Object invoke() {
                char cCharAt;
                byte b44 = b;
                ?? arrayList = p52.b9.CF;
                j7 j7Var = this.CG;
                switch (b44) {
                    case 0:
                        Set set = (Set) j7Var.F.invoke();
                        List<c84.m> list = (List) j7Var.L.getValue();
                        ArrayList arrayList2 = new ArrayList();
                        for (c84.m mVar : list) {
                            e81.b7 b7VarBT = d54.ss.B4(mVar.B, set) ? null : d72.nv.BT(j7Var.C, mVar);
                            if (b7VarBT != null) {
                                arrayList2.add(b7VarBT);
                            }
                        }
                        return arrayList2;
                    case 1:
                        j40.d dVar2 = j7Var.F;
                        e81.jk jkVar2 = j7Var.C;
                        Set set2 = (Set) dVar2.invoke();
                        j5 j5VarF = j7Var.F();
                        if (!p70.q.H(j5VarF, j0.CH) && !(j5VarF instanceof j1) && !p70.q.H(j5VarF, hx.CH)) {
                            if (!(j5VarF instanceof j2) && !(j5VarF instanceof j3) && !(j5VarF instanceof j4) && !p70.q.H(j5VarF, hz.CH)) {
                                o80.k.X();
                                return null;
                            }
                            Set set3 = (Set) j7Var.M.getValue();
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : set3) {
                                String str = ((k32.bp) obj).B;
                                if (!d54.ss.B4(str, set2) && !((e81.f7) jkVar2).C2(str)) {
                                    List list2 = (List) j7Var.L.getValue();
                                    if (list2 == null || !list2.isEmpty()) {
                                        Iterator it = list2.iterator();
                                        do {
                                            if (it.hasNext()) {
                                            }
                                        } while (!p70.q.H(((c84.m) it.next()).B, str));
                                    }
                                    arrayList3.add(obj);
                                }
                                break;
                            }
                            arrayList = new ArrayList();
                            int size = arrayList3.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayList3.get(i);
                                i++;
                                e81.b7 b7VarJ = ((e81.f7) jkVar2).J(((k32.bp) obj2).B);
                                if (b7VarJ != null) {
                                    arrayList.add(b7VarJ);
                                }
                            }
                        }
                        return p52.b2.DD(p52.b2.CZ(arrayList, (List) j7Var.P.getValue()), new fs((byte) 1));
                    case 2:
                        if (!((Boolean) j7Var.K.invoke()).booleanValue()) {
                            return arrayList;
                        }
                        CharSequence charSequence = j7Var.W.G().CH;
                        Set set4 = j8.B;
                        String lowerCase = charSequence.toString().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        p53.d dVarP = p52.v.P();
                        int length = lowerCase.length();
                        int i24 = 0;
                        int i39 = 0;
                        if (length >= 0) {
                            while (true) {
                                if (i24 >= lowerCase.length() || (('\t' <= (cCharAt = lowerCase.charAt(i24)) && cCharAt < 14) || cCharAt == 133 || m90.l2.B0(cCharAt) == p79.b.SPACE_SEPARATOR || m90.l2.B0(cCharAt) == p79.b.LINE_SEPARATOR || m90.l2.B0(cCharAt) == p79.b.PARAGRAPH_SEPARATOR)) {
                                    if (i24 > i39) {
                                        dVarP.add(lowerCase.substring(i39, i24));
                                    }
                                    i39 = i24 + 1;
                                }
                                if (i24 != length) {
                                    i24++;
                                }
                            }
                        }
                        p53.d dVarJ = p52.v.J(dVarP);
                        ArrayList arrayList4 = new ArrayList();
                        ListIterator listIterator = dVarJ.listIterator(0);
                        while (true) {
                            p53.c cVar = (p53.c) listIterator;
                            if (!cVar.hasNext()) {
                                return p52.b2.DJ(arrayList4, 4);
                            }
                            Object next = cVar.next();
                            String str2 = (String) next;
                            int iF = 0;
                            while (iF < str2.length()) {
                                int iJ = k33.b1.J(str2, iF);
                                iF += k33.b1.F(iJ);
                                if (k33.b1.B1(iJ)) {
                                    arrayList4.add(next);
                                }
                                break;
                            }
                        }
                        break;
                    default:
                        List list3 = (List) j7Var.X.getValue();
                        boolean zIsEmpty = list3.isEmpty();
                        List listD = j7Var.D();
                        if (!zIsEmpty) {
                            ArrayList arrayList5 = new ArrayList();
                            Iterator it2 = listD.iterator();
                            while (true) {
                                listD = arrayList5;
                                if (it2.hasNext()) {
                                    Object next2 = it2.next();
                                    String str3 = ((e81.b7) next2).CF.F;
                                    Set set5 = j8.B;
                                    String lowerCase2 = str3.toLowerCase(Locale.ROOT);
                                    lowerCase2.getClass();
                                    if (!list3.isEmpty()) {
                                        Iterator it3 = list3.iterator();
                                        do {
                                            if (it3.hasNext()) {
                                            }
                                        } while (p79.x.CF(lowerCase2, (String) it3.next(), false));
                                    }
                                    arrayList5.add(next2);
                                }
                            }
                        }
                        return listD;
                }
            }
        };
        f75.q qVar = h9.dl.B;
        this.P = new h9.b3(bsVar, bVar2);
        final byte b44 = 1;
        this.Q = new h9.b3(bsVar, new p69.b(this) { // from class: j83.hw
            public final /* synthetic */ j7 CG;

            {
                this.CG = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, p52.b9] */
            /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Collection] */
            /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
            @Override // p69.b
            public final Object invoke() {
                char cCharAt;
                byte b410 = b44;
                ?? arrayList = p52.b9.CF;
                j7 j7Var = this.CG;
                switch (b410) {
                    case 0:
                        Set set = (Set) j7Var.F.invoke();
                        List<c84.m> list = (List) j7Var.L.getValue();
                        ArrayList arrayList2 = new ArrayList();
                        for (c84.m mVar : list) {
                            e81.b7 b7VarBT = d54.ss.B4(mVar.B, set) ? null : d72.nv.BT(j7Var.C, mVar);
                            if (b7VarBT != null) {
                                arrayList2.add(b7VarBT);
                            }
                        }
                        return arrayList2;
                    case 1:
                        j40.d dVar2 = j7Var.F;
                        e81.jk jkVar2 = j7Var.C;
                        Set set2 = (Set) dVar2.invoke();
                        j5 j5VarF = j7Var.F();
                        if (!p70.q.H(j5VarF, j0.CH) && !(j5VarF instanceof j1) && !p70.q.H(j5VarF, hx.CH)) {
                            if (!(j5VarF instanceof j2) && !(j5VarF instanceof j3) && !(j5VarF instanceof j4) && !p70.q.H(j5VarF, hz.CH)) {
                                o80.k.X();
                                return null;
                            }
                            Set set3 = (Set) j7Var.M.getValue();
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : set3) {
                                String str = ((k32.bp) obj).B;
                                if (!d54.ss.B4(str, set2) && !((e81.f7) jkVar2).C2(str)) {
                                    List list2 = (List) j7Var.L.getValue();
                                    if (list2 == null || !list2.isEmpty()) {
                                        Iterator it = list2.iterator();
                                        do {
                                            if (it.hasNext()) {
                                            }
                                        } while (!p70.q.H(((c84.m) it.next()).B, str));
                                    }
                                    arrayList3.add(obj);
                                }
                                break;
                            }
                            arrayList = new ArrayList();
                            int size = arrayList3.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayList3.get(i);
                                i++;
                                e81.b7 b7VarJ = ((e81.f7) jkVar2).J(((k32.bp) obj2).B);
                                if (b7VarJ != null) {
                                    arrayList.add(b7VarJ);
                                }
                            }
                        }
                        return p52.b2.DD(p52.b2.CZ(arrayList, (List) j7Var.P.getValue()), new fs((byte) 1));
                    case 2:
                        if (!((Boolean) j7Var.K.invoke()).booleanValue()) {
                            return arrayList;
                        }
                        CharSequence charSequence = j7Var.W.G().CH;
                        Set set4 = j8.B;
                        String lowerCase = charSequence.toString().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        p53.d dVarP = p52.v.P();
                        int length = lowerCase.length();
                        int i24 = 0;
                        int i39 = 0;
                        if (length >= 0) {
                            while (true) {
                                if (i24 >= lowerCase.length() || (('\t' <= (cCharAt = lowerCase.charAt(i24)) && cCharAt < 14) || cCharAt == 133 || m90.l2.B0(cCharAt) == p79.b.SPACE_SEPARATOR || m90.l2.B0(cCharAt) == p79.b.LINE_SEPARATOR || m90.l2.B0(cCharAt) == p79.b.PARAGRAPH_SEPARATOR)) {
                                    if (i24 > i39) {
                                        dVarP.add(lowerCase.substring(i39, i24));
                                    }
                                    i39 = i24 + 1;
                                }
                                if (i24 != length) {
                                    i24++;
                                }
                            }
                        }
                        p53.d dVarJ = p52.v.J(dVarP);
                        ArrayList arrayList4 = new ArrayList();
                        ListIterator listIterator = dVarJ.listIterator(0);
                        while (true) {
                            p53.c cVar = (p53.c) listIterator;
                            if (!cVar.hasNext()) {
                                return p52.b2.DJ(arrayList4, 4);
                            }
                            Object next = cVar.next();
                            String str2 = (String) next;
                            int iF = 0;
                            while (iF < str2.length()) {
                                int iJ = k33.b1.J(str2, iF);
                                iF += k33.b1.F(iJ);
                                if (k33.b1.B1(iJ)) {
                                    arrayList4.add(next);
                                }
                                break;
                            }
                        }
                        break;
                    default:
                        List list3 = (List) j7Var.X.getValue();
                        boolean zIsEmpty = list3.isEmpty();
                        List listD = j7Var.D();
                        if (!zIsEmpty) {
                            ArrayList arrayList5 = new ArrayList();
                            Iterator it2 = listD.iterator();
                            while (true) {
                                listD = arrayList5;
                                if (it2.hasNext()) {
                                    Object next2 = it2.next();
                                    String str3 = ((e81.b7) next2).CF.F;
                                    Set set5 = j8.B;
                                    String lowerCase2 = str3.toLowerCase(Locale.ROOT);
                                    lowerCase2.getClass();
                                    if (!list3.isEmpty()) {
                                        Iterator it3 = list3.iterator();
                                        do {
                                            if (it3.hasNext()) {
                                            }
                                        } while (p79.x.CF(lowerCase2, (String) it3.next(), false));
                                    }
                                    arrayList5.add(next2);
                                }
                            }
                        }
                        return listD;
                }
            }
        });
        this.R = i3.b.J();
        this.S = p90.b9.C();
        this.T = i3.b.J();
        this.V = h9.j.BH(j0.CH);
        final byte b56 = 3;
        this.W = new g3.w((String) null, 3);
        final byte b78 = 2;
        this.X = new h9.b3(bsVar, new p69.b(this) { // from class: j83.hw
            public final /* synthetic */ j7 CG;

            {
                this.CG = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, p52.b9] */
            /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Collection] */
            /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
            @Override // p69.b
            public final Object invoke() {
                char cCharAt;
                byte b410 = b78;
                ?? arrayList = p52.b9.CF;
                j7 j7Var = this.CG;
                switch (b410) {
                    case 0:
                        Set set = (Set) j7Var.F.invoke();
                        List<c84.m> list = (List) j7Var.L.getValue();
                        ArrayList arrayList2 = new ArrayList();
                        for (c84.m mVar : list) {
                            e81.b7 b7VarBT = d54.ss.B4(mVar.B, set) ? null : d72.nv.BT(j7Var.C, mVar);
                            if (b7VarBT != null) {
                                arrayList2.add(b7VarBT);
                            }
                        }
                        return arrayList2;
                    case 1:
                        j40.d dVar2 = j7Var.F;
                        e81.jk jkVar2 = j7Var.C;
                        Set set2 = (Set) dVar2.invoke();
                        j5 j5VarF = j7Var.F();
                        if (!p70.q.H(j5VarF, j0.CH) && !(j5VarF instanceof j1) && !p70.q.H(j5VarF, hx.CH)) {
                            if (!(j5VarF instanceof j2) && !(j5VarF instanceof j3) && !(j5VarF instanceof j4) && !p70.q.H(j5VarF, hz.CH)) {
                                o80.k.X();
                                return null;
                            }
                            Set set3 = (Set) j7Var.M.getValue();
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : set3) {
                                String str = ((k32.bp) obj).B;
                                if (!d54.ss.B4(str, set2) && !((e81.f7) jkVar2).C2(str)) {
                                    List list2 = (List) j7Var.L.getValue();
                                    if (list2 == null || !list2.isEmpty()) {
                                        Iterator it = list2.iterator();
                                        do {
                                            if (it.hasNext()) {
                                            }
                                        } while (!p70.q.H(((c84.m) it.next()).B, str));
                                    }
                                    arrayList3.add(obj);
                                }
                                break;
                            }
                            arrayList = new ArrayList();
                            int size = arrayList3.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayList3.get(i);
                                i++;
                                e81.b7 b7VarJ = ((e81.f7) jkVar2).J(((k32.bp) obj2).B);
                                if (b7VarJ != null) {
                                    arrayList.add(b7VarJ);
                                }
                            }
                        }
                        return p52.b2.DD(p52.b2.CZ(arrayList, (List) j7Var.P.getValue()), new fs((byte) 1));
                    case 2:
                        if (!((Boolean) j7Var.K.invoke()).booleanValue()) {
                            return arrayList;
                        }
                        CharSequence charSequence = j7Var.W.G().CH;
                        Set set4 = j8.B;
                        String lowerCase = charSequence.toString().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        p53.d dVarP = p52.v.P();
                        int length = lowerCase.length();
                        int i24 = 0;
                        int i39 = 0;
                        if (length >= 0) {
                            while (true) {
                                if (i24 >= lowerCase.length() || (('\t' <= (cCharAt = lowerCase.charAt(i24)) && cCharAt < 14) || cCharAt == 133 || m90.l2.B0(cCharAt) == p79.b.SPACE_SEPARATOR || m90.l2.B0(cCharAt) == p79.b.LINE_SEPARATOR || m90.l2.B0(cCharAt) == p79.b.PARAGRAPH_SEPARATOR)) {
                                    if (i24 > i39) {
                                        dVarP.add(lowerCase.substring(i39, i24));
                                    }
                                    i39 = i24 + 1;
                                }
                                if (i24 != length) {
                                    i24++;
                                }
                            }
                        }
                        p53.d dVarJ = p52.v.J(dVarP);
                        ArrayList arrayList4 = new ArrayList();
                        ListIterator listIterator = dVarJ.listIterator(0);
                        while (true) {
                            p53.c cVar = (p53.c) listIterator;
                            if (!cVar.hasNext()) {
                                return p52.b2.DJ(arrayList4, 4);
                            }
                            Object next = cVar.next();
                            String str2 = (String) next;
                            int iF = 0;
                            while (iF < str2.length()) {
                                int iJ = k33.b1.J(str2, iF);
                                iF += k33.b1.F(iJ);
                                if (k33.b1.B1(iJ)) {
                                    arrayList4.add(next);
                                }
                                break;
                            }
                        }
                        break;
                    default:
                        List list3 = (List) j7Var.X.getValue();
                        boolean zIsEmpty = list3.isEmpty();
                        List listD = j7Var.D();
                        if (!zIsEmpty) {
                            ArrayList arrayList5 = new ArrayList();
                            Iterator it2 = listD.iterator();
                            while (true) {
                                listD = arrayList5;
                                if (it2.hasNext()) {
                                    Object next2 = it2.next();
                                    String str3 = ((e81.b7) next2).CF.F;
                                    Set set5 = j8.B;
                                    String lowerCase2 = str3.toLowerCase(Locale.ROOT);
                                    lowerCase2.getClass();
                                    if (!list3.isEmpty()) {
                                        Iterator it3 = list3.iterator();
                                        do {
                                            if (it3.hasNext()) {
                                            }
                                        } while (p79.x.CF(lowerCase2, (String) it3.next(), false));
                                    }
                                    arrayList5.add(next2);
                                }
                            }
                        }
                        return listD;
                }
            }
        });
        this.Z = new h9.b3(bsVar, new p69.b(this) { // from class: j83.hw
            public final /* synthetic */ j7 CG;

            {
                this.CG = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, p52.b9] */
            /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Collection] */
            /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
            @Override // p69.b
            public final Object invoke() {
                char cCharAt;
                byte b410 = b56;
                ?? arrayList = p52.b9.CF;
                j7 j7Var = this.CG;
                switch (b410) {
                    case 0:
                        Set set = (Set) j7Var.F.invoke();
                        List<c84.m> list = (List) j7Var.L.getValue();
                        ArrayList arrayList2 = new ArrayList();
                        for (c84.m mVar : list) {
                            e81.b7 b7VarBT = d54.ss.B4(mVar.B, set) ? null : d72.nv.BT(j7Var.C, mVar);
                            if (b7VarBT != null) {
                                arrayList2.add(b7VarBT);
                            }
                        }
                        return arrayList2;
                    case 1:
                        j40.d dVar2 = j7Var.F;
                        e81.jk jkVar2 = j7Var.C;
                        Set set2 = (Set) dVar2.invoke();
                        j5 j5VarF = j7Var.F();
                        if (!p70.q.H(j5VarF, j0.CH) && !(j5VarF instanceof j1) && !p70.q.H(j5VarF, hx.CH)) {
                            if (!(j5VarF instanceof j2) && !(j5VarF instanceof j3) && !(j5VarF instanceof j4) && !p70.q.H(j5VarF, hz.CH)) {
                                o80.k.X();
                                return null;
                            }
                            Set set3 = (Set) j7Var.M.getValue();
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj : set3) {
                                String str = ((k32.bp) obj).B;
                                if (!d54.ss.B4(str, set2) && !((e81.f7) jkVar2).C2(str)) {
                                    List list2 = (List) j7Var.L.getValue();
                                    if (list2 == null || !list2.isEmpty()) {
                                        Iterator it = list2.iterator();
                                        do {
                                            if (it.hasNext()) {
                                            }
                                        } while (!p70.q.H(((c84.m) it.next()).B, str));
                                    }
                                    arrayList3.add(obj);
                                }
                                break;
                            }
                            arrayList = new ArrayList();
                            int size = arrayList3.size();
                            int i = 0;
                            while (i < size) {
                                Object obj2 = arrayList3.get(i);
                                i++;
                                e81.b7 b7VarJ = ((e81.f7) jkVar2).J(((k32.bp) obj2).B);
                                if (b7VarJ != null) {
                                    arrayList.add(b7VarJ);
                                }
                            }
                        }
                        return p52.b2.DD(p52.b2.CZ(arrayList, (List) j7Var.P.getValue()), new fs((byte) 1));
                    case 2:
                        if (!((Boolean) j7Var.K.invoke()).booleanValue()) {
                            return arrayList;
                        }
                        CharSequence charSequence = j7Var.W.G().CH;
                        Set set4 = j8.B;
                        String lowerCase = charSequence.toString().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                        p53.d dVarP = p52.v.P();
                        int length = lowerCase.length();
                        int i24 = 0;
                        int i39 = 0;
                        if (length >= 0) {
                            while (true) {
                                if (i24 >= lowerCase.length() || (('\t' <= (cCharAt = lowerCase.charAt(i24)) && cCharAt < 14) || cCharAt == 133 || m90.l2.B0(cCharAt) == p79.b.SPACE_SEPARATOR || m90.l2.B0(cCharAt) == p79.b.LINE_SEPARATOR || m90.l2.B0(cCharAt) == p79.b.PARAGRAPH_SEPARATOR)) {
                                    if (i24 > i39) {
                                        dVarP.add(lowerCase.substring(i39, i24));
                                    }
                                    i39 = i24 + 1;
                                }
                                if (i24 != length) {
                                    i24++;
                                }
                            }
                        }
                        p53.d dVarJ = p52.v.J(dVarP);
                        ArrayList arrayList4 = new ArrayList();
                        ListIterator listIterator = dVarJ.listIterator(0);
                        while (true) {
                            p53.c cVar = (p53.c) listIterator;
                            if (!cVar.hasNext()) {
                                return p52.b2.DJ(arrayList4, 4);
                            }
                            Object next = cVar.next();
                            String str2 = (String) next;
                            int iF = 0;
                            while (iF < str2.length()) {
                                int iJ = k33.b1.J(str2, iF);
                                iF += k33.b1.F(iJ);
                                if (k33.b1.B1(iJ)) {
                                    arrayList4.add(next);
                                }
                                break;
                            }
                        }
                        break;
                    default:
                        List list3 = (List) j7Var.X.getValue();
                        boolean zIsEmpty = list3.isEmpty();
                        List listD = j7Var.D();
                        if (!zIsEmpty) {
                            ArrayList arrayList5 = new ArrayList();
                            Iterator it2 = listD.iterator();
                            while (true) {
                                listD = arrayList5;
                                if (it2.hasNext()) {
                                    Object next2 = it2.next();
                                    String str3 = ((e81.b7) next2).CF.F;
                                    Set set5 = j8.B;
                                    String lowerCase2 = str3.toLowerCase(Locale.ROOT);
                                    lowerCase2.getClass();
                                    if (!list3.isEmpty()) {
                                        Iterator it3 = list3.iterator();
                                        do {
                                            if (it3.hasNext()) {
                                            }
                                        } while (p79.x.CF(lowerCase2, (String) it3.next(), false));
                                    }
                                    arrayList5.add(next2);
                                }
                            }
                        }
                        return listD;
                }
            }
        });
        Boolean bool = Boolean.FALSE;
        this.B0 = h9.j.BH(bool);
        this.B1 = new h9.cf(5);
        this.B2 = h9.j.BH(bool);
        this.B3 = h9.j.BH(bool);
        this.B7 = h9.j.BH(bool);
        C(false);
    }

    public static boolean H(j81.lc lcVar) {
        if (lcVar instanceof j81.lb) {
            j81.lb lbVar = (j81.lb) lcVar;
            if (lbVar.CH && lbVar.CG == null) {
                return true;
            }
        } else if (lcVar instanceof j81.l9) {
            j81.l9 l9Var = (j81.l9) lcVar;
            if (l9Var.CG && l9Var.CF == null) {
                return true;
            }
        } else if (!(lcVar instanceof j81.l8) && !p70.q.H(lcVar, j81.l7.CH)) {
            o80.k.X();
            return false;
        }
        return false;
    }

    public final void B() {
        this.B5++;
        p90.cx cxVar = this.B4;
        if (cxVar != null) {
            cxVar.J(null);
        }
        this.L.setValue(p52.b9.CF);
        this.N.clear();
        M(hx.CH);
        this.B3.setValue(Boolean.FALSE);
        g3.l.D(this.W);
        this.S.C5(p51.b2.B);
    }

    public final void C(boolean z) {
        p90.cx cxVar = this.B4;
        if (cxVar != null) {
            cxVar.J(null);
        }
        int i = this.B5 + 1;
        this.B5 = i;
        j5 j5VarF = F();
        j3 j3Var = j5VarF instanceof j3 ? (j3) j5VarF : null;
        if (j3Var != null) {
            M(new j2(j3Var.B));
        }
        boolean zIsEmpty = D().isEmpty();
        h9.cj cjVar = this.B3;
        if (zIsEmpty) {
            this.L.setValue(p52.b9.CF);
            M(j0.CH);
            cjVar.setValue(Boolean.FALSE);
        } else {
            cjVar.setValue(Boolean.TRUE);
        }
        this.B4 = p90.b9.BF(this.J, null, 0, new d50.dj((Object) this, i, z, (byte) 4), 3);
    }

    public final List D() {
        return (List) this.Q.getValue();
    }

    public final j5 F() {
        return (j5) this.V.getValue();
    }

    public final boolean G() {
        return ((Boolean) this.B3.getValue()).booleanValue();
    }

    public final void J(String str) {
        int i = this.B5;
        M(new j3(str));
        this.B4 = p90.b9.BF(this.J, null, 0, new d37.h7((Object) this, (Object) str, i, (byte) 23), 3);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0305  */
    /* JADX WARN: Code duplicated, block: B:130:0x031e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0089  */
    /* JADX WARN: Code duplicated, block: B:16:0x009f  */
    /* JADX WARN: Code duplicated, block: B:20:0x00ad A[LOOP:4: B:18:0x00a7->B:20:0x00ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x00d7  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0109, code lost:
    
        if (r3 != r17) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0109 -> B:26:0x010b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K(java.lang.String r36, int r37, boolean r38, j83.j6 r39) {
        /*
            Method dump skipped, instruction units count: 829
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j83.j7.K(java.lang.String, int, boolean, j83.j6):java.lang.Object");
    }

    public final j1 L(d27.z zVar, boolean z) {
        if (D().isEmpty()) {
            this.L.setValue(p52.b9.CF);
            return new j1(zVar);
        }
        if (!z) {
            return null;
        }
        this.B7.setValue(Boolean.TRUE);
        this.G.invoke(zVar);
        return null;
    }

    public final void M(j5 j5Var) {
        this.V.setValue(j5Var);
    }

    public final void N() {
        j5 j5VarF = F();
        j2 j2Var = j5VarF instanceof j2 ? (j2) j5VarF : null;
        if (j2Var == null || !((Boolean) this.B0.getValue()).booleanValue() || G()) {
            return;
        }
        h9.cf cfVar = this.B1;
        if (cfVar.N() != 0) {
            cfVar.P(cfVar.N() - 1);
            J(j2Var.B);
        }
    }
}
