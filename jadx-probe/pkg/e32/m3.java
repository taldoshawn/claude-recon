package e32;

import d98.bg8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes.dex */
public final class m3 {
    public final bg8 B;
    public p90.cx D;
    public final o88.f C = new o88.f(3);
    public final j4.b1 F = new j4.b1();
    public final HashMap G = new HashMap();
    public final HashMap H = new HashMap();
    public final j4.b1 J = new j4.b1();
    public final j4.b1 K = new j4.b1();
    public final HashMap L = new HashMap();
    public final HashMap M = new HashMap();
    public final HashMap N = new HashMap();
    public final HashSet P = new HashSet();

    public m3(bg8 bg8Var) {
        this.B = bg8Var;
    }

    public final m1 B(String str, k26.s sVar, int i) {
        m1 m1Var;
        synchronized (this.C) {
            try {
                lz lzVar = new lz(str, sVar);
                HashMap map = this.H;
                Object lxVar = map.get(lzVar);
                if (lxVar == null) {
                    lxVar = new lx((c9) this.B.invoke());
                    map.put(lzVar, lxVar);
                }
                lx lxVar2 = (lx) lxVar;
                lxVar2.C++;
                if (i == 2) {
                    j4.b1 b1Var = this.K;
                    Integer num = (Integer) b1Var.get(lzVar);
                    b1Var.put(lzVar, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                    lxVar2.H = true;
                    e38.cm cmVar = (e38.cm) lxVar2.B.B;
                    cmVar.BC = true;
                    p90.b9.BF(cmVar.L, null, 0, new d48.ck(cmVar, (byte) 8), 3);
                }
                m1 m1Var2 = d2.fn.X(i) == 0 ? (m1) this.N.remove(lzVar) : null;
                if (m1Var2 != null && lxVar2.C == 2 && lxVar2.F == 1) {
                    lxVar2.F = 0;
                }
                if (m1Var2 != null) {
                    m1Var2.F();
                }
                if (i == 1) {
                    lxVar2.F++;
                    lxVar2.D++;
                }
                m1Var = new m1(this, str, sVar, i, lxVar2, m1Var2 != null);
            } catch (Throwable th) {
                throw th;
            }
        }
        return m1Var;
    }

    public final void C(lz lzVar, int i) {
        List listDT;
        boolean z;
        Object value;
        p90.c7 c7Var;
        Collection collectionValues;
        c9 c9Var;
        p58.f fVar = null;
        if (i == 2) {
            Integer num = (Integer) this.K.get(lzVar);
            int iIntValue = (num != null ? num.intValue() : 0) - 1;
            j4.b1 b1Var = this.K;
            if (iIntValue <= 0) {
                b1Var.remove(lzVar);
            } else {
                b1Var.put(lzVar, Integer.valueOf(iIntValue));
            }
            lx lxVar = (lx) this.H.get(lzVar);
            if (lxVar != null && (c9Var = lxVar.B) != null) {
                boolean z8 = iIntValue > 0;
                e38.cm cmVar = (e38.cm) c9Var.B;
                cmVar.BC = z8;
                if (z8) {
                    p90.b9.BF(cmVar.L, null, 0, new d48.ck(cmVar, (byte) 8), 3);
                }
            }
        }
        lx lxVar2 = (lx) this.H.get(lzVar);
        if (lxVar2 != null) {
            if (i == 1) {
                lxVar2.D--;
            }
            int i24 = lxVar2.C - 1;
            lxVar2.C = i24;
            if (i24 <= 0) {
                this.H.remove(lzVar);
                this.F.remove(lzVar);
                this.G.remove(lzVar);
                c9 c9Var2 = lxVar2.B;
                synchronized (c9Var2.B0) {
                    try {
                        HashMap map = c9Var2.Z;
                        listDT = null;
                        if (map != null && (collectionValues = map.values()) != null) {
                            listDT = p52.b2.DT(collectionValues);
                        }
                        if (listDT == null) {
                            listDT = p52.b9.CF;
                        }
                        c9Var2.Z = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ArrayList arrayListBF = ((e38.cm) c9Var2.B).BF();
                if (arrayListBF.isEmpty()) {
                    z = false;
                    break;
                }
                int size = arrayListBF.size();
                int i39 = 0;
                while (true) {
                    if (i39 >= size) {
                        z = false;
                        break;
                    }
                    Object obj = arrayListBF.get(i39);
                    i39++;
                    e38.bq bqVar = (e38.bq) obj;
                    if (bqVar instanceof e38.bj) {
                        e38.bj bjVar = (e38.bj) bqVar;
                        if (bjVar.Q6()) {
                            z = true;
                            if (bjVar.BN() == null) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    }
                }
                e38.cm cmVar2 = (e38.cm) c9Var2.B;
                Collection collectionValues2 = cmVar2.BK.values();
                collectionValues2.getClass();
                List<p90.c7> listDT2 = p52.b2.DT(collectionValues2);
                cmVar2.BK.clear();
                for (p90.c7 c7Var2 : listDT2) {
                    c7Var2.getClass();
                    c7Var2.J(null);
                }
                j4.b4 b4Var = cmVar2.B8;
                j4.x xVar = cmVar2.BF;
                ArrayList arrayList = new ArrayList();
                ListIterator listIterator = xVar.listIterator();
                while (true) {
                    j4.b6 b6Var = (j4.b6) listIterator;
                    if (!b6Var.hasNext()) {
                        break;
                    }
                    Object next = b6Var.next();
                    if (cmVar2.D7((e38.bq) next)) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
                int size2 = arrayList.size();
                int i100 = 0;
                while (i100 < size2) {
                    Object obj2 = arrayList.get(i100);
                    i100++;
                    arrayList2.add(((e38.bq) obj2).B17());
                }
                b4Var.retainAll(p52.b2.DZ(arrayList2));
                cmVar2.B9 = true;
                ListIterator listIterator2 = cmVar2.BF.listIterator();
                while (true) {
                    j4.b6 b6Var2 = (j4.b6) listIterator2;
                    if (!b6Var2.hasNext()) {
                        break;
                    }
                    e38.bq bqVar2 = (e38.bq) b6Var2.next();
                    if (bqVar2 instanceof e38.bj) {
                        e38.bj bjVar2 = (e38.bj) bqVar2;
                        byte b = 29;
                        if (bjVar2.Q6()) {
                            e38.dn dnVar = cmVar2.N;
                            e33.b2 b2Var = new e33.b2(b);
                            e38.dm dmVar = (e38.dm) dnVar.D.get(bjVar2);
                            if (dmVar != null) {
                                String strC = dmVar.C();
                                if (strC == null) {
                                    strC = (String) b2Var.invoke(dmVar);
                                }
                                dmVar.M(strC);
                            }
                            p58.k kVar = (p90.z) cmVar2.BJ.get(bqVar2.B17());
                            if (kVar != null) {
                                ((p90.cm) kVar).J(null);
                            }
                            p90.c7 c7Var3 = (p90.c7) cmVar2.BH.remove(bqVar2.B17());
                            if (c7Var3 != null) {
                                c7Var3.J(null);
                            }
                        } else if (!cmVar2.M.BJ(bqVar2.B17().D())) {
                            if (bjVar2.T3()) {
                                if (cmVar2.B2 == null || cmVar2.C1.containsKey(bqVar2.B17())) {
                                    e38.dn dnVar2 = cmVar2.N;
                                    e33.b2 b2Var2 = new e33.b2(b);
                                    e38.dm dmVar2 = (e38.dm) dnVar2.D.get(bjVar2);
                                    if (dmVar2 != null) {
                                        String strC2 = dmVar2.C();
                                        if (strC2 == null) {
                                            strC2 = (String) b2Var2.invoke(dmVar2);
                                        }
                                        dmVar2.M(strC2);
                                    }
                                    p90.c7 c7Var4 = (p90.c7) cmVar2.BH.remove(bqVar2.B17());
                                    if (c7Var4 != null) {
                                        bjVar2.SH(new e38.bm((k42.t) null, 3));
                                        e38.dn dnVar3 = cmVar2.N;
                                        e38.dm dmVar3 = (e38.dm) dnVar3.D.get(bjVar2);
                                        if (dmVar3 != null && !dmVar3.K()) {
                                            dnVar3.D(bjVar2);
                                        }
                                        c7Var4.J(null);
                                    }
                                }
                            } else if (d75.j.BH(bjVar2) && (c7Var = (p90.c7) cmVar2.BH.remove(bqVar2.B17())) != null) {
                                c7Var.J(null);
                            }
                        }
                        cmVar2.BN(bjVar2, !(bjVar2.BN() instanceof e38.bl));
                    }
                }
                p93.d1 d1Var = cmVar2.BL;
                do {
                    value = d1Var.getValue();
                } while (!d37.b5.B4((Number) value, 1, d1Var, value));
                p90.b9.BF(c9Var2.J, null, 0, new c72.c9((Object) c9Var2, (Object) listDT, fVar, (byte) 19), 3);
                if (z) {
                    j78.cf.CK(c9Var2.N, R.string._0_resource_name_obfuscated_res_0x7f140b97, null, k64.k.CG, null, false, 26);
                }
            }
        }
    }

    public final qz D(String str, k26.s sVar) {
        qz qzVar;
        synchronized (this.C) {
            try {
                if (this.P.contains(new k32.bp(str))) {
                    qzVar = new qz();
                } else {
                    HashMap map = this.M;
                    lz lzVar = new lz(str, sVar);
                    Object qzVar2 = map.get(lzVar);
                    if (qzVar2 == null) {
                        qzVar2 = new qz();
                        map.put(lzVar, qzVar2);
                    }
                    qzVar = (qz) qzVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qzVar;
    }
}
