package com.anthropic.claude.madewidget.scriptapi;

import h77.bp;
import h91.cn;
import h91.dm;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p51.j;
import p51.k;
import p51.p;
import p52.b2;
import p52.b3;
import p52.b7;
import p52.b9;
import p52.bh;
import p52.t;
import p52.v;
import p76.m;
import p76.n;
import q20.b4;
import z7.d;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements b4 {
    public static final List F = v.T(4, 5, 6, 7, 8, 12);
    public static final Set G = t.D9(new List[]{v.T(192, 0, 0, 170), v.T(192, 0, 0, 171)});
    public static final Set H = t.D9(new List[]{v.T(192, 0, 0), v.T(192, 88, 99)});
    public static final List J = v.T(0, 100, 255, 155, 0, 0, 0, 0, 0, 0, 0, 0);
    public final b4 C;
    public final p69.b D;

    public c(b4 b4Var) {
        cn cnVar = cn.CF;
        this.C = b4Var;
        this.D = cnVar;
    }

    public static ArrayList D(InetAddress inetAddress) {
        byte[] address = inetAddress.getAddress();
        address.getClass();
        ArrayList arrayList = new ArrayList(address.length);
        int length = address.length;
        for (int iF = 0; iF < length; iF = d.F(arrayList, address[iF] & 255, iF, 1)) {
        }
        return arrayList;
    }

    public static ArrayList F(List list, int i) {
        n nVarX = p76.v.X(i, 16);
        ArrayList arrayList = new ArrayList();
        Iterator it = nVarX.iterator();
        while (((m) it).CH) {
            Object next = ((bh) it).next();
            if (((Number) next).intValue() != 8) {
                arrayList.add(next);
            }
        }
        List listDJ = b2.DJ(arrayList, 4);
        ArrayList arrayList2 = new ArrayList(b3.B5(listDJ, 10));
        Iterator it2 = listDJ.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((Number) list.get(((Number) it2.next()).intValue())).intValue()));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q20.b4
    public final List B(String str) throws UnknownHostException {
        List listB;
        dm dmVar = dm.B;
        String strB = dm.B(str);
        b4 b4Var = this.C;
        if (strB == null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (str.equals(lowerCase)) {
                int i = 0;
                p pVarD = j.D(new bp(0, this, 0 == true ? 1 : 0, "", "4f39e111ecd8", 0, (byte) 17));
                try {
                    listB = b4Var.B(str);
                } catch (UnknownHostException unused) {
                    listB = b9.CF;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : listB) {
                    if (G((InetAddress) obj, pVarD)) {
                        arrayList.add(obj);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    Boolean boolValueOf = Boolean.valueOf(((InetAddress) obj2) instanceof Inet4Address);
                    Object arrayList2 = linkedHashMap.get(boolValueOf);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(boolValueOf, arrayList2);
                    }
                    ((List) arrayList2).add(obj2);
                }
                Collection collectionValues = linkedHashMap.values();
                ArrayList arrayList3 = new ArrayList();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    b7.BB(arrayList3, b2.DJ((List) it.next(), 2));
                }
                if (!arrayList3.isEmpty()) {
                    return arrayList3;
                }
                if (pVarD.getValue() == null) {
                    throw new UncheckedAddress();
                }
                throw new UnknownHostException();
            }
        }
        return b4Var.B(str);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:55:0x012a  */
    /* JADX WARN: Code duplicated, block: B:57:0x013a  */
    /* JADX WARN: Code duplicated, block: B:59:0x013d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0145  */
    /* JADX WARN: Code duplicated, block: B:64:0x0150  */
    /* JADX WARN: Code duplicated, block: B:67:0x0167 A[DONT_INVERT, PHI: r4
      0x0167: PHI (r4v5 java.util.List) = (r4v4 java.util.List), (r4v9 java.util.List) binds: [B:58:0x013b, B:66:0x0165] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x0169  */
    /* JADX WARN: Code duplicated, block: B:70:0x0183 A[LOOP:1: B:69:0x0181->B:70:0x0183, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:75:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:82:0x0165 A[EDGE_INSN: B:82:0x0165->B:66:0x0165 BREAK  A[LOOP:0: B:62:0x0149->B:83:?], SYNTHETIC] */
    public final boolean G(InetAddress inetAddress, p pVar) throws UnknownHostException {
        List list;
        ArrayList arrayListF;
        ArrayList arrayList;
        int size;
        int i;
        List list2;
        Iterator it;
        Object next;
        List list3;
        int iIntValue;
        int iIntValue2;
        if (!inetAddress.isAnyLocalAddress() && !inetAddress.isLoopbackAddress() && !inetAddress.isLinkLocalAddress() && !inetAddress.isSiteLocalAddress() && !inetAddress.isMulticastAddress()) {
            ArrayList arrayListD = D(inetAddress);
            Iterable<k> iterable = (Iterable) this.D.invoke();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                for (k kVar : iterable) {
                    InetAddress inetAddress2 = (InetAddress) kVar.CF;
                    int iIntValue3 = ((Number) kVar.CG).intValue();
                    ArrayList arrayListD2 = D(inetAddress2);
                    int iK = inetAddress2 instanceof Inet4Address ? p76.v.K(iIntValue3, 8, 32) : 48;
                    if (arrayListD2.size() == arrayListD.size()) {
                        Iterable iterableX = p76.v.X(0, iK);
                        if (!(iterableX instanceof Collection) || !((Collection) iterableX).isEmpty()) {
                            Iterator it2 = iterableX.iterator();
                            while (((m) it2).CH) {
                                int iNextInt = ((bh) it2).nextInt();
                                int i24 = iNextInt / 8;
                                if ((((((Number) arrayListD.get(i24)).intValue() ^ ((Number) arrayListD2.get(i24)).intValue()) >> (7 - (iNextInt % 8))) & 1) == 0) {
                                }
                            }
                        }
                    }
                }
                if (inetAddress instanceof Inet4Address) {
                    list = J;
                    if (!b2.DJ(arrayListD, list.size()).equals(list)) {
                        list = null;
                    }
                    if (list != null) {
                        list2 = (List) pVar.getValue();
                        if (list2 != null) {
                            it = list2.iterator();
                            do {
                                next = null;
                                if (it.hasNext()) {
                                    break;
                                }
                                next = it.next();
                                list3 = (List) next;
                            } while (!b2.DJ(arrayListD, list3.size()).equals(list3));
                            list = (List) next;
                            if (list != null) {
                                arrayListF = F(arrayListD, list.size());
                                arrayList = new ArrayList(b3.B5(arrayListF, 10));
                                size = arrayListF.size();
                                i = 0;
                                while (i < size) {
                                    Object obj = arrayListF.get(i);
                                    i++;
                                    arrayList.add(Byte.valueOf((byte) ((Number) obj).intValue()));
                                }
                                InetAddress byAddress = InetAddress.getByAddress(b2.DM(arrayList));
                                byAddress.getClass();
                                return G(byAddress, pVar);
                            }
                            if ((((Number) arrayListD.get(0)).intValue() & 224) != 32) {
                            }
                        }
                    } else {
                        if (list != null) {
                            arrayListF = F(arrayListD, list.size());
                            arrayList = new ArrayList(b3.B5(arrayListF, 10));
                            size = arrayListF.size();
                            i = 0;
                            while (i < size) {
                                Object obj2 = arrayListF.get(i);
                                i++;
                                arrayList.add(Byte.valueOf((byte) ((Number) obj2).intValue()));
                            }
                            InetAddress byAddress2 = InetAddress.getByAddress(b2.DM(arrayList));
                            byAddress2.getClass();
                            return G(byAddress2, pVar);
                        }
                        if ((((Number) arrayListD.get(0)).intValue() & 224) != 32 && !b2.DJ(arrayListD, 2).equals(v.T(32, 2)) && !b2.DJ(arrayListD, 4).equals(v.T(32, 1, 0, 0))) {
                            return true;
                        }
                    }
                } else if (((Number) arrayListD.get(0)).intValue() != 0 && ((Number) arrayListD.get(0)).intValue() < 240 && ((((Number) arrayListD.get(0)).intValue() != 100 || 64 > (iIntValue2 = ((Number) arrayListD.get(1)).intValue()) || iIntValue2 >= 128) && (((Number) arrayListD.get(0)).intValue() != 198 || 18 > (iIntValue = ((Number) arrayListD.get(1)).intValue()) || iIntValue >= 20))) {
                    if (!H.contains(b2.DJ(arrayListD, 3))) {
                        return true;
                    }
                }
            } else if (inetAddress instanceof Inet4Address) {
                list = J;
                if (!b2.DJ(arrayListD, list.size()).equals(list)) {
                    list = null;
                }
                if (list != null) {
                    list2 = (List) pVar.getValue();
                    if (list2 != null) {
                        it = list2.iterator();
                        do {
                            next = null;
                            if (it.hasNext()) {
                                break;
                                break;
                            }
                            next = it.next();
                            list3 = (List) next;
                        } while (!b2.DJ(arrayListD, list3.size()).equals(list3));
                        list = (List) next;
                        if (list != null) {
                            arrayListF = F(arrayListD, list.size());
                            arrayList = new ArrayList(b3.B5(arrayListF, 10));
                            size = arrayListF.size();
                            i = 0;
                            while (i < size) {
                                Object obj3 = arrayListF.get(i);
                                i++;
                                arrayList.add(Byte.valueOf((byte) ((Number) obj3).intValue()));
                            }
                            InetAddress byAddress3 = InetAddress.getByAddress(b2.DM(arrayList));
                            byAddress3.getClass();
                            return G(byAddress3, pVar);
                        }
                        if ((((Number) arrayListD.get(0)).intValue() & 224) != 32) {
                        }
                    }
                } else {
                    if (list != null) {
                        arrayListF = F(arrayListD, list.size());
                        arrayList = new ArrayList(b3.B5(arrayListF, 10));
                        size = arrayListF.size();
                        i = 0;
                        while (i < size) {
                            Object obj4 = arrayListF.get(i);
                            i++;
                            arrayList.add(Byte.valueOf((byte) ((Number) obj4).intValue()));
                        }
                        InetAddress byAddress4 = InetAddress.getByAddress(b2.DM(arrayList));
                        byAddress4.getClass();
                        return G(byAddress4, pVar);
                    }
                    if ((((Number) arrayListD.get(0)).intValue() & 224) != 32) {
                    }
                }
            } else if (((Number) arrayListD.get(0)).intValue() != 0) {
                if (!H.contains(b2.DJ(arrayListD, 3))) {
                    return true;
                }
            }
        }
        return false;
    }
}
