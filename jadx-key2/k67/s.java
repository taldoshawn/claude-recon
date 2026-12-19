package k67;

import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Looper;
import android.view.View;
import com.anthropic.router.model.Destination;
import com.anthropic.router.model.Overlay;
import j10.j6;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import k56.gt;
import k56.gx;
import k88.kk;
import k88.ks;
import m90.l2;
import m90.l9;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ s(j6 j6Var, l95.b bVar, l96.b bVar2) {
        this.CF = (byte) 15;
        this.CG = bVar;
        this.CH = bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:104:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:106:0x020c  */
    /* JADX WARN: Code duplicated, block: B:127:0x025b  */
    /* JADX WARN: Code duplicated, block: B:130:0x026c  */
    /* JADX WARN: Code duplicated, block: B:132:0x027d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0289  */
    /* JADX WARN: Code duplicated, block: B:138:0x0294  */
    /* JADX WARN: Code duplicated, block: B:142:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:144:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:145:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:147:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:148:0x02be  */
    /* JADX WARN: Code duplicated, block: B:150:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:151:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:157:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:160:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:162:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:217:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:280:0x0618  */
    /* JADX WARN: Code duplicated, block: B:294:0x064a  */
    /* JADX WARN: Code duplicated, block: B:300:0x0655  */
    /* JADX WARN: Code duplicated, block: B:349:0x01a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:0x0280 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x02d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:0x02fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x017b  */
    /* JADX WARN: Code duplicated, block: B:78:0x018c  */
    /* JADX WARN: Code duplicated, block: B:80:0x019d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        boolean z8;
        boolean z10;
        p51.k kVar;
        Typeface typefaceK;
        n8.bd bdVar;
        p51.k kVar2;
        Object objInvoke;
        int size;
        int i;
        n8.b2 b2Var;
        int size2;
        n8.b2 b2Var2;
        n8.b2 b2Var3;
        int i24;
        int size3;
        int i39;
        Object obj2;
        n8.b2 b2VarC;
        int i100;
        Object obj3;
        int size4;
        int i101;
        Object obj4;
        int size5;
        int i102;
        Object obj5;
        byte b = 14;
        byte b44 = 18;
        boolean z11 = true;
        byte b56 = 20;
        switch (this.CF) {
            case 0:
                fn fnVar = (fn) this.CG;
                e4.cz czVar = (e4.cz) this.CH;
                ((Long) obj).getClass();
                fnVar.CF.setValue(czVar);
                return p51.b2.B;
            case 1:
                Activity activity = (Activity) this.CG;
                h9.c6 c6Var = (h9.c6) this.CH;
                p4.bq bqVar = activity instanceof p4.bq ? (p4.bq) activity : null;
                cn cnVar = new cn(activity, c6Var, (byte) 0);
                p4.br brVar = activity instanceof p4.br ? (p4.br) activity : null;
                cn cnVar2 = new cn(activity, c6Var, (byte) 1);
                if (bqVar != null) {
                    bqVar.addOnMultiWindowModeChangedListener(cnVar);
                }
                if (brVar != null) {
                    brVar.addOnPictureInPictureModeChangedListener(cnVar2);
                }
                c6Var.setValue(Boolean.valueOf(activity.isInMultiWindowMode()));
                return new e48.b9(bqVar, cnVar, brVar, cnVar2, (byte) 2);
            case 2:
                Context context = (Context) this.CG;
                ComponentName componentName = (ComponentName) this.CH;
                String str = (String) obj;
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
                if (appWidgetManager != null) {
                    appWidgetManager.updateAppWidgetProviderInfo(componentName, str);
                }
                return p51.b2.B;
            case 3:
                p69.b bVar = (p69.b) this.CG;
                kk kkVar = (kk) this.CH;
                t5.b bVar2 = (t5.b) obj;
                k92.b6 b6Var = (k92.b6) bVar.invoke();
                ks ksVar = kkVar.F;
                ks ksVar2 = kkVar.G;
                if (ksVar.B(bVar2)) {
                    Object objC = ksVar.C(bVar2);
                    k92.b6 b6Var2 = objC != null ? (k92.b6) kkVar.C.invoke(objC) : null;
                    if (b6Var2 == null || !b6Var2.equals(b6Var)) {
                        ksVar.D(bVar2);
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (ksVar2.B(bVar2)) {
                    k92.b6 b6Var3 = (k92.b6) ksVar2.C(bVar2);
                    z8 = true;
                    if (b6Var3 != null && b6Var3.equals(b6Var)) {
                        z8 = false;
                    }
                } else {
                    z8 = false;
                }
                if (z8) {
                    ksVar2.D(bVar2);
                }
                if (!z) {
                    z10 = z8;
                }
                return Boolean.valueOf(z10);
            case 4:
                l01.d dVar = (l01.d) this.CG;
                z9.x lifecycle = ((z9.b4) this.CH).getLifecycle();
                b00.n nVar = new b00.n(dVar, lifecycle, (byte) 3);
                dVar.B(lifecycle.C());
                lifecycle.B(nVar);
                return new k58.b9(new k59.bk(lifecycle, nVar, (byte) 28), (byte) 9);
            case 5:
                l54.g gVar = (l54.g) this.CG;
                l54.b bVar3 = (l54.b) this.CH;
                gVar.B5(bVar3);
                return new gx(gVar, bVar3, (byte) 4);
            case 6:
                return new gt((l01.bc_) this.CG, this.CH, b);
            case 7:
                h9.c6 c6Var2 = (h9.c6) this.CG;
                l56.f fVar = (l56.f) this.CH;
                c6Var2.setValue(Boolean.valueOf(fVar.F().compareTo(l56.d.CJ) >= 0));
                return new gx(fVar, k30.b.BC(fVar, new k59.f4(c6Var2, (byte) 17), null, null, new k59.f4(c6Var2, (byte) 18), null, 45), (byte) 5);
            case 8:
                List list = (List) this.CG;
                j3.h hVar = (j3.h) this.CH;
                list.add(hVar);
                return new gx(list, hVar, (byte) 6);
            case 9:
                l54.g gVar2 = (l54.g) this.CG;
                l02.db dbVar = (l02.db) this.CH;
                gVar2.B5(dbVar);
                return new gx(gVar2, dbVar, (byte) 8);
            case 10:
                l04.ct ctVar = (l04.ct) this.CG;
                ArrayList arrayList = (ArrayList) this.CH;
                q14.j jVar = (q14.j) obj;
                kotlinx.serialization.modules.b bVar4 = new kotlinx.serialization.modules.b();
                bVar4.B8(p70.b8.B(Destination.class), ctVar.D);
                bVar4.B8(p70.b8.B(Overlay.class), new q09.f(p70.b8.B(Overlay.class)));
                int size6 = arrayList.size();
                int i103 = 0;
                while (i103 < size6) {
                    Object obj6 = arrayList.get(i103);
                    i103++;
                    ((l04.cz) obj6).H.B1(bVar4);
                }
                jVar.Q = bVar4.B();
                jVar.D = true;
                jVar.C = false;
                jVar.S = 400;
                return p51.b2.B;
            case 11:
                Object obj7 = this.CG;
                p51.h hVar2 = (p51.h) this.CH;
                List list2 = (List) obj;
                if ((obj7 == null || !p70.q.H(p52.b2.D9(list2), obj7)) && (kVar = (p51.k) hVar2.getValue()) != null) {
                    return l58.m.B(list2, (q09.d) kVar.CF);
                }
                return null;
            case 12:
                l39.f fVar2 = (l39.f) this.CG;
                String str2 = (String) this.CH;
                p69.b bVar5 = (p69.b) obj;
                l55.b bVarB = fVar2.B();
                l55.c cVarC = bVarB.C(str2);
                if (cVarC != null) {
                    return cVarC;
                }
                l55.c cVar = (l55.c) bVar5.invoke();
                bVarB.D(str2, cVar);
                return cVar;
            case 13:
                return new m4.cx((m4.d7) this.CG, new k71.c((m4.bj) this.CH, b56));
            case 14:
                m4.f7 f7Var = (m4.f7) this.CG;
                i9.d dVar2 = (i9.d) this.CH;
                m4.ck ckVar = (m4.ck) obj;
                if (!f7Var.CH) {
                    z9.b4 b4VarF = ckVar.F();
                    View view = ckVar.B;
                    z9.x lifecycle2 = b4VarF.getLifecycle();
                    f7Var.CK = dVar2;
                    if (f7Var.CJ == null) {
                        if (p70.q.H(Looper.myLooper(), view.getHandler().getLooper())) {
                            f7Var.CJ = lifecycle2;
                            lifecycle2.B(f7Var);
                        } else {
                            view.post(new b6.f(f7Var, lifecycle2, b56));
                        }
                    } else if (lifecycle2.C().B(z9.w.CH)) {
                        f7Var.CG.B8(new i9.d(-1723985096, new f62.b8(f7Var, ckVar, dVar2, b), true));
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                l95.b bVar6 = (l95.b) this.CG;
                l96.b bVar7 = (l96.b) this.CH;
                UUID uuid = (UUID) obj;
                if (uuid == null) {
                    UUID uuidRandomUUID = UUID.randomUUID();
                    uuidRandomUUID.getClass();
                    bVar6.J(uuidRandomUUID, new l71.g(b44));
                    bVar7.R(uuidRandomUUID);
                } else {
                    bVar7.R(uuid);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p70.b7 b7Var = (p70.b7) this.CG;
                m67.q qVar = (m67.q) this.CH;
                l9 l9Var = (l9) b7Var.CF;
                if (l9Var != null) {
                    qVar.F = l9Var;
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                n8.q qVar2 = (n8.q) this.CG;
                n8.bb bbVar = (n8.bb) this.CH;
                p69.g gVar3 = (p69.g) obj;
                n8.t tVar = qVar2.F;
                g48.w wVar = qVar2.B;
                l51.c cVar2 = qVar2.H;
                n8.p pVar = bbVar.B;
                Object bc_Var = null;
                if (pVar instanceof n8.s) {
                    List list3 = ((n8.s) pVar).CL;
                    n8.b2 b2Var4 = bbVar.C;
                    int i104 = bbVar.D;
                    ArrayList arrayList2 = new ArrayList(list3.size());
                    int size7 = list3.size();
                    for (int i105 = 0; i105 < size7; i105++) {
                        Object obj8 = list3.get(i105);
                        n8.d dVar3 = (n8.d) obj8;
                        if (p70.q.H(dVar3.C(), b2Var4) && dVar3.B() == i104) {
                            arrayList2.add(obj8);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        ArrayList arrayList3 = new ArrayList(list3.size());
                        int size8 = list3.size();
                        for (int i106 = 0; i106 < size8; i106++) {
                            Object obj9 = list3.get(i106);
                            if (((n8.d) obj9).B() == i104) {
                                arrayList3.add(obj9);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            list3 = arrayList3;
                        }
                        int iCompareTo = b2Var4.compareTo(n8.b2.CG);
                        int i107 = b2Var4.CF;
                        if (iCompareTo < 0) {
                            int size9 = list3.size();
                            n8.b2 b2Var5 = null;
                            n8.b2 b2Var6 = null;
                            for (int i108 = 0; i108 < size9; i108++) {
                                n8.b2 b2VarC2 = ((n8.d) list3.get(i108)).C();
                                int i109 = b2VarC2.CF;
                                if (p70.q.J(i109, i107) < 0) {
                                    if (b2Var6 == null || p70.q.J(i109, b2Var6.CF) > 0) {
                                        b2Var6 = b2VarC2;
                                    }
                                } else if (p70.q.J(i109, i107) <= 0) {
                                    b2Var5 = b2VarC2;
                                    b2Var6 = b2VarC2;
                                    if (b2Var6 == null) {
                                        b2Var6 = b2Var5;
                                    }
                                    arrayList2 = new ArrayList(list3.size());
                                    size5 = list3.size();
                                    for (i102 = 0; i102 < size5; i102++) {
                                        obj5 = list3.get(i102);
                                        if (p70.q.H(((n8.d) obj5).C(), b2Var6)) {
                                            arrayList2.add(obj5);
                                        }
                                    }
                                } else if (b2Var5 == null || p70.q.J(i109, b2Var5.CF) < 0) {
                                    b2Var5 = b2VarC2;
                                }
                            }
                            if (b2Var6 == null) {
                                b2Var6 = b2Var5;
                            }
                            arrayList2 = new ArrayList(list3.size());
                            size5 = list3.size();
                            while (i102 < size5) {
                                obj5 = list3.get(i102);
                                if (p70.q.H(((n8.d) obj5).C(), b2Var6)) {
                                    arrayList2.add(obj5);
                                }
                            }
                        } else {
                            n8.b2 b2Var7 = n8.b2.CH;
                            if (b2Var4.compareTo(b2Var7) > 0) {
                                int size10 = list3.size();
                                n8.b2 b2Var8 = null;
                                n8.b2 b2Var9 = null;
                                for (int i110 = 0; i110 < size10; i110++) {
                                    n8.b2 b2VarC3 = ((n8.d) list3.get(i110)).C();
                                    int i111 = b2VarC3.CF;
                                    if (p70.q.J(i111, i107) < 0) {
                                        if (b2Var9 == null || p70.q.J(i111, b2Var9.CF) > 0) {
                                            b2Var9 = b2VarC3;
                                        }
                                    } else if (p70.q.J(i111, i107) <= 0) {
                                        b2Var8 = b2VarC3;
                                        b2Var9 = b2VarC3;
                                        if (b2Var8 != null) {
                                            b2Var9 = b2Var8;
                                        }
                                        arrayList2 = new ArrayList(list3.size());
                                        size4 = list3.size();
                                        for (i101 = 0; i101 < size4; i101++) {
                                            obj4 = list3.get(i101);
                                            if (p70.q.H(((n8.d) obj4).C(), b2Var9)) {
                                                arrayList2.add(obj4);
                                            }
                                        }
                                    } else if (b2Var8 == null || p70.q.J(i111, b2Var8.CF) < 0) {
                                        b2Var8 = b2VarC3;
                                    }
                                }
                                if (b2Var8 != null) {
                                    b2Var9 = b2Var8;
                                }
                                arrayList2 = new ArrayList(list3.size());
                                size4 = list3.size();
                                while (i101 < size4) {
                                    obj4 = list3.get(i101);
                                    if (p70.q.H(((n8.d) obj4).C(), b2Var9)) {
                                        arrayList2.add(obj4);
                                    }
                                }
                            } else {
                                int size11 = list3.size();
                                n8.b2 b2Var10 = null;
                                n8.b2 b2Var11 = null;
                                for (int i112 = 0; i112 < size11; i112++) {
                                    n8.b2 b2VarC4 = ((n8.d) list3.get(i112)).C();
                                    if (p70.q.J(b2VarC4.CF, b2Var7.CF) <= 0) {
                                        int i113 = b2VarC4.CF;
                                        if (p70.q.J(i113, i107) < 0) {
                                            if (b2Var11 == null || p70.q.J(i113, b2Var11.CF) > 0) {
                                                b2Var11 = b2VarC4;
                                            }
                                        } else if (p70.q.J(i113, i107) <= 0) {
                                            b2Var10 = b2VarC4;
                                            b2Var11 = b2VarC4;
                                            if (b2Var10 != null) {
                                                b2Var11 = b2Var10;
                                            }
                                            arrayList2 = new ArrayList(list3.size());
                                            size = list3.size();
                                            for (i = 0; i < size; i++) {
                                                obj3 = list3.get(i);
                                                if (p70.q.H(((n8.d) obj3).C(), b2Var11)) {
                                                    arrayList2.add(obj3);
                                                }
                                            }
                                            if (arrayList2.isEmpty()) {
                                                b2Var = n8.b2.CH;
                                                size2 = list3.size();
                                                b2Var2 = null;
                                                b2Var3 = null;
                                                for (i24 = 0; i24 < size2; i24++) {
                                                    b2VarC = ((n8.d) list3.get(i24)).C();
                                                    if (b2Var != null || p70.q.J(b2VarC.CF, b2Var.CF) >= 0) {
                                                        i100 = b2VarC.CF;
                                                        if (p70.q.J(i100, i107) < 0) {
                                                            if (b2Var3 != null || p70.q.J(i100, b2Var3.CF) > 0) {
                                                                b2Var3 = b2VarC;
                                                            }
                                                        } else if (p70.q.J(i100, i107) <= 0) {
                                                            b2Var2 = b2VarC;
                                                            b2Var3 = b2VarC;
                                                            if (b2Var2 != null) {
                                                                b2Var3 = b2Var2;
                                                            }
                                                            arrayList2 = new ArrayList(list3.size());
                                                            size3 = list3.size();
                                                            for (i39 = 0; i39 < size3; i39++) {
                                                                obj2 = list3.get(i39);
                                                                if (p70.q.H(((n8.d) obj2).C(), b2Var3)) {
                                                                    arrayList2.add(obj2);
                                                                }
                                                            }
                                                        } else if (b2Var2 != null || p70.q.J(i100, b2Var2.CF) < 0) {
                                                            b2Var2 = b2VarC;
                                                        }
                                                    }
                                                }
                                                if (b2Var2 != null) {
                                                    b2Var3 = b2Var2;
                                                }
                                                arrayList2 = new ArrayList(list3.size());
                                                size3 = list3.size();
                                                while (i39 < size3) {
                                                    obj2 = list3.get(i39);
                                                    if (p70.q.H(((n8.d) obj2).C(), b2Var3)) {
                                                        arrayList2.add(obj2);
                                                    }
                                                }
                                            }
                                        } else if (b2Var10 == null || p70.q.J(i113, b2Var10.CF) < 0) {
                                            b2Var10 = b2VarC4;
                                        }
                                    }
                                }
                                if (b2Var10 != null) {
                                    b2Var11 = b2Var10;
                                }
                                arrayList2 = new ArrayList(list3.size());
                                size = list3.size();
                                while (i < size) {
                                    obj3 = list3.get(i);
                                    if (p70.q.H(((n8.d) obj3).C(), b2Var11)) {
                                        arrayList2.add(obj3);
                                    }
                                }
                                if (arrayList2.isEmpty()) {
                                    b2Var = n8.b2.CH;
                                    size2 = list3.size();
                                    b2Var2 = null;
                                    b2Var3 = null;
                                    while (i24 < size2) {
                                        b2VarC = ((n8.d) list3.get(i24)).C();
                                        if (b2Var != null) {
                                            i100 = b2VarC.CF;
                                            if (p70.q.J(i100, i107) < 0) {
                                                if (b2Var3 != null) {
                                                    b2Var3 = b2VarC;
                                                } else {
                                                    b2Var3 = b2VarC;
                                                }
                                            } else if (p70.q.J(i100, i107) <= 0) {
                                                b2Var2 = b2VarC;
                                                b2Var3 = b2VarC;
                                                if (b2Var2 != null) {
                                                    b2Var3 = b2Var2;
                                                }
                                                arrayList2 = new ArrayList(list3.size());
                                                size3 = list3.size();
                                                while (i39 < size3) {
                                                    obj2 = list3.get(i39);
                                                    if (p70.q.H(((n8.d) obj2).C(), b2Var3)) {
                                                        arrayList2.add(obj2);
                                                    }
                                                }
                                            } else if (b2Var2 != null) {
                                                b2Var2 = b2VarC;
                                            } else {
                                                b2Var2 = b2VarC;
                                            }
                                        } else {
                                            i100 = b2VarC.CF;
                                            if (p70.q.J(i100, i107) < 0) {
                                                if (b2Var3 != null) {
                                                    b2Var3 = b2VarC;
                                                } else {
                                                    b2Var3 = b2VarC;
                                                }
                                            } else if (p70.q.J(i100, i107) <= 0) {
                                                b2Var2 = b2VarC;
                                                b2Var3 = b2VarC;
                                                if (b2Var2 != null) {
                                                    b2Var3 = b2Var2;
                                                }
                                                arrayList2 = new ArrayList(list3.size());
                                                size3 = list3.size();
                                                while (i39 < size3) {
                                                    obj2 = list3.get(i39);
                                                    if (p70.q.H(((n8.d) obj2).C(), b2Var3)) {
                                                        arrayList2.add(obj2);
                                                    }
                                                }
                                            } else if (b2Var2 != null) {
                                                b2Var2 = b2VarC;
                                            } else {
                                                b2Var2 = b2VarC;
                                            }
                                        }
                                    }
                                    if (b2Var2 != null) {
                                        b2Var3 = b2Var2;
                                    }
                                    arrayList2 = new ArrayList(list3.size());
                                    size3 = list3.size();
                                    while (i39 < size3) {
                                        obj2 = list3.get(i39);
                                        if (p70.q.H(((n8.d) obj2).C(), b2Var3)) {
                                            arrayList2.add(obj2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    j7.c cVar3 = tVar.B;
                    p58.f fVar3 = null;
                    if (arrayList2.size() > 0) {
                        n8.d dVar4 = (n8.d) arrayList2.get(0);
                        dVar4.getClass();
                        synchronized (((j6) cVar3.CJ)) {
                            try {
                                n8.l lVar = new n8.l(dVar4);
                                n8.k kVar3 = (n8.k) ((d0.b4) cVar3.CG).F(lVar);
                                if (kVar3 == null) {
                                    kVar3 = (n8.k) ((d0.bt) cVar3.CH).J(lVar);
                                }
                                if (kVar3 != null) {
                                    objInvoke = kVar3.B;
                                } else {
                                    try {
                                        objInvoke = null;
                                        if (dVar4 instanceof n8.d) {
                                            objInvoke = dVar4.B.B(wVar.B, dVar4);
                                        }
                                    } catch (Exception unused) {
                                        objInvoke = cVar2.invoke(bbVar);
                                    }
                                    cVar3.getClass();
                                    n8.l lVar2 = new n8.l(dVar4);
                                    synchronized (((j6) cVar3.CJ)) {
                                        try {
                                            if (objInvoke == null) {
                                                ((d0.bt) cVar3.CH).Q(lVar2, new n8.k(null));
                                            } else {
                                                ((d0.b4) cVar3.CG).G(lVar2, new n8.k(objInvoke));
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                            break;
                        }
                        if (objInvoke == null) {
                            objInvoke = cVar2.invoke(bbVar);
                        }
                        kVar2 = new p51.k(null, l2.BB(bbVar.F, objInvoke, dVar4, bbVar.C, bbVar.D));
                    } else {
                        kVar2 = new p51.k(null, cVar2.invoke(bbVar));
                    }
                    List list4 = (List) kVar2.CF;
                    Object obj10 = kVar2.CG;
                    z11 = true;
                    if (list4 == null) {
                        bc_Var = new n8.bd(obj10, true);
                    } else {
                        n8.j jVar2 = new n8.j(list4, obj10, bbVar, tVar.B, gVar3, wVar);
                        p90.b9.BF(tVar.C, null, 4, new b63.f(jVar2, fVar3, (byte) 26), 1);
                        bc_Var = new n8.bc_(jVar2);
                    }
                }
                if (bc_Var != null) {
                    return bc_Var;
                }
                n8.b8 b8Var = (n8.b8) qVar2.G.CG;
                n8.p pVar2 = bbVar.B;
                int i114 = bbVar.D;
                n8.b2 b2Var12 = bbVar.C;
                if (pVar2 == null || (pVar2 instanceof n8.m)) {
                    typefaceK = b8Var.K(b2Var12, i114);
                } else {
                    if (!(pVar2 instanceof n8.b4)) {
                        bdVar = null;
                        if (pVar2 instanceof n8.b5) {
                            typefaceK = ((n8.b5) pVar2).B().B6();
                        }
                        if (bdVar == null) {
                            return bdVar;
                        }
                        p99.d.Q("Could not load font");
                        return null;
                    }
                    typefaceK = b8Var.M((n8.b4) pVar2, b2Var12, i114);
                }
                bdVar = new n8.bd(typefaceK, z11);
                if (bdVar == null) {
                    return bdVar;
                }
                p99.d.Q("Could not load font");
                return null;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                m73.j jVar3 = (m73.j) this.CG;
                n8.bb bbVar2 = (n8.bb) this.CH;
                n8.bf bfVar = (n8.bf) obj;
                synchronized (((j6) jVar3.CG)) {
                    try {
                        boolean zB = bfVar.B();
                        d0.b4 b4Var = (d0.b4) jVar3.CH;
                        if (zB) {
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                ((p91.d) this.CG).CG.removeCallbacks((b6.f) this.CH);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                ((q00.d) this.CG).S(((q00.c) this.CH).CG);
                return p51.b2.B;
            default:
                z9.b6 b6Var4 = (z9.b6) this.CG;
                z9.b4 b4Var2 = (z9.b4) this.CH;
                Map.Entry entry = (Map.Entry) obj;
                z9.b3 b3Var = (z9.b3) entry.getKey();
                z9.b5 b5Var = (z9.b5) entry.getValue();
                while (true) {
                    z9.w wVar2 = b5Var.B;
                    z9.w wVar3 = b6Var4.CP;
                    ArrayList arrayList4 = b6Var4.CN;
                    if (wVar2.compareTo(wVar3) < 0 && !b6Var4.CM && ((d0.bt) b6Var4.CH.CG).D(b3Var)) {
                        arrayList4.add(b5Var.B);
                        z9.s sVar = z9.v.Companion;
                        z9.w wVar4 = b5Var.B;
                        sVar.getClass();
                        z9.v vVarC = z9.s.C(wVar4);
                        if (vVarC == null) {
                            p99.d.N(b5Var.B, "no event up from ");
                            return null;
                        }
                        b5Var.B(b4Var2, vVarC);
                        p52.b7.BL(arrayList4);
                    }
                }
                return p51.b2.B;
        }
    }

    public /* synthetic */ s(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }
}
