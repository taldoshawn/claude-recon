package j10;

import d54.ss;
import j18.b61;
import j18.bk5;
import j18.bk6;
import j18.c61;
import j18.cc5;
import j18.cc6;
import j18.cc7;
import j18.cc9;
import j18.cd0;
import j18.cd5;
import j18.ch5;
import j18.ch6;
import j18.ch7;
import j18.ch8;
import j18.cz7;
import j18.x8;
import j18.x9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class h7 {
    public static final q14.b9 B = q14.p.D("hearth_human");
    public static final Set C = p52.t.D9(new String[]{"mention", "thread-activity", "project-activity"});

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.List] */
    public static final h24.ch B(cc9 cc9Var, String str) {
        cd0 cd0Var;
        ch6 ch6Var;
        String str2;
        q14.n nVar;
        List list;
        List list2;
        if (p70.q.H(cc9Var.BW, B) && (((cd0Var = cc9Var.P) == null || p70.q.H(cd0Var.B, "human")) && !cc9Var.BS)) {
            q14.n nVar2 = cc9Var.BV;
            q14.w wVar = ch7.B;
            if (nVar2 == null || (nVar2 instanceof q14.b1)) {
                ch6Var = null;
            } else {
                q14.w wVar2 = ch7.B;
                c61 c61Var = c61.F;
                wVar2.getClass();
                ch6Var = (ch6) q15.b1.B0(wVar2, nVar2, c61Var, null);
            }
            if (ch6Var != null && p52.b2.BQ(C, ch6Var.B)) {
                Iterator it = ch6Var.C.iterator();
                Object obj = null;
                boolean z = false;
                while (true) {
                    if (!it.hasNext()) {
                        if (!z) {
                            break;
                        }
                        break;
                    }
                    Object next = it.next();
                    ch8 ch8Var = (ch8) next;
                    if (ch8Var.B && p70.q.H(ch8Var.C, "human") && ch8Var.H == null) {
                        obj = next;
                        if (!z) {
                            z = true;
                        }
                    }
                    obj = null;
                    break;
                }
                ch8 ch8Var2 = (ch8) obj;
                if (ch8Var2 != null && (str2 = ch8Var2.D) != null && ((nVar = ch8Var2.J) == null || (nVar instanceof q14.b1) || (str != null && f89.t.BR(str2, str)))) {
                    String str3 = ch8Var2.F;
                    b61 b61Var = new b61(str3 != null ? k33.t.V(k33.t.Z(k33.t.B3(str3))) : null, str2);
                    List<ch5> list3 = ch8Var2.K;
                    List list4 = p52.b9.CF;
                    if (list3 == null) {
                        list3 = list4;
                    }
                    ArrayList arrayList = new ArrayList(p52.b3.B5(list3, 10));
                    for (ch5 ch5Var : list3) {
                        List listC0 = p52.t.C0(new String[]{ch5Var.B, ch5Var.C});
                        ?? arrayList2 = new ArrayList();
                        ArrayList arrayList3 = (ArrayList) listC0;
                        int size = arrayList3.size();
                        int i = 0;
                        while (i < size) {
                            Object obj2 = arrayList3.get(i);
                            i++;
                            String strV = k33.t.V(k33.t.Z(k33.t.B3((String) obj2)));
                            if (strV != null) {
                                arrayList2.add(strV);
                            }
                        }
                        if (arrayList2.isEmpty()) {
                            arrayList2 = p52.v.S("file");
                        }
                        arrayList.add(arrayList2);
                    }
                    cc6 cc6Var = cc9Var.H;
                    cd5 cd5Var = cc6Var instanceof cd5 ? (cd5) cc6Var : null;
                    List list5 = cd5Var != null ? cd5Var.C : null;
                    if (list5 != null) {
                        list4 = list5;
                    }
                    p52.x xVarF1 = p52.b2.F1(list4);
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it2 = xVarF1.iterator();
                    while (true) {
                        p52.bg bgVar = (p52.bg) it2;
                        if (!bgVar.CH.hasNext()) {
                            break;
                        }
                        p52.bf bfVar = (p52.bf) bgVar.next();
                        int i24 = bfVar.B;
                        cc7 cc7Var = (cc7) bfVar.C;
                        cc5 cc5Var = cc7Var instanceof cc5 ? (cc5) cc7Var : null;
                        x8 x8Var = null;
                        if (cc5Var != null) {
                            if (cc5Var.C.D.length() <= 0) {
                                cc5Var = null;
                            }
                            if (cc5Var != null) {
                                x9 x9Var = cc5Var.C;
                                x8Var = new x8(x9Var.D, x9Var.C, ss.L(i24, cc9Var.C, "/"));
                            }
                        }
                        if (x8Var != null) {
                            arrayList4.add(x8Var);
                        }
                    }
                    String str4 = ch8Var2.G;
                    bk5 bk5Var = null;
                    if (str4 != null) {
                        if (p79.x.D1(str4)) {
                            str4 = null;
                        }
                        if (str4 != null) {
                            bk5Var = new bk5(str4);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        arrayList = null;
                    }
                    ArrayList arrayListCZ = p52.b2.CZ(p52.t.C0(new cz7[]{bk5Var, arrayList != null ? new bk6(p52.b2.C9(arrayList, " ", null, null, h5.CF, 30), p52.b2.C9(arrayList, " ", null, null, h6.CF, 30)) : null}), arrayList4);
                    if (!arrayListCZ.isEmpty() || (((list = cc9Var.B1) != null && !list.isEmpty()) || ((list2 = cc9Var.B2) != null && !list2.isEmpty()))) {
                        return new h24.ch(arrayListCZ, b61Var);
                    }
                }
            }
        }
        return null;
    }
}
