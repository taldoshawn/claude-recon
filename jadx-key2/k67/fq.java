package k67;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import d54.bc7;
import d54.bp4;
import d71.l1;
import d89.jp;
import d98.b77;
import d98.cw6;
import e00.kc;
import e32.km;
import f16.dr4;
import f36.lt;
import f44.qs;
import h0.kt;
import j84.vv;
import j84.xx;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import k56.ml;
import k56.p2;
import m90.l2;

/* JADX INFO: loaded from: classes6.dex */
public abstract class fq {
    public static final CharSequence[] B = new CharSequence[0];
    public static final c26.b5 C = new c26.b5(13);
    public static volatile i9.d D;
    public static gh F;

    public static final void B(n4.l lVar, n4.bs bsVar, j6.w wVar, long j, o5.m mVar, h9.m mVar2, int i, int i24) {
        n4.bs bsVarB1;
        h9.bf bfVar = (h9.bf) mVar2;
        bfVar.CG(1089206050);
        int iCN = g51.d.CN(bfVar, mVar, i, i24, g51.d.C4(bfVar, j, i, i24, g51.d.BN(bfVar, wVar, i, i24, g51.d.V(bfVar, bsVar, i, g51.d.F(bfVar, lVar, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            if ((i24 & 8) != 0) {
                j = k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, k5.d.B0);
            }
            if ((i24 & 16) != 0) {
                mVar = null;
            }
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.BH(null);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            o6.b bVar = (o6.b) c6Var.getValue();
            if (bVar == null) {
                bfVar.CD(59785397);
                bfVar.Z(false);
                bsVarB1 = null;
            } else {
                bfVar.CD(59785398);
                bsVarB1 = B1(bsVar, lVar, bVar.B, bfVar, ((iCN >> 3) & 14) | ((iCN << 3) & 112));
                bfVar.Z(false);
            }
            if (bsVarB1 == null) {
                bsVarB1 = bsVar;
            }
            int i39 = iCN >> 3;
            long j30 = j;
            o5.m mVar3 = mVar;
            kt.D(lVar, wVar, j30, null, 0L, null, null, 0L, null, mVar3, 0L, 0, false, 0, 0, null, (p69.g) g51.r.C(bfVar, false, new ml(c6Var, (byte) 7)), bsVarB1, bfVar, (iCN & 14) | (i39 & 112) | (i39 & 896), ((iCN >> 12) & 14) | 12582912, 130040);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new kc((Object) lVar, (Object) bsVar, (Object) wVar, j, (Object) mVar, i, i24, (byte) 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001e  */
    public static final String B0(String str) {
        boolean z;
        StringBuilder sb = new StringBuilder("\u2066");
        int length = str.length();
        boolean z8 = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '/') {
                z = cCharAt == '\\';
            }
            if (z && z8) {
                sb.append((char) 8297);
            }
            if (!z && !z8) {
                sb.append((char) 8294);
            }
            z8 = !z;
            sb.append(cCharAt);
        }
        if (z8) {
            sb.append((char) 8297);
        }
        sb.append((char) 8297);
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00b0  */
    public static final n4.bs B1(n4.bs bsVar, n4.l lVar, long j, h9.m mVar, int i) {
        boolean z;
        long jC = o6.c.C(0, o6.b.M(j), 0, 0, 13);
        n4.bs bsVarB = n4.bs.B(bsVar, 0L, 0L, null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, o5.g.D, 1, 10485759);
        n4.bq bqVarM = n4.bg.M(0, mVar, 0, 1);
        String strC = g30.g.K(mVar).C();
        boolean z8 = true;
        if ((((i & 112) ^ 48) <= 32 || !((h9.bf) mVar).L(lVar)) && (i & 48) != 32) {
            z8 = false;
        }
        boolean z10 = true;
        if ((((i & 14) ^ 6) <= 4 || !((h9.bf) mVar).L(bsVar)) && (i & 6) != 4) {
            z10 = false;
        }
        h9.bf bfVar = (h9.bf) mVar;
        boolean zK = bfVar.K(jC) | z10 | z8 | bfVar.L(bqVarM) | bfVar.L(strC);
        Object objBV = bfVar.BV();
        if (zK || objBV == h9.l.B) {
            n4.bn bnVarC = n4.bq.C(bqVarM, lVar, bsVarB, 0, false, 0, null, jC, null, null, null, false, null, 4028);
            if (!B3(bnVarC, strC)) {
                z = bnVarC.C.H <= n4.bq.C(bqVarM, lVar, bsVar, 0, false, 0, null, jC, null, null, null, false, null, 4028).C.H;
            }
            objBV = Boolean.valueOf(z);
            bfVar.CQ(objBV);
        }
        return ((Boolean) objBV).booleanValue() ? bsVarB : bsVar;
    }

    public static final void B2(View view) {
        if (view.hasFocus()) {
            View rootView = view.getRootView();
            ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
            if (viewGroup == null) {
                return;
            }
            int descendantFocusability = viewGroup.getDescendantFocusability();
            viewGroup.setDescendantFocusability(393216);
            try {
                view.clearFocus();
            } finally {
                viewGroup.setDescendantFocusability(descendantFocusability);
            }
        }
    }

    public static final boolean B3(n4.bn bnVar, String str) {
        p53.d dVarBQ = j77.f5.BQ(bnVar.B.B.CG, str);
        n4.w wVar = bnVar.C;
        Iterable iterableX = p76.v.X(0, wVar.H - 1);
        if (!(iterableX instanceof Collection) || !((Collection) iterableX).isEmpty()) {
            Iterator it = iterableX.iterator();
            while (((p76.m) it).CH) {
                if (!dVarBQ.contains(Integer.valueOf(wVar.D(((p52.bh) it).nextInt(), false)))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void B4(View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            return;
        }
        B2(view);
        viewGroup.removeView(view);
    }

    public static final b05.b6 B5(fp fpVar, CharSequence[] charSequenceArr, boolean z) {
        int i;
        StringBuilder sb = new StringBuilder(fpVar.B.length() + 16);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i24 = 0;
        boolean z8 = false;
        while (i24 < fpVar.B.length()) {
            char cCharAt = fpVar.B.charAt(i24);
            if (cCharAt == '^' && (i = i24 + 1) < fpVar.B.length()) {
                char cCharAt2 = fpVar.B.charAt(i);
                if (cCharAt2 == '^') {
                    sb.append('^');
                    i24 += 2;
                    arrayList.add(Integer.valueOf(i24));
                    arrayList2.add(-1);
                } else if (Character.isDigit(cCharAt2)) {
                    int iR = l2.R(cCharAt2);
                    int i39 = iR - 1;
                    if (z) {
                        if (i39 < 0) {
                            p99.d.B3("template requests value ^0");
                            return null;
                        }
                        if (i39 >= charSequenceArr.length) {
                            p99.d.B5(e8.l.V("template requests value ^", iR, charSequenceArr.length, "; only ", " provided"));
                            return null;
                        }
                    }
                    if (i39 < 0 || i39 >= Math.min(charSequenceArr.length, 9)) {
                        z8 = true;
                    } else {
                        sb.append(charSequenceArr[i39]);
                        i24 += 2;
                        arrayList.add(Integer.valueOf(i24));
                        arrayList2.add(Integer.valueOf(charSequenceArr[i39].length() - 2));
                    }
                }
            }
            sb.append(cCharAt);
            i24++;
        }
        String string = sb.toString();
        List<dx> list = fpVar.C;
        ArrayList arrayList3 = new ArrayList();
        for (dx dxVar : list) {
            int iB6 = B6(arrayList, arrayList2, dxVar.B6());
            int iB7 = B6(arrayList, arrayList2, dxVar.BB());
            Object dvVar = null;
            if (iB6 < iB7 && iB7 <= sb.length()) {
                if (dxVar instanceof dt) {
                    dt dtVar = (dt) dxVar;
                    dvVar = new dt(iB6, dtVar.B, dtVar.C, iB7);
                } else if (dxVar instanceof dw) {
                    dvVar = dw.B38((dw) dxVar, null, iB6, iB7, 1);
                } else {
                    dv dvVar2 = (dv) dxVar;
                    dvVar = new dv(iB6, iB7, dvVar2.B, dvVar2.C);
                }
            }
            if (dvVar != null) {
                arrayList3.add(dvVar);
            }
        }
        return new b05.b6(new fp(string, arrayList3), z8);
    }

    public static final int B6(ArrayList arrayList, ArrayList arrayList2, int i) {
        int size = arrayList.size();
        int iIntValue = 0;
        for (int i24 = 0; i24 < size && ((Number) arrayList.get(i24)).intValue() <= i; i24++) {
            Object obj = arrayList2.get(i24);
            obj.getClass();
            iIntValue += ((Number) obj).intValue();
        }
        return iIntValue + i;
    }

    public static final b6.s B7(Context context) {
        while (!(context instanceof b6.s)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
            context.getClass();
        }
        return (b6.s) context;
    }

    public static final Integer B8(e6.s sVar) {
        Object next;
        int iIntValue;
        List listM = sVar.M();
        Iterator it = p52.v.Q(listM).iterator();
        do {
            next = null;
            if (!((p76.m) it).CH) {
                break;
            }
            next = ((p52.bh) it).next();
            iIntValue = ((Number) next).intValue();
            if (iIntValue == p52.v.R(listM) || ((e6.n) listM.get(iIntValue)).getOffset() >= 0) {
                break;
            }
        } while (((e6.n) listM.get(iIntValue + 1)).getOffset() <= 0);
        Integer num = (Integer) next;
        if (num != null) {
            return Integer.valueOf(((e6.n) listM.get(num.intValue())).getIndex());
        }
        return null;
    }

    public static p69.l B9() {
        i9.d dVar = D;
        if (dVar != null) {
            return dVar;
        }
        i9.d dVar2 = new i9.d(-1417606647, new h50.d((byte) 26), false);
        D = dVar2;
        return dVar2;
    }

    public static gh BB() {
        return F;
    }

    public static final Object BC(e0.f4 f4Var, float f, dr4 dr4Var) {
        Object objN;
        return (f == 0.0f || (objN = d3.h.N(d3.h.C(0.0f, 0.0f, 30), new Float(f), null, false, new bc7((Object) new p70.b4(), (Object) f4Var, f, (byte) 18), dr4Var, 6)) != p59.b.CF) ? p51.b2.B : objN;
    }

    public static final j6.w BD(j6.w wVar, p69.g gVar, h9.bf bfVar, int i) {
        fl flVarBB;
        h9.c6 c6VarD;
        WeakHashMap weakHashMap = e4.f4.B4;
        e4.f fVar = e4.cx.F(bfVar).D;
        e4.dz dzVarW = bc_.W(bfVar);
        h9.c6 c6VarBS = h9.j.BS(gVar, bfVar);
        boolean z = gVar != null;
        if (z) {
            bfVar.CD(947879975);
            flVarBB = bc_.BB(bfVar);
            bfVar.Z(false);
        } else {
            bfVar.CD(-680450213);
            bfVar.Z(false);
            flVarBB = null;
        }
        if (z) {
            bfVar.CD(947883046);
            c6VarD = fj.D(bfVar);
        } else {
            bfVar.CD(-680355973);
            c6VarD = null;
        }
        bfVar.Z(false);
        boolean zM = bfVar.M(z) | bfVar.L(fVar) | bfVar.L(dzVarW);
        boolean z8 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.J(3)) && (i & 48) != 32) {
            z8 = false;
        }
        boolean z10 = z8 | zM;
        Object objBV = bfVar.BV();
        if (z10 || objBV == h9.l.B) {
            p70.b5 b5Var = new p70.b5();
            p70.b7 b7Var = new p70.b7();
            objBV = m1.x.P(k0.l.F(j6.s.CF), new f02.z(fVar, dzVarW, new p70.b2(), flVarBB, c6VarD, z, new p70.b7(), b5Var, new p70.b5(), new p70.b5(), b7Var, new p70.b5(), c6VarBS));
            bfVar.CQ(objBV);
        }
        return wVar.TS((j6.w) objBV);
    }

    public static final n4.bs BF(n4.bs bsVar) {
        return n4.bs.B(bsVar, 0L, 0L, null, null, null, null, 0L, null, null, 0, 0, 0L, null, null, null, o5.g.C, 2, 10485759);
    }

    public static final k3.g BG(int[] iArr, int i, int i24) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, i, i24, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        return new k3.g(bitmapCreateBitmap);
    }

    public static final boolean BH(boolean z, boolean z8, h9.m mVar, int i, int i24) {
        boolean z10;
        boolean z11 = (i24 & 2) != 0;
        if ((i24 & 4) != 0) {
            z8 = false;
        }
        h9.bf bfVar = (h9.bf) mVar;
        if (z11) {
            bfVar.CD(-1748338787);
            d6.C(bfVar, 0);
        } else {
            bfVar.CD(1636094556);
        }
        bfVar.Z(false);
        if (z11) {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(-1748337555);
            k61.bm.C(i & 14, 0, z, bfVar2);
            bfVar2.Z(false);
        } else {
            h9.bf bfVar3 = (h9.bf) mVar;
            bfVar3.CD(1636148124);
            bfVar3.Z(false);
        }
        if (z) {
            h9.bf bfVar4 = (h9.bf) mVar;
            bfVar4.CD(1636162032);
            bfVar4.Z(false);
            z10 = true;
        } else {
            h9.bf bfVar5 = (h9.bf) mVar;
            bfVar5.CD(-1748334948);
            if (z8) {
                bfVar5.CD(1636236903);
                bfVar5.Z(false);
                z10 = false;
            } else {
                bfVar5.CD(-1748333522);
                z10 = !((m4.dt) bfVar5.Q(m4.cm.X)).C();
                bfVar5.Z(false);
            }
            bfVar5.Z(false);
        }
        h9.bf bfVar6 = (h9.bf) mVar;
        if (z10) {
            bfVar6.CD(1636164822);
            bfVar6.Z(false);
            return true;
        }
        bfVar6.CD(-1748332088);
        k61.bm.H(bfVar6);
        bfVar6.Z(false);
        return false;
    }

    public static final boolean BJ(KeyEvent keyEvent) {
        return keyEvent.getDeviceId() == -1;
    }

    public static boolean BK() {
        return F != null;
    }

    public static final j6.w BL(j6.w wVar, fg fgVar, String str) {
        return fgVar.C ? n1.x.C(k0.l.C(wVar, 0.5f), false, new k21.cb(str, (byte) 9)) : wVar;
    }

    public static final String BM(String str) {
        return p70.q.H(k33.b1.R(str, false), Boolean.TRUE) ? "\u200e".concat(str) : str;
    }

    public static final void BN(e6.b8 b8Var, int i, int i24, p69.j jVar) {
        Object next;
        Object next2;
        c48.d dVar = b8Var.G;
        e6.s sVarZ = b8Var.Z();
        Iterator it = sVarZ.M().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (((e6.n) next).getIndex() != i24);
        e6.n nVar = (e6.n) next;
        if (nVar != null && nVar.getOffset() >= sVarZ.T() && nVar.getOffset() + nVar.C() <= sVarZ.J()) {
            b8Var.B(((h9.cf) dVar.C).N(), ((h9.cf) dVar.D).N());
        } else if (i24 < i) {
            b8Var.B(i24, 0);
        } else {
            Iterator it2 = sVarZ.M().iterator();
            do {
                next2 = null;
                if (!it2.hasNext()) {
                    break;
                } else {
                    next2 = it2.next();
                }
            } while (((e6.n) next2).getIndex() != i);
            e6.n nVar2 = (e6.n) next2;
            if (nVar2 != null) {
                b8Var.B(i24, nVar2.C() - bc_.G(sVarZ));
            }
        }
        jVar.invoke(Integer.valueOf(i), Integer.valueOf(i24));
    }

    public static g BP(AccessibilityManager accessibilityManager) {
        g gVar = g.D;
        if (gVar != null) {
            if (gVar.B != accessibilityManager) {
                gVar = null;
            }
            if (gVar != null) {
                gVar.C.setValue(Boolean.valueOf(gVar.B.isEnabled()));
                return gVar;
            }
        }
        g gVar2 = new g(accessibilityManager);
        g.D = gVar2;
        return gVar2;
    }

    public static final k3.b1 BQ(String str) {
        if (!p79.x.DT(str, '#')) {
            return null;
        }
        String strSubstring = str.substring(1);
        if (strSubstring.length() != 6 && strSubstring.length() != 8) {
            return null;
        }
        for (int i = 0; i < strSubstring.length(); i++) {
            char cCharAt = strSubstring.charAt(i);
            if (('0' > cCharAt || cCharAt >= ':') && (('a' > cCharAt || cCharAt >= 'g') && ('A' > cCharAt || cCharAt >= 'G'))) {
                return null;
            }
        }
        l2.J(16);
        long j = Long.parseLong(strSubstring, 16);
        if (strSubstring.length() == 6) {
            j |= 4278190080L;
        }
        return new k3.b1(j << 32);
    }

    public static final String BR(int i, h9.m mVar, int i24) {
        String strS = g35.f.S(i, mVar);
        h9.bf bfVar = (h9.bf) mVar;
        if (g7.B.B(strS)) {
            bfVar.CD(1188259117);
            String resourceEntryName = ((Resources) bfVar.Q(m4.bf.D)).getResourceEntryName(g35.f.D(i));
            resourceEntryName.getClass();
            g7.B(g7.C(resourceEntryName, strS));
        } else {
            bfVar.CD(-1818605765);
        }
        bfVar.Z(false);
        return strS;
    }

    public static final qs BS(n4.bh bhVar, bg bgVar, p69.g gVar) {
        return new qs(gVar, bgVar, bhVar, (byte) 1);
    }

    public static final j6.w BT(j6.w wVar, boolean z) {
        return z ? n1.x.C(wVar, false, new k63.ct((byte) 27)) : wVar;
    }

    public static final long BV(Context context, int i, boolean z) {
        if (Build.VERSION.SDK_INT < 29) {
            return i;
        }
        Object systemService = context.getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager == null) {
            return i;
        }
        return accessibilityManager.getRecommendedTimeoutMillis(i, (z ? 4 : 0) | 2);
    }

    public static final boolean BW(Object obj, boolean z, boolean z8, h9.m mVar, int i, int i24) {
        if ((i24 & 4) != 0) {
            z8 = true;
        }
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.C8(-1462178282, bfVar.BK(obj, Boolean.valueOf(z)));
        boolean zC5 = C5(z8, bfVar, 0);
        bfVar.Z(false);
        return zC5 && !z;
    }

    public static final boolean BX(Object obj, boolean z, boolean z8, boolean z10, h9.m mVar, int i, int i24) {
        if ((i24 & 4) != 0) {
            z8 = true;
        }
        if ((i24 & 8) != 0) {
            z10 = false;
        }
        return BW(obj, BH(z, z10, mVar, (i >> 3) & 910, 2), z8, mVar, i & 910, 0);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    public static final boolean BZ(long j, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        int i24 = (i & 14) ^ 6;
        if (i24 <= 4 || !((h9.bf) mVar).K(j)) {
            z = (i & 6) == 4;
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (z || objBV == h9.l.B) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        Long lValueOf = Long.valueOf(j);
        if (i24 <= 4 || !bfVar.K(j)) {
            z8 = (i & 6) == 4;
        }
        h9.j.L(bfVar, lValueOf, (p69.j) g51.r.C(bfVar, bfVar.L(c6Var) | z8, new p2(j, c6Var, (byte) 1)));
        return ((Boolean) c6Var.getValue()).booleanValue();
    }

    public static final void C(long j, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1289804682);
        int i24 = i & 1;
        if (!bfVar.C1(i24 != 0, i24)) {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new l1(j, i, (byte) 10);
        }
    }

    public static final h9.dq C0(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
        WeakHashMap weakHashMap = e4.f4.B4;
        e4.f fVar = e4.cx.F(bfVar).D;
        e4.dz dzVarV = bc_.V(bfVar);
        e4.dz dzVarW = bc_.W(bfVar);
        boolean zL = bfVar.L(fVar) | bfVar.L(dzVarV) | bfVar.L(dzVarW) | bfVar.L(dVar);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = h9.dl.C(new ch(dzVarW, dVar, dzVarV, fVar, (byte) 1));
            bfVar.CQ(objBV);
        }
        return (h9.dq) objBV;
    }

    public static final e6.b8 C1(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = new bb();
            bfVar.CQ(objBV);
        }
        bb bbVar = (bb) objBV;
        e6.v vVar = e6.bc_.B;
        Object[] objArr = {bbVar};
        j3.n nVar = e6.b8.B5;
        j3.n nVarC = j3.b.C(new km((byte) 18), new e56.h(bbVar, (byte) 8));
        boolean zJ = bfVar.J(0) | bfVar.J(0) | bfVar.N(bbVar);
        Object objBV2 = bfVar.BV();
        if (zJ || objBV2 == bsVar) {
            objBV2 = new e38.bx(bbVar, (byte) 24);
            bfVar.CQ(objBV2);
        }
        return (e6.b8) j3.b.G(objArr, nVarC, (p69.b) objBV2, bfVar, 0);
    }

    public static final dc C2(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        d9 d9Var = (d9) bfVar.Q(dd.B);
        Object objBV = bfVar.BV();
        Object obj = objBV;
        if (objBV == h9.l.B) {
            dc dcVar = new dc();
            dcVar.B = d9Var;
            bfVar.CQ(dcVar);
            obj = dcVar;
        }
        dc dcVar2 = (dc) obj;
        h9.j.R((p69.b) g51.r.C(bfVar, bfVar.N(dcVar2) | bfVar.L(d9Var), new k59.bg(dcVar2, d9Var, (byte) 12)), bfVar);
        h9.j.P(dcVar2, d9Var, (p69.j) g51.r.C(bfVar, bfVar.L(d9Var) | bfVar.N(dcVar2), new k51.b(d9Var, dcVar2, (byte) 17)), bfVar);
        h9.j.J(dcVar2, (p69.g) g51.r.C(bfVar, bfVar.N(dcVar2), new h39.v(dcVar2, (byte) 2)), bfVar);
        return dcVar2;
    }

    public static final void C3(h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(9397577);
        if ((i & 2) != 0) {
        }
        if (bfVar.Q(k61.bm.B) == null) {
            bfVar.Z(false);
        } else {
            o80.k.T();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0074  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:6:0x0025  */
    public static final fg C4(m4.dt dtVar, h9.m mVar) {
        boolean z;
        boolean z8;
        boolean z10;
        k61.bm.C(0, 1, false, mVar);
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(1783430079);
        boolean zC = ((m4.dt) bfVar.Q(m4.cm.X)).C();
        bfVar.Z(false);
        if (!zC) {
            z = dtVar.C();
        }
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (objBV == bsVar) {
            objBV = d37.b5.G(z, bfVar);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        if (z) {
            bfVar.CD(-548077198);
        } else {
            bfVar.CD(1783434137);
            h9.j.R((p69.b) g51.r.C(bfVar, false, new k59.gj(c6Var, (byte) 15)), bfVar);
        }
        bfVar.Z(false);
        if (BW(p51.b2.B, !z, false, bfVar, 6, 4)) {
            z8 = true;
        } else {
            z8 = false;
            if (z && ((Boolean) c6Var.getValue()).booleanValue()) {
                z8 = true;
            }
        }
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV2);
        }
        h9.c6 c6Var2 = (h9.c6) objBV2;
        h9.j.P(Boolean.valueOf(z), Boolean.valueOf(z8), (p69.j) g51.r.C(bfVar, bfVar.M(z) | bfVar.M(z8), new jp(z, z8, c6Var2, (byte) 4)), bfVar);
        if (((Boolean) c6Var2.getValue()).booleanValue()) {
            z10 = z8 ? false : true;
        }
        boolean zM = bfVar.M(z8) | bfVar.M(z10);
        Object objBV3 = bfVar.BV();
        if (zM || objBV3 == bsVar) {
            objBV3 = new fg(z8, z10);
            bfVar.CQ(objBV3);
        }
        return (fg) objBV3;
    }

    public static final boolean C5(boolean z, h9.m mVar, int i) {
        if ((i & 1) != 0) {
            z = true;
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        h9.j.L(bfVar, p51.b2.B, (p69.j) g51.r.C(bfVar, false, new b77(c6Var, (byte) 2)));
        if (((Boolean) c6Var.getValue()).booleanValue() && z) {
            bfVar.CD(1582605343);
            k61.w.K(bfVar, 0);
        } else {
            bfVar.CD(1816150365);
        }
        bfVar.Z(false);
        return ((Boolean) c6Var.getValue()).booleanValue();
    }

    public static Object C6(e6.b8 b8Var, int i, int i24, g59.m mVar, bp4 bp4Var) {
        Object obj = bp4Var.CH;
        boolean z = true;
        try {
            if (bp4Var.CJ) {
                i = bp4Var.CG;
                mVar = (g59.m) bp4Var.CL;
                e6.b8 b8Var2 = (e6.b8) bp4Var.CK;
                p51.j.F(obj);
                b8Var = b8Var2;
            } else {
                p51.j.F(obj);
                bp4Var.CK = b8Var;
                bp4Var.CL = mVar;
                bp4Var.CG = i;
                bp4Var.CJ = true;
                Object objV = b8Var.V(i, i24, bp4Var);
                p59.b bVar = p59.b.CF;
                b8Var = objV;
                if (objV == bVar) {
                    return bVar;
                }
            }
        } catch (IndexOutOfBoundsException unused) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.C("safeAnimateScrollToItem IOOB", new g59.b2[]{g04.b.BC("caller", mVar), new g59.b2("target", new Integer(i)), new g59.b2("total", new Integer(b8Var.Z().C()))}, "Log");
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static final Object C7(e6.b8 b8Var, int i, int i24, g59.m mVar, p58.f fVar) {
        return C6(b8Var, i, i24, mVar, new bp4(fVar, (byte) 25));
    }

    public static final void C8(View view, String str) {
        view.announceForAccessibility(str);
    }

    public static final fp C9(g35.m mVar, h9.m mVar2, int i) {
        if (!(mVar instanceof g35.l)) {
            h9.bf bfVar = (h9.bf) mVar2;
            bfVar.CD(-1358324871);
            fp fpVar = new fp(BR(((g35.h) mVar).B, bfVar, i & 14));
            bfVar.Z(false);
            return fpVar;
        }
        h9.bf bfVar2 = (h9.bf) mVar2;
        bfVar2.CD(-1358326716);
        int i24 = ((g35.l) mVar).B;
        CharSequence[] charSequenceArr = B;
        fp fpVarQ = f0.Q(i24, charSequenceArr, charSequenceArr, bfVar2);
        bfVar2.Z(false);
        return fpVarQ;
    }

    public static final fp CB(g35.m mVar, CharSequence[] charSequenceArr, h9.m mVar2, int i) {
        if (mVar instanceof g35.l) {
            h9.bf bfVar = (h9.bf) mVar2;
            bfVar.CD(-545225416);
            fp fpVarQ = f0.Q(((g35.l) mVar).B, charSequenceArr, B, bfVar);
            bfVar.Z(false);
            return fpVarQ;
        }
        h9.bf bfVar2 = (h9.bf) mVar2;
        bfVar2.CD(-545223512);
        fp fpVar = new fp(BR(((g35.h) mVar).B, bfVar2, i & 14), p52.b9.CF);
        if (charSequenceArr.length > 9) {
            p99.d.B3("max of 9 values are supported");
            return null;
        }
        fp fpVar2 = new fp(((fp) B5(fpVar, charSequenceArr, true).CG).B);
        bfVar2.Z(false);
        return fpVar2;
    }

    public static boolean CC(p69.b bVar) {
        gh ghVar = F;
        return ghVar != null && ((Boolean) ghVar.C.invoke(bVar, null)).booleanValue();
    }

    public static final boolean CD(e6.b8 b8Var, int i) {
        try {
            return !(b8Var.M.Q((float) i) == 0.0f);
        } catch (IllegalStateException e) {
            if (p70.q.H(e.getMessage(), "entered drag with non-zero pending scroll")) {
                return false;
            }
            throw e;
        }
    }

    public static final String CF(String str) {
        int iD3 = p79.x.D3(str, '.', 0, 6);
        StringBuilder sb = new StringBuilder(str.length() + 8);
        int i = 0;
        int i24 = 0;
        while (i24 < str.length()) {
            char cCharAt = str.charAt(i24);
            int i39 = i + 1;
            if (i == iD3 && i > 0) {
                sb.append((char) 8203);
            }
            sb.append(cCharAt);
            if (cCharAt == '-' || cCharAt == '_') {
                sb.append((char) 8203);
            }
            i24++;
            i = i39;
        }
        return sb.toString();
    }

    public static final void CG(ViewGroup viewGroup, lt ltVar) {
        int descendantFocusability = viewGroup.getDescendantFocusability();
        viewGroup.setDescendantFocusability(393216);
        try {
            ltVar.invoke();
        } finally {
            viewGroup.setDescendantFocusability(descendantFocusability);
        }
    }

    public static final String CH(String str) {
        return p79.b5.C5(str, "\u2060", false) ? p79.x.FN(p79.x.DF(str, "\u2060"), ' ') : str;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    public static final void D(p69.b bVar, p69.b bVar2, h9.m mVar, int i) {
        Object obj;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2095478524);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(bVar) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar2) ? 32 : 16;
        }
        byte b = 0;
        boolean z = false;
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
            h9.c6 c6VarBS2 = h9.j.BS(bVar2, bfVar);
            boolean zL = bfVar.L(c6VarBS) | bfVar.L(c6VarBS2);
            Object objBV = bfVar.BV();
            if (zL) {
                e55.cw cwVar = new e55.cw(c6VarBS, c6VarBS2, z ? 1 : 0, (byte) 1);
                bfVar.CQ(cwVar);
                obj = cwVar;
            } else {
                obj = objBV;
                if (objBV == h9.l.B) {
                    e55.cw cwVar2 = new e55.cw(c6VarBS, c6VarBS2, z ? 1 : 0, (byte) 1);
                    bfVar.CQ(cwVar2);
                    obj = cwVar2;
                }
            }
            h9.j.L(bfVar, p51.b2.B, (p69.j) obj);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b2(bVar, bVar2, i, b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public static final void F(List list, j6.w wVar, p69.g gVar, i9.d dVar, h9.m mVar, int i, int i24) {
        boolean z;
        j6.w wVarB;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1814182208);
        int iGF = g51.d.GF(bfVar, dVar, i, g51.d.GD(bfVar, gVar, i, i24, g51.d.B5(bfVar, wVar, i, i24, g51.d.H4(bfVar, list, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            int i39 = i24 & 2;
            j6.s sVar = j6.s.CF;
            if (i39 != 0) {
                wVar = sVar;
            }
            if ((i24 & 4) != 0) {
                gVar = null;
            }
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = h0.ct.M(0, bfVar);
            }
            h9.cf cfVar = (h9.cf) objBV;
            boolean zD = g51.r.D(iGF, 256);
            if ((iGF & 14) != 4) {
                z = false;
                if ((iGF & 8) != 0 && bfVar.N(list)) {
                    z = true;
                }
            } else {
                z = true;
            }
            boolean z8 = z | zD;
            Object objBV2 = bfVar.BV();
            if (z8 || objBV2 == bsVar) {
                objBV2 = new g02.b7(gVar, list, cfVar, (byte) 2);
                bfVar.CQ(objBV2);
            }
            g51.h.B(bfVar, wVar, (m1.c7) objBV2);
            bfVar.CD(1231053624);
            int i100 = 0;
            for (Object obj : list) {
                int i101 = i100 + 1;
                if (i100 < 0) {
                    p52.v.B3();
                    throw null;
                }
                if (i100 == cfVar.N()) {
                    bfVar.CD(-470695874);
                    bfVar.Z(false);
                    wVarB = sVar;
                } else {
                    bfVar.CD(-470695123);
                    wVarB = n1.x.B(sVar, (p69.g) g51.r.C(bfVar, false, new d50.v((byte) 19)));
                    bfVar.Z(false);
                }
                g51.h.B(bfVar, wVarB, e4.z.D(j6.c.CF, false));
                dVar.invoke(obj, bfVar, Integer.valueOf((iGF >> 6) & 112));
                bfVar.Z(true);
                i100 = i101;
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k00.bc_((Object) list, wVar, (Object) gVar, (Object) dVar, i, i24, (byte) 5);
        }
    }

    public static final void G(e6.b8 b8Var, boolean z, boolean z8, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1844843635);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(b8Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.M(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.M(z8) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            boolean z10 = (i24 & 14) == 4;
            Object objBV = bfVar.BV();
            if (z10 || objBV == h9.l.B) {
                objBV = new vv(b8Var, (byte) 23);
                bfVar.CQ(objBV);
            }
            J(z, z8, (p69.b) objBV, bfVar, (i24 >> 3) & 126);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d71.km((Object) b8Var, z, z8, i, (byte) 16);
        }
    }

    public static final void H(e7.b9 b9Var, boolean z, boolean z8, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(403778843);
        int iBC = g51.d.BC(bfVar, z8, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, b9Var, i, i)));
        if (g51.d.JF(bfVar, iBC)) {
            J(z, z8, (p69.b) g51.r.C(bfVar, g51.r.D(iBC, 4), new d72.f5(b9Var, (byte) 21)), bfVar, (iBC >> 3) & 126);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d71.km((Object) b9Var, z, z8, i, (byte) 15);
        }
    }

    public static final void J(boolean z, boolean z8, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1701089722);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.M(z) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.M(z8) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(bVar) ? 256 : 128;
        }
        if (bfVar.C1((i24 & 147) != 146, i24 & 1)) {
            Object[] objArr = new Object[0];
            int i39 = i24 & 14;
            byte b = 4;
            boolean z10 = i39 == 4;
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (z10 || objBV == bsVar) {
                objBV = new k21.bn(b, z);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) j3.b.H(objArr, (p69.b) objBV, bfVar, 0);
            boolean zL = ((i24 & 896) == 256) | bfVar.L(c6Var) | (i39 == 4) | ((i24 & 112) == 32);
            Object objBV2 = bfVar.BV();
            if (zL || objBV2 == bsVar) {
                objBV2 = new d62.bx(z, z8, (Object) bVar, (Object) c6Var, (byte) 10);
                bfVar.CQ(objBV2);
            }
            h9.j.R((p69.b) objBV2, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b7.k(z, z8, bVar, i, (byte) 10);
        }
    }

    public static final void K(e6.b8 b8Var, Object obj, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-43521523);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(b8Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(obj) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            int i39 = i24 & 14;
            boolean z = i39 == 4;
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (z || objBV == bsVar) {
                objBV = new vv(b8Var, (byte) 22);
                bfVar.CQ(objBV);
            }
            p69.b bVar = (p69.b) objBV;
            boolean z8 = i39 == 4;
            Object objBV2 = bfVar.BV();
            if (z8 || objBV2 == bsVar) {
                objBV2 = new vv(b8Var, (byte) 24);
                bfVar.CQ(objBV2);
            }
            p69.b bVar2 = (p69.b) objBV2;
            boolean z10 = i39 == 4;
            Object objBV3 = bfVar.BV();
            if (z10 || objBV3 == bsVar) {
                objBV3 = new vv(b8Var, (byte) 25);
                bfVar.CQ(objBV3);
            }
            M(obj, bVar, bVar2, (p69.b) objBV3, bfVar, (i24 >> 3) & 14);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k21.c(b8Var, obj, i, (byte) 19);
        }
    }

    public static final void L(e7.b9 b9Var, Object obj, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-635126091);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.L(b9Var) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(obj) ? 32 : 16;
        }
        if (bfVar.C1((i24 & 19) != 18, i24 & 1)) {
            int i39 = i24 & 14;
            boolean z = i39 == 4;
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (z || objBV == bsVar) {
                objBV = new d72.f5(b9Var, (byte) 22);
                bfVar.CQ(objBV);
            }
            p69.b bVar = (p69.b) objBV;
            boolean z8 = i39 == 4;
            Object objBV2 = bfVar.BV();
            if (z8 || objBV2 == bsVar) {
                objBV2 = new d72.f5(b9Var, (byte) 23);
                bfVar.CQ(objBV2);
            }
            p69.b bVar2 = (p69.b) objBV2;
            boolean z10 = i39 == 4;
            Object objBV3 = bfVar.BV();
            if (z10 || objBV3 == bsVar) {
                objBV3 = new d72.f5(b9Var, (byte) 24);
                bfVar.CQ(objBV3);
            }
            M(obj, bVar, bVar2, (p69.b) objBV3, bfVar, (i24 >> 3) & 14);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new k21.c(b9Var, obj, i, (byte) 20);
        }
    }

    public static final void M(Object obj, p69.b bVar, p69.b bVar2, p69.b bVar3, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1825414460);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(obj) ? 4 : 2) | i;
        }
        if ((i & 48) == 0) {
            i24 |= bfVar.N(bVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i24 |= bfVar.N(bVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i24 |= bfVar.N(bVar3) ? 2048 : 1024;
        }
        if (bfVar.C1((i24 & 1171) != 1170, i24 & 1)) {
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            Object obj2 = objBV;
            if (objBV == bsVar) {
                m3.cf cfVar = new m3.cf();
                cfVar.B = obj;
                bfVar.CQ(cfVar);
                obj2 = cfVar;
            }
            m3.cf cfVar2 = (m3.cf) obj2;
            boolean zN = ((i24 & 7168) == 2048) | bfVar.N(cfVar2) | bfVar.N(obj) | ((i24 & 896) == 256) | ((i24 & 112) == 32);
            Object objBV2 = bfVar.BV();
            if (zN || objBV2 == bsVar) {
                objBV2 = new ck((Object) cfVar2, obj, (Object) bVar2, (Object) bVar, (Object) bVar3, (byte) 0);
                bfVar.CQ(objBV2);
            }
            h9.j.R((p69.b) objBV2, bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new xx(obj, bVar, bVar2, bVar3, i, (byte) 26);
        }
    }

    public static final void N(e6.b8 b8Var, Object obj, h9.c6 c6Var, boolean z, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(767539859);
        int iC6 = g51.d.C6(bfVar, z, i, i24, g51.d.BB(bfVar, c6Var, i, g51.d.G7(bfVar, obj, i, g51.d.F(bfVar, b8Var, i, i))));
        if (g51.d.JC(bfVar, iC6)) {
            if ((i24 & 8) != 0) {
                z = false;
            }
            byte b = 4;
            boolean zD = g51.r.D(iC6, 4) | bfVar.L(obj) | g51.r.D(iC6, 2048);
            Object objBV = bfVar.BV();
            if (zD || objBV == h9.l.B) {
                objBV = h9.dl.C(new j88.cw(b8Var, obj, z, b));
                bfVar.CQ(objBV);
            }
            boolean zBooleanValue = ((Boolean) ((h9.dq) objBV).getValue()).booleanValue();
            h9.j.R((p69.b) g51.r.C(bfVar, g51.r.D(iC6, 256) | bfVar.M(zBooleanValue), new cw6(c6Var, zBooleanValue, (byte) 26)), bfVar);
            h9.j.J(c6Var, (p69.g) g51.r.C(bfVar, g51.r.D(iC6, 256), new ml(c6Var, (byte) 6)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i62.cg((Object) b8Var, obj, (Object) c6Var, z, i, i24, (byte) 15);
        }
    }

    public static final p51.k P(List list, p69.g gVar) {
        p51.k kVar;
        Iterator it = list.iterator();
        do {
            kVar = null;
            if (!it.hasNext()) {
                break;
            }
            c9 c9Var = (c9) it.next();
            Integer num = (Integer) gVar.invoke(c9Var.B);
            if (num != null) {
                kVar = new p51.k(Integer.valueOf(num.intValue()), Integer.valueOf(c9Var.C));
            }
        } while (kVar == null);
        return kVar;
    }

    public static final boolean Q(e6.b8 b8Var) {
        return (b8Var.Z().C() <= 0 || b8Var.N() || b8Var.P()) ? false : true;
    }

    public static final boolean R(e6.b8 b8Var) {
        return b8Var.Z().C() > 0 && !b8Var.P();
    }

    public static final p51.k S(e6.b8 b8Var) {
        return new p51.k(Integer.valueOf(((h9.cf) b8Var.G.C).N()), Integer.valueOf(((h9.cf) b8Var.G.D).N()));
    }

    public static final ArrayList T(e6.b8 b8Var) {
        Object next;
        e6.s sVarZ = b8Var.Z();
        c48.d dVar = b8Var.G;
        List listM = sVarZ.M();
        Integer numB8 = B8(b8Var.Z());
        Iterator it = listM.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            int index = ((e6.n) next).getIndex();
            if (numB8 != null && index == numB8.intValue()) {
                break;
            }
        }
        e6.n nVar = (e6.n) next;
        if (nVar == null || nVar.getIndex() != ((h9.cf) dVar.C).N() || Math.max(0, -nVar.getOffset()) != ((h9.cf) dVar.D).N()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM) {
            if (((e6.n) obj).getIndex() >= nVar.getIndex()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p52.b3.B5(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            e6.n nVar2 = (e6.n) obj2;
            arrayList2.add(new c9(nVar2.getKey(), -nVar2.getOffset()));
        }
        return arrayList2;
    }

    public static final boolean V(e6.b8 b8Var) {
        if (!b8Var.N() || b8Var.P()) {
            return false;
        }
        Integer numB8 = B8(b8Var.Z());
        return numB8 != null && numB8.intValue() == ((h9.cf) b8Var.G.C).N();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004e  */
    public static final void W(e6.b8 b8Var, Object obj, int i) {
        Object next;
        boolean z;
        e6.s sVarZ = b8Var.Z();
        Iterator it = sVarZ.M().iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (!p70.q.H(((e6.n) next).getKey(), obj));
        e6.n nVar = (e6.n) next;
        if (nVar != null) {
            e6.n nVar2 = (e6.n) p52.b2.CC(sVarZ.M());
            if (nVar2.getIndex() == sVarZ.C() - 1) {
                z = nVar2.getOffset() + nVar2.C() <= sVarZ.J();
            }
            if (((h9.cf) b8Var.G.C).N() >= nVar.getIndex() - i || (z && b8Var.N())) {
                b8Var.B(nVar.getIndex() - i, -nVar.getOffset());
            }
        }
    }

    public static final void X(e6.b8 b8Var) {
        c48.d dVar = b8Var.G;
        b8Var.B(((h9.cf) dVar.C).N(), ((h9.cf) dVar.D).N());
    }

    public static final j6.w Z(j6.w wVar) {
        j93.b4.B.getClass();
        return k0.l.D(wVar, j93.b3.L);
    }
}
