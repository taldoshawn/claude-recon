package k67;

import d72.nv;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k56.h6;

/* JADX INFO: loaded from: classes6.dex */
public final class bb implements e6.z {
    public final /* synthetic */ e6.b B = nv.Q();
    public final HashMap C = new HashMap();
    public int D = 1;
    public e6.s F;

    public final void B(o98.d dVar, float f) {
        e6.s sVar = this.F;
        if (sVar == null) {
            return;
        }
        e6.n nVar = (e6.n) (this.D > 0 ? p52.b2.CF(sVar.M()) : p52.b2.C3(sVar.M()));
        if (nVar == null) {
            return;
        }
        int iJ = (sVar.J() - sVar.T()) / 2;
        int iS = sVar.S() + (this.D > 0 ? (nVar.getOffset() + nVar.C()) - sVar.J() : sVar.T() - nVar.getOffset());
        int index = nVar.getIndex();
        int i = this.D;
        while (true) {
            index += i;
            if (index < 0 || index >= sVar.C()) {
                return;
            }
            if (iS >= iJ && index != nVar.getIndex() + this.D) {
                return;
            }
            Integer numValueOf = Integer.valueOf(index);
            HashMap map = this.C;
            b9 b9Var = (b9) map.get(numValueOf);
            if (b9Var == null) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    ((Number) entry.getKey()).intValue();
                    b9 b9Var2 = (b9) entry.getValue();
                    if (b9Var2.C == null) {
                        b9Var2.B.cancel();
                        it.remove();
                    }
                }
                b9Var = new b9(dVar.BK(index, new h6((Object) this, (Object) dVar, (byte) 21)));
                map.put(Integer.valueOf(index), b9Var);
            }
            if (iS < f) {
                b9Var.B.B();
            }
            Integer num = b9Var.C;
            if (num == null) {
                return;
            }
            iS += num.intValue() + sVar.S();
            i = this.D;
        }
    }

    public final void C(e6.s sVar) {
        e6.s sVar2;
        List listM = sVar.M();
        if (listM.isEmpty() || (sVar2 = this.F) == null || sVar.C() != sVar2.C()) {
            listM = null;
        }
        this.F = sVar;
        HashMap map = this.C;
        if (listM == null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                ((Number) entry.getKey()).intValue();
                ((b9) entry.getValue()).B.cancel();
                it.remove();
            }
            return;
        }
        int index = ((e6.n) p52.b2.C1(listM)).getIndex();
        int index2 = ((e6.n) p52.b2.CC(listM)).getIndex();
        Set setKeySet = map.keySet();
        setKeySet.getClass();
        Set set = setKeySet;
        int i = 0;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                if (((Integer) it2.next()).intValue() < index && (i = i + 1) < 0) {
                    p52.v.B2();
                    throw null;
                }
            }
        }
        int i24 = index - i;
        Set setKeySet2 = map.keySet();
        setKeySet2.getClass();
        Set set2 = setKeySet2;
        int i39 = 0;
        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
            Iterator it3 = set2.iterator();
            while (it3.hasNext()) {
                if (((Integer) it3.next()).intValue() > index2 && (i39 = i39 + 1) < 0) {
                    p52.v.B2();
                    throw null;
                }
            }
        }
        int i100 = i39 + index2;
        Iterator it4 = map.entrySet().iterator();
        while (it4.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it4.next();
            int iIntValue = ((Number) entry2.getKey()).intValue();
            b9 b9Var = (b9) entry2.getValue();
            if (i24 > iIntValue || iIntValue > i100 || (index <= iIntValue && iIntValue <= index2)) {
                b9Var.B.cancel();
                it4.remove();
            }
        }
    }

    @Override // e6.z
    public final void D(e8.c0 c0Var, int i) {
        this.B.D(c0Var, i);
    }

    @Override // e6.z
    public final void F(o98.d dVar, e6.s sVar) {
        C(sVar);
    }

    @Override // e6.z
    public final void G(o98.d dVar, float f, e6.s sVar) {
        this.D = f < 0.0f ? 1 : -1;
        C(sVar);
        B(dVar, Math.abs(f));
    }

    @Override // e6.z
    public final e8.cl K() {
        return null;
    }
}
