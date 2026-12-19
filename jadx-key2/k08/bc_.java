package k08;

import d08.c6;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import k32.cz;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bc_ implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ LinkedHashSet CG;

    public /* synthetic */ bc_(LinkedHashSet linkedHashSet, byte b) {
        this.CF = b;
        this.CG = linkedHashSet;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean zContains;
        byte b = this.CF;
        LinkedHashSet linkedHashSet = this.CG;
        switch (b) {
            case 0:
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : (List) obj) {
                    if (linkedHashSet.contains(new cz(((c6) obj2).B))) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            case 1:
                zContains = !linkedHashSet.contains(new l04.bf(((l04.bb) obj).B));
                break;
            default:
                zContains = linkedHashSet.contains(new l04.bf(((l04.bb) obj).B));
                break;
        }
        return Boolean.valueOf(zContains);
    }
}
