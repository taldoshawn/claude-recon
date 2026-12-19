package j84;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.icu.util.ULocale;
import android.view.View;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Currency;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zf {
    public static final void B(final d09.dz dzVar, final l2 l2Var, final e4.cz czVar, final float f, final float f22, final j6.w wVar, final d44.w wVar2, h9.m mVar, final int i, final int i24) {
        h9.ct ctVarB5;
        p69.j jVar;
        int iC5;
        String str;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2085834128);
        int iDM = g51.d.DM(bfVar, wVar2, i, i24, g51.d.D5(bfVar, wVar, i, i24, g51.d.C7(bfVar, f22, i, g51.d.BQ(bfVar, f, i, g51.d.BB(bfVar, czVar, i, g51.d.V(bfVar, l2Var, i, g51.d.F(bfVar, dzVar, i, i)))))));
        if (g51.d.JD(bfVar, iDM)) {
            int i39 = i24 & 32;
            j6.s sVar = j6.s.CF;
            if (i39 != 0) {
                wVar = sVar;
            }
            if ((i24 & 64) != 0) {
                wVar2 = null;
            }
            boolean z = ((o6.d) bfVar.Q(m4.cm.H)).D7() > 1.3f;
            j93.b3 b3Var = j93.b4.B;
            n4.bs bsVar = j93.b4.D(bfVar).W.B.K;
            n4.bs bsVarB = n4.bs.B(bsVar, 0L, 0L, null, null, null, "tnum", 0L, null, null, 0, 0, 0L, null, null, null, 0, 0, 16777151);
            if (z) {
                bfVar.CD(-1263116856);
                iC5 = nm.C6(bfVar);
            } else {
                bfVar.CD(-1263115898);
                iC5 = nm.C5(bfVar);
            }
            bfVar.Z(false);
            cm1 cm1VarCG = CG(dzVar, l2Var, bfVar, iDM & 126);
            String str2 = cm1VarCG.B;
            i9.d dVarG = i9.k.G(-715393772, new ml(dzVar, bsVar, (byte) 8), bfVar);
            i9.d dVarG2 = i9.k.G(-1263858569, new xx(dzVar, str2, bsVarB, iC5, cm1VarCG), bfVar);
            ql qlVarCK = h9.CK(bfVar);
            j6.w wVarBB = e4.q.BB(e4.q.B5(e4.dn.H(sVar, 1.0f), czVar), 0.0f, f, 0.0f, 0.0f, 13);
            j6.w wVarTS = h9.BN(sVar, qlVarCK.C(f22), 0.0f, false, 0.0f, 12).TS(qlVarCK.C).TS(wVar);
            String str3 = dzVar.B;
            if (!kl.Z(dzVar.C) || (str = dzVar.H) == null) {
                str = cm1VarCG.D;
            }
            j6.w wVarCR = h9.CR(wVarTS, str3, str, new String[0], bfVar, 0);
            if (wVar2 == null) {
                bfVar.CD(-501001998);
                G(432, bfVar, dVarG, dVarG2, wVarBB.TS(wVarCR), z);
                bfVar.Z(false);
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: j84.bd9
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        p51.b2 b2Var = p51.b2.B;
                        int i100 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i100 | 1);
                                zf.B(dzVar, l2Var, czVar, f, f22, wVar, wVar2, (h9.m) obj, iC2, i24);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i100 | 1);
                                zf.B(dzVar, l2Var, czVar, f, f22, wVar, wVar2, (h9.m) obj, iC3, i24);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                bfVar.CD(-500909742);
                bfVar.Z(false);
                float fB4 = B4(4.0f, bfVar);
                boolean zH = bfVar.H(fB4) | bfVar.M(z);
                Object objBV = bfVar.BV();
                byte b44 = 1;
                if (zH || objBV == h9.l.B) {
                    objBV = new h14.m(z, fB4, b44);
                    bfVar.CQ(objBV);
                }
                g51.h.B(bfVar, wVarBB, (m1.c7) objBV);
                G(432, bfVar, dVarG, dVarG2, wVarCR, z);
                H(wVar2, bsVar, bfVar, (iDM >> 18) & 14);
                bfVar.Z(true);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b56 = 1;
            jVar = new p69.j() { // from class: j84.bd9
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b56;
                    p51.b2 b2Var = p51.b2.B;
                    int i100 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i100 | 1);
                            zf.B(dzVar, l2Var, czVar, f, f22, wVar, wVar2, (h9.m) obj, iC2, i24);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i100 | 1);
                            zf.B(dzVar, l2Var, czVar, f, f22, wVar, wVar2, (h9.m) obj, iC3, i24);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x004a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0055 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x008c A[RETURN] */
    public static final int B0(d09.ch chVar) {
        if (chVar instanceof d09.cd) {
            if (((d09.cd) chVar).B != null) {
                return 1;
            }
            return 3;
        }
        if (chVar instanceof d09.c9) {
            if (((d09.c9) chVar).B != null) {
                return 1;
            }
            return 3;
        }
        if (chVar instanceof d09.c6) {
            if (((d09.c6) chVar).B != null) {
                return 1;
            }
            return 3;
        }
        if (chVar instanceof d09.c7) {
            if (((d09.c7) chVar).G != null) {
                return 1;
            }
            return 3;
        }
        if (chVar instanceof d09.dg) {
            if (((d09.dg) chVar).C != null) {
                return 1;
            }
            return 2;
        }
        if (chVar instanceof d09.cg) {
            d09.cg cgVar = (d09.cg) chVar;
            if (cgVar.B == null) {
                if (cgVar.B39()) {
                    return 2;
                }
                return 3;
            }
            return 1;
        }
        if (chVar instanceof d09.hm) {
            if (!((d09.hm) chVar).D) {
                return 1;
            }
        } else {
            if ((chVar instanceof d09.cc) || (chVar instanceof d09.h5) || (chVar instanceof d09.hh)) {
                return 1;
            }
            if (chVar instanceof d09.cb) {
                return 2;
            }
            if (!(chVar instanceof d09.c8) && !(chVar instanceof d09.f7) && !(chVar instanceof d09.d4) && !(chVar instanceof d09.f2) && !(chVar instanceof d09.ft) && !(chVar instanceof d09.cq) && !(chVar instanceof d09.jd) && !p70.q.H(chVar, d09.cf.INSTANCE)) {
                o80.k.X();
                return 0;
            }
        }
        return 3;
    }

    public static final j6.w B1(j6.w wVar, String str, h9.m mVar, int i) {
        String strCM;
        h9.bf bfVar = (h9.bf) mVar;
        if (str == null) {
            bfVar.CD(-1570758999);
            bfVar.Z(false);
            strCM = null;
        } else {
            bfVar.CD(1196256344);
            strCM = CM(str, bfVar);
            bfVar.Z(false);
        }
        return k56.cr.G(wVar, strCM);
    }

    public static final void B2(h4 h4Var, Map map, int i, j81.mc mcVar) {
        p51.k kVar;
        Iterator it = map.entrySet().iterator();
        do {
            kVar = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            Object objInvoke = mcVar.invoke(key);
            if (((Number) objInvoke).intValue() < 0) {
                objInvoke = null;
            }
            Integer num = (Integer) objInvoke;
            if (num != null) {
                kVar = new p51.k(Integer.valueOf(num.intValue()), Integer.valueOf(iIntValue));
            }
        } while (kVar == null);
        if (kVar == null) {
            return;
        }
        h4Var.B(((Number) kVar.CF).intValue(), i - ((Number) kVar.CG).intValue());
    }

    public static final k3.bd B3(byte[] bArr, int i, k3.bd bdVar) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (bdVar != null) {
            int width = ((k3.g) bdVar).B.getWidth();
            int i24 = options.outWidth;
            if (width == i24 && i24 - i < 64) {
                return bdVar;
            }
        }
        int length = bArr.length;
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inSampleSize = Integer.highestOneBit(options.outWidth / i);
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length, options2);
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        if (bitmapDecodeByteArray.getWidth() - i < 64) {
            return new k3.g(bitmapDecodeByteArray);
        }
        int height = (bitmapDecodeByteArray.getHeight() * i) / bitmapDecodeByteArray.getWidth();
        if (height < 1) {
            height = 1;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, i, height, true);
        bitmapDecodeByteArray.recycle();
        bitmapCreateScaledBitmap.getClass();
        return new k3.g(bitmapCreateScaledBitmap);
    }

    public static final float B4(float f, h9.m mVar) {
        j93.b3 b3Var = j93.b4.B;
        return ((o6.h) h0.ct.BB(0.0f, new o6.h((f - BR(j93.b4.D(mVar).W.B.K, mVar).C) + 0.0f))).CF;
    }

    public static final float B5(int i, int i24, h9.bf bfVar, int i39) {
        bfVar.CD(761763674);
        p51.k kVarB6 = B6(i, i24, bfVar);
        if (kVarB6 == null) {
            bfVar.Z(false);
            return 0.0f;
        }
        o6.h hVar = (o6.h) kVarB6.CF;
        float f = ((o6.h) kVarB6.CG).CF;
        o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
        float fD1 = dVar.D1((hVar != null ? dVar.BX(hVar.CF) : 0) + dVar.BX(f));
        bfVar.Z(false);
        return fD1;
    }

    public static final p51.k B6(int i, int i24, h9.m mVar) {
        n4.bs bsVar;
        th thVarBR;
        boolean zBD;
        p51.k kVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(484926191);
        int iX = d2.fn.X(i);
        if (iX == 0) {
            bfVar.CD(138785513);
            j93.b3 b3Var = j93.b4.B;
            bsVar = j93.b4.D(bfVar).W.B.K;
            bfVar.Z(false);
        } else if (iX == 1) {
            bfVar.CD(138787492);
            j93.b3 b3Var2 = j93.b4.B;
            bsVar = j93.b4.D(bfVar).W.B.N;
            bfVar.Z(false);
        } else if (iX != 2) {
            bfVar.CD(7519357);
            bfVar.Z(false);
            bsVar = null;
        } else {
            bfVar.CD(138788499);
            bsVar = j93.b4.D(bfVar).W.B.V;
            bfVar.Z(false);
        }
        if (bsVar == null) {
            bfVar.CD(-1833711753);
            bfVar.Z(false);
            thVarBR = null;
        } else {
            bfVar.CD(-1833711752);
            thVarBR = BR(bsVar, bfVar);
            bfVar.Z(false);
        }
        float f = 0.0f;
        if (i == 3 && thVarBR != null) {
            f = 0.0f + (thVarBR.B / 2.0f);
        }
        if (i24 == 1) {
            bfVar.CD(-2137342370);
            zBD = k26.h.BJ(bfVar).BD();
            bfVar.Z(false);
        } else {
            bfVar.CD(-1833102793);
            bfVar.Z(false);
            zBD = false;
        }
        if (zBD) {
            p51.k kVar2 = new p51.k(null, new o6.h(f));
            if (o6.h.D(f, 0.0f) <= 0) {
                kVar2 = null;
            }
            bfVar.Z(false);
            return kVar2;
        }
        j93.b3 b3Var3 = j93.b4.B;
        th thVarBR2 = BR(j93.b4.D(bfVar).W.B.K, bfVar);
        float f22 = ((thVarBR != null ? thVarBR.G : 0.0f) - f) + 0.0f;
        if (i24 != 3 || i == 2) {
            kVar = new p51.k(null, h0.ct.BB(0.0f, new o6.h((((32.0f - f22) + 0.0f) - (i24 != 1 ? thVarBR2.D : 0.0f)) + 0.0f)));
        } else {
            kVar = new p51.k(h0.ct.BB(0.0f, new o6.h((((24.0f - ((thVarBR2.F / 2.0f) + 0.0f)) + 0.0f) - thVarBR2.D) + 0.0f)), h0.ct.BB(0.0f, new o6.h((24.0f - f22) + 0.0f)));
        }
        bfVar.Z(false);
        return kVar;
    }

    public static final float B7(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(1242931078);
        bk5 bk5VarDH = jh.DH(bfVar);
        float fB = j93.d9.B(bk5VarDH.D, bfVar) + j93.d9.B(bk5VarDH.B, bfVar) + jh.CB + 0.0f + 0.0f;
        bfVar.Z(false);
        return fB;
    }

    public static final float B8(f0.b8 b8Var, int i, int i24) {
        float fN = ((h9.cf) b8Var.G.CH).N() + b8Var.B1();
        float fMin = (b8Var.B3().C + b8Var.B3().D) * Math.min(Math.abs(fN - i), Math.abs(fN - i24));
        if (fMin < 0.5f) {
            return 0.0f;
        }
        return fMin;
    }

    public static final float B9(f0.b8 b8Var) {
        if (!b8Var.P.G()) {
            b16.b9 b9Var = b8Var.G;
            return B8(b8Var, ((h9.cf) b9Var.CH).N(), ((h9.cf) b9Var.CH).N());
        }
        j4.l lVarB = j4.k.B();
        p69.g gVarG = lVarB != null ? lVarB.G() : null;
        j4.l lVarC = j4.k.C(lVarB);
        try {
            int iB8 = b8Var.B8();
            j4.k.F(lVarB, lVarC, gVarG);
            j4.l lVarB2 = j4.k.B();
            p69.g gVarG2 = lVarB2 != null ? lVarB2.G() : null;
            j4.l lVarC2 = j4.k.C(lVarB2);
            try {
                return B8(b8Var, iB8, b8Var.B9());
            } finally {
                j4.k.F(lVarB2, lVarC2, gVarG2);
            }
        } catch (Throwable th) {
            j4.k.F(lVarB, lVarC, gVarG);
            throw th;
        }
    }

    public static final float BB(d09.ch chVar, d09.ch chVar2, boolean z, cn0 cn0Var, h9.bf bfVar, int i, int i24) {
        if ((i24 & 4) != 0) {
            z = false;
        }
        float fC4 = C4(chVar2, chVar, z, bfVar);
        float fBK = BK(chVar, chVar2, z, bfVar);
        o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
        return dVar.D1(((dVar.BX(C7(chVar, chVar2, z, cn0Var)) + dVar.BX(jh.BR)) + dVar.BX(fC4)) - dVar.BX(fBK));
    }

    public static final n1.v BC(n1.b0 b0Var) {
        try {
            return b0Var.P();
        } catch (IllegalStateException e) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            if (p79.x.CF(message, "unmergeable", false)) {
                return null;
            }
            throw e;
        }
    }

    public static final boolean BD(j81.nz nzVar, j81.p3 p3Var) {
        int i = p3Var.C;
        int iOrdinal = nzVar.ordinal();
        int i24 = p3Var.D;
        if (iOrdinal != 0) {
            return i24 <= i * 25;
        }
        return (((float) i24) / ((float) i)) - 0.20960699f <= 1.2f;
    }

    public static final j6.w BF(j6.w wVar, String str, h9.m mVar, int i) {
        String strCM;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-1569624523);
        if (str == null) {
            bfVar.CD(-1375140941);
            bfVar.Z(false);
            strCM = null;
        } else {
            bfVar.CD(-875643378);
            strCM = CM(str, bfVar);
            bfVar.Z(false);
        }
        if (strCM == null) {
            bfVar.Z(false);
            return wVar;
        }
        j6.w wVarC = n1.x.C(wVar, false, (p69.g) g51.r.C(bfVar, bfVar.L(strCM), new g1(strCM, (byte) 17)));
        bfVar.Z(false);
        return wVarC;
    }

    public static final String BG(Map map, j83.n4 n4Var, h9.m mVar, int i) {
        return C9(map, n4Var != null ? j77.cm.B3(n4Var) : f56.bb.UnreadUnchecked, R.string._0_resource_name_obfuscated_res_0x7f1412db, mVar, 0);
    }

    public static final boolean BH(h4 h4Var, boolean z) {
        int iF = (int) (h4Var.K().F() >> 32);
        List<h2> listM = h4Var.K().M();
        if (!listM.isEmpty()) {
            boolean zH = h4Var.H();
            if (z && !h4Var.N()) {
                if (h4Var.G()) {
                    return false;
                }
            } else if (!zH) {
                if (!z) {
                    if (h4Var.D() > 1 || listM.isEmpty()) {
                        return false;
                    }
                    Iterator it = listM.iterator();
                    while (it.hasNext()) {
                        if (((h2) it.next()).B == h4Var.D()) {
                        }
                    }
                    return false;
                }
                if (h4Var.D() != 0 || listM.isEmpty()) {
                    return false;
                }
                for (h2 h2Var : listM) {
                    if (h2Var.B != 0 || ((int) (h2Var.F >> 32)) * 2 < iF) {
                    }
                }
                return false;
            }
        } else if (h4Var.D() != 0 || h4Var.C() != 0) {
            return false;
        }
        return true;
    }

    public static final j6.w BJ(j6.w wVar, String str, h9.m mVar, int i) {
        j6.w wVarBF;
        if (str == null) {
            h9.bf bfVar = (h9.bf) mVar;
            bfVar.CD(1925329826);
            bfVar.Z(false);
            wVarBF = k56.cr.B7(wVar);
        } else if (str.equals("")) {
            h9.bf bfVar2 = (h9.bf) mVar;
            bfVar2.CD(1925330694);
            bfVar2.Z(false);
            wVarBF = k56.cr.G(wVar, "");
        } else {
            h9.bf bfVar3 = (h9.bf) mVar;
            bfVar3.CD(1925332359);
            wVarBF = BF(n1.x.C(wVar, false, (p69.g) g51.r.C(bfVar3, false, new bm9((byte) 5))), str, bfVar3, 0);
            bfVar3.Z(false);
        }
        l8.t.B.getClass();
        return l8.v.B(wVarBF, l8.v.B, p70.q.H(str, ""));
    }

    public static final float BK(d09.ch chVar, d09.ch chVar2, boolean z, h9.bf bfVar) {
        if (z || !(chVar instanceof d09.c7) || !(chVar2 instanceof d09.cc)) {
            bfVar.CD(682777840);
            bfVar.Z(false);
            return 0.0f;
        }
        bfVar.CD(682777148);
        float fDW = jh.DW(bfVar);
        bfVar.Z(false);
        return fDW;
    }

    public static final j6.w BL(j6.w wVar, String str, p69.b bVar, h9.m mVar, int i, int i24) {
        boolean z = (i24 & 2) == 0;
        if ((i24 & 4) != 0) {
            bVar = (p69.b) g51.r.C(mVar, false, new c26.b5((byte) 13));
        }
        h9.bf bfVar = (h9.bf) mVar;
        View view = (View) bfVar.Q(m4.bf.H);
        h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        h9.j.J(view, (p69.g) g51.r.C(bfVar, bfVar.L(c6VarBS) | bfVar.N(view), new bv((Object) view, (Object) c6VarBS, (Object) c6Var, (byte) 11)), bfVar);
        if (z) {
            bfVar.CD(-701116169);
            h9.j.L(bfVar, view, (p69.j) g51.r.C(bfVar, bfVar.N(view), new v3((Object) c6Var, (Object) view, (byte) 8)));
            bfVar.Z(false);
        } else {
            bfVar.CD(-700625098);
            bfVar.Z(false);
        }
        return n1.x.C(wVar, false, (p69.g) g51.r.C(bfVar, bfVar.L(str), new d71.g9(str, c6Var, (byte) 7)));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public static final b08.bm BM(g30.d dVar, String str) {
        Currency currency;
        Locale locale = dVar.B;
        if (str != null) {
            try {
                currency = Currency.getInstance(str);
                if (currency.getDefaultFractionDigits() < 0) {
                    currency = null;
                }
            } catch (RuntimeException unused) {
                currency = null;
            }
        } else {
            currency = null;
        }
        x xVarC = nm.BS(dVar).C();
        if (currency == null) {
            if (str == null) {
                NumberFormat numberInstance = NumberFormat.getNumberInstance(locale);
                numberInstance.getClass();
                DecimalFormat decimalFormat = (DecimalFormat) numberInstance;
                CB(decimalFormat, xVarC);
                decimalFormat.setMinimumFractionDigits(2);
                decimalFormat.setMaximumFractionDigits(2);
                CK(decimalFormat, locale);
                return new b08.bm(locale, decimalFormat, xVarC);
            }
            DecimalFormat decimalFormatBN = BN(locale);
            DecimalFormatSymbols decimalFormatSymbols = decimalFormatBN.getDecimalFormatSymbols();
            decimalFormatSymbols.setCurrencySymbol(str);
            decimalFormatBN.setDecimalFormatSymbols(decimalFormatSymbols);
            decimalFormatBN.setMinimumFractionDigits(2);
            decimalFormatBN.setMaximumFractionDigits(2);
            CJ(decimalFormatBN, str);
            CK(decimalFormatBN, locale);
            return new b08.bm(locale, decimalFormatBN, xVarC);
        }
        DecimalFormat decimalFormatBN2 = BN(locale);
        decimalFormatBN2.setCurrency(currency);
        decimalFormatBN2.setMinimumFractionDigits(currency.getDefaultFractionDigits());
        decimalFormatBN2.setMaximumFractionDigits(currency.getDefaultFractionDigits());
        String symbol = currency.getSymbol(locale);
        symbol.getClass();
        CJ(decimalFormatBN2, symbol);
        CK(decimalFormatBN2, locale);
        if (g30.g.H(dVar)) {
            String symbol2 = currency.getSymbol(locale);
            symbol2.getClass();
            int i = 0;
            for (int i24 = 0; i24 < symbol2.length(); i24++) {
                if (Character.getDirectionality(symbol2.charAt(i24)) == 0) {
                    i++;
                }
            }
            if (i != 0 && i != symbol2.length()) {
                String positiveSuffix = decimalFormatBN2.getPositiveSuffix();
                positiveSuffix.getClass();
                decimalFormatBN2.setPositiveSuffix(p79.b5.C1(positiveSuffix, symbol2, k33.b1.C(symbol2), false));
                String negativeSuffix = decimalFormatBN2.getNegativeSuffix();
                negativeSuffix.getClass();
                decimalFormatBN2.setNegativeSuffix(p79.b5.C1(negativeSuffix, symbol2, k33.b1.C(symbol2), false));
            }
        }
        return new b08.bm(locale, decimalFormatBN2, xVarC);
    }

    public static final DecimalFormat BN(Locale locale) {
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
        currencyInstance.getClass();
        DecimalFormat decimalFormat = (DecimalFormat) currencyInstance;
        String str = decimalFormat.format(new BigDecimal("1234.5"));
        str.getClass();
        int i = 0;
        for (int i24 = 0; i24 < str.length(); i24++) {
            if (str.charAt(i24) == ',') {
                i++;
            }
        }
        if (i == 2) {
            DecimalFormatSymbols decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
            decimalFormatSymbols.setMonetaryDecimalSeparator('.');
            decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
        }
        return decimalFormat;
    }

    public static final h39.b0 BP(f0.b8 b8Var, float f, h9.m mVar) {
        boolean zL = ((h9.bf) mVar).L(b8Var);
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (zL || objBV == bsVar) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        byte b = 1;
        h9.j.L(bfVar, b8Var, (p69.j) g51.r.C(bfVar, bfVar.L(b8Var) | bfVar.L(c6Var), new f36.dt(b8Var, c6Var, b)));
        boolean zL2 = bfVar.L(b8Var);
        Object objBV2 = bfVar.BV();
        if (zL2 || objBV2 == bsVar) {
            objBV2 = h9.dl.C(new f36.fz(b8Var, c6Var, b));
            bfVar.CQ(objBV2);
        }
        h9.dq dqVar = (h9.dq) objBV2;
        Object objBV3 = bfVar.BV();
        if (objBV3 == bsVar) {
            objBV3 = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV3);
        }
        h9.c6 c6Var2 = (h9.c6) objBV3;
        if (!((Boolean) dqVar.getValue()).booleanValue() || ((Boolean) c6Var2.getValue()).booleanValue()) {
            f = 0.0f;
        }
        return new h39.b0(e4.q.C(f, 0.0f, 2), k1.d.N(k56.cr.BL(j6.s.CF, f, 0.0f, f, 0.0f, 10), (p69.g) g51.r.C(bfVar, false, new v1(c6Var2, (byte) 7))));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    public static Object BQ(byte[] bArr, k40.t tVar, j83.xc xcVar) {
        int i;
        b15.n nVarCK;
        Long lBW;
        Long lBW2;
        Long lBW3;
        Object objL = xcVar.CG;
        p51.j.F(objL);
        if (!xcVar.CH) {
            if (g25.bb.G(bArr)) {
                if (!g25.bb.B(bArr)) {
                    nVarCK = null;
                } else if (g25.bb.C(bArr)) {
                    Long lBW4 = f08.b.BW(bArr, 12, 4, true);
                    if (lBW4 == null || lBW4.longValue() != 1229472850) {
                        nVarCK = null;
                    } else {
                        nVarCK = f08.b.CK(f08.b.BW(bArr, 16, 4, true), f08.b.BW(bArr, 20, 4, true));
                    }
                } else if (g25.bb.G(bArr)) {
                    Integer numB7 = f08.b.B7(bArr, 15);
                    if (numB7 != null && numB7.intValue() == 32) {
                        Long lBW5 = f08.b.BW(bArr, 23, 3, true);
                        if (lBW5 == null || lBW5.longValue() != 10289450) {
                            nVarCK = null;
                        } else {
                            Long lBW6 = f08.b.BW(bArr, 26, 2, false);
                            Long lValueOf = lBW6 != null ? Long.valueOf(lBW6.longValue() & 16383) : null;
                            Long lBW7 = f08.b.BW(bArr, 28, 2, false);
                            nVarCK = f08.b.CK(lValueOf, lBW7 != null ? Long.valueOf(lBW7.longValue() & 16383) : null);
                        }
                    } else if (numB7 != null && numB7.intValue() == 76) {
                        Integer numB8 = f08.b.B7(bArr, 20);
                        if (numB8 == null || numB8.intValue() != 47 || (lBW3 = f08.b.BW(bArr, 21, 4, false)) == null) {
                            nVarCK = null;
                        } else {
                            long jLongValue = lBW3.longValue();
                            nVarCK = f08.b.CK(Long.valueOf((jLongValue & 16383) + 1), Long.valueOf(((jLongValue >> 14) & 16383) + 1));
                        }
                    } else if (numB7 == null || numB7.intValue() != 88) {
                        nVarCK = null;
                    } else {
                        Long lBW8 = f08.b.BW(bArr, 24, 3, false);
                        Long lValueOf2 = lBW8 != null ? Long.valueOf(lBW8.longValue() + 1) : null;
                        Long lBW9 = f08.b.BW(bArr, 27, 3, false);
                        nVarCK = f08.b.CK(lValueOf2, lBW9 != null ? Long.valueOf(lBW9.longValue() + 1) : null);
                    }
                } else {
                    int iLongValue = 2;
                    if (bArr[0] == 71) {
                        Long lBW10 = f08.b.BW(bArr, 6, 2, false);
                        if (lBW10 != null) {
                            long jLongValue2 = lBW10.longValue();
                            Long lBW11 = f08.b.BW(bArr, 8, 2, false);
                            if (lBW11 != null) {
                                long jLongValue3 = lBW11.longValue();
                                Integer numB9 = f08.b.B7(bArr, 10);
                                if (numB9 != null) {
                                    int iIntValue = numB9.intValue();
                                    int i24 = ((iIntValue & 128) != 0 ? 3 << ((iIntValue & 7) + 1) : 0) + 13;
                                    while (true) {
                                        Integer numB10 = f08.b.B7(bArr, i24);
                                        if (numB10 != null && numB10.intValue() == 33) {
                                            i24 += 2;
                                            while (true) {
                                                Integer numB11 = f08.b.B7(bArr, i24);
                                                if (numB11 != null) {
                                                    int iIntValue2 = numB11.intValue();
                                                    i24 += iIntValue2 + 1;
                                                    if (iIntValue2 == 0) {
                                                    }
                                                }
                                            }
                                        } else if (numB10 != null && numB10.intValue() == 44 && (lBW2 = f08.b.BW(bArr, i24 + 1, 2, false)) != null) {
                                            long jLongValue4 = lBW2.longValue();
                                            Long lBW12 = f08.b.BW(bArr, i24 + 5, 2, false);
                                            if (lBW12 != null) {
                                                long jLongValue5 = jLongValue4 + lBW12.longValue();
                                                Long lBW13 = f08.b.BW(bArr, i24 + 3, 2, false);
                                                if (lBW13 != null) {
                                                    long jLongValue6 = lBW13.longValue();
                                                    Long lBW14 = f08.b.BW(bArr, i24 + 7, 2, false);
                                                    if (lBW14 != null) {
                                                        nVarCK = f08.b.CK(Long.valueOf(Math.max(jLongValue2, jLongValue5)), Long.valueOf(Math.max(jLongValue3, jLongValue6 + lBW14.longValue())));
                                                    }
                                                }
                                            }
                                        }
                                        nVarCK = null;
                                    }
                                } else {
                                    nVarCK = null;
                                }
                            } else {
                                nVarCK = null;
                            }
                        } else {
                            nVarCK = null;
                        }
                    } else {
                        while (true) {
                            Integer numB12 = f08.b.B7(bArr, iLongValue);
                            if (numB12 != null && numB12.intValue() == 255) {
                                while (true) {
                                    i = iLongValue + 1;
                                    Integer numB13 = f08.b.B7(bArr, i);
                                    if (numB13 == null || numB13.intValue() != 255) {
                                        break;
                                    }
                                    iLongValue = i;
                                }
                                Integer numB14 = f08.b.B7(bArr, i);
                                if (numB14 != null) {
                                    int iIntValue3 = numB14.intValue();
                                    int i39 = iLongValue + 2;
                                    if (iIntValue3 == 192 || iIntValue3 == 193 || iIntValue3 == 194 || iIntValue3 == 195 || iIntValue3 == 197 || iIntValue3 == 198 || iIntValue3 == 199) {
                                        nVarCK = f08.b.CK(f08.b.BW(bArr, iLongValue + 7, 2, true), f08.b.BW(bArr, iLongValue + 5, 2, true));
                                    } else if (iIntValue3 != 218 && iIntValue3 != 217) {
                                        if (iIntValue3 == 1 || iIntValue3 == 208 || iIntValue3 == 209 || iIntValue3 == 210 || iIntValue3 == 211 || iIntValue3 == 212 || iIntValue3 == 213 || iIntValue3 == 214 || iIntValue3 == 215) {
                                            iLongValue = i39;
                                        } else if ((iIntValue3 == 196 || iIntValue3 == 204 || iIntValue3 == 219 || iIntValue3 == 220 || iIntValue3 == 221 || ((224 <= iIntValue3 && iIntValue3 < 240) || iIntValue3 == 254)) && (lBW = f08.b.BW(bArr, i39, 2, true)) != null) {
                                            if (lBW.longValue() < 2) {
                                                lBW = null;
                                            }
                                            if (lBW != null) {
                                                iLongValue = ((int) lBW.longValue()) + i39;
                                            }
                                        }
                                    }
                                }
                            }
                            nVarCK = null;
                        }
                    }
                }
                if (nVarCK != null && ((long) nVarCK.C) * ((long) nVarCK.D) <= 4000000) {
                    xcVar.CJ = bArr;
                    xcVar.CK = nVarCK;
                    xcVar.CH = true;
                    objL = k40.b5.L(tVar, bArr, 256, xcVar);
                    p59.b bVar = p59.b.CF;
                    if (objL == bVar) {
                        return bVar;
                    }
                }
            }
            return null;
        }
        nVarCK = (b15.n) xcVar.CK;
        bArr = (byte[]) xcVar.CJ;
        if (((k3.bd) objL) != null) {
            return new j81.p3(bArr, nVarCK.C, nVarCK.D);
        }
        return null;
    }

    public static final th BR(n4.bs bsVar, h9.m mVar) {
        n4.bq bqVarM = n4.bg.M(0, mVar, 6, 0);
        h9.bf bfVar = (h9.bf) mVar;
        o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
        boolean zL = bfVar.L(bsVar) | bfVar.L(dVar) | bfVar.L(bqVarM);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            n4.bn bnVarB = n4.bq.B(bqVarM, "", bsVar, 0, false, 0, 0L, null, null, null, false, 2044);
            float f = bnVarB.F;
            long j = bnVarB.D;
            n4.bn bnVarB2 = n4.bq.B(bqVarM, "", n4.bs.B(bsVar, 0L, 0L, null, null, null, null, 0L, null, null, 0, 0, o6.p.W(0L, Float.NaN), null, null, null, 0, 0, 16646143), 0, false, 0, 0L, null, null, null, false, 2044);
            int i = (int) (bnVarB2.D & 4294967295L);
            float f22 = i - bnVarB2.F;
            int i24 = (int) (j & 4294967295L);
            float fD1 = dVar.D1(i24);
            float fD2 = dVar.D1(i24 - i);
            float fD3 = dVar.D3((i24 - f) - f22);
            float fD4 = dVar.D3(f22);
            h9.b7 b7Var = jh.B;
            objBV = new th(fD1, fD2, fD3, fD4, dVar.D3(f - (dVar.C4(bsVar.B.D) * 0.72f)));
            bfVar.CQ(objBV);
        }
        return (th) objBV;
    }

    public static final zr BS(f80.d dVar, bn0 bn0Var, x3 x3Var, p69.g gVar, p69.b bVar, p69.b bVar2, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        l4.c cVar = (l4.c) bfVar.Q(m4.cm.M);
        nm.N((j18.b34) dVar.CF, bn0Var, x3Var, null, null, null, null, null, (p69.g) g51.r.C(bfVar, false, new wb((byte) 27)), bfVar, 0, 248);
        nm.N((j18.b34) dVar.CH, bn0Var, x3Var, null, null, null, (p69.b) g51.r.C(bfVar, bfVar.L(bVar2) | bfVar.L(bVar), new i98.ct(bVar2, bVar, (byte) 5)), "the page's title", (p69.g) g51.r.C(bfVar, bfVar.L(bVar), new j01.bg(bVar, (byte) 14)), bfVar, 12582912, 56);
        nm.N((j18.b34) dVar.CG, bn0Var, x3Var, null, null, null, null, null, (p69.g) g51.r.C(bfVar, bfVar.L(gVar), new r4(gVar, (byte) 2)), bfVar, 0, 248);
        boolean zL = bfVar.L(dVar) | bfVar.L(bn0Var) | bfVar.L(cVar);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new zr(dVar, bn0Var, cVar);
            bfVar.CQ(objBV);
        }
        return (zr) objBV;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    public static final j4.b1 BT(LinkedHashMap linkedHashMap, int i, g12.j jVar, h9.m mVar, int i24) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-1811752816);
        if (i < 1) {
            i = 1;
        }
        int i39 = ((i + 63) / 64) * 64;
        boolean zBooleanValue = ((Boolean) bfVar.Q(m4.cz.B)).booleanValue();
        h9.bs bsVar = h9.l.B;
        if (zBooleanValue) {
            bfVar.CD(926140798);
            boolean z8 = true;
            if ((((i24 & 14) ^ 6) <= 4 || !bfVar.L(linkedHashMap)) && (i24 & 6) != 4) {
                z8 = false;
            }
            boolean zJ = bfVar.J(i39) | z8;
            Object objBV = bfVar.BV();
            Object obj = objBV;
            if (zJ || objBV == bsVar) {
                j4.b1 b1Var = new j4.b1();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Object key = entry.getKey();
                    k3.bd bdVarB3 = B3((byte[]) entry.getValue(), i39, null);
                    if (bdVarB3 != null) {
                    }
                }
                bfVar.CQ(b1Var);
                obj = b1Var;
            }
            j4.b1 b1Var2 = (j4.b1) obj;
            bfVar.Z(false);
            bfVar.Z(false);
            return b1Var2;
        }
        Object objM = e8.l.M(926283026, false, bfVar);
        if (objM == bsVar) {
            objM = new j4.b1();
            bfVar.CQ(objM);
        }
        j4.b1 b1Var3 = (j4.b1) objM;
        Object objBV2 = bfVar.BV();
        if (objBV2 == bsVar) {
            objBV2 = d54.ss.Q(bfVar);
        }
        Map map = (Map) objBV2;
        Object objBV3 = bfVar.BV();
        if (objBV3 == bsVar) {
            int i100 = q00.l.B;
            objBV3 = new q00.k(4);
            bfVar.CQ(objBV3);
        }
        q00.k kVar = (q00.k) objBV3;
        Integer numValueOf = Integer.valueOf(i39);
        if (((i24 & 14) ^ 6) <= 4 || !bfVar.N(linkedHashMap)) {
            z = (i24 & 6) == 4;
        }
        boolean zN = bfVar.N(kVar) | bfVar.N(map) | z;
        boolean z10 = true;
        if ((((i24 & 896) ^ 384) <= 256 || !bfVar.N(jVar)) && (i24 & 384) != 256) {
            z10 = false;
        }
        h9.j.P(linkedHashMap, numValueOf, (p69.j) g51.r.C(bfVar, z10 | zN | bfVar.J(i39), new b25(linkedHashMap, b1Var3, kVar, map, jVar, i39)), bfVar);
        bfVar.Z(false);
        return b1Var3;
    }

    public static final b40 BV(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = new b40();
            bfVar.CQ(objBV);
        }
        b40 b40Var = (b40) objBV;
        h9.j.P(b40Var, 1000L, (p69.j) g51.r.C(bfVar, false, new q7(b40Var, (byte) 6)), bfVar);
        return b40Var;
    }

    public static final cq7 BW(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        View view = (View) bfVar.Q(m4.bf.H);
        boolean zL = bfVar.L(view);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new cq7(view);
            bfVar.CQ(objBV);
        }
        return (cq7) objBV;
    }

    public static final bj5 BX(j78.gk gkVar, int i, p92.k kVar, bj6 bj6Var, h9.m mVar, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-584401460);
        k51.jh jhVarB = k51.b4.BJ(bfVar).B(bfVar, 0);
        if (bj6Var == null) {
            bfVar.Z(false);
            return null;
        }
        Integer numValueOf = Integer.valueOf(i);
        int i39 = (i24 & 7168) ^ 3072;
        boolean z = true;
        if ((i39 <= 2048 || !bfVar.N(bj6Var)) && (i24 & 3072) != 2048) {
            z = false;
        }
        int i100 = (i24 & 112) ^ 48;
        boolean z8 = true;
        if ((i100 <= 32 || !bfVar.J(i)) && (i24 & 48) != 32) {
            z8 = false;
        }
        h9.j.G(bj6Var, numValueOf, jhVarB, (p69.g) g51.r.C(bfVar, bfVar.L(jhVarB) | z8 | z, new h50.b2((Object) bj6Var, i, (Object) jhVarB, (byte) 13)), bfVar);
        Integer numValueOf2 = Integer.valueOf(i);
        int i101 = (i24 & 14) ^ 6;
        boolean z10 = true;
        if ((i101 <= 4 || !bfVar.L(gkVar)) && (i24 & 6) != 4) {
            z10 = false;
        }
        boolean z11 = true;
        if ((i100 <= 32 || !bfVar.J(i)) && (i24 & 48) != 32) {
            z11 = false;
        }
        h9.j.P(gkVar, numValueOf2, (p69.j) g51.r.C(bfVar, z11 | z10, new d71.m4((Object) gkVar, i, (byte) 8)), bfVar);
        boolean z12 = true;
        if ((i101 <= 4 || !bfVar.L(gkVar)) && (i24 & 6) != 4) {
            z12 = false;
        }
        boolean z13 = true;
        if ((i100 <= 32 || !bfVar.J(i)) && (i24 & 48) != 32) {
            z13 = false;
        }
        boolean z14 = z12 | z13;
        boolean z15 = true;
        if ((((i24 & 896) ^ 384) <= 256 || !bfVar.L(kVar)) && (i24 & 384) != 256) {
            z15 = false;
        }
        boolean z16 = z14 | z15;
        boolean z17 = true;
        if ((i39 <= 2048 || !bfVar.L(bj6Var)) && (i24 & 3072) != 2048) {
            z17 = false;
        }
        boolean zL = z17 | z16 | bfVar.L(jhVarB);
        Object objBV = bfVar.BV();
        if (zL || objBV == h9.l.B) {
            objBV = new bj5(new h50.b2((Object) bj6Var, (Object) gkVar, i, (byte) 14), kVar, new e00.fj(h9.dl.C(new i52.d((Object) bj6Var, i, (byte) 11)), (byte) 3), new d51.ch(jhVarB, (byte) 6), new bj1(gkVar, i, (byte) 1), new bj1(gkVar, i, (byte) 2));
            bfVar.CQ(objBV);
        }
        bj5 bj5Var = (bj5) objBV;
        bfVar.Z(false);
        return bj5Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:89:0x00af A[EDGE_INSN: B:89:0x00af->B:44:0x00af BREAK  A[LOOP:0: B:40:0x009b->B:91:?], SYNTHETIC] */
    public static final bk6 BZ(j78.gk gkVar, int i, h9.m mVar, int i24) {
        Iterator it;
        Object next;
        boolean z;
        boolean z8;
        Integer numP8 = gkVar.P8(i);
        j78.f6 f6VarJ = null;
        if (numP8 != null) {
            f6VarJ = ((j78.f5) gkVar.CL.get(numP8.intValue())).J();
        }
        k51.jj jjVarBJ = k51.b4.BJ(mVar);
        int i39 = (i24 & 112) ^ 48;
        boolean z10 = true;
        if ((i39 <= 32 || !((h9.bf) mVar).J(i)) && (i24 & 48) != 32) {
            z10 = false;
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        h9.bs bsVar = h9.l.B;
        if (z10 || objBV == bsVar) {
            objBV = h9.j.BH(gkVar.PD(i));
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        boolean z11 = true;
        if ((i39 <= 32 || !bfVar.J(i)) && (i24 & 48) != 32) {
            z11 = false;
        }
        Object objBV2 = bfVar.BV();
        if (z11 || objBV2 == bsVar) {
            objBV2 = h9.j.BH(gkVar.PF(i));
            bfVar.CQ(objBV2);
        }
        h9.c6 c6Var2 = (h9.c6) objBV2;
        ArrayList arrayListP7 = ((String) c6Var.getValue()) != null ? gkVar.P7(i) : null;
        String str = (String) c6Var.getValue();
        if (str == null) {
            str = null;
            if (arrayListP7 != null) {
                it = ((List) c6Var2.getValue()).iterator();
                do {
                    next = null;
                    if (it.hasNext()) {
                        break;
                    }
                    next = it.next();
                } while (!arrayListP7.contains((String) next));
                str = (String) next;
                if (str == null) {
                    str = (String) p52.b2.CF(arrayListP7);
                }
            }
        } else {
            if (arrayListP7 != null && !arrayListP7.contains(str)) {
                str = null;
            }
            if (str == null) {
                str = null;
                if (arrayListP7 != null) {
                    it = ((List) c6Var2.getValue()).iterator();
                    do {
                        next = null;
                        if (it.hasNext()) {
                            break;
                            break;
                        }
                        next = it.next();
                    } while (!arrayListP7.contains((String) next));
                    str = (String) next;
                    if (str == null) {
                        str = (String) p52.b2.CF(arrayListP7);
                    }
                }
            }
        }
        if (arrayListP7 != null) {
            z = arrayListP7.isEmpty();
        }
        boolean z12 = true;
        if ((i39 <= 32 || !bfVar.J(i)) && (i24 & 48) != 32) {
            z12 = false;
        }
        boolean zM = bfVar.M(z) | z12;
        Object objBV3 = bfVar.BV();
        if (zM || objBV3 == bsVar) {
            if (z) {
                z8 = gkVar.PD(i) != null;
            }
            objBV3 = Boolean.valueOf(z8);
            bfVar.CQ(objBV3);
        }
        boolean zBooleanValue = ((Boolean) objBV3).booleanValue();
        bfVar.C8(819758169, str);
        k51.jh jhVarB = jjVarBJ.B(bfVar, 0);
        bfVar.Z(false);
        boolean z13 = true;
        if ((((i24 & 14) ^ 6) <= 4 || !bfVar.L(gkVar)) && (i24 & 6) != 4) {
            z13 = false;
        }
        boolean z14 = true;
        if ((i39 <= 32 || !bfVar.J(i)) && (i24 & 48) != 32) {
            z14 = false;
        }
        boolean zL = bfVar.L(f6VarJ) | z14 | z13 | bfVar.L(jhVarB) | bfVar.L(str) | bfVar.M(zBooleanValue);
        Object objBV4 = bfVar.BV();
        if (zL || objBV4 == bsVar) {
            objBV4 = f6VarJ != null ? new bk6(f6VarJ, new h6(gkVar, i, c6Var, c6Var2), new d51.ch(jhVarB, (byte) 5), new bj1(gkVar, i, (byte) 0), new f33.kr(0, jhVarB, "ad39673f1600", 0, (byte) 19), new bb0(zBooleanValue, (Object) jhVarB, (byte) 2), str) : null;
            bfVar.CQ(objBV4);
        }
        return (bk6) objBV4;
    }

    public static final void C(List list, l2 l2Var, e4.cz czVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-999350440);
        int iBB = g51.d.BB(bfVar, czVar, i, g51.d.V(bfVar, l2Var, i, g51.d.H4(bfVar, list, i, i)));
        if (g51.d.JF(bfVar, iBB)) {
            g51.h.B(bfVar, j6.s.CF, e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            bfVar.CD(-1670338489);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                d09.cc ccVar = (d09.cc) it.next();
                boolean zL = bfVar.L(ccVar) | g51.r.D(iBB, 32);
                Object objBV = bfVar.BV();
                if (zL || objBV == h9.l.B) {
                    objBV = l2Var.B4(ccVar.B, ccVar.C).B;
                    bfVar.CQ(objBV);
                }
                bj0.J((String) objBV, czVar, czVar.GT(), null, bfVar, (iBB >> 3) & 112, 8);
            }
            bfVar.Z(false);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new v2(list, l2Var, czVar, i, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0041  */
    /* JADX WARN: Code duplicated, block: B:30:0x008e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    public static final Map C0(j81.nz nzVar, List list, j81.nx nxVar, Set set, h9.m mVar, int i) {
        boolean z;
        boolean z8;
        boolean z10;
        ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((j81.nh) it.next()).JX.CF);
        }
        h9.c6 c6VarBS = h9.j.BS(p52.bs.B8(set, arrayList), mVar);
        int i24 = (i & 896) ^ 384;
        if (i24 <= 256 || !((h9.bf) mVar).L(nxVar)) {
            z = (i & 384) == 256;
        }
        h9.bf bfVar = (h9.bf) mVar;
        Object objBV = bfVar.BV();
        j81.nj njVar = j81.nj.CH;
        h9.bs bsVar = h9.l.B;
        if (z || objBV == bsVar) {
            j81.nm nmVarX = njVar;
            if (nxVar != null) {
                nmVarX = X(nxVar.C(nzVar), nzVar, (Set) c6VarBS.getValue());
            }
            objBV = h9.j.BH(nmVarX);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        j81.nk nkVar = j81.nk.CH;
        if (nxVar == null || !p70.q.H((j81.nm) c6Var.getValue(), nkVar)) {
            bfVar.CD(-1834698994);
            bfVar.Z(false);
        } else {
            bfVar.CD(-1835145859);
            if (i24 <= 256 || !bfVar.N(nxVar)) {
                z8 = (i & 384) == 256;
            }
            if (((i & 14) ^ 6) <= 4 || !bfVar.J(nzVar.ordinal())) {
                z10 = (i & 6) == 4;
            }
            p69.j jVar = (p69.j) g51.r.C(bfVar, bfVar.L(c6Var) | z10 | z8 | bfVar.L(c6VarBS), new j25.dk((Object) nxVar, (Object) nzVar, (Object) c6VarBS, (Object) c6Var, (byte) 9));
            int i39 = j81.nx.M;
            h9.j.L(bfVar, nxVar, jVar);
            bfVar.Z(false);
        }
        j93.b3 b3Var = j93.b4.B;
        boolean z11 = j93.b4.B(bfVar).C;
        j81.nm nmVar = (j81.nm) c6Var.getValue();
        boolean z12 = true;
        if ((((i & 112) ^ 48) <= 32 || !bfVar.L(list)) && (i & 48) != 32) {
            z12 = false;
        }
        boolean zL = bfVar.L(nmVar) | z12 | bfVar.M(z11);
        Object objBV2 = bfVar.BV();
        if (zL || objBV2 == bsVar) {
            j81.nm nmVar2 = (j81.nm) c6Var.getValue();
            if (p70.q.H(nmVar2, nkVar) || p70.q.H(nmVar2, njVar)) {
                objBV2 = p52.bb.CF;
            } else {
                if (!(nmVar2 instanceof j81.nl)) {
                    o80.k.X();
                    return null;
                }
                j81.nl nlVar = (j81.nl) nmVar2;
                Map map = z11 ? nlVar.CG : nlVar.CF;
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    j81.nh nhVar = (j81.nh) it2.next();
                    j81.p3 p3Var = (j81.p3) map.get(nhVar.JX.CF);
                    p51.k kVar = null;
                    if (p3Var != null) {
                        if (!BD(nzVar, p3Var)) {
                            p3Var = null;
                        }
                        if (p3Var != null) {
                            kVar = new p51.k(nhVar, p3Var);
                        }
                    }
                    if (kVar != null) {
                        arrayList2.add(kVar);
                    }
                }
                objBV2 = p52.bk.BQ(arrayList2);
            }
            bfVar.CQ(objBV2);
        }
        return (Map) objBV2;
    }

    public static final p69.b C1(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        View view = (View) bfVar.Q(m4.bf.H);
        return (p69.b) g51.r.C(bfVar, bfVar.L(view), new d89.dh(view, (byte) 3));
    }

    public static final boolean C2(boolean z, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(-1991523868);
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        if (!z) {
            bfVar.CD(1190831319);
            h9.j.R((p69.b) g51.r.C(bfVar, false, new vg(c6Var, (byte) 6)), bfVar);
            bfVar.Z(false);
            bfVar.Z(false);
            return false;
        }
        bfVar.CD(1190899550);
        bfVar.Z(false);
        z9.x lifecycle = ((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle();
        if (((Boolean) c6Var.getValue()).booleanValue()) {
            bfVar.CD(1700986872);
            h9.j.L(bfVar, lifecycle, (p69.j) g51.r.C(bfVar, bfVar.N(lifecycle), new v3((byte) 7, c6Var, (Object) lifecycle)));
            bfVar.Z(false);
        } else {
            bfVar.CD(1191158462);
            bfVar.Z(false);
        }
        boolean z8 = !((Boolean) c6Var.getValue()).booleanValue();
        bfVar.Z(false);
        return z8;
    }

    public static final boolean C3(h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(288803504);
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            objBV = h9.j.BH(Boolean.FALSE);
            bfVar.CQ(objBV);
        }
        h9.c6 c6Var = (h9.c6) objBV;
        if (l01.m.J(bfVar)) {
            bfVar.CD(925825993);
            h9.j.R((p69.b) g51.r.C(bfVar, false, new vg(c6Var, (byte) 5)), bfVar);
            bfVar.Z(false);
            bfVar.Z(false);
            return false;
        }
        bfVar.CD(925896146);
        bfVar.Z(false);
        if (((Boolean) c6Var.getValue()).booleanValue()) {
            bfVar.CD(-1632699508);
            l01.m.C(null, (p69.g) g51.r.C(bfVar, false, new f36.bd5(c6Var, (byte) 2)), bfVar, 0, 1);
        } else {
            bfVar.CD(925980466);
        }
        bfVar.Z(false);
        boolean z = !((Boolean) c6Var.getValue()).booleanValue();
        bfVar.Z(false);
        return z;
    }

    public static final float C4(d09.ch chVar, d09.ch chVar2, boolean z, h9.bf bfVar) {
        bfVar.CD(-299967765);
        float fC5 = 0.0f;
        if (chVar2 == null || z) {
            bfVar.CD(-299966964);
            bfVar.Z(false);
        } else {
            boolean z8 = chVar instanceof d09.cc;
            boolean z10 = false;
            if (z8 && (chVar2 instanceof d09.c7)) {
                bfVar.CD(-299964599);
                z10 = ((o6.d) bfVar.Q(m4.cm.H)).D7() <= 1.3f;
                bfVar.Z(false);
            } else {
                bfVar.CD(-708966740);
                bfVar.Z(false);
            }
            if (z10) {
                bfVar.CD(-299962492);
                float fD7 = ((o6.d) bfVar.Q(m4.cm.H)).D7();
                if (fD7 < 1.0f) {
                    fD7 = 1.0f;
                }
                fC5 = ((o6.h) h0.ct.BB(0.0f, new o6.h((((((((fD7 * 24.0f) + 0.0f) - BR(jh.DH(bfVar).B, bfVar).D) + 0.0f) - jh.BR) + 0.0f) - BR(j93.b4.D(bfVar).W.B.R, bfVar).G) + 0.0f))).CF;
                bfVar.Z(false);
            } else if (z8 && !(chVar2 instanceof d09.c8) && !(chVar2 instanceof d09.cd)) {
                bfVar.CD(-299951365);
                bfVar.Z(false);
                fC5 = 12.0f;
            } else if (chVar2 instanceof d09.c9) {
                bfVar.CD(-299949556);
                bfVar.Z(false);
                fC5 = C5(B0(chVar));
            } else {
                bfVar.CD(-299948020);
                bfVar.Z(false);
            }
        }
        bfVar.Z(false);
        return fC5;
    }

    public static final float C5(int i) {
        int iX = d2.fn.X(i);
        if (iX != 0) {
            return iX != 1 ? 0.0f : 16.0f;
        }
        return 12.0f;
    }

    public static final float C6(int i, h9.m mVar) {
        float fD7 = ((o6.d) ((h9.bf) mVar).Q(m4.cm.H)).D7();
        if (d2.fn.X(i) != 0) {
            return 0.0f;
        }
        return ((o6.h) h0.ct.BB(0.0f, new o6.h((4.5f - (((fD7 - 1.0f) * 8.5f) + 0.0f)) + 0.0f))).CF;
    }

    public static final float C7(d09.ch chVar, d09.ch chVar2, boolean z, cn0 cn0Var) {
        if (cn0Var != null) {
            return ((o6.h) h0.ct.BB(0.0f, new o6.h(((z ? cn0Var.C : cn0Var.D) - jh.BR) + 0.0f))).CF;
        }
        if (z) {
            return ((chVar2 instanceof d09.d4 ? 24.0f : dx.D) - jh.BR) + 0.0f;
        }
        if ((chVar instanceof d09.c8) || ((chVar instanceof d09.cd) && ((d09.cd) chVar).B == null)) {
            return jh.BS;
        }
        return 0.0f;
    }

    public static final String C8(String str) {
        String string = p79.x.FG(str).toString();
        if (string.length() <= 0) {
            return string;
        }
        for (int i = 0; i < string.length(); i++) {
            char cCharAt = string.charAt(i);
            if ('0' > cCharAt || cCharAt >= ':') {
                return string;
            }
        }
        return p52.b2.C9(p79.x.FD(string), " ", null, null, null, 62);
    }

    public static final String C9(Map map, f56.bb bbVar, int i, h9.m mVar, int i24) {
        String str;
        return (map == null || (str = (String) map.get(bbVar)) == null) ? g35.f.S(i, mVar) : str;
    }

    public static final void CB(DecimalFormat decimalFormat, x xVar) {
        DecimalFormatSymbols decimalFormatSymbols = decimalFormat.getDecimalFormatSymbols();
        char decimalSeparator = decimalFormatSymbols.getDecimalSeparator();
        char groupingSeparator = decimalFormatSymbols.getGroupingSeparator();
        char c = xVar.B;
        Character chValueOf = Character.valueOf(c);
        if (c == decimalSeparator || (c != '.' && c != ',')) {
            chValueOf = null;
        }
        p51.k kVar = null;
        if (chValueOf != null) {
            char cCharValue = chValueOf.charValue();
            if (cCharValue != groupingSeparator) {
                kVar = new p51.k(chValueOf, Character.valueOf(groupingSeparator));
            } else {
                Character ch = xVar.C;
                if (ch != null) {
                    char cCharValue2 = ch.charValue();
                    if (cCharValue2 == cCharValue || Character.isDigit(cCharValue2)) {
                        ch = null;
                    }
                    if (ch != null) {
                        kVar = new p51.k(chValueOf, ch);
                    }
                }
            }
        }
        if (kVar == null) {
            return;
        }
        char cCharValue3 = ((Character) kVar.CF).charValue();
        char cCharValue4 = ((Character) kVar.CG).charValue();
        decimalFormatSymbols.setDecimalSeparator(cCharValue3);
        decimalFormatSymbols.setGroupingSeparator(cCharValue4);
        decimalFormat.setDecimalFormatSymbols(decimalFormatSymbols);
    }

    public static final boolean CC(int i) {
        byte type = (byte) Character.getType(i);
        return (type == 25 || type == 26 || type == 27 || type == 28 || type == 12 || type == 13 || type == 14) ? false : true;
    }

    public static final boolean CD(String str, boolean z) {
        return (z || str.equals("chat_ideas") || str.equals("noticed")) ? false : true;
    }

    public static final LinkedHashMap CF(h4 h4Var, int i) {
        List listM = h4Var.K().M();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM) {
            h2 h2Var = (h2) obj;
            if (((int) (h2Var.F & 4294967295L)) + ((int) (h2Var.D & 4294967295L)) > 0) {
                arrayList.add(obj);
            }
        }
        int iB7 = p52.bl.B7(p52.b3.B5(arrayList, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        int size = arrayList.size();
        int i24 = 0;
        while (i24 < size) {
            Object obj2 = arrayList.get(i24);
            i24++;
            h2 h2Var2 = (h2) obj2;
            linkedHashMap.put(h2Var2.C, Integer.valueOf(((int) (h2Var2.D & 4294967295L)) + i));
        }
        return linkedHashMap;
    }

    public static final cm1 CG(d09.dz dzVar, l2 l2Var, h9.m mVar, int i) {
        return br4.BK(dzVar.C, dzVar.F, l2Var, dzVar.D, dzVar.G ? 3 : 2, mVar, ((i << 3) & 896) | 1572864, 16);
    }

    public static final String CH(String str, g30.d dVar) {
        String str2;
        int length = str.length();
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            if (!p79.x.CG("\u200e\u200f\u061c", str.charAt(i))) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return str;
        }
        int iCodePointAt = str.codePointAt(i);
        Integer numValueOf = Integer.valueOf(iCodePointAt);
        if (!Character.isLetter(iCodePointAt)) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return str;
        }
        int iIntValue = numValueOf.intValue();
        if (Character.charCount(iIntValue) == 1) {
            str2 = m90.l2.BC(str.charAt(i), dVar.B);
        } else {
            char[] chars = Character.toChars(Character.toTitleCase(iIntValue));
            chars.getClass();
            str2 = new String(chars);
        }
        return p79.x.DK(str, i, Character.charCount(iIntValue) + i, str2).toString();
    }

    public static final void CJ(DecimalFormat decimalFormat, String str) {
        if (str.length() != 0) {
            if (CC(str.codePointBefore(str.length()))) {
                String positivePrefix = decimalFormat.getPositivePrefix();
                positivePrefix.getClass();
                if (p79.b5.BW(positivePrefix, str, false)) {
                    decimalFormat.setPositivePrefix(decimalFormat.getPositivePrefix() + " ");
                }
                String negativePrefix = decimalFormat.getNegativePrefix();
                negativePrefix.getClass();
                if (p79.b5.BW(negativePrefix, str, false)) {
                    decimalFormat.setNegativePrefix(decimalFormat.getNegativePrefix() + " ");
                }
            }
            if (CC(str.codePointAt(0))) {
                String positiveSuffix = decimalFormat.getPositiveSuffix();
                positiveSuffix.getClass();
                if (p79.b5.C5(positiveSuffix, str, false)) {
                    String positiveSuffix2 = decimalFormat.getPositiveSuffix();
                    positiveSuffix2.getClass();
                    decimalFormat.setPositiveSuffix(" ".concat(positiveSuffix2));
                }
                String negativeSuffix = decimalFormat.getNegativeSuffix();
                negativeSuffix.getClass();
                if (p79.b5.C5(negativeSuffix, str, false)) {
                    String negativeSuffix2 = decimalFormat.getNegativeSuffix();
                    negativeSuffix2.getClass();
                    decimalFormat.setNegativeSuffix(" ".concat(negativeSuffix2));
                }
            }
        }
    }

    public static final void CK(DecimalFormat decimalFormat, Locale locale) {
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        String negativePrefix = decimalFormat.getNegativePrefix();
        negativePrefix.getClass();
        decimalFormat.setNegativePrefix(p79.b5.C2(negativePrefix, '-', (char) 8722));
        String negativeSuffix = decimalFormat.getNegativeSuffix();
        negativeSuffix.getClass();
        decimalFormat.setNegativeSuffix(p79.b5.C2(negativeSuffix, '-', (char) 8722));
        if (ULocale.forLocale(locale).isRightToLeft() && Character.getDirectionality(decimalFormat.getDecimalFormatSymbols().getZeroDigit()) == 3) {
            String negativePrefix2 = decimalFormat.getNegativePrefix();
            negativePrefix2.getClass();
            if (p79.x.CG(negativePrefix2, (char) 160)) {
                return;
            }
            String negativePrefix3 = decimalFormat.getNegativePrefix();
            negativePrefix3.getClass();
            for (int i = 0; i < negativePrefix3.length(); i++) {
                if (Character.getDirectionality(negativePrefix3.charAt(i)) == 0) {
                    return;
                }
            }
            String negativePrefix4 = decimalFormat.getNegativePrefix();
            negativePrefix4.getClass();
            String str = p79.x.CG(negativePrefix4, (char) 8207) ? "\u200e" : "\u200f\u200e";
            String negativePrefix5 = decimalFormat.getNegativePrefix();
            negativePrefix5.getClass();
            decimalFormat.setNegativePrefix(p79.b5.C1(negativePrefix5, "−", str.concat("−"), false));
        }
    }

    public static final DecimalFormat CL(DecimalFormat decimalFormat) {
        Object objClone = decimalFormat.clone();
        objClone.getClass();
        DecimalFormat decimalFormat2 = (DecimalFormat) objClone;
        String positivePrefix = decimalFormat2.getPositivePrefix();
        positivePrefix.getClass();
        String positiveSuffix = decimalFormat2.getPositiveSuffix();
        positiveSuffix.getClass();
        String negativePrefix = decimalFormat2.getNegativePrefix();
        negativePrefix.getClass();
        String negativeSuffix = decimalFormat2.getNegativeSuffix();
        negativeSuffix.getClass();
        p51.k kVar = (p79.x.CG(negativePrefix, (char) 8722) || p79.x.CG(negativeSuffix, (char) 8722)) ? new p51.k(p79.b5.C2(negativePrefix, (char) 8722, '+'), p79.b5.C2(negativeSuffix, (char) 8722, '+')) : new p51.k("+".concat(positivePrefix), positiveSuffix);
        String str = (String) kVar.CF;
        String str2 = (String) kVar.CG;
        decimalFormat2.setPositivePrefix(str);
        decimalFormat2.setPositiveSuffix(str2);
        return decimalFormat2;
    }

    public static final String CM(String str, h9.m mVar) {
        String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f142578, mVar);
        return (strS.length() <= 0 || !p79.b5.BW(str, strS, false)) ? p79.x.DH(str, ".") : p79.x.DH(str, strS);
    }

    public static final void D(final int i, final int i24, final e4.cz czVar, h9.m mVar, final int i39) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-257738236);
        int i100 = i39;
        if ((i39 & 6) == 0) {
            i100 = (bfVar.J(d2.fn.X(i)) ? 4 : 2) | i39;
        }
        if ((i39 & 48) == 0) {
            i100 |= bfVar.J(d2.fn.X(i24)) ? 32 : 16;
        }
        if (g51.d.JF(bfVar, g51.d.BB(bfVar, czVar, i39, i100))) {
            p51.k kVarB6 = B6(i, i24, bfVar);
            if (kVarB6 == null) {
                h9.ct ctVarB5 = bfVar.B5();
                if (ctVarB5 != null) {
                    final byte b = 0;
                    ctVarB5.F = new p69.j() { // from class: j84.bd8
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i101 = i39;
                            e4.cz czVar2 = czVar;
                            int i102 = i24;
                            int i103 = i;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).getClass();
                            switch (b44) {
                                case 0:
                                    zf.D(i103, i102, czVar2, mVar2, h9.j.C2(i101 | 1));
                                    break;
                                default:
                                    zf.D(i103, i102, czVar2, mVar2, h9.j.C2(i101 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                    return;
                }
                return;
            }
            o6.h hVar = (o6.h) kVarB6.CF;
            float f = ((o6.h) kVarB6.CG).CF;
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, e4.q.B5(sVar, czVar), e4.b5.B(e4.q.D, j6.c.K1, bfVar, 0));
            if (hVar != null) {
                bfVar.CD(2091125842);
                e4.q.F(e4.dn.K(sVar, hVar.CF), bfVar);
                h01.bm.R(null, 0.0f, 0L, 0.0f, bfVar, 3072, 7);
                bfVar.Z(false);
            } else {
                bfVar.CD(2091239240);
                bfVar.Z(false);
            }
            h0.ct.B6(sVar, f, bfVar, true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB6 = bfVar.B5();
        if (ctVarB6 != null) {
            final byte b44 = 1;
            ctVarB6.F = new p69.j() { // from class: j84.bd8
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i101 = i39;
                    e4.cz czVar2 = czVar;
                    int i102 = i24;
                    int i103 = i;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).getClass();
                    switch (b410) {
                        case 0:
                            zf.D(i103, i102, czVar2, mVar2, h9.j.C2(i101 | 1));
                            break;
                        default:
                            zf.D(i103, i102, czVar2, mVar2, h9.j.C2(i101 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    public static final void F(j83.dv dvVar, p92.p pVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(891913675);
        int iH7 = g51.d.H7(bfVar, pVar, i, g51.d.H4(bfVar, dvVar, i, i));
        if (g51.d.J6(bfVar, iH7)) {
            byte b = 4;
            if ((iH7 & 14) != 4) {
                z = false;
                if ((iH7 & 8) != 0 && bfVar.N(dvVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            p69.b bVar = (p69.b) g51.r.C(bfVar, z, new fs(dvVar, (byte) 1));
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = m90.jm.B(0, 0, null, 7);
                bfVar.CQ(objBV);
            }
            p92.p pVar2 = (p92.p) objBV;
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = d37.b5.F(bfVar);
            }
            h0.jh jhVar = (h0.jh) objBV2;
            p69.g gVar = (p69.g) g51.r.C(bfVar, false, new bg8(b));
            Object objBV3 = bfVar.BV();
            if (objBV3 == bsVar) {
                objBV3 = m90.jm.B(0, 0, null, 7);
                bfVar.CQ(objBV3);
            }
            byte b44 = 20;
            h9.G(bVar, dvVar, pVar2, jhVar, gVar, (p92.p) objBV3, (p69.g) g51.r.C(bfVar, false, new d55.m6(b44)), pVar, (p69.g) g51.r.C(bfVar, false, new d55.m6(b44)), null, bfVar, ((iH7 << 3) & 112) | 102263808 | ((iH7 << 18) & 29360128), 512);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bb2(dvVar, pVar, i, (byte) 3);
        }
    }

    public static final void G(int i, h9.m mVar, i9.d dVar, i9.d dVar2, j6.w wVar, boolean z) {
        int i24;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(617997307);
        int iBT = g51.d.BT(bfVar, wVar, i, g51.d.GB(bfVar, dVar2, i, g51.d.G7(bfVar, dVar, i, g51.d.G(bfVar, z, i, i))));
        if (g51.d.JC(bfVar, iBT)) {
            if (z) {
                bfVar.CD(-1766874515);
                g51.h.B(bfVar, wVar, e4.b5.B(new e4.m(B4(4.0f, bfVar), true, new f62.bs((byte) 9)), j6.c.K1, bfVar, 0));
                dVar.invoke(bfVar, Integer.valueOf((iBT >> 3) & 14));
                i24 = (iBT >> 6) & 14;
            } else {
                bfVar.CD(-1766670194);
                Object objBV = bfVar.BV();
                if (objBV == h9.l.B) {
                    objBV = dn.H;
                    bfVar.CQ(objBV);
                }
                g51.h.B(bfVar, wVar, (m1.c7) objBV);
                dVar.invoke(bfVar, Integer.valueOf((iBT >> 3) & 14));
                i24 = (iBT >> 6) & 14;
            }
            t6.b8.G(i24, dVar2, bfVar, true, false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f36.zd(z, dVar, dVar2, wVar, i);
        }
    }

    public static final void H(d44.w wVar, n4.bs bsVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(437211171);
        int iV = g51.d.V(bfVar, bsVar, i, g51.d.F(bfVar, wVar, i, i));
        if (g51.d.J6(bfVar, iV)) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = d37.b5.D(bfVar);
            }
            e2.s sVar = (e2.s) objBV;
            j93.b4.B.getClass();
            f3.l lVar = j93.b3.F;
            k51.ct ctVarH = k51.cx.H(lVar, sVar, false, null, false, bfVar, 48, 28);
            j6.w wVarTS = k56.cr.BL(k56.b.BL(j6.s.CF, 48.0f, 0.0f, 0.0f, 14), 10.0f, 0.0f, 10.0f, 0.0f, 10).TS(ctVarH.C);
            boolean z = wVar.C;
            g51.h.B(bfVar, e4.dn.B6(e4.q.B8(k56.cr.B3(h9.CR(k56.cr.L(k56.cr.G(wVarTS, h9.BH(z, bfVar)).TS((j6.w) wVar.F), sVar, null, false, null, new n1.r(0), (p69.b) g51.r.C(bfVar, g51.r.D(iV, 4), new ww(wVar, (byte) 6)), 12), (String) wVar.D, null, new String[0], bfVar, 384), !z), 10.0f, 0.0f, 2), null, 3), e4.z.D(j6.c.CF, false));
            h0.kt.C((String) wVar.B, k0.l.C(d5.c7.B(k0.l.D(ctVarH.B, lVar), sVar, (d5.cc) bfVar.Q(d5.c7.B)), z ? 0.4f : 1.0f), bj0.W(bfVar), null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, n4.bs.B(bsVar, 0L, 0L, null, null, null, null, 0L, null, o5.n.D, 0, 0, 0L, null, null, null, 0, 0, 16773119), bfVar, 0, 24576, 114680);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bb2(wVar, bsVar, i, (byte) 1);
        }
    }

    public static final void J(bq3 bq3Var, int i, h9.m mVar, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1104349002);
        int iS = g51.d.S(bfVar, i, i24, g51.d.F(bfVar, bq3Var, i24, i24));
        if (g51.d.J6(bfVar, iS)) {
            e4.m mVar2 = new e4.m(jh.CV, true, new f62.bs((byte) 9));
            j6.k kVar = j6.c.K1;
            e4.b6 b6VarB = e4.b5.B(mVar2, kVar, bfVar, 0);
            j6.s sVar = j6.s.CF;
            g51.h.B(bfVar, sVar, b6VarB);
            h04.h.G(p52.b9.CF, null, k0.l.J(jh.DZ(sVar, bq3Var, f3.n.B), (p69.g) g51.r.C(bfVar, false, new g92.cj((byte) 16))), 0, 0L, 0, bfVar, 54, 56);
            g51.h.B(bfVar, k56.cr.BL(sVar, 0.0f, 0.0f, 0.0f, jh.DW(bfVar), 7), e4.b5.B(e4.q.D, kVar, bfVar, 0));
            jh.BW(bq3Var, i, bfVar, iS & 126);
            bfVar.Z(true);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new hc(bq3Var, i, i24, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004c  */
    /* JADX WARN: Code duplicated, block: B:53:0x017b  */
    /* JADX WARN: Code duplicated, block: B:60:0x018d  */
    public static final void K(List list, j78.ds dsVar, boolean z, p69.b bVar, h9.m mVar, int i, int i24) {
        boolean z8;
        boolean z10;
        boolean z11;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(569912619);
        int iGF = g51.d.GF(bfVar, bVar, i, g51.d.BP(bfVar, z, i, i24, g51.d.H7(bfVar, dsVar, i, g51.d.H4(bfVar, list, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            if ((i24 & 4) != 0) {
                z = false;
            }
            k61.h hVarBJ = k26.h.BJ(bfVar);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            Object obj = objBV;
            if (objBV == bsVar) {
                if (z && hVarBJ.BD()) {
                    z11 = hVarBJ.F();
                }
                boolean[] zArr = {z11};
                bfVar.CQ(zArr);
                obj = zArr;
            }
            boolean[] zArr2 = (boolean[]) obj;
            bfVar.CD(-2069770966);
            int iB7 = p52.bl.B7(p52.b3.B5(list, 10));
            if (iB7 < 16) {
                iB7 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
            for (Object obj2 : list) {
                linkedHashMap.put(obj2, zm.G((j78.hr) obj2, bfVar));
            }
            bfVar.Z(false);
            bfVar.CD(-2069767152);
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list) {
                if (obj3 instanceof j78.hp) {
                    arrayList.add(obj3);
                }
            }
            int iB8 = p52.bl.B7(p52.b3.B5(arrayList, 10));
            if (iB8 < 16) {
                iB8 = 16;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iB8);
            int size = arrayList.size();
            int i39 = 0;
            while (i39 < size) {
                Object obj4 = arrayList.get(i39);
                i39++;
                d3.d9 d9Var = zm.B;
                linkedHashMap2.put(obj4, g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f14256c, bfVar));
            }
            bfVar.Z(false);
            h9.c6 c6VarB4 = cg7.B4(bfVar);
            z9.x lifecycle = ((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle();
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV2);
            }
            h9.c6 c6Var = (h9.c6) objBV2;
            if (!C3(bfVar) || ((Boolean) bVar.invoke()).booleanValue()) {
                bfVar.CD(262865399);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2069749239);
                h9.j.L(bfVar, lifecycle, (p69.j) g51.r.C(bfVar, bfVar.N(lifecycle) | bfVar.N(zArr2) | bfVar.L(hVarBJ), new dp((Object) lifecycle, (Object) zArr2, (Object) hVarBJ, (Object) c6Var, (byte) 6)));
                bfVar.Z(false);
            }
            Object objBV3 = bfVar.BV();
            Object obj5 = objBV3;
            if (objBV3 == bsVar) {
                boolean[] zArr3 = {false};
                bfVar.CQ(zArr3);
                obj5 = zArr3;
            }
            boolean[] zArr4 = (boolean[]) obj5;
            h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
            Boolean bool = (Boolean) c6Var.getValue();
            bool.getClass();
            boolean zN = bfVar.N(zArr4) | bfVar.L(c6VarBS);
            if ((iGF & 112) != 32) {
                z8 = false;
                if ((iGF & 64) != 0 && bfVar.N(dsVar)) {
                    z8 = true;
                }
            } else {
                z8 = true;
            }
            boolean z12 = zN | z8;
            if ((iGF & 14) != 4) {
                z10 = false;
                if ((iGF & 8) != 0 && bfVar.N(list)) {
                    z10 = true;
                }
            } else {
                z10 = true;
            }
            h9.j.N(dsVar, list, bool, (p69.j) g51.r.C(bfVar, bfVar.N(linkedHashMap) | z10 | z12 | bfVar.N(linkedHashMap2) | bfVar.L(hVarBJ) | bfVar.L(c6VarB4), new d37.gb(zArr4, dsVar, list, hVarBJ, c6Var, c6VarBS, linkedHashMap, linkedHashMap2, c6VarB4)), bfVar);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new i62.cg((Object) list, (Object) dsVar, z, (p51.d) bVar, i, i24, (byte) 11);
        }
    }

    public static final void L(final List list, final String str, final boolean z, float f, final p69.g gVar, final j6.w wVar, final cv cvVar, final String str2, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1520677753);
        if (g51.d.JB(bfVar, g51.d.F4(bfVar, str2, i, 0, g51.d.DM(bfVar, cvVar, i, 0, g51.d.D5(bfVar, wVar, i, 0, g51.d.GJ(bfVar, gVar, i, g51.d.BQ(bfVar, f, i, g51.d.BC(bfVar, z, i, g51.d.V(bfVar, str, i, g51.d.H4(bfVar, list, i, i)))))))))) {
            e4.d3 d3Var = g86.f2.B;
            float f22 = g86.cl.BG(bfVar) ? 0.0f : 2.0f;
            float f59 = 32.0f;
            if (g86.cl.BG(bfVar)) {
                e4.d3 d3Var2 = g86.ct.B;
                f59 = 40.0f;
            }
            final long jD = o6.p.D(48.0f, f59);
            Iterator it = list.iterator();
            int i24 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i24 = -1;
                    break;
                } else if (p70.q.H(((d09.h8) it.next()).B, str)) {
                    break;
                } else {
                    i24++;
                }
            }
            final b08.b9 b9VarH = k.H("ranges", i24, list.size(), false, false, f22, false, false, bfVar, 27654, 192);
            final k56.jj jjVarF = k56.lh.F(bfVar);
            o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
            final float fD1 = dVar.D1(dVar.BX(f22) + dVar.BX(f));
            final float f83 = f22;
            h9.j.C(e0.b9.B.B((e0.b7) b9VarH.CJ), i9.k.G(-414133945, new p69.j() { // from class: j84.b54
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    h9.m mVar2 = (h9.m) obj;
                    if (g51.d.J9(mVar2, ((Integer) obj2).intValue())) {
                        final boolean z8 = z;
                        final b08.b9 b9Var = b9VarH;
                        j6.w wVarTS = wVar.TS(z8 ? e4.q.B8((j6.w) b9Var.CH, jh.BB, 0.0f, 2) : e4.dn.H(j6.s.CF, 1.0f));
                        final List list2 = list;
                        final p69.g gVar2 = gVar;
                        final cv cvVar2 = cvVar;
                        final String str3 = str2;
                        final k56.jj jjVar = jjVarF;
                        final long j = jD;
                        final float f100 = fD1;
                        final float f101 = f83;
                        final String str4 = str;
                        g86.cl.B0(384, 2, mVar2, i9.k.G(-1032884699, new p69.k() { // from class: j84.b55
                            /* JADX WARN: Code duplicated, block: B:18:0x0089  */
                            @Override // p69.k
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                String strT;
                                p6 p6Var;
                                j6.w wVarP;
                                j6.w wVarTS2;
                                boolean zBG;
                                j6.w wVarM;
                                g86.f3 f3Var = (g86.f3) obj3;
                                h9.m mVar3 = (h9.m) obj4;
                                int iIntValue = ((Integer) obj5).intValue();
                                int iF = g51.d.F(mVar3, f3Var, iIntValue, iIntValue);
                                if (g51.d.J6(mVar3, iF)) {
                                    int i39 = 0;
                                    for (Object obj6 : list2) {
                                        int i100 = i39 + 1;
                                        if (i39 < 0) {
                                            p52.v.B3();
                                            throw null;
                                        }
                                        d09.h8 h8Var = (d09.h8) obj6;
                                        h9.bf bfVar2 = (h9.bf) mVar3;
                                        bfVar2.C8(787479044, h8Var.B);
                                        String strC = cq4.C(h8Var, bfVar2);
                                        String str5 = h8Var.C;
                                        if (p79.b5.C5(strC, str5, true)) {
                                            if (strC.length() != str5.length()) {
                                                int iJ = k33.b1.J(strC, str5.length());
                                                if (k33.b1.B0(iJ) || cq4.B.contains(k26.h.G(iJ))) {
                                                    bfVar2.CD(-1014878685);
                                                    strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f142585, new Object[]{h8Var.C, strC}, bfVar2);
                                                    bfVar2.Z(false);
                                                }
                                            }
                                            bfVar2.CD(-1014879911);
                                            bfVar2.Z(false);
                                            String str6 = h8Var.C;
                                            strT = str6.concat(p79.x.CH(strC, str6.length()));
                                        } else {
                                            bfVar2.CD(-1014878685);
                                            strT = g35.f.T(R.string._0_resource_name_obfuscated_res_0x7f142585, new Object[]{h8Var.C, strC}, bfVar2);
                                            bfVar2.Z(false);
                                        }
                                        p69.g gVar3 = gVar2;
                                        p69.b bVar = (p69.b) g51.r.C(bfVar2, bfVar2.L(gVar3) | bfVar2.L(h8Var), new mm(gVar3, h8Var, (byte) 26));
                                        j6.s sVar = j6.s.CF;
                                        cv cvVar3 = cvVar2;
                                        if (cvVar3 == null) {
                                            bfVar2.CD(-1357829349);
                                            bfVar2.Z(false);
                                            wVarTS2 = null;
                                        } else {
                                            bfVar2.CD(787483046);
                                            String str7 = h8Var.B;
                                            boolean zH = p70.q.H(str7, str3);
                                            HashMap map = cvVar3.B3;
                                            if (zH) {
                                                j20.b5 b5Var = cvVar3.F;
                                                Object objInvoke = map.get(str7);
                                                if (objInvoke == null) {
                                                    objInvoke = b5Var.invoke();
                                                    map.put(str7, objInvoke);
                                                }
                                                p6Var = (p6) objInvoke;
                                            } else {
                                                p6Var = (p6) map.get(str7);
                                            }
                                            boolean zL = bfVar2.L(cvVar3) | bfVar2.L(str7);
                                            Object objBV = bfVar2.BV();
                                            if (zL || objBV == h9.l.B) {
                                                objBV = cvVar3.C(new b53(str7));
                                                bfVar2.CQ(objBV);
                                            }
                                            j6.w wVar2 = (j6.w) objBV;
                                            if (p6Var == null) {
                                                bfVar2.CD(-856946616);
                                                bfVar2.Z(false);
                                                wVarP = null;
                                            } else {
                                                bfVar2.CD(249451225);
                                                wVarP = p6Var.P(bfVar2);
                                                bfVar2.Z(false);
                                            }
                                            if (wVarP == null) {
                                                wVarP = sVar;
                                            }
                                            wVarTS2 = wVar2.TS(wVarP);
                                            bfVar2.Z(false);
                                        }
                                        if (wVarTS2 == null) {
                                            wVarTS2 = sVar;
                                        }
                                        boolean z10 = z8;
                                        if (z10) {
                                            bfVar2.CD(787496549);
                                            e4.d3 d3Var3 = g86.f2.B;
                                            zBG = g86.cl.BG(bfVar2);
                                            bfVar2.Z(false);
                                        } else {
                                            bfVar2.CD(-1357445548);
                                            bfVar2.Z(false);
                                            zBG = true;
                                        }
                                        j6.w wVarD = sVar;
                                        if (!zBG) {
                                            wVarD = k56.lh.D(sVar, jjVar, j, false, false, bVar);
                                        }
                                        float f102 = f100;
                                        if (z10) {
                                            bfVar2.CD(787503679);
                                            wVarM = h9.BN(b9Var.B(i39, bfVar2, 64), 0.0f, f102, false, 0.0f, 12).TS(wVarD);
                                            bfVar2.Z(false);
                                        } else {
                                            bfVar2.CD(787506423);
                                            bfVar2.Z(false);
                                            wVarM = e4.dn.M(h9.BN(sVar, f101, f102, false, 0.0f, 12), 48.0f, 0.0f, 2);
                                        }
                                        g86.cl.Z(f3Var, p70.q.H(h8Var.B, str4), bVar, wVarTS2.TS(wVarM), null, null, i9.k.G(2040526770, new ml(h8Var, strT, (byte) 7), bfVar2), bfVar2, (iF & 14) | 1572864, 24);
                                        bfVar2.Z(false);
                                        i39 = i100;
                                    }
                                } else {
                                    ((h9.bf) mVar3).C4();
                                }
                                return p51.b2.B;
                            }
                        }, mVar2), wVarTS, false);
                    } else {
                        ((h9.bf) mVar2).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, 56);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f25.b3(list, str, z, f, gVar, wVar, cvVar, str2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x008d  */
    /* JADX WARN: Code duplicated, block: B:8:0x0044  */
    public static final void M(j83.r2 r2Var, p69.b bVar, k61.cp cpVar, h9.m mVar, int i) {
        Object obj;
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(843055066);
        int iHB = g51.d.HB(bfVar, cpVar, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, r2Var, i, i)));
        if (g51.d.JF(bfVar, iHB)) {
            k61.h hVarBJ = k26.h.BJ(bfVar);
            String strS = g35.f.S(R.string._0_resource_name_obfuscated_res_0x7f1424a0, bfVar);
            j83.r1 r1Var = (j83.r1) r2Var.C.getValue();
            boolean zD = g51.r.D(iHB, 4);
            Object objBV = bfVar.BV();
            if (zD) {
                int[] iArr = {-1};
                bfVar.CQ(iArr);
                obj = iArr;
            } else {
                obj = objBV;
                if (objBV == h9.l.B) {
                    int[] iArr2 = {-1};
                    bfVar.CQ(iArr2);
                    obj = iArr2;
                }
            }
            int[] iArr3 = (int[]) obj;
            h47.d.M(z9.v.ON_STOP, null, (p69.b) g51.r.C(bfVar, bfVar.N(iArr3) | g51.r.D(iHB, 4), new b75((Object) iArr3, (Object) r2Var, (byte) 5)), bfVar, 6, 2);
            boolean zL = bfVar.L(hVarBJ) | bfVar.N(r1Var) | bfVar.N(iArr3);
            if ((iHB & 896) != 256) {
                z = false;
                if ((iHB & 512) != 0 && bfVar.N(cpVar)) {
                    z = true;
                }
            } else {
                z = true;
            }
            p69.b bVar2 = (p69.b) g51.r.C(bfVar, zL | z, new ft((Object) r1Var, (Object) iArr3, (Object) hVarBJ, (Object) cpVar, (byte) 12));
            h9.j.P(r2Var, r1Var, (p69.j) g51.r.C(bfVar, bfVar.L(bVar2) | g51.r.D(iHB, 4), new j77.n(bVar2, r2Var, (byte) 10)), bfVar);
            br4.B7(new Object[]{r2Var}, p52.v.V(r1Var), (p69.b) g51.r.C(bfVar, g51.r.D(iHB, 32), new rx(bVar, (byte) 2)), 500L, (p69.b) g51.r.C(bfVar, g51.r.D(iHB, 4) | bfVar.L(bVar2) | bfVar.L(hVarBJ) | bfVar.L(strS), new ft((Object) r2Var, (Object) bVar2, (Object) hVarBJ, (Object) strS, (byte) 13)), bfVar, 3072, 0);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new v2(r2Var, bVar, cpVar, i, (byte) 3);
        }
    }

    public static final void N(j78.gk gkVar, bk6 bk6Var, g62.c cVar, bj6 bj6Var, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-615518344);
        int iHH = g51.d.HH(bfVar, bj6Var, i, i24, g51.d.HB(bfVar, cVar, i, g51.d.V(bfVar, bk6Var, i, g51.d.F(bfVar, gkVar, i, i))));
        if (g51.d.JC(bfVar, iHH)) {
            if ((i24 & 8) != 0) {
                bj6Var = null;
            }
            List<j78.f5> listBT = p52.b2.BT(gkVar.CL, 1);
            ArrayList arrayList = new ArrayList();
            for (j78.f5 f5Var : listBT) {
                j78.g4 g4VarK = f5Var.K();
                p51.k kVar = g4VarK != null ? new p51.k(g4VarK, f5Var) : null;
                if (kVar != null) {
                    arrayList.add(kVar);
                }
            }
            int size = arrayList.size();
            bk6 bk6Var2 = bk6Var;
            int i39 = 0;
            while (true) {
                int i100 = i39;
                if (i100 >= size) {
                    break;
                }
                i39++;
                p51.k kVar2 = (p51.k) arrayList.get(i100);
                j78.g4 g4Var = (j78.g4) kVar2.CF;
                j78.f5 f5Var2 = (j78.f5) kVar2.CG;
                bfVar.C8(1192369886, Integer.valueOf(g4Var.M7()));
                int i101 = iHH & 14;
                bk6 bk6VarBZ = BZ(gkVar, g4Var.M7(), bfVar, i101);
                boolean zL = bfVar.L(f5Var2);
                Object objBV = bfVar.BV();
                int i102 = 0;
                if (zL || objBV == h9.l.B) {
                    objBV = new bd0(new j82.fc(1, f5Var2, null, "", "2ee94abfa008", i102, (byte) 23), new rb(0, f5Var2, null, "", "075e14df65e8", 0, (byte) 29), new ww(f5Var2, (byte) 9), f5Var2.K1, f5Var2);
                    bfVar.CQ(objBV);
                }
                bk6 bk6Var3 = bk6Var2;
                bj0.Q(g4Var, (p69.b) ((p70.m) g51.r.C(bfVar, bfVar.N(f5Var2), new rb(0, f5Var2, null, "", "dab4041e07ce", i102, (byte) 28))), (p69.g) g51.r.C(bfVar, g51.r.D(iHH, 4) | bfVar.N(g4Var), new j80.h(gkVar, g4Var, (byte) 1)), (p69.b) g51.r.C(bfVar, g51.r.D(iHH, 4) | bfVar.N(g4Var), new j80.j(gkVar, g4Var, (byte) 2)), (p69.b) g51.r.C(bfVar, bfVar.L(bk6Var3), new bh8(bk6Var3, (byte) 1)), (bd0) objBV, (p69.b) g51.r.C(bfVar, g51.r.D(iHH, 4) | bfVar.N(g4Var), new j80.j(gkVar, g4Var, (byte) 3)), bk6VarBZ, BX(gkVar, g4Var.M7(), f5Var2.JZ, bj6Var, bfVar, (iHH & 7168) | i101 | 4096), cVar, true, bfVar, (iHH << 21) & 1879048192, 6, 0);
                bfVar.Z(false);
                bk6Var2 = bk6VarBZ;
            }
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f44.gc((Object) gkVar, (Object) bk6Var, (Object) cVar, (Object) bj6Var, i, i24, (byte) 27);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    public static final void P(bj6 bj6Var, p92.p pVar, h9.m mVar, int i) {
        boolean z;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-665184117);
        int iH7 = g51.d.H7(bfVar, pVar, i, g51.d.H4(bfVar, bj6Var, i, i));
        if (g51.d.J6(bfVar, iH7)) {
            j83.r6 r6Var = bj6Var.B;
            if ((iH7 & 14) != 4) {
                z = false;
                if ((iH7 & 8) != 0 && bfVar.L(bj6Var)) {
                    z = true;
                }
            } else {
                z = true;
            }
            Object objBV = bfVar.BV();
            if (z || objBV == h9.l.B) {
                objBV = new bj4(r6Var, bj6Var);
                bfVar.CQ(objBV);
            }
            F((bj4) objBV, pVar, bfVar, iH7 & 112);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new bb2(bj6Var, pVar, i, (byte) 2);
        }
    }

    public static final void Q(final String str, boolean z, p69.b bVar, j6.w wVar, String str2, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1232488807);
        int iCN = g51.d.CN(bfVar, str2, i, i24, g51.d.C5(bfVar, wVar, i, i24, g51.d.GB(bfVar, bVar, i, g51.d.W(bfVar, z, i, g51.d.F(bfVar, str, i, i)))));
        if (g51.d.J8(bfVar, iCN)) {
            int i39 = i24 & 8;
            j6.w wVarB = j6.s.CF;
            if (i39 != 0) {
                wVar = wVarB;
            }
            if ((i24 & 16) != 0) {
                str2 = null;
            }
            g86.bt btVar = z ? g86.bn.CH : g86.bk.CH;
            g86.bb bbVar = g86.bb.CF;
            k3.b1 b1VarV2 = btVar.V2(bbVar, bfVar, 6);
            final long j = b1VarV2 != null ? b1VarV2.B : 0L;
            final long jQJ = btVar.QJ(bbVar, bfVar, 6);
            k3.b1 b1VarS9 = btVar.S9(bbVar, bfVar, 6);
            final long j30 = b1VarS9 != null ? b1VarS9.B : 0L;
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            if (objBV == bsVar) {
                objBV = d37.b5.D(bfVar);
            }
            final e2.s sVar = (e2.s) objBV;
            g86.b6 b6Var = g86.b6.H;
            final float fC = b6Var.C(bfVar);
            final f3.l lVarB = g86.s.B(b6Var, bfVar, 54);
            final k51.ct ctVarJ = k51.cx.J(lVarB, sVar, true, true, bfVar, 3504, 16);
            final n4.bs bsVarF = b6Var.F(bfVar);
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = new n4.bn[1];
                bfVar.CQ(objBV2);
            }
            final n4.bn[] bnVarArr = (n4.bn[]) objBV2;
            final bq3 bq3Var = (bq3) bfVar.Q(jh.B5);
            j6.m mVar2 = j6.c.CK;
            j6.w wVarBL = k56.b.BL(wVar, 48.0f, 0.0f, 0.0f, 14);
            j6.w wVarC0 = wVarB;
            if (bq3Var == null) {
                wVarC0 = k56.cr.C0(ctVarJ.C, z, sVar, null, new n1.r(4), bVar);
            }
            j6.w wVarTS = wVarBL.TS(wVarC0);
            if (str2 == null || bq3Var != null) {
                bfVar.CD(989288577);
                bfVar.Z(false);
            } else {
                bfVar.CD(989289361);
                wVarB = n1.x.B(wVarB, (p69.g) g51.r.C(bfVar, g51.r.D(iCN, 16384), new g1(str2, (byte) 16)));
                bfVar.Z(false);
            }
            g51.h.B(bfVar, wVarTS.TS(wVarB), e4.z.D(mVar2, false));
            final String str3 = str2;
            h9.j.C(e8.l.L(jQJ, h0.bw.B), i9.k.G(-1014213665, new p69.j() { // from class: j84.bn8
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    p69.g gVar;
                    j6.w wVarM;
                    h9.bf bfVar2;
                    h9.m mVar3 = (h9.m) obj;
                    if (g51.d.J9(mVar3, ((Integer) obj2).intValue())) {
                        String str4 = str3;
                        n4.bn[] bnVarArr2 = bnVarArr;
                        h9.bf bfVar3 = (h9.bf) mVar3;
                        if (str4 == null) {
                            bfVar3.CD(656045150);
                            bfVar3.Z(false);
                            gVar = null;
                        } else {
                            bfVar3.CD(656056466);
                            gVar = (p69.g) g51.r.C(bfVar3, bfVar3.N(bnVarArr2), new bn9(bnVarArr2, (byte) 0));
                            bfVar3.Z(false);
                        }
                        j6.w wVarB2 = j6.s.CF;
                        j6.w wVarB4 = e4.dn.B4(wVarB2, 48.0f, 0.0f, 2);
                        bq3 bq3Var2 = bq3Var;
                        f3.l lVar = lVarB;
                        if (bq3Var2 != null) {
                            h9.bf bfVar4 = (h9.bf) mVar3;
                            bfVar4.CD(656675970);
                            wVarM = k0.l.J(jh.DZ(n1.x.B(wVarB2, (p69.g) g51.r.C(bfVar4, false, new d50.v((byte) 19))), bq3Var2, lVar), (p69.g) g51.r.C(bfVar4, false, new g92.cj((byte) 16)));
                            bfVar4.Z(false);
                        } else {
                            h9.bf bfVar5 = (h9.bf) mVar3;
                            bfVar5.CD(656910330);
                            j6.w wVarD = k0.l.D(wVarB2, lVar);
                            e4.d3 d3Var = k51.cx.B;
                            j6.w wVarB3 = d5.c7.B(wVarD.TS(ctVarJ.B), sVar, (d5.cc) bfVar5.Q(d5.c7.B));
                            long j60 = j;
                            wVarM = d5.t.M(k0.l.G(wVarB3, (p69.g) g51.r.C(bfVar5, bfVar5.K(j60), new g91.b(j60, (byte) 23))), g86.s.B, j30, lVar);
                            bfVar5.Z(false);
                        }
                        j6.w wVarB7 = k56.h8.B7(e4.dn.BB(e4.q.B5(wVarB4.TS(wVarM), g86.s.C), null, 3), fC);
                        if (str4 == null) {
                            bfVar2 = (h9.bf) mVar3;
                            bfVar2.CD(298309927);
                        } else {
                            bfVar2 = (h9.bf) mVar3;
                            bfVar2.CD(298310751);
                            wVarB2 = n1.x.B(wVarB2, (p69.g) g51.r.C(bfVar2, bfVar2.N(bnVarArr2), new bn9(bnVarArr2, (byte) 1)));
                        }
                        bfVar2.Z(false);
                        h0.kt.C(str, wVarB7.TS(wVarB2), jQJ, null, 0L, null, null, 0L, null, null, 0L, 5, false, 1, 0, gVar, bsVarF, mVar3, 0, 24960, 45048);
                    } else {
                        ((h9.bf) mVar3).C4();
                    }
                    return p51.b2.B;
                }
            }, bfVar), bfVar, 56);
            bfVar.Z(true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new j44.g(str, z, bVar, wVar, str2, i, i24);
        }
    }

    public static final void R(Object obj, p69.b bVar, p69.g gVar, p69.g gVar2, p69.b bVar2, p69.g gVar3, p69.g gVar4, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(110783336);
        int iGQ = g51.d.GQ(bfVar, gVar4, i, g51.d.GP(bfVar, gVar3, i, i24, g51.d.GJ(bfVar, bVar2, i, g51.d.GF(bfVar, gVar2, i, g51.d.GB(bfVar, gVar, i, g51.d.G7(bfVar, bVar, i, g51.d.G5(bfVar, obj, i, i)))))));
        if (g51.d.JD(bfVar, iGQ)) {
            if ((i24 & 32) != 0) {
                gVar3 = (p69.g) g51.r.C(bfVar, false, new bm9((byte) 2));
            }
            h9.j.L(bfVar, obj, (p69.j) g51.r.C(bfVar, g51.r.D(iGQ, 1050624) | g51.r.D(iGQ, 16416) | g51.r.D(iGQ, 131328), new i68.d(bVar, bVar2, gVar3, gVar, gVar2, gVar4)));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d2.b9(obj, (Object) bVar, (Object) gVar, (Object) gVar2, (Object) bVar2, (Object) gVar3, (p51.d) gVar4, i, i24, (byte) 15);
        }
    }

    public static final void S(final j83.dd ddVar, final k61.cc ccVar, h9.m mVar, final int i) {
        h9.ct ctVarB5;
        p69.j jVar;
        h9.cj cjVar = ddVar.D6;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1848808151);
        int iV = g51.d.V(bfVar, ccVar, i, g51.d.F(bfVar, ddVar, i, i));
        if (g51.d.J6(bfVar, iV)) {
            final byte b = 0;
            if (((List) cjVar.getValue()).isEmpty()) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                } else {
                    jVar = new p69.j() { // from class: j84.bq0
                        @Override // p69.j
                        public final Object invoke(Object obj, Object obj2) {
                            byte b44 = b;
                            p51.b2 b2Var = p51.b2.B;
                            int i24 = i;
                            k61.cc ccVar2 = ccVar;
                            j83.dd ddVar2 = ddVar;
                            h9.m mVar2 = (h9.m) obj;
                            ((Integer) obj2).intValue();
                            switch (b44) {
                                case 0:
                                    zf.S(ddVar2, ccVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                                default:
                                    zf.S(ddVar2, ccVar2, mVar2, h9.j.C2(i24 | 1));
                                    break;
                            }
                            return b2Var;
                        }
                    };
                }
            } else {
                h9.c6 c6VarBS = h9.j.BS(g35.k.B(bfVar), bfVar);
                br4.B7(new Object[]{ddVar}, (List) cjVar.getValue(), (p69.b) g51.r.C(bfVar, g51.r.D(iV, 4), new j83.cc(ddVar, (byte) 9)), 7000L, (p69.b) g51.r.C(bfVar, g51.r.D(iV, 36) | bfVar.L(c6VarBS), new bq1(ddVar, ccVar, c6VarBS, b)), bfVar, 3072, 0);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: j84.bq0
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    p51.b2 b2Var = p51.b2.B;
                    int i24 = i;
                    k61.cc ccVar2 = ccVar;
                    j83.dd ddVar2 = ddVar;
                    h9.m mVar2 = (h9.m) obj;
                    ((Integer) obj2).intValue();
                    switch (b410) {
                        case 0:
                            zf.S(ddVar2, ccVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                        default:
                            zf.S(ddVar2, ccVar2, mVar2, h9.j.C2(i24 | 1));
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    public static final void T(d09.hm hmVar, l2 l2Var, boolean z, float f, boolean z8, int i, h9.m mVar, int i24) {
        j6.w wVarC;
        e4.j jVar = e4.q.D;
        j6.k kVar = j6.c.K1;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-1234411598);
        int iCC = g51.d.CC(bfVar, z8, i24, g51.d.BQ(bfVar, f, i24, g51.d.BC(bfVar, z, i24, g51.d.V(bfVar, l2Var, i24, g51.d.F(bfVar, hmVar, i24, i24)))));
        if ((196608 & i24) == 0) {
            iCC |= bfVar.J(d2.fn.X(i)) ? 131072 : 65536;
        }
        if (g51.d.J5(bfVar, iCC)) {
            j93.b3 b3Var = j93.b4.B;
            j93.x xVarB = j93.b4.B(bfVar);
            boolean zD = g51.r.D(iCC, 4) | bfVar.L(xVarB);
            Object objBV = bfVar.BV();
            h9.bs bsVar = h9.l.B;
            Object obj = objBV;
            if (zD || objBV == bsVar) {
                int size = hmVar.C.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i39 = 0; i39 < size; i39++) {
                    arrayList.add(new k3.b1(j77.w.R(xVarB, i39)));
                }
                bfVar.CQ(arrayList);
                obj = arrayList;
            }
            List list = (List) obj;
            o6.d dVar = (o6.d) bfVar.Q(m4.cm.H);
            int iBX = dVar.BX(8.0f);
            float f22 = jh.CV;
            float fD1 = dVar.D1(iBX + dVar.BX(f22));
            e4.b6 b6VarB = e4.b5.B(new e4.m(f22, true, new f62.bs((byte) 9)), kVar, bfVar, 0);
            j6.w wVarBL = j6.s.CF;
            g51.h.B(bfVar, wVarBL, b6VarB);
            g51.h.B(bfVar, wVarBL, e4.b5.B(jVar, kVar, bfVar, 0));
            if (hmVar.D) {
                bfVar.CD(-1192785028);
            } else {
                bfVar.CD(-1701048549);
                dr.R(hmVar.B, null, 0.0f, false, f, fD1, z8, bfVar, ((iCC << 3) & 57344) | ((iCC << 6) & 3670016), 14);
            }
            bfVar.Z(false);
            boolean zD2 = g51.r.D(iCC, 4) | bfVar.L(list);
            Object objBV2 = bfVar.BV();
            Object obj2 = objBV2;
            if (zD2 || objBV2 == bsVar) {
                List list2 = hmVar.C;
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(list2, 10));
                int i100 = 0;
                for (Object obj3 : list2) {
                    int i101 = i100 + 1;
                    if (i100 < 0) {
                        p52.v.B3();
                        throw null;
                    }
                    arrayList2.add(new h04.j((float) ((d09.hn) obj3).D, ((k3.b1) list.get(i100)).B));
                    i100 = i101;
                }
                bfVar.CQ(arrayList2);
                obj2 = arrayList2;
            }
            List list3 = (List) obj2;
            long jB3 = xVarB.B.B3();
            if (hmVar.D) {
                bfVar.CD(-1701018451);
                wVarC = n1.x.C(h9.BN(wVarBL, f, jh.CV, z8, 0.0f, 8), true, (p69.g) g51.r.C(bfVar, g51.r.D(iCC, 4), new bg5(hmVar, (byte) 3)));
                bfVar.Z(false);
            } else {
                bfVar.CD(-1701016050);
                bfVar.Z(false);
                wVarC = wVarBL;
            }
            h04.h.G(list3, null, wVarC, 1, jB3, i, bfVar, (iCC & 458752) | 3120, 0);
            bfVar.Z(true);
            if (z) {
                bfVar.CD(-2012153539);
                wVarBL = k56.cr.BL(wVarBL, 0.0f, 0.0f, 0.0f, jh.DW(bfVar), 7);
                bfVar.Z(false);
            } else {
                bfVar.CD(-2012152316);
                bfVar.Z(false);
            }
            g51.h.B(bfVar, wVarBL, e4.b5.B(jVar, kVar, bfVar, 0));
            bfVar.CD(588219826);
            int i102 = 0;
            for (Object obj4 : hmVar.C) {
                int i103 = i102 + 1;
                if (i102 < 0) {
                    p52.v.B3();
                    throw null;
                }
                d09.hn hnVar = (d09.hn) obj4;
                String str = hnVar.B;
                String strCG = h9.CG(l2Var, hnVar.D, bfVar);
                String strCH = h9.CH(l2Var, hnVar.D, bfVar);
                j78.bz bzVar = hnVar.C;
                int i104 = 2;
                if (hnVar.F) {
                    i104 = 3;
                }
                dr.N(str, strCG, strCH, l2Var.T(bzVar, i104, false), ((k3.b1) list.get(i102)).B, null, null, false, 0L, null, bfVar, 14352384, 768);
                i102 = i103;
            }
            h0.ct.B5(bfVar, false, true, true);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f16.cs5(hmVar, l2Var, z, f, z8, i, i24);
        }
    }

    public static final void V(boolean z, i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-581077742);
        int iG7 = g51.d.G7(bfVar, dVar, i, g51.d.Q(bfVar, z, i, 0, i));
        if (g51.d.J6(bfVar, iG7)) {
            Object objBV = bfVar.BV();
            if (objBV == h9.l.B) {
                objBV = h9.j.BH(Boolean.FALSE);
                bfVar.CQ(objBV);
            }
            h9.c6 c6Var = (h9.c6) objBV;
            Boolean bool = (Boolean) c6Var.getValue();
            bool.booleanValue();
            bfVar.C8(-69956488, bool);
            boolean zBooleanValue = ((Boolean) c6Var.getValue()).booleanValue();
            j6.w wVarC = j6.s.CF;
            if (!zBooleanValue) {
                bfVar.CD(-69954755);
                wVarC = m1.v.J(wVarC, 0.0f, null, (p69.g) g51.r.C(bfVar, false, new v1(c6Var, (byte) 8)), 5);
            } else if (z) {
                bfVar.CD(-69951518);
                wVarC = n1.x.C(wVarC, false, (p69.g) g51.r.C(bfVar, false, new bm9((byte) 4)));
            } else {
                bfVar.CD(-69949830);
            }
            bfVar.Z(false);
            d54.ss.W(iG7 & 112, dVar, wVarC, bfVar, false);
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new d54.fz(z, dVar, i, (byte) 17);
        }
    }

    public static final void W(b05.cc ccVar, p69.b bVar, String str, i9.d dVar, h9.m mVar, int i) {
        Object objQ;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(256924168);
        int iGF = g51.d.GF(bfVar, dVar, i, g51.d.BB(bfVar, str, i, g51.d.G7(bfVar, bVar, i, g51.d.F(bfVar, ccVar, i, i))));
        if (g51.d.JC(bfVar, iGF)) {
            k61.h hVarBJ = k26.h.BJ(bfVar);
            if (str == null) {
                objQ = d37.b5.Q(bfVar, 2090997306, R.string._0_resource_name_obfuscated_res_0x7f1424d1, bfVar, false);
            } else {
                bfVar.CD(2090996841);
                bfVar.Z(false);
                objQ = str;
            }
            z9.x lifecycle = ((z9.b4) bfVar.Q(b00.b1.B)).getLifecycle();
            int i24 = iGF >> 3;
            h9.c6 c6VarBS = h9.j.BS(bVar, bfVar);
            Object objBV = bfVar.BV();
            Object obj = h9.l.B;
            if (objBV == obj) {
                objBV = new m1.bh[1];
                bfVar.CQ(objBV);
            }
            m1.bh[] bhVarArr = (m1.bh[]) objBV;
            h9.j.M(ccVar, lifecycle, objQ, hVarBJ, (p69.j) g51.r.C(bfVar, bfVar.N(lifecycle) | bfVar.L(c6VarBS) | g51.r.D(iGF, 4) | bfVar.L(hVarBJ) | bfVar.N(bhVarArr) | bfVar.L(objQ), new i02.d9((Object) lifecycle, (Object) c6VarBS, (Object) ccVar, (Object) hVarBJ, objQ, (Object) bhVarArr, (byte) 23)), bfVar);
            Object objBV2 = bfVar.BV();
            if (objBV2 == obj) {
                objBV2 = m1.x.T(j6.s.CF, new d54.xm(bhVarArr, (byte) 21));
                bfVar.CQ(objBV2);
            }
            dVar.invoke((j6.w) objBV2, objQ, bfVar, Integer.valueOf((i24 & 896) | 6));
        } else {
            bfVar.C4();
        }
        h9.ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new xx((Object) ccVar, (Object) bVar, str, (Object) dVar, i, (byte) 4);
        }
    }

    public static final j81.nm X(j81.nm nmVar, j81.nz nzVar, Set set) {
        Object next;
        boolean zEquals = nmVar.equals(j81.nk.CH);
        j81.nj njVar = j81.nj.CH;
        if (zEquals && nzVar != j81.nz.Start) {
            return njVar;
        }
        if (!(nmVar instanceof j81.nl)) {
            return nmVar;
        }
        Iterator it = set.iterator();
        loop0: while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            String str = (String) next;
            j81.nl nlVar = (j81.nl) nmVar;
            List listT = p52.v.T(nlVar.CF, nlVar.CG);
            if (!listT.isEmpty()) {
                Iterator it2 = listT.iterator();
                while (it2.hasNext()) {
                    j81.p3 p3Var = (j81.p3) ((Map) it2.next()).get(str);
                    if (p3Var == null || !BD(nzVar, p3Var)) {
                        break loop0;
                    }
                }
            }
        }
        String str2 = (String) next;
        if (str2 == null) {
            return nmVar;
        }
        String strB5 = d98.fq.B5("get_sample_pictures: the served set has no usable ", j78.bx.C4(str2), " picture for place ", nzVar.CF, " in light mode, dark mode or both (missing, not a readable WebP, more than 4000000 pixels, or too tall for its width), so that page shows the app's built-in pictures");
        f04.dp.C8(p52.v.S(strB5), g59.z.CG, strB5, null, false, null, null, 248);
        return njVar;
    }

    public static Object Z(k61.cc ccVar, g29.g gVar) {
        p51.j.F(gVar.CG);
        if (!gVar.CH) {
            h50.cv cvVar = new h50.cv((Object) ccVar, (byte) 16);
            gVar.CH = true;
            Object objC1 = p90.b9.C1(2500L, cvVar, gVar);
            p59.b bVar = p59.b.CF;
            if (objC1 == bVar) {
                return bVar;
            }
        }
        return p51.b2.B;
    }
}
