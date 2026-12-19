package j82;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.WindowManager;
import d09.hj;
import j78.mj;
import j78.mk;
import j82.fw;
import j83.kt;
import j83.nq;
import j83.rr;
import j83.tj;
import j83.wp;
import j83.wr;
import j83.ws;
import j83.x1;
import j83.x2;
import j84.zf;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import k09.jt;
import k09.jv;
import k84.hg;
import okhttp3.OkHttpClient;
import q20.bd;
import q20.bf;
import q20.bg;
import q20.bq;
import q20.br;
import q20.bx;

/* JADX INFO: loaded from: classes6.dex */
public final class fw implements d3.dj {
    public Object CF;
    public Object CG;
    public Object CH;

    public fw(byte b) {
        switch (b) {
            case 7:
                this.CF = new LinkedHashMap();
                break;
            case 10:
                this.CF = new LinkedHashMap();
                this.CG = new LinkedHashMap();
                this.CH = new LinkedHashMap();
                break;
            case 14:
                k38.p pVar = k38.p.CF;
                k38.q qVar = k38.q.CF;
                this.CF = pVar;
                this.CG = qVar;
                k38.b8 b8Var = k38.j.B;
                this.CH = null;
                break;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                this.CH = new ArrayList();
                break;
            default:
                p52.bb bbVar = p52.bb.CF;
                this.CF = bbVar;
                this.CH = h9.j.BH(bbVar);
                break;
        }
    }

    public float B(long j, d3.w wVar, d3.w wVar2, d3.w wVar3) {
        return ((Number) ((d3.db) this.CH).C().invoke(((d3.dj) this.CG).Z(j, wVar, wVar2, wVar3))).floatValue();
    }

    public void B0(ArrayList arrayList) {
        kt ktVar;
        Map map = (Map) this.CF;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            nq nqVar = (nq) obj;
            j83.c6 c6VarC2 = j77.cc.C2(nqVar.D);
            String str = nqVar.B;
            p51.k kVar = null;
            if (str != null) {
                boolean z = true;
                if (!j77.cc.C8(c6VarC2) && (!p70.q.H(c6VarC2, j83.c5.CH) || (ktVar = (kt) ((Map) this.CF).get(str)) == null || !ktVar.C)) {
                    z = false;
                }
                kVar = new p51.k(str, new kt(c6VarC2, z));
            }
            if (kVar != null) {
                arrayList2.add(kVar);
            }
        }
        this.CF = p52.bk.BK(map, arrayList2);
    }

    public ArrayList B1(Set set) {
        int iOrdinal;
        ArrayList arrayListB6 = B6();
        ArrayList arrayList = new ArrayList();
        int size = arrayListB6.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB6.get(i);
            i++;
            rr rrVar = (rr) obj;
            if (set.contains(rrVar.B) && !((Boolean) ((p69.g) this.CG).invoke(rrVar.B)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        Map map = (Map) this.CF;
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        int size2 = arrayList.size();
        int i24 = 0;
        while (i24 < size2) {
            Object obj2 = arrayList.get(i24);
            i24++;
            arrayList2.add(((rr) obj2).B);
        }
        this.CF = p52.bk.BD(map, arrayList2);
        ArrayList arrayList3 = new ArrayList(p52.b3.B5(arrayList, 10));
        int size3 = arrayList.size();
        int i39 = 0;
        while (i39 < size3) {
            Object obj3 = arrayList.get(i39);
            i39++;
            rr rrVar2 = (rr) obj3;
            String str = rrVar2.C;
            mj mjVar = rrVar2.D;
            arrayList3.add(new mk(str, (mjVar == null || !((iOrdinal = mjVar.ordinal()) == 1 || iOrdinal == 2)) ? mj.CJ : rrVar2.D, null, rrVar2.B));
        }
        return arrayList3;
    }

    public j6.w B2(int i) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.CH;
        j83.b3 b3Var = new j83.b3(i);
        Object objT = linkedHashMap.get(b3Var);
        if (objT == null) {
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.CF;
            j83.b3 b3Var2 = new j83.b3(i);
            Object b2Var = linkedHashMap2.get(b3Var2);
            if (b2Var == null) {
                b2Var = new k1.b2();
                linkedHashMap2.put(b3Var2, b2Var);
            }
            objT = m1.x.T(k1.d.H(j6.s.CF, (k1.b2) b2Var), new j77.f((Object) this, i, (byte) 11));
            linkedHashMap.put(b3Var, objT);
        }
        return (j6.w) objT;
    }

    public void B3(Object obj) {
        b97.k kVar = (b97.k) obj;
        g59.b2 b2Var = new g59.b2("ui_thread_ms", kVar.getTotalTimeInUiThreadMillis());
        g59.b2 b2Var2 = new g59.b2("max_task_ms", kVar.getMaxTimePerTaskInUiThreadMillis());
        List listB = kVar.B();
        g59.b2 b2Var3 = new g59.b2("blocking_locations", listB != null ? Integer.valueOf(listB.size()) : null);
        k84.f4 f4Var = (k84.f4) this.CF;
        g59.b2[] b2VarArr = {b2Var, b2Var2, b2Var3, f4Var != null ? g04.b.BC("trigger", f4Var.CF) : null};
        g59.b1 b1Var = g59.b1.B;
        g59.b1.C("startUpWebView done", (g59.b2[]) Arrays.copyOf(b2VarArr, 4), "Log");
        hg.G((AtomicBoolean) this.CG, (p90.s) this.CH, true);
    }

    public void B4(Configuration configuration, Resources resources, Activity activity, k84.k kVar) {
        Configuration configuration2 = new Configuration(configuration);
        configuration2.setLocales(resources.getConfiguration().getLocales());
        this.CF = configuration2;
        this.CG = activity != null ? new WeakReference(activity) : null;
        this.CH = kVar;
    }

    public void B5(List list, b24.b0 b0Var, Long l) {
        if (R(list) || (b0Var != null && b0Var == ((b24.b0) this.CH))) {
            this.CG = l == null ? x1.CH : new x2(l.longValue());
        }
    }

    public ArrayList B6() {
        Collection<ws> collectionValues = ((Map) this.CF).values();
        ArrayList arrayList = new ArrayList();
        for (ws wsVar : collectionValues) {
            wr wrVar = wsVar instanceof wr ? (wr) wsVar : null;
            rr rrVar = wrVar != null ? wrVar.B : null;
            if (rrVar != null) {
                arrayList.add(rrVar);
            }
        }
        return arrayList;
    }

    public boolean B7(int i, int i24, int i39, int i100) {
        b08.b4 b4Var;
        int i101;
        if (!p70.q.H(((j83.cc) this.CG).CG.B3(), tj.CH) || (b4Var = (b08.b4) this.CH) == null || 1 > i100 || i100 >= b4Var.G || i39 < (i101 = b4Var.F)) {
            return false;
        }
        return (i39 > i101 || (i == b4Var.C && i24 == b4Var.D)) && p70.q.H(((j83.cc) this.CF).CG.B2(), (Map) b4Var.H);
    }

    public void B8(mk mkVar) {
        String str = mkVar.F;
        if (str != null) {
            Object obj = ((Map) this.CF).get(str);
            wp wpVar = obj instanceof wp ? (wp) obj : null;
            if ((wpVar != null ? wpVar.B : null) == mkVar) {
                this.CF = p52.bk.BF((Map) this.CF, str);
            }
        }
    }

    @Override // d3.dj, d3.df
    public boolean C() {
        return ((d3.dj) this.CF).C();
    }

    public Object D(p58.f fVar) {
        j15.k kVar = (j15.k) this.CG;
        j15.g gVar = (j15.g) this.CH;
        j15.k.B.getClass();
        j15.f fVar2 = (j15.f) kVar;
        return gVar.B39() ? p90.b9.BX(fVar2.F.C(), new e37.b4(fVar2, gVar, j15.j.C, null), fVar) : Boolean.FALSE;
    }

    public OkHttpClient F(OkHttpClient okHttpClient) {
        q20.bn bnVarC = okHttpClient.C();
        bnVarC.D.add(0, new q20.bh() { // from class: k78.k
            @Override // q20.bh
            public final bx intercept(bg bgVar) {
                q27.j jVar = (q27.j) bgVar;
                br brVar = jVar.G;
                bq bqVarB = brVar.B();
                bf bfVarC = brVar.B;
                String str = bfVarC.F;
                fw fwVar = this.B;
                if (p70.q.H(str, ((bf) fwVar.CG).F)) {
                    bd bdVarJ = bfVarC.J();
                    bdVarJ.G(((bf) fwVar.CF).F);
                    bfVarC = bdVarJ.C();
                }
                bqVarB.B = bfVarC;
                return jVar.C(new br(bqVarB));
            }
        });
        return new OkHttpClient(bnVarC);
    }

    @Override // d3.df
    public long G(d3.w wVar, d3.w wVar2, d3.w wVar3) {
        d3.db dbVar = (d3.db) this.CH;
        float fFloatValue = ((Number) dbVar.C().invoke(wVar)).floatValue();
        float fFloatValue2 = ((Number) dbVar.C().invoke(wVar2)).floatValue();
        long jG = ((d3.dj) this.CG).G(wVar, wVar2, wVar3);
        for (long j = 0; j < jG; j += 1000000) {
            float fB = B(j, wVar, wVar2, wVar3);
            if (fFloatValue <= fFloatValue2) {
                if (fB >= fFloatValue2) {
                    return j;
                }
            } else {
                if (fB <= fFloatValue2) {
                    return j;
                }
            }
        }
        return jG;
    }

    public String H(d09.ct ctVar) {
        d09.ck ckVar;
        String str = (String) ((Map) ((h9.cj) this.CG).getValue()).get(ctVar.B);
        if (str == null) {
            return null;
        }
        List<d09.ch> list = ctVar.F;
        if (list != null && list.isEmpty()) {
            return null;
        }
        for (d09.ch chVar : list) {
            d09.c9 c9Var = chVar instanceof d09.c9 ? (d09.c9) chVar : null;
            d09.bz bzVarB38 = null;
            if (c9Var != null && (ckVar = c9Var.G) != null) {
                bzVarB38 = ckVar.B38(str);
            }
            if (bzVarB38 != null) {
                return str;
            }
        }
        return null;
    }

    public void J(String str) {
        h9.cj cjVar = (h9.cj) this.CH;
        Map map = (Map) cjVar.getValue();
        Object obj = this.CF;
        p51.k kVar = (p51.k) ((Map) cjVar.getValue()).get(str);
        cjVar.setValue(p52.bk.BL(map, new p51.k(str, new p51.k(obj, Integer.valueOf((kVar != null ? ((Number) kVar.CG).intValue() : 0) + 1)))));
    }

    public String K(f56.bb bbVar) {
        Map map = (Map) this.CF;
        if (map == null) {
            return null;
        }
        if (!((Boolean) ((j62.s) this.CH).invoke()).booleanValue()) {
            map = null;
        }
        if (map != null) {
            return (String) map.get(bbVar);
        }
        return null;
    }

    public String L(fv fvVar, h9.m mVar) {
        Map map = (Map) this.CF;
        if (map == null || !((Boolean) ((j62.s) this.CH).invoke()).booleanValue()) {
            map = null;
        }
        return zf.C9(map, fvVar.CF, fvVar.CG, mVar, 0);
    }

    @Override // d3.df
    public d3.w M(long j, d3.w wVar, d3.w wVar2, d3.w wVar3) {
        return ((d3.dj) this.CF).M(j, wVar, wVar2, wVar3);
    }

    public j78.c9 N() {
        j78.c9 c9Var = (j78.c9) this.CG;
        if (c9Var == null || !((Boolean) ((j62.s) this.CH).invoke()).booleanValue()) {
            return null;
        }
        return c9Var;
    }

    public boolean P() {
        if (((b24.b0) this.CH) != null) {
            return false;
        }
        Collection collectionValues = ((LinkedHashMap) this.CF).values();
        collectionValues.getClass();
        Collection collection = collectionValues;
        if (collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((Long) it.next()) == null) {
                return false;
            }
        }
        return true;
    }

    public Map Q() {
        return (Map) ((h9.cj) this.CH).getValue();
    }

    public boolean R(List list) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.CF;
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (linkedHashMap.containsKey(str) && linkedHashMap.get(str) == null) {
                return true;
            }
        }
        return false;
    }

    public boolean S(Configuration configuration, Resources resources, Activity activity) {
        Activity activity2;
        Configuration configuration2 = (Configuration) this.CF;
        if (configuration2 == null) {
            return false;
        }
        Configuration configuration3 = new Configuration(configuration);
        configuration3.setLocales(resources.getConfiguration().getLocales());
        if ((configuration2.diff(configuration3) & (((k84.k) this.CH) != null ? 1073741828 : 1073742340)) != 0) {
            return true;
        }
        WeakReference weakReference = (WeakReference) this.CG;
        if (weakReference == null || (activity2 = (Activity) weakReference.get()) == null || activity2 == activity) {
            return false;
        }
        return (Build.VERSION.SDK_INT >= 30 ? m7.b.C(activity2) : ((WindowManager) activity2.getSystemService("window")).getDefaultDisplay()).getDisplayId() != 0;
    }

    @Override // d3.df
    public d3.w V(d3.w wVar, d3.w wVar2, d3.w wVar3) {
        return ((d3.dj) this.CF).V(wVar, wVar2, wVar3);
    }

    public void X(hj hjVar) {
        this.CG = hjVar;
    }

    @Override // d3.df
    public d3.w Z(long j, d3.w wVar, d3.w wVar2, d3.w wVar3) {
        d3.db dbVar = (d3.db) this.CH;
        float fFloatValue = ((Number) dbVar.C().invoke(wVar)).floatValue();
        float fFloatValue2 = ((Number) dbVar.C().invoke(wVar2)).floatValue();
        float fB = B(j, wVar, wVar2, wVar3);
        return (d3.w) dbVar.B().invoke(Float.valueOf(fFloatValue <= fFloatValue2 ? Math.min(fB, fFloatValue2) : Math.max(fB, fFloatValue2)));
    }

    public fw(String str, jt jtVar, jv jvVar, int i) {
        jtVar = (i & 2) != 0 ? null : jtVar;
        jvVar = (i & 4) != 0 ? null : jvVar;
        this.CF = str;
        this.CG = jtVar;
        this.CH = jvVar;
    }

    public /* synthetic */ fw(Object obj, Object obj2, Object obj3) {
        this.CF = obj;
        this.CG = obj2;
        this.CH = obj3;
    }

    public /* synthetic */ fw(Object obj, p69.b bVar) {
        this.CF = obj;
        this.CG = bVar;
    }
}
