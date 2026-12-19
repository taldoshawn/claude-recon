package k67;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import d98.bl1;
import d98.v2;
import dalvik.annotation.optimization.NeverInline;
import h75.k5;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import k51.lb;
import k56.pr;

/* JADX INFO: loaded from: classes2.dex */
public abstract class bc_ {
    public static final void B(q qVar, p69.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(454631546);
        qVar.CF.setValue(jVar.invoke(bfVar, Integer.valueOf((i >> 3) & 14)));
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new lb(qVar, jVar, i, (byte) 11);
        }
    }

    public static final cz B0(e4.cz czVar) {
        return new cz(czVar, true);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    public static final List B1(CharSequence charSequence) {
        boolean z;
        boolean z8;
        boolean z10;
        if (charSequence.length() > 8192) {
            p53.d dVarP = p52.v.P();
            int length = charSequence.length();
            int i = 0;
            int i24 = 0;
            for (int i39 = 0; i39 < length; i39++) {
                char cCharAt = charSequence.charAt(i39);
                if (cCharAt == ' ' || cCharAt == '\n') {
                    z = true;
                } else {
                    z = false;
                    if (13312 <= cCharAt && cCharAt < 40960) {
                        z = true;
                    }
                }
                if (cCharAt == '\n') {
                    i24 = i39 + 1;
                }
                if (i < 2048 || z) {
                    z8 = false;
                } else {
                    z8 = true;
                    if (Character.isLowSurrogate(cCharAt) && Character.isHighSurrogate(charSequence.charAt(i39 - 1))) {
                        z8 = false;
                    }
                }
                if (i == 0 && cCharAt != ' ') {
                    z10 = i39 - i24 >= 16384;
                }
                if (z8 || z10) {
                    dVarP.add(Integer.valueOf(i39));
                    i24 = i39;
                    i = 0;
                }
                i = z ? 0 : i + 1;
            }
            Iterator it = p52.b2.D0(p52.v.J(dVarP), Integer.valueOf(charSequence.length())).iterator();
            if (it.hasNext()) {
                ArrayList arrayList = new ArrayList();
                Object next = it.next();
                while (it.hasNext()) {
                    Object next2 = it.next();
                    arrayList.add(p76.v.X(((Number) next).intValue(), ((Number) next2).intValue()));
                    next = next2;
                }
                return arrayList;
            }
        }
        return p52.b9.CF;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public static final h9.cs B2(h9.cr crVar, Object obj, Object obj2, p69.g gVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        k3.b9 b9Var = (k3.b9) bfVar.Q(m4.cm.G);
        if (((i & 14) ^ 6) <= 4 || !bfVar.L(crVar)) {
            z = (i & 6) == 4;
        }
        boolean zL = bfVar.L(b9Var) | z | bfVar.L(obj);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = crVar.D(new k5((Object) b9Var, (Object) gVar, obj2, (byte) 15));
            bfVar.CQ(objBV);
        }
        return (h9.cs) objBV;
    }

    public static final boolean B3(Object obj, boolean z, h9.m mVar) {
        boolean zC5;
        h9.bf bfVar = (h9.bf) mVar;
        boolean zC = ((m4.dt) bfVar.Q(m4.cm.X)).C();
        bfVar.C8(1399302174, bfVar.BK(obj, Boolean.valueOf(z)));
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        if (!zC || ((Boolean) c6Var.getValue()).booleanValue()) {
            bfVar.CD(428884497);
        } else {
            bfVar.CD(1399307096);
            h9.j.R((p69.b) g51.r.B(bfVar, new k59.gj(c6Var, (byte) 7)), bfVar);
        }
        bfVar.Z(false);
        if (((Boolean) c6Var.getValue()).booleanValue()) {
            bfVar.CD(1399309298);
            zC5 = fq.C5(false, bfVar, 1);
            bfVar.Z(false);
        } else {
            bfVar.CD(428916515);
            bfVar.Z(false);
            zC5 = false;
        }
        bfVar.Z(false);
        return zC5 && !z;
    }

    public static final h9.c6 B4(Object[] objArr, p69.b bVar, h9.m mVar) {
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        h9.bf bfVar = (h9.bf) mVar;
        boolean zJ = bfVar.J(objArrCopyOf.length);
        for (Object obj : objArrCopyOf) {
            zJ |= bfVar.L(obj);
        }
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (zJ || objBV == bsVar) {
            j4.l lVarB = j4.k.B();
            p69.g gVarG = lVarB != null ? lVarB.G() : null;
            j4.l lVarC = j4.k.C(lVarB);
            try {
                Object objInvoke = bVar.invoke();
                j4.k.F(lVarB, lVarC, gVarG);
                objBV = h9.j.BH(objInvoke);
                bfVar.CQ(objBV);
            } catch (Throwable th) {
                j4.k.F(lVarB, lVarC, gVarG);
                throw th;
            }
        }
        h9.c6 c6Var = (h9.c6) objBV;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, objArr.length);
        boolean zL = bfVar.L(bVar) | bfVar.L(c6Var);
        Object objBV2 = bfVar.BV();
        if (zL || objBV2 == bsVar) {
            objBV2 = new f04.bg(bVar, c6Var, null, (byte) 1);
            bfVar.CQ(objBV2);
        }
        h9.j.Q(objArrCopyOf2, (p69.j) objBV2, bfVar);
        return c6Var;
    }

    public static final h9.cj B5(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Context context = (Context) bfVar.Q(m4.bf.C);
        boolean zL = bfVar.L(context);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            Object systemService = context.getSystemService((Class<Object>) AccessibilityManager.class);
            if (systemService == null) {
                p99.d.Q("LocalContext's Context has no AccessibilityManager; every real Context has one");
                return null;
            }
            objBV = fq.BP((AccessibilityManager) systemService);
            bfVar.CQ(objBV);
        }
        return ((g) objBV).B();
    }

    public static final boolean B6(Activity activity, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(activity);
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (zL || objBV == bsVar) {
            objBV = h9.j.BH(Boolean.valueOf(activity.isInMultiWindowMode()));
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        boolean zN = bfVar.N(activity) | bfVar.L(c6Var);
        Object objBV2 = bfVar.BV();
        if (zN || objBV2 == bsVar) {
            objBV2 = new s((Object) activity, (Object) c6Var, (byte) 1);
            bfVar.CQ(objBV2);
        }
        h9.j.J(activity, (p69.g) objBV2, bfVar);
        return ((Boolean) c6Var.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0055  */
    public static final h9.cj B7(h9.m mVar) {
        c4 c4Var;
        z9.x lifecycle;
        h9.bf bfVar = (h9.bf) mVar;
        Context context = (Context) bfVar.Q(m4.bf.C);
        boolean zL = bfVar.L(context);
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (zL || objBV == bsVar) {
            Object systemService = context.getSystemService((Class<Object>) AccessibilityManager.class);
            if (systemService == null) {
                p99.d.Q("LocalContext's Context has no AccessibilityManager; every real Context has one");
                return null;
            }
            objBV = (AccessibilityManager) systemService;
            bfVar.CQ(objBV);
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) objBV;
        View view = (View) bfVar.Q(m4.bf.H);
        boolean zL2 = bfVar.L(accessibilityManager) | bfVar.L(view);
        Object objBV2 = bfVar.BV();
        Object obj = objBV2;
        if (zL2 || objBV2 == bsVar) {
            c4 c4Var2 = c4.G;
            if (c4Var2 != null) {
                AccessibilityManager accessibilityManager2 = c4Var2.B;
                c4 c4Var3 = c4Var2;
                if (accessibilityManager2 != accessibilityManager) {
                    c4Var3 = null;
                }
                if (c4Var3 != null) {
                    c4Var = c4Var3;
                    if (Build.VERSION.SDK_INT < 33) {
                        c4Var3.C();
                        c4Var = c4Var3;
                    }
                } else {
                    c4 c4Var4 = new c4(accessibilityManager, context);
                    c4.G = c4Var4;
                    c4Var = c4Var4;
                }
            } else {
                c4 c4Var5 = new c4(accessibilityManager, context);
                c4.G = c4Var5;
                c4Var = c4Var5;
            }
            k46.d dVar = c4Var.D;
            if (Build.VERSION.SDK_INT < 33) {
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                viewTreeObserver.removeOnWindowFocusChangeListener(dVar);
                viewTreeObserver.addOnWindowFocusChangeListener(dVar);
                z9.b4 b4VarD = z9.c0.D(view);
                if (b4VarD != null && (lifecycle = b4VarD.getLifecycle()) != null) {
                    lifecycle.B(c4Var.F);
                }
            }
            bfVar.CQ(c4Var);
            obj = c4Var;
        }
        return ((c4) obj).C;
    }

    public static final b B8(h9.m mVar) {
        h9.cj cjVarB5 = B5(mVar);
        if (((Boolean) cjVarB5.getValue()).booleanValue()) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(-353688131);
            cjVarB5 = B7(bfVar);
            bfVar.Z(false);
        } else {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(-353686968);
            bfVar2.Z(false);
        }
        h9.c6 c6VarBS = h9.j.BS(cjVarB5, mVar);
        h9.bf bfVar3 = (h9.bf) mVar;
        Object objBV = bfVar3.BV();
        if (objBV == h9.l.B) {
            objBV = new b(c6VarBS);
            bfVar3.CQ(objBV);
        }
        return (b) objBV;
    }

    public static final h9.dq B9(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
        WeakHashMap weakHashMap = e4.f4.B4;
        e4.f fVar = e4.cx.F(bfVar).D;
        e4.dz dzVarV = V(bfVar);
        e4.dz dzVarW = W(bfVar);
        boolean zL = bfVar.L(fVar) | bfVar.L(dzVarV) | bfVar.L(dzVarW) | bfVar.L(dVar);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = h9.dl.C(new k59.gm(dzVarV, dVar, dzVarW, fVar, (byte) 4));
            bfVar.CQ(objBV);
        }
        return (h9.dq) objBV;
    }

    public static final fl BB(h9.m mVar) {
        int iN;
        h9.bf bfVar = (h9.bf) mVar;
        Configuration configuration = (Configuration) bfVar.Q(m4.bf.B);
        if (((Boolean) bfVar.Q(m4.cz.B)).booleanValue()) {
            bfVar.CD(1839467985);
            bfVar.Z(false);
            iN = 0;
        } else {
            bfVar.CD(-2018869866);
            Context applicationContext = ((Context) bfVar.Q(m4.bf.C)).getApplicationContext();
            applicationContext.getClass();
            iN = ((h9.cf) f0.F(applicationContext)).N();
            bfVar.Z(false);
        }
        boolean zL = bfVar.L(configuration) | bfVar.J(iN);
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (zL || objBV == bsVar) {
            objBV = p52.v.T(Integer.valueOf(configuration.uiMode & 48), Integer.valueOf(configuration.orientation), Integer.valueOf(configuration.smallestScreenWidthDp), Integer.valueOf(configuration.keyboard), Integer.valueOf(configuration.hardKeyboardHidden), Integer.valueOf(iN));
            bfVar.CQ(objBV);
        }
        List list = (List) objBV;
        h9.c6 c6VarBS = h9.j.BS(list, bfVar);
        h9.c6 c6VarBS2 = h9.j.BS(Boolean.valueOf(S(bfVar)), bfVar);
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = h9.j.BH(list);
            bfVar.CQ(objBV2);
        }
        h9.c6 c6Var = (h9.c6) objBV2;
        boolean zL2 = bfVar.L(c6VarBS2) | bfVar.N(list);
        Object objBV3 = bfVar.BV();
        if (zL2 || objBV3 == bsVar) {
            objBV3 = new g32.b((Object) c6Var, (Object) list, (Object) c6VarBS2, (p58.f) null, (byte) 27);
            bfVar.CQ(objBV3);
        }
        h9.j.L(bfVar, list, (p69.j) objBV3);
        Object objBV4 = bfVar.BV();
        if (objBV4 == bsVar) {
            objBV4 = new fl(c6VarBS, c6Var);
            bfVar.CQ(objBV4);
        }
        return (fl) objBV4;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static final fn BC(e4.cz czVar, h9.bf bfVar, int i) {
        boolean z;
        boolean z8;
        o6.r rVar = (o6.r) bfVar.Q(m4.cm.N);
        int i24 = (i & 14) ^ 6;
        if (i24 <= 4 || !bfVar.L(czVar)) {
            z = (i & 6) == 4;
        }
        boolean zJ = bfVar.J(rVar.ordinal()) | z;
        Object objBV = bfVar.BV();
        Object obj = h9.l.B;
        if (zJ || objBV == obj) {
            j4.l lVarB = j4.k.B();
            p69.g gVarG = lVarB != null ? lVarB.G() : null;
            j4.l lVarC = j4.k.C(lVarB);
            try {
                e4.d3 d3Var = new e4.d3(e4.q.R(czVar, rVar), czVar.X6(), e4.q.Q(czVar, rVar), czVar.GT());
                j4.k.F(lVarB, lVarC, gVarG);
                objBV = new fn(d3Var);
                bfVar.CQ(objBV);
            } catch (Throwable th) {
                j4.k.F(lVarB, lVarC, gVarG);
                throw th;
            }
        }
        fn fnVar = (fn) objBV;
        if (i24 <= 4 || !bfVar.L(czVar)) {
            z8 = (i & 6) == 4;
        }
        boolean zL = bfVar.L(fnVar) | bfVar.J(rVar.ordinal()) | z8;
        Object objBV2 = bfVar.BV();
        if (zL || objBV2 == obj) {
            objBV2 = new k65.bq(czVar, rVar, fnVar, null, (byte) 1);
            bfVar.CQ(objBV2);
        }
        h9.j.L(bfVar, fnVar, (p69.j) objBV2);
        return fnVar;
    }

    public static final boolean BD(boolean z, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.C8(1409347323, "rememberWasEverTrue");
        Object[] objArr = new Object[0];
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = new dk((byte) 6);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) j3.b.H(objArr, (p69.b) objBV, bfVar, 48);
        bfVar.Z(false);
        if (z) {
            bfVar.CD(1409350255);
            boolean zL = bfVar.L(c6Var);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = new k59.f4(c6Var, (byte) 13);
                bfVar.CQ(objBV2);
            }
            h9.j.R((p69.b) objBV2, bfVar);
        } else {
            bfVar.CD(740212816);
        }
        bfVar.Z(false);
        return z || ((Boolean) c6Var.getValue()).booleanValue();
    }

    public static final p69.b BF(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Activity activity = (Activity) bfVar.Q(b7.s.B);
        boolean zL = bfVar.L(activity);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new pr(activity, (byte) 2);
            bfVar.CQ(objBV);
        }
        return (p69.b) objBV;
    }

    public static final p69.b BG(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Activity activity = (Activity) bfVar.Q(b7.s.B);
        boolean zL = bfVar.L(activity);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new pr(activity, (byte) 3);
            bfVar.CQ(objBV);
        }
        return (p69.b) objBV;
    }

    public static final boolean BH(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-113850022);
        Activity activity = (Activity) bfVar.Q(b7.s.B);
        if (activity == null) {
            bfVar.Z(false);
            return false;
        }
        boolean zB6 = B6(activity, bfVar);
        bfVar.Z(false);
        return zB6;
    }

    public static final p69.b BJ(h9.m mVar) {
        h9.c6 c6VarBS = h9.j.BS(new o6.k(BP(mVar)), mVar);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = new k59.f4(c6VarBS, (byte) 14);
            bfVar.CQ(objBV);
        }
        return (p69.b) objBV;
    }

    public static final String BK(String str, int i) {
        if (i > 0) {
            long j = ((long) i) * 1000;
            return ((long) str.length()) <= j ? str : BM(str, (int) j);
        }
        p99.d.B3("maxLines must be positive");
        return null;
    }

    public static final n4.l BL(n4.l lVar, int i) {
        if (i <= 0) {
            p99.d.B3("maxLines must be positive");
            return null;
        }
        long j = ((long) i) * 1000;
        String str = lVar.CG;
        if (str.length() <= j) {
            return lVar;
        }
        int i24 = (int) j;
        if (i24 > 0) {
            int i39 = i24 - 1;
            if (Character.isHighSurrogate(str.charAt(i39))) {
                i24 = i39;
            }
        }
        return lVar.subSequence(0, i24);
    }

    public static final String BM(String str, int i) {
        int iMin = Math.min(str.length(), i);
        if (iMin > 0) {
            int i24 = iMin - 1;
            if (Character.isHighSurrogate(str.charAt(i24))) {
                iMin = i24;
            }
        }
        return str.substring(0, iMin);
    }

    public static final boolean BN(boolean z, h9.m mVar, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        boolean zQ = Q(mVar) | z;
        h9.bf bfVar = (h9.bf) mVar;
        if (!zQ) {
            bfVar.CD(-363923137);
            bfVar.Z(false);
            return false;
        }
        bfVar.CD(2066470486);
        boolean z8 = !P(bfVar);
        bfVar.Z(false);
        return z8;
    }

    public static final long BP(h9.m mVar) {
        Configuration configuration = (Configuration) ((h9.bf) mVar).Q(m4.bf.B);
        return o6.p.D(configuration.screenWidthDp, configuration.screenHeightDp);
    }

    public static final boolean BQ(float f, h9.m mVar) {
        return o6.h.D((float) ((Configuration) ((h9.bf) mVar).Q(m4.bf.B)).smallestScreenWidthDp, f) < 0;
    }

    public static final n4.l BR(n4.l lVar) {
        List<p76.n> listB1 = B1(lVar.CG);
        if (listB1.isEmpty()) {
            return lVar;
        }
        n4.h hVar = new n4.h();
        hVar.L(lVar);
        for (p76.n nVar : listB1) {
            hVar.CH.add(new n4.g(nVar.CF, nVar.CG + 1, 8, new n4.b2(), null));
        }
        return hVar.T();
    }

    public static final void C(float f, p69.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1533543833);
        byte b = 1;
        int iG7 = g51.d.G7(bfVar, jVar, i, g51.d.M(bfVar, f, i, 1, i));
        if (g51.d.J6(bfVar, iG7)) {
            h9.b0 b0Var = m4.cm.H;
            o6.d dVar = (o6.d) bfVar.Q(b0Var);
            float fJ = p76.v.J(dVar.D7(), 1.0f, Float.MAX_VALUE);
            h9.j.C(b0Var.B(new o6.f(dVar.B() * fJ, dVar.D7() / fJ)), jVar, bfVar, (iG7 & 112) | 8);
            f = Float.MAX_VALUE;
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k21.bj(f, jVar, i, b);
        }
    }

    public static final void D(Object obj, boolean z, h9.c6 c6Var, h9.m mVar, int i) {
        boolean zB3;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1394625479);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = ((i & 8) == 0 ? bfVar.L(obj) : bfVar.N(obj) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.M(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.L(c6Var) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            if (obj != null) {
                bfVar.CD(205293734);
                zB3 = B3(obj, z, bfVar);
                bfVar.Z(false);
            } else {
                bfVar.CD(2069139695);
                bfVar.Z(false);
                zB3 = false;
            }
            boolean z8 = (i24 & 896) == 256;
            boolean z10 = true;
            if ((i24 & 14) != 4 && ((i24 & 8) == 0 || !bfVar.N(obj))) {
                z10 = false;
            }
            boolean zM = bfVar.M(zB3) | z10 | z8;
            Object objBV = bfVar.BV();
            if (zM || objBV == h9.l.B) {
                objBV = new bl1(c6Var, obj, zB3);
                bfVar.CQ(objBV);
            }
            h9.j.R((p69.b) objBV, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d50.cx(obj, z, (Object) c6Var, i, (byte) 11);
        }
    }

    public static final q F(p69.j jVar, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = new q();
            bfVar.CQ(objBV);
        }
        q qVar = (q) objBV;
        B(qVar, jVar, bfVar, 6);
        return qVar;
    }

    public static final int G(e6.s sVar) {
        return sVar.J() - sVar.G();
    }

    @NeverInline
    public static final float H(float f, h9.m mVar) {
        return ((o6.d) ((h9.bf) mVar).Q(m4.cm.H)).V(o6.p.W(4294967296L, f));
    }

    @NeverInline
    public static final float J(int i, h9.m mVar) {
        return ((o6.d) ((h9.bf) mVar).Q(m4.cm.H)).V(o6.p.T(i));
    }

    @NeverInline
    public static final float K(h9.m mVar) {
        return ((o6.d) ((h9.bf) mVar).Q(m4.cm.H)).V(o6.p.S(1.5d));
    }

    public static final float L(float f, long j, h9.m mVar) {
        return (f * (H(o6.t.D(j), mVar) / (o6.t.D(j) + 0.0f))) + 0.0f;
    }

    @NeverInline
    public static final boolean M(h9.m mVar) {
        Configuration configuration = (Configuration) ((h9.bf) mVar).Q(m4.bf.B);
        return configuration.keyboard == 2 && configuration.hardKeyboardHidden == 1;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    public static final boolean N(Object obj, p69.b bVar, h9.m mVar) {
        Object obj2;
        h9.bf bfVar = (h9.bf) mVar;
        boolean zL = bfVar.L(obj);
        Object objBV = bfVar.BV();
        if (zL) {
            d dVar = new d();
            dVar.B = false;
            bfVar.CQ(dVar);
            obj2 = dVar;
        } else {
            obj2 = objBV;
            if (objBV == h9.l.B) {
                d dVar2 = new d();
                dVar2.B = false;
                bfVar.CQ(dVar2);
                obj2 = dVar2;
            }
        }
        d dVar3 = (d) obj2;
        if (!dVar3.B && ((Boolean) bVar.invoke()).booleanValue()) {
            dVar3.B = true;
        }
        return dVar3.B;
    }

    @NeverInline
    public static final boolean P(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = new c5((byte) 6);
            bfVar.CQ(objBV);
        }
        return ((Boolean) Z((p69.g) objBV, bfVar)).booleanValue();
    }

    public static final boolean Q(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = new c5((byte) 7);
            bfVar.CQ(objBV);
        }
        return ((Boolean) Z((p69.g) objBV, bfVar)).booleanValue();
    }

    public static final boolean R(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        float fD7 = ((o6.d) bfVar.Q(m4.cm.H)).D7();
        if (fD7 < 1.0f) {
            fD7 = 1.0f;
        }
        boolean zH = bfVar.H(fD7);
        Object objBV = bfVar.BV();
        if (zH || objBV == h9.l.B) {
            objBV = new v2(fD7, (byte) 8);
            bfVar.CQ(objBV);
        }
        return ((Boolean) Z((p69.g) objBV, bfVar)).booleanValue();
    }

    @NeverInline
    public static final boolean S(h9.m mVar) {
        WeakHashMap weakHashMap = e4.f4.B4;
        return e4.cx.F(mVar).D.K();
    }

    public static final boolean T(AccessibilityManager accessibilityManager) {
        if (accessibilityManager.isTouchExplorationEnabled()) {
            return true;
        }
        if (!accessibilityManager.isEnabled()) {
            return false;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        enabledAccessibilityServiceList.getClass();
        if (enabledAccessibilityServiceList.isEmpty()) {
            return false;
        }
        Iterator<T> it = enabledAccessibilityServiceList.iterator();
        while (it.hasNext()) {
            if ((((AccessibilityServiceInfo) it.next()).flags & 32) != 0) {
                return true;
            }
        }
        return false;
    }

    public static final e4.dz V(h9.m mVar) {
        WeakHashMap weakHashMap = e4.f4.B4;
        return e4.cx.F(mVar).B0;
    }

    public static final e4.dz W(h9.m mVar) {
        WeakHashMap weakHashMap = e4.f4.B4;
        return e4.cx.F(mVar).Z;
    }

    public static final Object X(m4.dt dtVar, p69.g gVar) {
        return gVar.invoke(new o6.k(dtVar.D()));
    }

    public static final Object Z(p69.g gVar, h9.m mVar) {
        return gVar.invoke(new o6.k(BP(mVar)));
    }
}
