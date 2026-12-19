package k67;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.text.Annotation;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.text.style.URLSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f0 {
    public static p51.k B;

    public static final n4.l B(g35.m mVar, h9.m mVar2, int i) {
        return P(fq.C9(mVar, mVar2, i & 14), null, null, mVar2, 3);
    }

    public static final n4.l C(int i, List list, n4.bp bpVar, CharSequence[] charSequenceArr, h9.m mVar, int i24, int i39) {
        if ((i39 & 4) != 0) {
            bpVar = null;
        }
        return P(Q(i, (CharSequence[]) Arrays.copyOf(charSequenceArr, charSequenceArr.length), (CharSequence[]) list.toArray(new String[0]), mVar), bpVar, null, mVar, 2);
    }

    public static final n4.l D(g35.m mVar, CharSequence[] charSequenceArr, k3.b1 b1Var, h9.m mVar2, int i, int i24) {
        if ((i24 & 4) != 0) {
            b1Var = null;
        }
        return P(fq.CB(mVar, (CharSequence[]) Arrays.copyOf(charSequenceArr, charSequenceArr.length), mVar2, i & 14), null, b1Var, mVar2, 1);
    }

    public static h9.bm F(Context context) {
        p51.k kVar = B;
        if (kVar != null) {
            Context context2 = (Context) kVar.CF;
            h9.bm bmVar = (h9.bm) kVar.CG;
            if (context2 == context) {
                return bmVar;
            }
        }
        byte b = 0;
        h9.cf cfVar = new h9.cf(0);
        b08.b8 b8Var = new b08.b8(cfVar, (byte) 8);
        p90.b4 b4Var = g12.f.C;
        if (b4Var == null) {
            p98.f fVar = p90.bm.B;
            b4Var = p98.d.CG;
        }
        p90.b9.K(b4Var).execute(new fr(context, b8Var, b));
        B = new p51.k(context, cfVar);
        return cfVar;
    }

    public static final int G(String str, int i) {
        int i24;
        int i39 = 0;
        for (int i100 = 0; i100 < i; i100++) {
            if (i39 >= str.length()) {
                return -1;
            }
            int i101 = 1;
            if (Character.isHighSurrogate(str.charAt(i39)) && (i24 = i39 + 1) < str.length() && Character.isLowSurrogate(str.charAt(i24))) {
                i101 = 2;
            }
            i39 += i101;
        }
        return i39;
    }

    public static final n4.l H(n4.l lVar, int i) {
        String str = lVar.CG;
        char[] charArray = str.toCharArray();
        charArray.getClass();
        for (n4.j jVar : lVar.B(str.length())) {
            int i24 = jVar.D;
            int i39 = jVar.C;
            if (i24 - i39 <= i) {
                while (i39 < i24) {
                    if (charArray[i39] == ' ') {
                        charArray[i39] = 160;
                    }
                    i39++;
                }
            }
        }
        String str2 = new String(charArray);
        if (str2.equals(str)) {
            return lVar;
        }
        ArrayList arrayList = new ArrayList();
        n4.h hVar = new n4.h(lVar);
        ArrayList arrayList2 = hVar.CH;
        int size = arrayList2.size();
        for (int i100 = 0; i100 < size; i100++) {
            n4.j jVarB = ((n4.g) arrayList2.get(i100)).B(Integer.MIN_VALUE);
            arrayList.add(jVarB);
            arrayList2.set(i100, new n4.g(jVarB.C, jVarB.D, jVarB.B, jVarB.F));
        }
        hVar.T();
        return new n4.l(str2, arrayList);
    }

    public static final float K(float f, float f22) {
        float f59 = (f - f22) + 0.0f;
        if (f59 < 0.0f) {
            return 0.0f;
        }
        return f59;
    }

    public static final Object L(p69.b bVar, p69.g gVar, p69.j jVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h0.ct.M(0, bfVar);
        }
        h9.cf cfVar = (h9.cf) objBV;
        bfVar.C8(-973358390, Integer.valueOf(cfVar.N()));
        Object objInvoke = jVar.invoke(bfVar, 0);
        bfVar.Z(false);
        h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
        h9.c6 c6VarBS2 = h9.j.BS(gVar, bfVar);
        h9.j.L(bfVar, objInvoke, (p69.j) g51.r.C(bfVar, bfVar.L(c6VarBS2) | bfVar.N(objInvoke) | bfVar.L(c6VarBS), new fh(objInvoke, c6VarBS2, c6VarBS, cfVar)));
        return objInvoke;
    }

    public static final fv M(p69.b bVar, p69.b bVar2, p69.b bVar3, h9.m mVar, int i, int i24) {
        int i39 = i24 & 4;
        h9.bs bsVar = h9.l.B;
        if (i39 != 0) {
            h9.bf bfVar = (h9.bf) mVar;
            Object objBV = bfVar.BV();
            if (objBV == bsVar) {
                objBV = new d37.db((byte) 26);
                bfVar.CQ(objBV);
            }
            bVar3 = (p69.b) objBV;
        }
        h9.cj cjVarB7 = bc_.B7(mVar);
        boolean zB3 = k61.w.B3(mVar);
        h9.c6 c6VarBS = h9.j.BS(bVar, mVar);
        h9.c6 c6VarBS2 = h9.j.BS(bVar2, mVar);
        h9.c6 c6VarBS3 = h9.j.BS(bVar3, mVar);
        h9.bf bfVar2 = (h9.bf) mVar;
        boolean zL = bfVar2.L(cjVarB7);
        Object objBV2 = bfVar2.BV();
        if (zL || objBV2 == bsVar) {
            objBV2 = new fv(new j25.dg(cjVarB7, (byte) 17), zB3, new k59.gj(c6VarBS, (byte) 11), new k59.gj(c6VarBS2, (byte) 12), new k59.gj(c6VarBS3, (byte) 13));
            bfVar2.CQ(objBV2);
        }
        fv fvVar = (fv) objBV2;
        boolean zL2 = bfVar2.L(cjVarB7) | bfVar2.L(c6VarBS3) | bfVar2.L(fvVar);
        Object objBV3 = bfVar2.BV();
        if (zL2 || objBV3 == bsVar) {
            objBV3 = new g32.b((Object) cjVarB7, (Object) c6VarBS3, (Object) fvVar, (p58.f) null, (byte) 28);
            bfVar2.CQ(objBV3);
        }
        h9.j.L(bfVar2, fvVar, (p69.j) objBV3);
        boolean zL3 = bfVar2.L(c6VarBS) | bfVar2.L(fvVar);
        Object objBV4 = bfVar2.BV();
        if (zL3 || objBV4 == bsVar) {
            objBV4 = new h35.n(c6VarBS, fvVar, null, (byte) 28);
            bfVar2.CQ(objBV4);
        }
        h9.j.L(bfVar2, fvVar, (p69.j) objBV4);
        return fvVar;
    }

    public static final p69.b N(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Activity activity = (Activity) bfVar.Q(b7.s.B);
        Context applicationContext = ((Context) bfVar.Q(m4.bf.C)).getApplicationContext();
        boolean zL = bfVar.L(activity) | bfVar.L(applicationContext);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new k59.bg(applicationContext, activity, (byte) 13);
            bfVar.CQ(objBV);
        }
        return (p69.b) objBV;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0130  */
    public static final n4.l P(fp fpVar, n4.bp bpVar, k3.b1 b1Var, h9.m mVar, int i) {
        n4.bh bhVarB;
        n4.bh bhVar;
        long jCJ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-865696648);
        if ((i & 1) != 0) {
            bpVar = null;
        }
        if ((i & 2) != 0) {
            b1Var = null;
        }
        if (fpVar.C.isEmpty()) {
            n4.l lVar = new n4.l(fpVar.B);
            bfVar.Z(false);
            return lVar;
        }
        j93.b3 b3Var = j93.b4.B;
        j93.x xVarB = j93.b4.B(bfVar);
        j93.b9 b9Var = (j93.b9) bfVar.Q(j93.d8.F);
        n4.v vVarB0 = k54.g.B0(bfVar);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        n4.bp bpVar2 = bpVar;
        if (bpVar == null) {
            bfVar.CD(1289205640);
            bhVarB = gq.B(bfVar);
            bfVar.Z(false);
        } else {
            bfVar.CD(1289206813);
            bfVar.Z(false);
            bhVarB = bpVar2.B;
        }
        n4.bp bpVar3 = new n4.bp(bhVarB, j93.cg.B, bpVar != null ? bpVar2.D : null, bpVar != null ? bpVar2.F : null);
        for (dx dxVar : fpVar.C) {
            if (dxVar == null) {
                o80.k.X();
                return null;
            }
            if (dxVar instanceof dt) {
                arrayList.add(dxVar);
            } else if (dxVar instanceof dw) {
                arrayList2.add(dxVar);
            } else {
                arrayList3.add(dxVar);
            }
        }
        n4.h hVar = new n4.h(fpVar.B.length());
        hVar.K(fpVar.B);
        int size = arrayList.size();
        int i24 = 0;
        while (i24 < size) {
            Object obj = arrayList.get(i24);
            i24++;
            dt dtVar = (dt) obj;
            int i39 = dtVar.D;
            int i100 = dtVar.F;
            if (p79.b5.BX(dtVar.B, "textColor")) {
                String str = dtVar.C;
                int iHashCode = str.hashCode();
                if (iHashCode == -1516680682) {
                    if (!str.equals("textTintOrange")) {
                        p99.d.B3("Unknown color value: ".concat(str));
                        return null;
                    }
                    jCJ = xVarB.B.CJ();
                    if (b1Var != null) {
                        jCJ = b1Var.B;
                    }
                    hVar.F(new n4.bh(jCJ, 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65534), i39, i100);
                } else if (iHashCode != 48625) {
                    if (iHashCode != 1059365663 || !str.equals("claudeClay")) {
                        p99.d.B3("Unknown color value: ".concat(str));
                        return null;
                    }
                    p51.f fVar = j93.bm.B;
                    xVarB.B0.getClass();
                    j93.f.C.getClass();
                    j93.d dVar = j93.d.B;
                    jCJ = -10846308545855488L;
                    if (b1Var != null) {
                        jCJ = b1Var.B;
                    }
                    hVar.F(new n4.bh(jCJ, 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65534), i39, i100);
                } else {
                    if (!str.equals("100")) {
                        p99.d.B3("Unknown color value: ".concat(str));
                        return null;
                    }
                    jCJ = xVarB.B.DR();
                    if (b1Var != null) {
                        jCJ = b1Var.B;
                    }
                    hVar.F(new n4.bh(jCJ, 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65534), i39, i100);
                }
            } else if (!p79.b5.BX(dtVar.B, "fontFamily")) {
                hVar.D(i39, dtVar.B, dtVar.C, i100);
            } else {
                if (!p70.q.H(dtVar.C, "code")) {
                    p99.d.B3(e8.l.W("Unknown fontFamily value: ", dtVar.C));
                    return null;
                }
                if (b9Var == null) {
                    p99.d.B3("A fontFamily annotation needs ClaudeTheme's typography");
                    return null;
                }
                hVar.F((n4.bh) b9Var.W.C.M, i39, i100);
            }
        }
        int size2 = arrayList2.size();
        int i101 = 0;
        while (i101 < size2) {
            Object obj2 = arrayList2.get(i101);
            i101++;
            dw dwVar = (dw) obj2;
            hVar.C(new n4.s(dwVar.B, bpVar3, vVarB0), dwVar.C, dwVar.D);
            hVar.F(new n4.bh(0L, 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, o5.n.D, (k3.c0) null, 61439), dwVar.C, dwVar.D);
        }
        int size3 = arrayList3.size();
        int i102 = 0;
        while (i102 < size3) {
            Object obj3 = arrayList3.get(i102);
            i102++;
            dv dvVar = (dv) obj3;
            boolean z = dvVar.B;
            if (z && dvVar.C) {
                bhVar = new n4.bh(0L, 0L, n8.b2.CP, new n8.v(1), (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65523);
            } else if (dvVar.C) {
                bhVar = new n4.bh(0L, 0L, (n8.b2) null, new n8.v(1), (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65527);
            } else {
                bhVar = z ? new n4.bh(0L, 0L, n8.b2.CP, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65531) : new n4.bh(0L, 0L, (n8.b2) null, (n8.v) null, (n8.w) null, (n8.p) null, (String) null, 0L, (o5.b) null, (o5.s) null, (o1.c) null, 0L, (o5.n) null, (k3.c0) null, 65535);
            }
            hVar.F(bhVar, dvVar.D, dvVar.F);
        }
        n4.l lVarT = hVar.T();
        bfVar.Z(false);
        return lVarT;
    }

    public static final fp Q(int i, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, h9.m mVar) {
        h9.b0 b0Var = m4.bf.D;
        h9.bf bfVar = (h9.bf) mVar;
        Resources resources = (Resources) bfVar.Q(b0Var);
        CharSequence text = ((Resources) bfVar.Q(b0Var)).getText(i);
        text.getClass();
        if (g7.B.B(text)) {
            String resourceEntryName = resources.getResourceEntryName(i);
            resourceEntryName.getClass();
            g7.B(g7.C(resourceEntryName, text));
        }
        try {
            return R(text, charSequenceArr, charSequenceArr2);
        } catch (IllegalArgumentException e) {
            String resourceEntryName2 = resources.getResourceEntryName(i);
            resourceEntryName2.getClass();
            g7.D(g7.C(resourceEntryName2, text), e);
            fp fpVar = (fp) fq.B5(R(text, null, null), charSequenceArr, false).CG;
            List<Object> list = fpVar.C;
            ArrayList arrayList = new ArrayList();
            for (Object objB38 : list) {
                if (objB38 instanceof dw) {
                    dw dwVar = (dw) objB38;
                    b05.b6 b6VarB5 = fq.B5(new fp(dwVar.B, p52.b9.CF), charSequenceArr2, false);
                    objB38 = b6VarB5.CF ? null : dw.B38(dwVar, ((fp) b6VarB5.CG).B, 0, 0, 6);
                }
                if (objB38 != null) {
                    arrayList.add(objB38);
                }
            }
            return new fp(fpVar.B, arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00ba  */
    public static final fp R(CharSequence charSequence, CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2) {
        List listJ;
        boolean z;
        if (charSequenceArr != null) {
            charSequence = TextUtils.expandTemplate(charSequence, (CharSequence[]) Arrays.copyOf(charSequenceArr, charSequenceArr.length));
        }
        String string = charSequence.toString();
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            p53.d dVarP = p52.v.P();
            Object[] spans = spanned.getSpans(0, spanned.length(), Annotation.class);
            spans.getClass();
            for (Object obj : spans) {
                Annotation annotation = (Annotation) obj;
                String key = annotation.getKey();
                key.getClass();
                String value = annotation.getValue();
                value.getClass();
                dVarP.add(new dt(spanned.getSpanStart(annotation), key, value, spanned.getSpanEnd(annotation)));
            }
            Object[] spans2 = spanned.getSpans(0, spanned.length(), URLSpan.class);
            spans2.getClass();
            for (Object obj2 : spans2) {
                URLSpan uRLSpan = (URLSpan) obj2;
                String url = uRLSpan.getURL();
                if (charSequenceArr2 != null) {
                    url = TextUtils.expandTemplate(url, (CharSequence[]) Arrays.copyOf(charSequenceArr2, charSequenceArr2.length)).toString();
                }
                url.getClass();
                dVarP.add(new dw(url, spanned.getSpanStart(uRLSpan), spanned.getSpanEnd(uRLSpan)));
            }
            Object[] spans3 = spanned.getSpans(0, spanned.length(), StyleSpan.class);
            spans3.getClass();
            for (Object obj3 : spans3) {
                StyleSpan styleSpan = (StyleSpan) obj3;
                boolean z8 = true;
                if (styleSpan.getStyle() != 1) {
                    z = styleSpan.getStyle() == 3;
                }
                if (styleSpan.getStyle() != 2 && styleSpan.getStyle() != 3) {
                    z8 = false;
                }
                dVarP.add(new dv(spanned.getSpanStart(styleSpan), spanned.getSpanEnd(styleSpan), z, z8));
            }
            listJ = p52.v.J(dVarP);
        } else {
            listJ = p52.b9.CF;
        }
        return new fp(string, listJ);
    }

    public static final n4.l S(String str, List list, n4.bh bhVar) {
        int iG;
        StringBuilder sb = new StringBuilder(16);
        ArrayList arrayListX = z7.d.X();
        new ArrayList();
        sb.append(str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p76.n nVar = (p76.n) it.next();
            boolean zIsEmpty = nVar.isEmpty();
            int i = nVar.CG;
            int i24 = nVar.CF;
            if (!zIsEmpty && i24 >= 0 && i < sb.length() && (iG = G(str, i + 1)) >= 0) {
                arrayListX.add(new n4.g(G(str, i24), iG, 8, bhVar, null));
            }
        }
        String string = sb.toString();
        ArrayList arrayList = new ArrayList(arrayListX.size());
        int size = arrayListX.size();
        for (int i39 = 0; i39 < size; i39++) {
            arrayList.add(((n4.g) arrayListX.get(i39)).B(sb.length()));
        }
        return new n4.l(string, arrayList);
    }

    public static final n4.l T(String str, String str2, n4.bh bhVar) {
        n4.h hVar = new n4.h();
        int iD4 = p79.x.D4(str, str2, 0, 6);
        if (iD4 < 0) {
            hVar.K(str);
        } else {
            hVar.J(str, 0, iD4);
            int iS = hVar.S(bhVar);
            try {
                hVar.J(str, iD4, str2.length() + iD4);
                hVar.P(iS);
                hVar.J(str, iD4 + str2.length(), str.length());
            } catch (Throwable th) {
                hVar.P(iS);
                throw th;
            }
        }
        return hVar.T();
    }
}
