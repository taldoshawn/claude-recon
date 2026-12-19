package e50;

import d54.m2;
import e00.fs;
import e81.cl;
import e81.f7;
import e81.jk;
import h9.cj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import k32.f5;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final class bh extends g51.l implements p69.j {
    public Object CF;
    public int CG;
    public byte CH;
    public /* synthetic */ Object CJ;
    public final /* synthetic */ bl CK;
    public final /* synthetic */ m2 CL;
    public final /* synthetic */ p69.g CM;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(bl blVar, m2 m2Var, p69.g gVar, p58.f fVar) {
        super(2, fVar);
        this.CK = blVar;
        this.CL = m2Var;
        this.CM = gVar;
    }

    @Override // p60.b
    public final p58.f create(Object obj, p58.f fVar) {
        bh bhVar = new bh(this.CK, this.CL, this.CM, fVar);
        bhVar.CJ = obj;
        return bhVar;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        int i;
        Set set = (Set) this.CJ;
        p51.j.F(obj);
        byte b = this.CH;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Object obj2 : set) {
                if (obj2 instanceof k26.f) {
                    linkedHashSet.add(obj2);
                }
            }
            ArrayList arrayList = new ArrayList(p52.b3.B5(linkedHashSet, 10));
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(((k26.f) it.next()).B);
            }
            k26.bk bkVar = (k26.bk) p52.b2.D9(p52.b2.BS(arrayList));
            i = R.plurals._0_resource_name_obfuscated_res_0x7f1200d2;
            if (bkVar != null) {
                int iOrdinal = bkVar.ordinal();
                i = R.plurals._0_resource_name_obfuscated_res_0x7f1200d3;
                if (iOrdinal != 1) {
                    i = R.plurals._0_resource_name_obfuscated_res_0x7f1200d8;
                }
            }
            jk jkVar = this.CK.M;
            fs fsVar = new fs(this.CL, i, (byte) 19);
            this.CJ = null;
            this.CG = i;
            this.CH = (byte) 1;
            f7 f7Var = (f7) jkVar;
            f7Var.getClass();
            cj cjVar = f7Var.CP;
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator it2 = linkedHashSet.iterator();
            while (it2.hasNext()) {
                linkedHashSet2.add(new f5(((k26.f) it2.next()).C));
            }
            cjVar.setValue(p52.bs.B8((Set) cjVar.getValue(), linkedHashSet2));
            obj = p90.b9.M(f7Var.X, null, 0, new cl(f7Var, linkedHashSet2, fsVar, linkedHashSet, null), 3).V(this);
            if (obj != bVar) {
            }
        }
        if (b != 1) {
            return this.CF;
        }
        i = this.CG;
        ((Number) obj).intValue();
        this.CJ = null;
        this.CF = obj;
        this.CG = i;
        this.CH = (byte) 2;
        return this.CM.invoke(this) == bVar ? bVar : obj;
    }
}
