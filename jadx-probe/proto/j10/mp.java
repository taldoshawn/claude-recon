package j10;

import j18.cb1;
import j18.cc3;
import j18.cc6;
import j18.cc7;
import j18.cc9;
import j18.cf2;
import j18.cf4;
import j18.cf9;
import j18.cg0;
import j18.d72;
import j18.dn3;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class mp {
    public static final Set H = p52.t.D9(new String[]{"message_start", "content_block_stop", "message_stop"});
    public String B;
    public boolean C;
    public final LinkedHashMap D = new LinkedHashMap();
    public final LinkedHashMap F = new LinkedHashMap();
    public boolean G = true;

    public static d72 D(cf4.c cVar) {
        String str = cVar != null ? cVar.B : null;
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -2114712026) {
            if (str.equals("text_delta")) {
                return d72.CF;
            }
            return null;
        }
        if (iHashCode == -573591447) {
            if (str.equals("thinking_delta")) {
                return d72.CG;
            }
            return null;
        }
        if (iHashCode == -538519242 && str.equals("input_json_delta")) {
            return d72.CH;
        }
        return null;
    }

    public static boolean G(cc9 cc9Var) {
        Boolean bool = cc9Var.K;
        Boolean bool2 = Boolean.TRUE;
        return p70.q.H(bool, bool2) || p70.q.H(cc9Var.L, bool2) || p70.q.H(cc9Var.M, bool2) || p70.q.H(cc9Var.N, bool2) || cc9Var.F != null;
    }

    public final boolean B(int i, String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(i);
        LinkedHashMap linkedHashMap = this.D;
        Object sb = linkedHashMap.get(numValueOf);
        if (sb == null) {
            sb = new StringBuilder();
            linkedHashMap.put(numValueOf, sb);
        }
        ((StringBuilder) sb).append(str);
        return true;
    }

    public final boolean C(boolean z) {
        boolean z8 = K() != null;
        this.D.clear();
        this.C = false;
        this.G = true;
        if (!z && !z8) {
            return z8;
        }
        this.B = null;
        return z8;
    }

    public final boolean F() {
        Collection collectionValues = this.D.values();
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            return false;
        }
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            if (((StringBuilder) it.next()).length() > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean H(Integer num, String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : -1);
        LinkedHashMap linkedHashMap = this.F;
        Object sb = linkedHashMap.get(numValueOf);
        if (sb == null) {
            sb = new StringBuilder();
            linkedHashMap.put(numValueOf, sb);
        }
        StringBuilder sb2 = (StringBuilder) sb;
        sb2.append(str);
        Set set = dx.B;
        return !p79.x.D1(dx.G(sb2.toString()));
    }

    public final boolean J(cc3 cc3Var) {
        if (cc3Var instanceof cf2) {
            return i94.bw.B3(cc3Var) && this.B == null;
        }
        if (!(cc3Var instanceof cc9)) {
            return false;
        }
        cc9 cc9Var = (cc9) cc3Var;
        if (G(cc9Var)) {
            return false;
        }
        cc6 cc6Var = cc9Var.H;
        cb1 cb1Var = cc6Var instanceof cb1 ? (cb1) cc6Var : null;
        if (cb1Var == null) {
            return false;
        }
        List<cc7> list = cb1Var.G;
        if (list != null && list.isEmpty()) {
            return false;
        }
        for (cc7 cc7Var : list) {
            if (cc7Var != null) {
                if (cc7Var instanceof cf9) {
                    Set set = dx.B;
                    if (dx.F(((cf9) cc7Var).C).length() > 0) {
                        String str = this.B;
                        return str != null ? true : true;
                    }
                } else if (cc7Var instanceof cg0) {
                    Set set2 = dx.B;
                    if (dx.F(((cg0) cc7Var).C).length() > 0) {
                        String str2 = this.B;
                        return str2 != null ? true : true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    public final dn3 K() {
        String str = this.B;
        if (str != null && F()) {
            List<Map.Entry> listDD = p52.b2.DD(this.D.entrySet(), new mn((byte) 0));
            ArrayList arrayList = new ArrayList(p52.b3.B5(listDD, 10));
            for (Map.Entry entry : listDD) {
                Set set = dx.B;
                arrayList.add(dx.G(((StringBuilder) entry.getValue()).toString()));
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty()) {
                return new dn3(arrayList2, str, this.C);
            }
        }
        return null;
    }
}
