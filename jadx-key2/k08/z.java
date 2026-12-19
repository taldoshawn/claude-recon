package k08;

import d08.c6;
import d2.fn;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import k32.cz;

/* JADX INFO: loaded from: classes2.dex */
public final class z {
    public final List B;
    public final int C;
    public final p51.h D;
    public final p51.h F;

    public z(int i, List list) {
        this.B = list;
        this.C = i;
        final byte b = 0;
        this.D = p51.j.C(2, new p69.b(this) { // from class: k08.x
            public final /* synthetic */ z CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                byte b44 = b;
                z zVar = this.CG;
                switch (b44) {
                    case 0:
                        List list2 = zVar.B;
                        int iB7 = p52.bl.B7(p52.b3.B5(list2, 10));
                        if (iB7 < 16) {
                            iB7 = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
                        for (Object obj : list2) {
                            linkedHashMap.put(new cz(((c6) obj).B), obj);
                        }
                        return linkedHashMap;
                    default:
                        List list3 = zVar.B;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list3) {
                            if (!d08.bx.B8((c6) obj2)) {
                                arrayList.add(obj2);
                            }
                        }
                        return arrayList;
                }
            }
        });
        final byte b44 = 1;
        this.F = p51.j.C(2, new p69.b(this) { // from class: k08.x
            public final /* synthetic */ z CG;

            {
                this.CG = this;
            }

            @Override // p69.b
            public final Object invoke() {
                byte b410 = b44;
                z zVar = this.CG;
                switch (b410) {
                    case 0:
                        List list2 = zVar.B;
                        int iB7 = p52.bl.B7(p52.b3.B5(list2, 10));
                        if (iB7 < 16) {
                            iB7 = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
                        for (Object obj : list2) {
                            linkedHashMap.put(new cz(((c6) obj).B), obj);
                        }
                        return linkedHashMap;
                    default:
                        List list3 = zVar.B;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list3) {
                            if (!d08.bx.B8((c6) obj2)) {
                                arrayList.add(obj2);
                            }
                        }
                        return arrayList;
                }
            }
        });
    }

    public static z B(z zVar, List list, int i, int i24) {
        if ((i24 & 1) != 0) {
            list = zVar.B;
        }
        if ((i24 & 2) != 0) {
            i = zVar.C;
        }
        zVar.getClass();
        return new z(i, list);
    }

    public final boolean C() {
        int i = this.C;
        return i == 3 || i == 4;
    }

    public final boolean D() {
        int i = this.C;
        return i == 2 || i == 4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return p70.q.H(this.B, zVar.B) && this.C == zVar.C;
    }

    public final int hashCode() {
        return (this.B.hashCode() * 31) + fn.X(this.C);
    }
}
