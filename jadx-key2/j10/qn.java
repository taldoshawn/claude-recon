package j10;

import d54.bl2;
import j18.bp0;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class qn {
    public static final Set G = p52.t.D9(new String[]{"modified", "added", "deleted", "renamed", "copied"});
    public b10.l D;
    public final o88.f B = new o88.f((byte) 3);
    public b10.l C = new b10.l((byte) 12);
    public final h39.b0 F = new h39.b0((byte) 15);

    public static boolean B(String str, ql qlVar, List list, List list2) {
        String strBD;
        if (!list2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (p70.q.H(((bp0) obj).C, str)) {
                    arrayList.add(obj);
                }
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                linkedHashSet.add(((bp0) obj2).B);
            }
            if (linkedHashSet.isEmpty()) {
                return false;
            }
            if (list.size() > 1 && (strBD = i93.h.BD(qlVar.B, list)) != null) {
                return linkedHashSet.contains(strBD);
            }
        }
        return true;
    }

    public final b10.l C() {
        b10.l lVar = this.D;
        return lVar == null ? this.C : lVar;
    }

    public final void D(bl2 bl2Var) {
        synchronized (this.B) {
            this.D = new b10.l((byte) 12);
        }
        try {
            bl2Var.invoke();
            synchronized (this.B) {
                b10.l lVar = this.D;
                if (lVar != null) {
                    this.C = lVar;
                }
            }
            synchronized (this.B) {
                this.D = null;
            }
        } catch (Throwable th) {
            synchronized (this.B) {
                this.D = null;
                throw th;
            }
        }
    }
}
