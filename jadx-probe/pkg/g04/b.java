package g04;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.net.Uri;
import android.util.Log;
import d2.f1;
import d5.dj;
import d5.dl;
import d50.cx;
import d54.b76;
import e4.cz;
import e4.d3;
import e4.dn;
import e89.sm;
import f04.f2;
import f4.c8;
import f88.cg;
import f88.dx;
import f88.k3;
import f88.kt;
import f88.kw;
import g8.cv;
import g8.cw;
import g82.br;
import g82.c7;
import g86.cq;
import g86.fk;
import h0.bg;
import h0.kl;
import h14.cb;
import h14.dr;
import h14.f6;
import h14.gz;
import h14.h4;
import h14.hw;
import h19.c4;
import h9.bs;
import h9.ct;
import h9.dq;
import h9.m;
import i22.bk;
import j16.bn;
import j93.bh;
import j93.bm;
import j93.d0;
import j93.d9;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Set;
import k32.fp;
import k32.fq;
import k51.h9;
import k51.kn;
import k56.cr;
import m1.bl;
import m1.c6;
import m4.cm;
import m4.dc;
import p51.b2;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static volatile i9.d B;
    public static volatile i9.d C;
    public static volatile i9.d D;
    public static volatile i9.d F;
    public static volatile i9.d G;
    public static volatile i9.d H;

    /* JADX WARN: Code duplicated, block: B:45:0x009b  */
    public static final void B(boolean z, p69.j jVar, g82.d dVar, h9.m mVar, int i, int i24) {
        int i39;
        cq cqVar;
        j6.w wVarQ;
        boolean z8;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(2125030420);
        int i100 = i24 & 1;
        if (i100 != 0) {
            i39 = i | 6;
        } else {
            i39 = i;
            if ((i & 6) == 0) {
                i39 = (bfVar.M(z) ? 4 : 2) | i;
            }
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.N(jVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.L(dVar) ? 256 : 128;
        }
        if (bfVar.C1((i39 & 147) != 146, i39 & 1)) {
            if (i100 != 0) {
                z = false;
            }
            bfVar.CD(911743104);
            boolean z10 = dVar.B;
            bs bsVar = h9.l.B;
            if (z10) {
                bfVar.CD(365742311);
                Object objBV = bfVar.BV();
                if (objBV == bsVar) {
                    objBV = new cq();
                    bfVar.CQ(objBV);
                }
                cqVar = (cq) objBV;
                bfVar.Z(false);
            } else {
                bfVar.CD(365774333);
                bfVar.Z(false);
                cqVar = null;
            }
            j6.s sVar = j6.s.CF;
            if (cqVar != null) {
                bfVar.CD(365821020);
                if (((i39 & 14) ^ 6) <= 4 || !bfVar.M(z)) {
                    z8 = (i39 & 6) == 4;
                }
                Object objBV2 = bfVar.BV();
                if (z8 || objBV2 == bsVar) {
                    objBV2 = fk.K(m1.x.Q(sVar, new c7(z, cqVar, 4)), cqVar);
                    bfVar.CQ(objBV2);
                }
                wVarQ = (j6.w) objBV2;
            } else {
                bfVar.CD(365925117);
                wVarQ = null;
            }
            bfVar.Z(false);
            if (wVarQ == null) {
                wVarQ = m1.x.Q(sVar, z ? br.J : br.H);
            }
            g51.h.B(bfVar, wVarQ, e4.z.D(j6.c.CF, false));
            h9.j.C(br.F.B(cqVar), jVar, bfVar, (i39 & 112) | 8);
            bfVar.Z(true);
            bfVar.Z(false);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new b76(z, jVar, dVar, i, i24);
        }
    }

    public static final Object B0(c6 c6Var) {
        Object objW = c6Var.W();
        bl blVar = objW instanceof bl ? (bl) objW : null;
        if (blVar != null) {
            return blVar.K3;
        }
        return null;
    }

    public static final g59.m B1(Enum r2) {
        String lowerCase = r2.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return new g59.m(lowerCase);
    }

    public static final boolean B3(Context context) {
        Object lVar;
        try {
            context.getAssets().open("pdfviewer/viewer.html").close();
            lVar = p51.b2.B;
        } catch (Throwable th) {
            lVar = new p51.l(th);
        }
        return !(lVar instanceof p51.l);
    }

    public static o6.h B4(Integer num, boolean z, int i, n4.bs bsVar, cz czVar, h9.m mVar, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(1417872455);
        if (num == null) {
            bfVar.Z(false);
            return null;
        }
        if (z || i > num.intValue()) {
            sm.P("linesBeforeHalfLine (", num, ") needs a field of several lines whose minimum lines (", i, ") are no more than it");
            return null;
        }
        float fD = d9.D(bsVar, bfVar, (i24 >> 9) & 14);
        o6.d dVar = (o6.d) bfVar.Q(cm.H);
        float fD3 = dVar.D3(dVar.BX(czVar.X6()) + dVar.BX(czVar.GT()) + ((num.intValue() + 0.5f) * fD));
        bfVar.Z(false);
        return new o6.h(fD3);
    }

    public static final boolean B5(Intent intent) {
        return p70.q.H(intent.getAction(), "android.intent.action.SEND") || p70.q.H(intent.getAction(), "android.intent.action.SEND_MULTIPLE");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0044 A[PHI: r0
      0x0044: PHI (r0v17 java.lang.String) = (r0v13 java.lang.String), (r0v18 java.lang.String) binds: [B:17:0x0042, B:15:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    public static final boolean B7(q20.br brVar) {
        i22.n nVar;
        String strB;
        q20.bf bfVar = brVar.B;
        if (brVar.C(g37.b1.class) == null && ((nVar = (i22.n) brVar.C(i22.n.class)) == null || !nVar.N)) {
            List list = g37.l.B;
            if (!g37.l.C(p79.x.DH(bfVar.F, "."))) {
                return false;
            }
            if (!i30.b.F(bfVar.H)) {
                i22.n nVar2 = (i22.n) brVar.C(i22.n.class);
                if (nVar2 == null || (strB6 = nVar2.C) == null) {
                    String strB6 = f93.h.B6(brVar);
                    strB = strB6 != null ? i25.d.B(strB6) : null;
                }
                if (strB == null || !i30.b.G(strB)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final g59.m B8(List list) {
        return new g59.m(p52.b2.C9(p52.b2.BX(list), ",", null, null, null, 62));
    }

    public static final q20.w B9(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (p70.q.H(((q20.w) obj).B, "sessionKey")) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        Object next = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long j = ((q20.w) next).D;
                do {
                    Object next2 = it.next();
                    long j30 = ((q20.w) next2).D;
                    if (j < j30) {
                        next = next2;
                        j = j30;
                    }
                } while (it.hasNext());
            }
        }
        return (q20.w) next;
    }

    public static final Intent BB(Intent intent, ComponentName componentName) {
        Intent intent2 = new Intent(intent);
        intent2.setComponent(componentName);
        intent2.removeExtra("com.anthropic.claude.intent.extra.SHARE_ATTACHMENT_DROPPED");
        g28.m mVar = (g28.m) g28.h.C.remove(Long.valueOf(g28.c.J(intent2, "com.anthropic.claude.intent.extra.PROCESS_STAMP", 0L)));
        if (mVar != null) {
            g28.h.B(intent2, mVar.B, mVar.C);
        }
        intent2.setFlags(872415232);
        if (!B5(intent2)) {
            intent2.setClipData(i93.m.T());
            return intent2;
        }
        intent2.addFlags(intent.getFlags() & 1);
        ClipData clipData = intent2.getClipData();
        intent2.setClipData(clipData != null ? i93.m.Z(clipData, new g70.c((byte) 11)) : i93.m.T());
        return intent2;
    }

    public static final g59.b2 BC(String str, g59.m mVar) {
        return new g59.b2(str, mVar != null ? mVar.B : null);
    }

    public static final g59.b2 BD(String str, Boolean bool) {
        return new g59.b2(str, bool);
    }

    public static final g59.b2 BF(String str, Enum r6) {
        return new g59.b2(str, r6 != null ? r6.name() : null);
    }

    public static final g59.b2 BG(String str, Number number) {
        return new g59.b2(str, number);
    }

    public static final g59.b2 BH(String str, Throwable th) {
        return new g59.b2(str, th != null ? i3.b.B4(th) : null);
    }

    public static kl BJ(long j, h9.m mVar, int i) {
        if ((i & 1) != 0) {
            j = k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, k5.d.B0);
        }
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(1072725960);
        bfVar.Z(false);
        bfVar.CD(1072815861);
        j93.b3 b3Var = j93.b4.B;
        j93.x xVarB = j93.b4.B(bfVar);
        bfVar.CD(1974269609);
        if (j == 16) {
            boolean z = xVarB.D1;
            j93.s sVar = xVarB.B;
            j = bh.G(z ? sVar.B2() : sVar.F4(), bfVar);
        }
        bfVar.Z(false);
        p51.f fVar = bm.B;
        long j30 = xVarB.DN;
        j93.s sVar2 = xVarB.B;
        j93.q qVar = xVarB.DT;
        long jDR = sVar2.DR();
        long jDR2 = sVar2.DR();
        long j60 = ((cv) bfVar.Q(cw.B)).B;
        if (!p51.w.B(j60, 0L)) {
            j60 = qVar.B;
        }
        j7.b.B1(bfVar.Q(d0.B));
        bfVar.CD(-1146412496);
        bfVar.Z(false);
        cv cvVar = new cv(j60, k3.b1.D(sVar2.D(), 0.34f));
        long j68 = qVar.B;
        long j90 = xVarB.DG;
        kl klVarG = bg.G(0L, 0L, 0L, j, j, j, j, jDR, jDR2, cvVar, j68, j90, j90, sVar2.M(), 0L, 0L, 0L, 0L, 0L, 0L, sVar2.M(), 0L, 0L, sVar2.M(), j30, j30, 0L, j30, sVar2.BQ(), sVar2.BQ(), sVar2.M(), bfVar, 599752719, 4084);
        bfVar.Z(false);
        return klVarG;
    }

    public static final ArrayList BK(long j, int i) {
        Byte bC7;
        LocalSocket localSocket = new LocalSocket(3);
        try {
            if (!Log.isLoggable("DEBUG", 7)) {
                throw new IllegalStateException("Check failed.");
            }
            localSocket.connect(new LocalSocketAddress("logdr", LocalSocketAddress.Namespace.RESERVED));
            localSocket.setSoTimeout(2000);
            OutputStream outputStream = localSocket.getOutputStream();
            byte[] bytes = ("dumpAndClose lids=4 start=" + Math.max(j / 1000, 1L) + ".0").getBytes(p79.c.B);
            bytes.getClass();
            outputStream.write(bytes);
            byte[] bArr = new byte[5184];
            ArrayList arrayList = new ArrayList();
            for (int i24 = 0; i24 < 10000; i24++) {
                int i39 = localSocket.getInputStream().read(bArr);
                if (i39 <= 24) {
                    localSocket.close();
                    return arrayList;
                }
                if (((int) f89.p.S(bArr, 4, 4)) == i || (bC7 = p52.t.C7(bArr, ((int) f89.p.S(bArr, 2, 2)) + 1)) == null || bC7.byteValue() != 65) {
                    arrayList.add(P(bArr, i39));
                }
            }
            localSocket.close();
            return arrayList;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                p65.b.B(localSocket, th);
                throw th2;
            }
        }
    }

    public static final h63.b BL(Intent intent) {
        String strK;
        String strK2;
        g39.s sVarJ;
        Uri data = intent.getData();
        if ((data != null && f2.BM(data)) || (strK = g28.c.K(intent, "com.anthropic.claude.intent.extra.SCHEDULED_TASK_TRIGGER_ID")) == null) {
            return null;
        }
        String strB = fp.B(strK);
        fq fqVarB = strB != null ? fq.B(strB) : null;
        String strG = fqVarB != null ? fqVarB.G() : null;
        if (strG == null || (strK2 = g28.c.K(intent, "com.anthropic.claude.intent.extra.ORGANIZATION_ID")) == null) {
            return null;
        }
        String strBB = h02.b7.BB(p52.v.T("scheduled-task", strG));
        String strK3 = g28.c.K(intent, "com.anthropic.claude.intent.extra.ACCOUNT_ID");
        if (strK3 == null) {
            strK3 = null;
        }
        String strQ = g28.c.Q(intent, "com.anthropic.claude.intent.extra.FEATURE_CATEGORY");
        String strB2 = null;
        if (strQ != null && (sVarJ = g39.b5.J(strQ)) != null) {
            strB2 = sVarJ.B();
        }
        Set set = g39.t.B;
        return new h63.b(strG, strBB, strK3, strK2, strB2, g39.t.B(g28.c.Q(intent, "com.anthropic.claude.intent.extra.CCR_NOTIF_TRACE_ID")));
    }

    public static final h14.b4 BM(String str, h9.m mVar) {
        h9.bf bfVar = (h9.bf) mVar;
        l01.bd bdVar = (l01.bd) bfVar.Q(l01.bf.B);
        Object objBV = bfVar.BV();
        if (objBV == h9.l.B) {
            String strConcat = str.concat(".reset");
            hw hwVar = (hw) bdVar.C.get(strConcat);
            if (hwVar == null) {
                hwVar = new hw();
                bdVar.C.put(strConcat, hwVar);
            }
            objBV = new h14.b4(hwVar);
            bfVar.CQ(objBV);
        }
        return (h14.b4) objBV;
    }

    public static final void BN(bk bkVar, i22.bm bmVar, p69.j jVar) {
        String strF = bkVar.F("X-Client-Request-Id");
        if (strF != null) {
            k32.cm cmVar = k32.cm.B;
            if (!k32.cm.C(strF)) {
                strF = null;
            }
            if (strF != null) {
                jVar.invoke("client_request_id", strF);
                String strD = bmVar != null ? bmVar.D("request-id") : null;
                if (strD != null) {
                    if (!k32.cm.C(strD)) {
                        strD = null;
                    }
                    if (strD != null) {
                        jVar.invoke("request_id", strD);
                    }
                }
                String strD2 = bmVar != null ? bmVar.D("cf-ray") : null;
                if (strD2 != null) {
                    if (!k32.cm.C(strD2)) {
                        strD2 = null;
                    }
                    if (strD2 != null) {
                        jVar.invoke("cf_ray", strD2);
                    }
                }
            }
        }
    }

    public static final List BP(String str, Object obj) {
        return p52.v.T(str, obj);
    }

    public static final List BQ(String str, Object obj, Object obj2) {
        return p52.v.T(str, obj, obj2);
    }

    public static final boolean BR(g59.bd bdVar, g56.b9 b9Var, g56.b0 b0Var) {
        if (b9Var.B0().ordinal() == 0 || bdVar.G) {
            return false;
        }
        return !((g56.b9) b0Var).BB(g56.f.CF);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    /* JADX WARN: Code duplicated, block: B:6:0x000b  */
    public static final boolean BS(cg cgVar, dx dxVar, p83.j jVar) {
        boolean zEquals;
        boolean zEquals2;
        String str;
        String strGZ = cgVar.GZ();
        String str2 = dxVar.C;
        if (strGZ == null) {
            zEquals = true;
            if (str2 != null) {
                zEquals = false;
            }
        } else if (str2 != null) {
            zEquals = strGZ.equals(str2);
        } else {
            zEquals = false;
        }
        if (zEquals) {
            return true;
        }
        k3 k3Var = (k3) p52.b2.C3(cgVar.B9());
        String str3 = k3Var != null ? k3Var.C : null;
        if (str3 == null) {
            zEquals2 = true;
            if (str2 != null) {
                zEquals2 = false;
            }
        } else if (str2 != null) {
            zEquals2 = str3.equals(str2);
        } else {
            zEquals2 = false;
        }
        if (zEquals2) {
            return true;
        }
        if (!jVar.isEmpty()) {
            Iterator<E> it = jVar.iterator();
            while (it.hasNext()) {
                kw kwVar = (kw) it.next();
                if (kwVar instanceof kt) {
                    kt ktVar = (kt) kwVar;
                    k3 k3Var2 = ktVar.CG;
                    if (ktVar.KB.isOpen() && p6.f.BJ(ktVar) == null) {
                        String str4 = k3Var2.B;
                        String strGZ2 = cgVar.GZ();
                        if (strGZ2 != null ? p70.q.H(str4, strGZ2) : false) {
                            return true;
                        }
                        String str5 = k3Var2.B;
                        k3 k3Var3 = (k3) p52.b2.C3(cgVar.B9());
                        String str6 = k3Var3 != null ? k3Var3.C : null;
                        if (str6 != null ? p70.q.H(str5, str6) : false) {
                            return true;
                        }
                    }
                }
            }
        }
        List<k3> listB9 = cgVar.B9();
        if (listB9 != null && listB9.isEmpty()) {
            return false;
        }
        for (k3 k3Var4 : listB9) {
            Collection collectionValues = dxVar.B.values();
            if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                Iterator it2 = collectionValues.iterator();
                while (it2.hasNext()) {
                    String str7 = ((k3) it2.next()).C;
                    String str8 = k3Var4.B;
                    boolean zEquals3 = false;
                    if (str7 != null) {
                        zEquals3 = str7.equals(str8);
                    }
                    if (zEquals3) {
                        return true;
                    }
                }
            }
            if (!jVar.isEmpty()) {
                Iterator<E> it3 = jVar.iterator();
                while (it3.hasNext()) {
                    kw kwVar2 = (kw) it3.next();
                    if (kwVar2 instanceof kt) {
                        kt ktVar2 = (kt) kwVar2;
                        if (ktVar2.KB.isOpen()) {
                            k3 k3Var5 = ktVar2.CF;
                            if (k3Var5 == null || (str = k3Var5.C) == null) {
                                str = ktVar2.CG.C;
                            }
                            if (str != null ? str.equals(k3Var4.B) : false) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static String BT(String str) {
        String strK = ((p79.v) bn.V.getValue()).K(str, "_");
        if (strK.length() == 0 || strK.equals(".") || strK.equals("..")) {
            return "file";
        }
        int iD3 = p79.x.D3(strK, '.', 0, 6);
        if (iD3 <= 0 || strK.length() - iD3 > 16) {
            iD3 = strK.length();
        }
        String strSubstring = strK.substring(iD3);
        String strSubstring2 = strK.substring(0, iD3);
        while (strSubstring2.length() > 1 && p79.b5.BT(strSubstring2.concat(strSubstring)).length > 255) {
            int i = 2;
            if (!Character.isLowSurrogate(p79.x.D2(strSubstring2))) {
                i = 1;
            }
            strSubstring2 = p79.x.CJ(strSubstring2, i);
        }
        return strSubstring2.concat(strSubstring);
    }

    public static final int BV(int i, int i24) {
        if (i == Integer.MAX_VALUE) {
            return i;
        }
        int i39 = i - i24;
        if (i39 < 0) {
            return 0;
        }
        return i39;
    }

    public static final int BW(d0.b9 b9Var) {
        int iF;
        int i = b9Var.C;
        int iF2 = b9Var.F(0);
        while (b9Var.C != 0 && b9Var.F(0) == iF2) {
            b9Var.L(0, b9Var.G());
            b9Var.J(b9Var.C - 1);
            int i24 = b9Var.C;
            int i39 = i24 >>> 1;
            int i100 = 0;
            while (i100 < i39) {
                int iF3 = b9Var.F(i100);
                int i101 = (i100 + 1) * 2;
                int i102 = i101 - 1;
                int iF4 = b9Var.F(i102);
                if (i101 < i24 && (iF = b9Var.F(i101)) > iF4) {
                    if (iF <= iF3) {
                        break;
                    }
                    b9Var.L(i100, iF);
                    b9Var.L(i101, iF3);
                    i100 = i101;
                } else {
                    if (iF4 <= iF3) {
                        break;
                    }
                    b9Var.L(i100, iF4);
                    b9Var.L(i102, iF3);
                    i100 = i102;
                }
            }
        }
        return iF2;
    }

    public static final g3.b BX(g3.d dVar, g3.d dVar2) {
        return new g3.b(dVar, dVar2);
    }

    public static final LinkedHashMap BZ(g59.b2[] b2VarArr) {
        List listC0 = p52.t.C0(b2VarArr);
        int iB7 = p52.bl.B7(p52.b3.B5(listC0, 10));
        if (iB7 < 16) {
            iB7 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB7);
        ArrayList arrayList = (ArrayList) listC0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            g59.b2 b2Var = (g59.b2) obj;
            linkedHashMap.put(b2Var.B, b2Var.C);
        }
        return linkedHashMap;
    }

    public static final void C(final boolean z, final p69.g gVar, final p69.b bVar, final p69.b bVar2, h9.m mVar, final int i, final int i24) {
        int i39;
        ct ctVarB5;
        p69.j jVar;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(1484683913);
        int i100 = i24 & 1;
        if (i100 != 0) {
            i39 = i | 6;
        } else {
            i39 = i;
            if ((i & 6) == 0) {
                i39 = (bfVar.M(z) ? 4 : 2) | i;
            }
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.N(gVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i39 |= bfVar.N(bVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i39 |= bfVar.N(bVar2) ? 2048 : 1024;
        }
        if (bfVar.C1((i39 & 1171) != 1170, i39 & 1)) {
            if (i100 != 0) {
                z = true;
            }
            b65.f fVarP = f89.t.P(bfVar);
            if (fVarP == null) {
                ctVarB5 = bfVar.B5();
                if (ctVarB5 == null) {
                    return;
                }
                final byte b = 0;
                jVar = new p69.j() { // from class: g84.g
                    @Override // p69.j
                    public final Object invoke(Object obj, Object obj2) {
                        byte b44 = b;
                        b2 b2Var = b2.B;
                        int i101 = i;
                        switch (b44) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iC2 = h9.j.C2(i101 | 1);
                                g04.b.C(z, gVar, bVar, bVar2, (m) obj, iC2, i24 ? 1 : 0);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iC3 = h9.j.C2(i101 | 1);
                                g04.b.C(z, gVar, bVar, bVar2, (m) obj, iC3, i24 ? 1 : 0);
                                break;
                        }
                        return b2Var;
                    }
                };
            } else {
                h9.j.C(b66.c.B.B(fVarP), i9.k.G(1603567433, new d50.cw(z, (Object) bVar, (Object) bVar2, (Object) gVar, (byte) 9), bfVar), bfVar, 48);
            }
            ctVarB5.F = jVar;
        }
        bfVar.C4();
        ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            final byte b44 = 1;
            jVar = new p69.j() { // from class: g84.g
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    byte b410 = b44;
                    b2 b2Var = b2.B;
                    int i101 = i;
                    switch (b410) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iC2 = h9.j.C2(i101 | 1);
                            g04.b.C(z, gVar, bVar, bVar2, (m) obj, iC2, i24 ? 1 : 0);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iC3 = h9.j.C2(i101 | 1);
                            g04.b.C(z, gVar, bVar, bVar2, (m) obj, iC3, i24 ? 1 : 0);
                            break;
                    }
                    return b2Var;
                }
            };
            ctVarB5.F = jVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    public static String C0(g48.n nVar, boolean z) {
        String str;
        Iterable iterableDJ;
        String str2 = nVar.B;
        String str3 = nVar.C;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = nVar.D;
        if (str4 == null) {
            str4 = "";
        }
        List listT = p52.v.T("1", str2, str3, str4);
        if (!z) {
            str = nVar.F ? "u" : "";
        }
        String str5 = nVar.G ? "p" : "";
        String str6 = "";
        if (z && !nVar.F) {
            str6 = "c";
        }
        g48.l lVar = nVar.H;
        String str7 = null;
        if (lVar != null) {
            Object obj = lVar.B;
            if (obj == null) {
                obj = "";
            }
            str7 = obj + "," + lVar.C + "," + lVar.D;
        }
        List listT2 = p52.v.T(str, str5, str6, str7 != null ? str7 : "");
        if (listT2.isEmpty()) {
            iterableDJ = p52.b9.CF;
        } else {
            ListIterator listIterator = listT2.listIterator(listT2.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    iterableDJ = p52.b2.DJ(listT2, listIterator.nextIndex() + 1);
                }
            }
            iterableDJ = p52.b9.CF;
        }
        return p52.b2.C9(p52.b2.CZ(listT, iterableDJ), "\u001f", null, null, null, 62);
    }

    public static final void D(int i, int i24, h9.m mVar, i9.d dVar, j6.w wVar) {
        int i39;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(253023185);
        int i100 = i24 & 1;
        if (i100 != 0) {
            i39 = i | 6;
        } else {
            i39 = i;
            if ((i & 6) == 0) {
                i39 = (bfVar.L(wVar) ? 4 : 2) | i;
            }
        }
        if ((i & 48) == 0) {
            i39 |= bfVar.N(dVar) ? 32 : 16;
        }
        if (bfVar.C1((i39 & 19) != 18, i39 & 1)) {
            if (i100 != 0) {
                wVar = j6.s.CF;
            }
            dl dlVarB0 = d5.t.B0(0, bfVar, 0, 1);
            boolean zL = bfVar.L(dlVarB0);
            Object objBV = bfVar.BV();
            bs bsVar = h9.l.B;
            if (zL || objBV == bsVar) {
                objBV = new h9(9.0f, new dj(dlVarB0, (byte) 5));
                bfVar.CQ(objBV);
            }
            j6.w wVarM = k51.l.M(d5.t.B7(kn.C(dn.F(wVar, 1.0f), dlVarB0, 0.0f, true, bfVar, 3072, 2), dlVarB0, cr.Z(dlVarB0), null, false, 12), (h9) objBV);
            Object objBV2 = bfVar.BV();
            if (objBV2 == bsVar) {
                objBV2 = g94.c.B;
                bfVar.CQ(objBV2);
            }
            g51.h.B(bfVar, wVarM, (m1.c7) objBV2);
            d98.fq.W(((((((i39 >> 3) & 14) | 384) << 6) & 896) >> 6) & 14, dVar, bfVar, true);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new cx(i, i24, dVar, wVar);
        }
    }

    public static final j9.j F(p69.g gVar, j9.k kVar) {
        return new j9.j(null, new j82.br(gVar, kVar, (byte) 2), 1);
    }

    public static final void G(i9.d dVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(94475146);
        int i24 = i;
        if ((i & 6) == 0) {
            i24 = (bfVar.N(dVar) ? 4 : 2) | i;
        }
        if (bfVar.C1((i24 & 3) != 2, i24 & 1)) {
            dc.B(c4.B, dVar, bfVar, (i24 << 3) & 112);
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new f1(dVar, i, (byte) 18);
        }
    }

    public static final void H(l08.j jVar, String str, p69.b bVar, h9.m mVar, int i) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-553342073);
        if (g51.d.JF(bfVar, g51.d.GB(bfVar, bVar, i, g51.d.V(bfVar, str, i, g51.d.H4(bfVar, jVar, i, i))))) {
            l01.bd bdVar = (l01.bd) bfVar.Q(l01.bf.B);
            boolean zL = bfVar.L(jVar);
            Object objBV = bfVar.BV();
            if (zL || objBV == h9.l.B) {
                String strConcat = str.concat(".holders");
                cb cbVar = (cb) bdVar.C.get(strConcat);
                if (cbVar == null) {
                    cbVar = new cb();
                    bdVar.C.put(strConcat, cbVar);
                }
                objBV = new dr(cbVar, new e23.b(jVar, (byte) 27), bVar);
                bfVar.CQ(objBV);
            }
        } else {
            bfVar.C4();
        }
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new h06.h((Object) jVar, (Object) str, (Object) bVar, i, (byte) 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    /* JADX WARN: Code duplicated, block: B:23:0x007f  */
    public static final void J(final h9.c6 c6Var, final String str, final l08.j jVar, final h9.bm bmVar, final h14.h9 h9Var, final p69.g gVar, final gz gzVar, final p69.g gVar2, final boolean z, final p69.b bVar, final p69.b bVar2, final h14.b4 b4Var, final p69.b bVar3, final p69.b bVar4, h9.m mVar, final int i, final int i24) {
        int i39;
        boolean z8;
        h14.h9 h9Var2;
        boolean z10;
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CG(-497672521);
        bfVar.C8(-1521905773, str);
        int iOrdinal = gzVar.ordinal();
        bs bsVar = h9.l.B;
        byte b = 0;
        if (iOrdinal != 0) {
            bfVar.CD(-1521886532);
            if (((i & 896) ^ 384) <= 256 || !bfVar.L(jVar)) {
                z10 = (i & 384) == 256;
            }
            Object objBV = bfVar.BV();
            if (z10 || objBV == bsVar) {
                objBV = h9.dl.C(new h4(jVar, bmVar, b));
                bfVar.CQ(objBV);
            }
            i39 = (Integer) ((dq) objBV).getValue();
            bfVar.Z(false);
        } else {
            bfVar.CD(65868968);
            bfVar.Z(false);
            i39 = 0;
        }
        h9.c6 c6VarBS = h9.j.BS(gVar2, bfVar);
        if (((i & 896) ^ 384) <= 256 || !bfVar.L(jVar)) {
            z8 = (i & 384) == 256;
        }
        Object objBV2 = bfVar.BV();
        if (z8 || objBV2 == bsVar) {
            objBV2 = h9.dl.C(new h4(jVar, c6VarBS, (byte) 1));
            bfVar.CQ(objBV2);
        }
        dq dqVar = (dq) objBV2;
        if (gVar == null || (h9Var2 = (h14.h9) gVar.invoke(((l51.b) jVar.CG.getValue()).B.B)) == null) {
            h9Var2 = h9Var;
        }
        f6 f6Var = (f6) dqVar.getValue();
        boolean z11 = true;
        if ((((1879048192 & i) ^ 805306368) <= 536870912 || !bfVar.L(bVar)) && (i & 805306368) != 536870912) {
            z11 = false;
        }
        boolean zN = bfVar.N(b4Var) | z11;
        Object objBV3 = bfVar.BV();
        if (zN || objBV3 == bsVar) {
            objBV3 = new h4(bVar, b4Var, (byte) 2);
            bfVar.CQ(objBV3);
        }
        c6Var.setValue(f93.h.C4(h9Var2, gzVar, f6Var, z, i39, false, (p69.b) objBV3, bVar2, null, null, bVar3, bVar4, bfVar, ((i >> 15) & 7280) | ((i24 << 21) & 29360128), (i24 >> 3) & 1008, 1824));
        bfVar.Z(false);
        ct ctVarB5 = bfVar.B5();
        if (ctVarB5 != null) {
            ctVarB5.F = new p69.j() { // from class: h14.h5
                @Override // p69.j
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iC2 = h9.j.C2(i | 1);
                    int iC3 = h9.j.C2(i24);
                    g04.b.J(c6Var, str, jVar, bmVar, h9Var, gVar, gzVar, gVar2, z, bVar, bVar2, b4Var, bVar3, bVar4, (h9.m) obj, iC2, iC3);
                    return p51.b2.B;
                }
            };
        }
    }

    public static final void K(d0.b9 b9Var, int i) {
        if (b9Var.C == 0 || !(b9Var.F(0) == i || b9Var.F(b9Var.C - 1) == i)) {
            int i24 = b9Var.C;
            b9Var.B(i);
            while (i24 > 0) {
                int i39 = ((i24 + 1) >>> 1) - 1;
                int iF = b9Var.F(i39);
                if (i <= iF) {
                    break;
                }
                b9Var.L(i24, iF);
                i24 = i39;
            }
            b9Var.L(i24, i);
        }
    }

    public static kl L(long j, h9.m mVar, int i, int i24) {
        h9.bf bfVar = (h9.bf) mVar;
        bfVar.CD(729910342);
        if ((i24 & 1) != 0) {
            j = k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, k5.d.B0);
        }
        bfVar.CD(1364173325);
        boolean zBooleanValue = ((Boolean) bfVar.Q(j93.cq.B)).booleanValue();
        bfVar.Z(false);
        if (zBooleanValue) {
            bfVar.CD(-660290118);
            kl klVarBJ = BJ(j, bfVar, 0);
            bfVar.Z(false);
            bfVar.Z(false);
            return klVarBJ;
        }
        bfVar.CD(-660257444);
        bfVar.Z(false);
        bh.B2(bfVar);
        bfVar.CD(1364177188);
        if (j == 16) {
            bfVar.CD(1043927483);
            j = bh.G(k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, k5.d.B0), bfVar);
            bfVar.Z(false);
        }
        bfVar.Z(false);
        p51.f fVar = bm.B;
        k5.t tVar = k5.d.B0;
        long j30 = j;
        kl klVarG = bg.G(0L, 0L, 0L, j30, j30, j30, j, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, tVar), k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, tVar), 0L, k3.k.B(0.0f, 0.0f, 0.0f, 0.0f, tVar), 0L, 0L, 0L, bfVar, 671088399, 4095);
        h0.ct.B4(bfVar, -659518694, false, false);
        return klVarG;
    }

    public static final boolean M(j9.j jVar, long j) {
        if (!jVar.CF.K2) {
            return false;
        }
        m3.v vVar = (m3.v) m3.d.W(jVar).KN.G;
        if (!vVar.LH.K2) {
            return false;
        }
        long jBT = vVar.BT(0L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jBT >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jBT & 4294967295L));
        long j30 = jVar.K7;
        float f = ((int) (j30 >> 32)) + fIntBitsToFloat;
        float f22 = ((int) (j30 & 4294967295L)) + fIntBitsToFloat2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        if (fIntBitsToFloat > fIntBitsToFloat3 || fIntBitsToFloat3 > f) {
            return false;
        }
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        return fIntBitsToFloat2 <= fIntBitsToFloat4 && fIntBitsToFloat4 <= f22;
    }

    public static Object N(g79.d dVar, g29.g gVar) {
        p51.j.F(gVar.CG);
        boolean z = gVar.CH;
        p51.b2 b2Var = p51.b2.B;
        if (!z && dVar.J().contains("settings_pro_card")) {
            gVar.CH = true;
            Object objD = dVar.D("settings_pro_card", gVar);
            p59.b bVar = p59.b.CF;
            if (objD == bVar) {
                return bVar;
            }
        }
        return b2Var;
    }

    public static final i40.f P(byte[] bArr, int i) {
        int iS = (int) f89.p.S(bArr, 2, 2);
        long jS = f89.p.S(bArr, 12, 4);
        long jS2 = f89.p.S(bArr, 16, 4);
        List listDQ = p79.x.DQ(p79.b5.BS(bArr, Math.min(iS + 1, i), i, 4), new char[]{0}, 2, 2);
        return new i40.f((int) f89.p.S(bArr, 4, 4), (jS * 1000) + (jS2 / 1000000), (String) p52.b2.C1(listDQ), p79.x.FH((String) p52.b2.CC(listDQ), 0, '\n'));
    }

    public static final String Q(q20.w wVar) {
        return d98.fq.B5(wVar.H ? "https" : "http", "://", wVar.F, wVar.G, "|".concat(wVar.B));
    }

    public static final long R(long j, boolean z, int i, float f) {
        int iM = Integer.MAX_VALUE;
        if ((z || i == 2 || i == 4 || i == 5) && o6.b.H(j)) {
            iM = o6.b.M(j);
        }
        if (o6.b.P(j) != iM) {
            iM = p76.v.K(c8.S(f), o6.b.P(j), iM);
        }
        return o6.p.L(0, iM, 0, o6.b.L(j));
    }

    public static final g59.m S(String str) {
        return new g59.m(str);
    }

    public static final q20.bf T(q20.br brVar) {
        q20.bf bfVar;
        q20.bf bfVar2 = brVar.B;
        g37.n nVar = (g37.n) brVar.C(g37.n.class);
        if (nVar != null) {
            if (!nVar.C.equals(bfVar2)) {
                nVar = null;
            }
            if (nVar != null && (bfVar = nVar.B) != null) {
                return bfVar;
            }
        }
        return bfVar2;
    }

    public static final long V(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) / 2.0f;
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public static final int W(byte[] bArr) {
        byte b = bArr[3];
        if (b == 0) {
            return 1;
        }
        if (b == 1) {
            return 2;
        }
        if (b == 2) {
            return 3;
        }
        return b == 4 ? 5 : 4;
    }

    public static cz X(h9.m mVar) {
        if (!((Boolean) ((h9.bf) mVar).Q(j93.cq.B)).booleanValue()) {
            bh.K().getClass();
            return new d3(16.0f, 16.0f, 16.0f, 16.0f);
        }
        float fB = j93.bn.B(12);
        float fB2 = j93.bn.B(6);
        return new d3(fB, fB2, fB, fB2);
    }

    public static final boolean Z(byte[] bArr) {
        byte b = bArr[1];
        return b == 1 || b == 3;
    }

    public int B2() {
        return -1;
    }

    public boolean B6() {
        return false;
    }
}
