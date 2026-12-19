package i98;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import c70.tt;
import com.anthropic.claude.settings.SettingsAppScreen;
import d54.ss;
import f33.nb;
import h34.j1;
import h34.jd;
import i97.l8;
import i97.l9;
import i97.nc;
import i97.pz;
import i97.q4;
import i97.q7;
import i97.w2;
import i97.w3;
import i97.wb;
import i97.wg;
import i97.wh;
import i99.gq;
import j10.fk;
import j10.fn;
import j10.fp;
import j10.fx;
import j10.js;
import j10.m5;
import j10.mr;
import j10.p7;
import j18.cc3;
import j18.dv3;
import j18.gc;
import j81.k2;
import j83.qd;
import j83.xd;
import j84.b04;
import j84.bn0;
import j84.nm;
import j84.wj;
import j85.fm;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.SerializationException;
import m90.jm;

/* JADX INFO: loaded from: classes5.dex */
public final class dq extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq(i35.f fVar, h9.c6 c6Var, j43.g gVar) {
        super(2, null);
        this.CH = (byte) 16;
        this.CJ = fVar;
        this.CL = c6Var;
        this.CK = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:180:0x045a  */
    /* JADX WARN: Code duplicated, block: B:209:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:210:0x04e0  */
    /* JADX WARN: Code duplicated, block: B:234:0x0586  */
    /* JADX WARN: Code duplicated, block: B:236:0x0589  */
    /* JADX WARN: Code duplicated, block: B:238:0x058d  */
    /* JADX WARN: Code duplicated, block: B:242:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:257:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:261:0x060c  */
    /* JADX WARN: Code duplicated, block: B:263:0x0612  */
    /* JADX WARN: Code duplicated, block: B:265:0x0617  */
    /* JADX WARN: Code duplicated, block: B:269:0x0621  */
    /* JADX WARN: Code duplicated, block: B:271:0x0624  */
    /* JADX WARN: Code duplicated, block: B:274:0x0661  */
    /* JADX WARN: Code duplicated, block: B:277:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:279:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:281:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:282:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:284:0x0705  */
    /* JADX WARN: Code duplicated, block: B:287:0x070a  */
    /* JADX WARN: Code duplicated, block: B:290:0x0717  */
    /* JADX WARN: Code duplicated, block: B:292:0x071d  */
    /* JADX WARN: Code duplicated, block: B:294:0x0724  */
    /* JADX WARN: Code duplicated, block: B:296:0x072c  */
    /* JADX WARN: Code duplicated, block: B:297:0x0730  */
    /* JADX WARN: Code duplicated, block: B:298:0x0734  */
    /* JADX WARN: Code duplicated, block: B:456:? A[RETURN, SYNTHETIC] */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws IOException {
        Boolean boolValueOf;
        ArrayList arrayListC7;
        boolean zT;
        d94.bj bjVar;
        boolean zD;
        j19.t tVar;
        nb nbVar;
        nb nbVar2;
        String str;
        int i;
        long j;
        byte[] bArrDigest;
        j19.r rVar;
        int length;
        p66.b bVar;
        ThreadLocal threadLocal;
        String strC;
        String strC2;
        j11.n nVarB;
        Object sVar;
        String str2;
        j11.m mVar;
        d94.bj bjVar2;
        nb nbVar3;
        j19.t tVar2;
        List<pz> list;
        wb wbVar;
        w3 w3VarP;
        w2 w2Var;
        l8 l8Var;
        File fileCreateTempFile;
        g31.c cVar;
        c48.m mVar2;
        Uri uriForFile;
        String strM;
        xd xdVar;
        k2 k2VarM;
        k61.cm cmVarK;
        byte b = 13;
        byte[] bArrB = null;
        String str3 = null;
        String str4 = null;
        boolean z = false;
        switch (this.CH) {
            case 0:
                h9.c6 c6Var = (h9.c6) this.CL;
                p51.j.F(obj);
                wh whVar = (wh) this.CJ;
                if (whVar.D() != wg.CH) {
                    if (whVar.D() != wg.CG) {
                        boolValueOf = Boolean.FALSE;
                    }
                    return p51.b2.B;
                }
                boolValueOf = Boolean.valueOf(((l8) this.CK) == null);
                c6Var.setValue(boolValueOf);
                return p51.b2.B;
            case 1:
                p51.j.F(obj);
                if (((gq) this.CJ).H) {
                    ((k61.h) this.CK).B6((String) this.CL);
                }
                return p51.b2.B;
            case 2:
                p51.j.F(obj);
                List list2 = ((fp) this.CJ).B;
                p70.b5 b5Var = (p70.b5) this.CL;
                ArrayList arrayList = new ArrayList();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    Object obj2 = ((fn) it.next()).F;
                    if (p51.m.B(obj2) != null) {
                        b5Var.CF++;
                    }
                    if (obj2 instanceof p51.l) {
                        obj2 = null;
                    }
                    cc3 cc3Var = (cc3) obj2;
                    if (cc3Var != null) {
                        arrayList.add(cc3Var);
                    }
                }
                p69.g gVar = (p69.g) this.CK;
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i24 = 0;
                while (i24 < size) {
                    Object obj3 = arrayList.get(i24);
                    i24++;
                    if (((Boolean) gVar.invoke(obj3)).booleanValue()) {
                        arrayList2.add(obj3);
                    }
                }
                return arrayList2;
            case 3:
                p69.g gVar2 = (p69.g) this.CK;
                d27.g gVar3 = (d27.g) this.CJ;
                p51.j.F(obj);
                try {
                    j18.c6 c6Var2 = (j18.c6) ((d27.f) gVar3).CG;
                    if (gVar2 != null && (c6Var2 == null || !p52.b2.BQ(j10.bk.F, c6Var2.D))) {
                        return (d27.g) gVar2.invoke(new Integer(((d27.f) gVar3).CF));
                    }
                    if (c6Var2 == null) {
                        return new d27.f(((d27.f) gVar3).CF, new j18.c8(null, 0L, null));
                    }
                    int i39 = ((d27.f) gVar3).CF;
                    if (p70.q.H(c6Var2.D, "download")) {
                        p66.b bVar2 = p66.c.H;
                        String str5 = c6Var2.H;
                        if (str5 == null) {
                            str5 = "";
                        }
                        bArrB = p66.c.B(bVar2, str5, 0, 6);
                    }
                    long j30 = c6Var2.L;
                    String str6 = c6Var2.M;
                    if (str6 == null || str6.length() == 0) {
                        str6 = null;
                    }
                    return new d27.f(i39, new j18.c8(str6, j30, bArrB));
                } catch (IllegalArgumentException unused) {
                    return new d27.c(new SerializationException(e8.l.B8((String) this.CL, " answered a slice whose bytes are not base64")));
                }
            case 4:
                p51.j.F(obj);
                return q15.b1.B0(((m5) this.CJ).F, (q14.n) this.CL, (q09.d) this.CK, null);
            case 5:
                p51.j.F(obj);
                mr mrVar = (mr) this.CJ;
                js jsVar = new js(mrVar.H, mrVar.G, str3, ((j11.bk) mrVar.C).H(), str4, z, 4084);
                Iterator it2 = ((j10.x) this.CK).B.iterator();
                while (true) {
                    p52.bm bmVar = (p52.bm) it2;
                    if (!bmVar.CG.hasPrevious()) {
                        dv3 dv3VarB3 = jsVar.B3((String) this.CL);
                        fx fxVar = null;
                        if (dv3VarB3 != null) {
                            String str7 = (String) this.CL;
                            synchronized (jsVar.X) {
                                try {
                                    fk fkVar = (fk) jsVar.N.get(str7);
                                    List list3 = fkVar != null ? fkVar.B : null;
                                    if (list3 == null) {
                                        list3 = p52.b9.CF;
                                    }
                                    arrayListC7 = i93.m.C7(list3);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            fxVar = new fx(dv3VarB3, arrayListC7);
                        }
                        return fxVar;
                    }
                    jsVar.BV((cc3) bmVar.CG.previous());
                }
                break;
            case 6:
                p51.j.F(obj);
                j11.g gVar4 = (j11.g) this.CJ;
                long jK = gVar4.G.F().K();
                j11.n nVarB2 = ((j11.j) gVar4.B).B(new i50.b8(this.CK, jK, this.CL, (byte) 3));
                if (nVarB2 == null) {
                    o80.k.X();
                } else {
                    if (nVarB2 instanceof j11.m) {
                        j11.m mVar3 = (j11.m) nVarB2;
                        String str8 = mVar3.CF;
                        byte[] bArr = j11.h.B;
                        return new gc(str8, j11.h.G(mVar3.CG), jK);
                    }
                    if (!(nVarB2 instanceof j11.l)) {
                        g59.b1 b1Var = g59.b1.B;
                        g59.b1.L(((j11.k) nVarB2).B, "ClientEventAttestation sign failed (project act)", g59.z.CG, 8);
                    }
                }
                return null;
            case 7:
                p51.j.F(obj);
                p70.b2 b2Var = (p70.b2) this.CJ;
                j11.ct ctVar = ((j11.cs) this.CK).D;
                String str9 = ((d32.s) ((d27.f) ((d27.g) this.CL)).CG).B;
                synchronized (ctVar.F) {
                    zT = ctVar.D ? false : i93.b7.T(ctVar.J(), "TrustedDeviceTokenStorage: durable reattest-kid write failed; previous kid kept on disk", new b8(str9, (byte) 17));
                }
                b2Var.CF = zT;
                return p51.b2.B;
            case 8:
                j19.q qVar = j19.q.CH;
                p51.j.F(obj);
                j19.p pVar = (j19.p) this.CJ;
                j19.x xVar = (j19.x) ((p70.b7) this.CK).CF;
                j19.b bVar3 = (j19.b) this.CL;
                Set set = j19.p.W;
                if (pVar.F()) {
                    b05.dl dlVar = pVar.M;
                    if (dlVar == null) {
                        bjVar = pVar.L;
                        if (bjVar != null) {
                            long j60 = bVar3.G + bjVar.CG;
                            j19.t tVar3 = (j19.t) bjVar.CH;
                            long j68 = ((p80.j) pVar.B.G.invoke()).CF;
                            zD = pVar.D();
                            if (zD || pVar.N.get()) {
                                pVar.P = (p80.j) pVar.B.G.invoke();
                            }
                            if (!pVar.N.getAndSet(zD) || zD) {
                                pVar.P = (p80.j) pVar.B.G.invoke();
                            } else {
                                d94.bj bjVar3 = pVar.L;
                                if (bjVar3 != null && (tVar = (j19.t) bjVar3.CH) != null && (nbVar = tVar.F) != null) {
                                    long j90 = nbVar.C;
                                    p80.j jVar = pVar.P;
                                    if (jVar != null && p80.j.J(p80.j.B1(j68, jVar.CF), j90) < 0) {
                                    }
                                }
                                dlVar = new b05.dl();
                                dlVar.D = bVar3;
                                dlVar.B = j60;
                                dlVar.F = tVar3;
                                dlVar.C = z;
                                pVar.M = dlVar;
                                nbVar2 = ((j19.t) dlVar.F).F;
                                if (nbVar2 != null) {
                                    str = nbVar2.B;
                                    if (dlVar.C) {
                                        str = null;
                                    } else {
                                        bjVar2 = pVar.L;
                                        nbVar3 = null;
                                        if (bjVar2 != null && (tVar2 = (j19.t) bjVar2.CH) != null) {
                                            nbVar3 = tVar2.F;
                                        }
                                        if (nbVar3 == null) {
                                            str = null;
                                        }
                                    }
                                    if (str == null) {
                                        str = ((j19.t) dlVar.F).B;
                                    }
                                } else {
                                    str = ((j19.t) dlVar.F).B;
                                }
                                p7 p7Var = (p7) pVar.B.L.getValue();
                                String str10 = bVar3.B;
                                i = bVar3.C;
                                j = dlVar.B;
                                byte[] bArr2 = bVar3.F;
                                bArrDigest = bVar3.D;
                                p7Var.getClass();
                                rVar = j19.r.CH;
                                length = bArr2.length / 36;
                                bVar = p66.c.H;
                                threadLocal = g18.c.B;
                                byte[] bArrDigest2 = ((MessageDigest) threadLocal.get()).digest(bArr2);
                                bArrDigest2.getClass();
                                strC = bVar.C(bArrDigest2, 0, bArrDigest2.length);
                                if (bArrDigest == null) {
                                    bArrDigest = ((MessageDigest) threadLocal.get()).digest(new byte[0]);
                                    bArrDigest.getClass();
                                }
                                strC2 = bVar.C(bArrDigest, 0, bArrDigest.length);
                                q14.b5 b5Var2 = new q14.b5();
                                jm.BF(b5Var2, "count", Integer.valueOf(length));
                                jm.BG(b5Var2, "list_sha256", strC);
                                jm.BF(b5Var2, "n", Integer.valueOf(i));
                                jm.BG(b5Var2, "offer_sha256", strC2);
                                jm.BG(b5Var2, "pulse", str);
                                nVarB = ((j11.j) p7Var.D).B(new i50.b8((Object) new j11.bx(xVar.CF, xVar.CG, str10), j, (Object) b5Var2.B(), (byte) 3));
                                if (nVarB != null) {
                                    if (nVarB instanceof j11.m) {
                                        mVar = (j11.m) nVarB;
                                        if (mVar.CF.equals(xVar.CH)) {
                                            String str11 = xVar.CG;
                                            Long lValueOf = Long.valueOf(j);
                                            Integer numValueOf = Integer.valueOf(i);
                                            Integer numValueOf2 = Integer.valueOf(length);
                                            byte[] bArr3 = mVar.CG;
                                            sVar = new j19.s(p52.b2.C9(p52.v.T("v2", str11, lValueOf, numValueOf, numValueOf2, strC, strC2, str, bVar.C(bArr3, 0, bArr3.length)), ".", null, null, null, 62));
                                        } else {
                                            sVar = rVar;
                                        }
                                    } else {
                                        sVar = qVar;
                                        if (nVarB instanceof j11.l) {
                                            sVar = rVar;
                                        }
                                    }
                                    if (sVar instanceof j19.s) {
                                        str2 = ((j19.s) sVar).B;
                                        if (!pVar.D.S()) {
                                            return str2;
                                        }
                                    } else if (sVar.equals(rVar)) {
                                        pVar.L(j19.k.K0, null);
                                    } else if (!sVar.equals(qVar)) {
                                        o80.k.X();
                                    }
                                } else {
                                    o80.k.X();
                                }
                            }
                            z = true;
                            dlVar = new b05.dl();
                            dlVar.D = bVar3;
                            dlVar.B = j60;
                            dlVar.F = tVar3;
                            dlVar.C = z;
                            pVar.M = dlVar;
                            nbVar2 = ((j19.t) dlVar.F).F;
                            if (nbVar2 != null) {
                                str = nbVar2.B;
                                if (dlVar.C) {
                                    bjVar2 = pVar.L;
                                    nbVar3 = null;
                                    if (bjVar2 != null) {
                                        nbVar3 = tVar2.F;
                                    }
                                    if (nbVar3 == null) {
                                        str = null;
                                    }
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    str = ((j19.t) dlVar.F).B;
                                }
                            } else {
                                str = ((j19.t) dlVar.F).B;
                            }
                            p7 p7Var2 = (p7) pVar.B.L.getValue();
                            String str12 = bVar3.B;
                            i = bVar3.C;
                            j = dlVar.B;
                            byte[] bArr4 = bVar3.F;
                            bArrDigest = bVar3.D;
                            p7Var2.getClass();
                            rVar = j19.r.CH;
                            length = bArr4.length / 36;
                            bVar = p66.c.H;
                            threadLocal = g18.c.B;
                            byte[] bArrDigest3 = ((MessageDigest) threadLocal.get()).digest(bArr4);
                            bArrDigest3.getClass();
                            strC = bVar.C(bArrDigest3, 0, bArrDigest3.length);
                            if (bArrDigest == null) {
                                bArrDigest = ((MessageDigest) threadLocal.get()).digest(new byte[0]);
                                bArrDigest.getClass();
                            }
                            strC2 = bVar.C(bArrDigest, 0, bArrDigest.length);
                            q14.b5 b5Var3 = new q14.b5();
                            jm.BF(b5Var3, "count", Integer.valueOf(length));
                            jm.BG(b5Var3, "list_sha256", strC);
                            jm.BF(b5Var3, "n", Integer.valueOf(i));
                            jm.BG(b5Var3, "offer_sha256", strC2);
                            jm.BG(b5Var3, "pulse", str);
                            nVarB = ((j11.j) p7Var2.D).B(new i50.b8((Object) new j11.bx(xVar.CF, xVar.CG, str12), j, (Object) b5Var3.B(), (byte) 3));
                            if (nVarB != null) {
                                if (nVarB instanceof j11.m) {
                                    mVar = (j11.m) nVarB;
                                    if (mVar.CF.equals(xVar.CH)) {
                                        String str13 = xVar.CG;
                                        Long lValueOf2 = Long.valueOf(j);
                                        Integer numValueOf3 = Integer.valueOf(i);
                                        Integer numValueOf4 = Integer.valueOf(length);
                                        byte[] bArr5 = mVar.CG;
                                        sVar = new j19.s(p52.b2.C9(p52.v.T("v2", str13, lValueOf2, numValueOf3, numValueOf4, strC, strC2, str, bVar.C(bArr5, 0, bArr5.length)), ".", null, null, null, 62));
                                    } else {
                                        sVar = rVar;
                                    }
                                } else {
                                    sVar = qVar;
                                    if (nVarB instanceof j11.l) {
                                        sVar = rVar;
                                    }
                                }
                                if (sVar instanceof j19.s) {
                                    str2 = ((j19.s) sVar).B;
                                    if (!pVar.D.S()) {
                                        return str2;
                                    }
                                } else if (sVar.equals(rVar)) {
                                    pVar.L(j19.k.K0, null);
                                } else if (!sVar.equals(qVar)) {
                                    o80.k.X();
                                }
                            } else {
                                o80.k.X();
                            }
                        } else {
                            p99.d.Q("Required value was null.");
                        }
                    } else {
                        if (p70.q.H(((j19.b) dlVar.D).B, bVar3.B)) {
                            byte[] bArr6 = bVar3.F;
                            if (bArr6.length == 0 || !Arrays.equals(((j19.b) dlVar.D).F, bArr6)) {
                                dlVar = null;
                            }
                        } else {
                            dlVar = null;
                        }
                        if (dlVar == null) {
                            bjVar = pVar.L;
                            if (bjVar != null) {
                                long j610 = bVar3.G + bjVar.CG;
                                j19.t tVar4 = (j19.t) bjVar.CH;
                                long j611 = ((p80.j) pVar.B.G.invoke()).CF;
                                zD = pVar.D();
                                if (zD) {
                                    pVar.P = (p80.j) pVar.B.G.invoke();
                                } else {
                                    pVar.P = (p80.j) pVar.B.G.invoke();
                                }
                                if (pVar.N.getAndSet(zD)) {
                                    pVar.P = (p80.j) pVar.B.G.invoke();
                                    z = true;
                                } else {
                                    pVar.P = (p80.j) pVar.B.G.invoke();
                                    z = true;
                                }
                                dlVar = new b05.dl();
                                dlVar.D = bVar3;
                                dlVar.B = j610;
                                dlVar.F = tVar4;
                                dlVar.C = z;
                                pVar.M = dlVar;
                                nbVar2 = ((j19.t) dlVar.F).F;
                                if (nbVar2 != null) {
                                    str = nbVar2.B;
                                    if (dlVar.C) {
                                        bjVar2 = pVar.L;
                                        nbVar3 = null;
                                        if (bjVar2 != null) {
                                            nbVar3 = tVar2.F;
                                        }
                                        if (nbVar3 == null) {
                                            str = null;
                                        }
                                    } else {
                                        str = null;
                                    }
                                    if (str == null) {
                                        str = ((j19.t) dlVar.F).B;
                                    }
                                } else {
                                    str = ((j19.t) dlVar.F).B;
                                }
                                p7 p7Var3 = (p7) pVar.B.L.getValue();
                                String str14 = bVar3.B;
                                i = bVar3.C;
                                j = dlVar.B;
                                byte[] bArr7 = bVar3.F;
                                bArrDigest = bVar3.D;
                                p7Var3.getClass();
                                rVar = j19.r.CH;
                                length = bArr7.length / 36;
                                bVar = p66.c.H;
                                threadLocal = g18.c.B;
                                byte[] bArrDigest4 = ((MessageDigest) threadLocal.get()).digest(bArr7);
                                bArrDigest4.getClass();
                                strC = bVar.C(bArrDigest4, 0, bArrDigest4.length);
                                if (bArrDigest == null) {
                                    bArrDigest = ((MessageDigest) threadLocal.get()).digest(new byte[0]);
                                    bArrDigest.getClass();
                                }
                                strC2 = bVar.C(bArrDigest, 0, bArrDigest.length);
                                q14.b5 b5Var4 = new q14.b5();
                                jm.BF(b5Var4, "count", Integer.valueOf(length));
                                jm.BG(b5Var4, "list_sha256", strC);
                                jm.BF(b5Var4, "n", Integer.valueOf(i));
                                jm.BG(b5Var4, "offer_sha256", strC2);
                                jm.BG(b5Var4, "pulse", str);
                                nVarB = ((j11.j) p7Var3.D).B(new i50.b8((Object) new j11.bx(xVar.CF, xVar.CG, str14), j, (Object) b5Var4.B(), (byte) 3));
                                if (nVarB != null) {
                                    if (nVarB instanceof j11.m) {
                                        mVar = (j11.m) nVarB;
                                        if (mVar.CF.equals(xVar.CH)) {
                                            String str15 = xVar.CG;
                                            Long lValueOf3 = Long.valueOf(j);
                                            Integer numValueOf5 = Integer.valueOf(i);
                                            Integer numValueOf6 = Integer.valueOf(length);
                                            byte[] bArr8 = mVar.CG;
                                            sVar = new j19.s(p52.b2.C9(p52.v.T("v2", str15, lValueOf3, numValueOf5, numValueOf6, strC, strC2, str, bVar.C(bArr8, 0, bArr8.length)), ".", null, null, null, 62));
                                        } else {
                                            sVar = rVar;
                                        }
                                    } else {
                                        sVar = qVar;
                                        if (nVarB instanceof j11.l) {
                                            sVar = rVar;
                                        }
                                    }
                                    if (sVar instanceof j19.s) {
                                        str2 = ((j19.s) sVar).B;
                                        if (!pVar.D.S()) {
                                            return str2;
                                        }
                                    } else if (sVar.equals(rVar)) {
                                        pVar.L(j19.k.K0, null);
                                    } else if (!sVar.equals(qVar)) {
                                        o80.k.X();
                                    }
                                } else {
                                    o80.k.X();
                                }
                            } else {
                                p99.d.Q("Required value was null.");
                            }
                        } else {
                            nbVar2 = ((j19.t) dlVar.F).F;
                            if (nbVar2 != null) {
                                str = nbVar2.B;
                                if (dlVar.C) {
                                    bjVar2 = pVar.L;
                                    nbVar3 = null;
                                    if (bjVar2 != null) {
                                        nbVar3 = tVar2.F;
                                    }
                                    if (nbVar3 == null) {
                                        str = null;
                                    }
                                } else {
                                    str = null;
                                }
                                if (str == null) {
                                    str = ((j19.t) dlVar.F).B;
                                }
                            } else {
                                str = ((j19.t) dlVar.F).B;
                            }
                            p7 p7Var4 = (p7) pVar.B.L.getValue();
                            String str16 = bVar3.B;
                            i = bVar3.C;
                            j = dlVar.B;
                            byte[] bArr9 = bVar3.F;
                            bArrDigest = bVar3.D;
                            p7Var4.getClass();
                            rVar = j19.r.CH;
                            length = bArr9.length / 36;
                            bVar = p66.c.H;
                            threadLocal = g18.c.B;
                            byte[] bArrDigest5 = ((MessageDigest) threadLocal.get()).digest(bArr9);
                            bArrDigest5.getClass();
                            strC = bVar.C(bArrDigest5, 0, bArrDigest5.length);
                            if (bArrDigest == null) {
                                bArrDigest = ((MessageDigest) threadLocal.get()).digest(new byte[0]);
                                bArrDigest.getClass();
                            }
                            strC2 = bVar.C(bArrDigest, 0, bArrDigest.length);
                            q14.b5 b5Var5 = new q14.b5();
                            jm.BF(b5Var5, "count", Integer.valueOf(length));
                            jm.BG(b5Var5, "list_sha256", strC);
                            jm.BF(b5Var5, "n", Integer.valueOf(i));
                            jm.BG(b5Var5, "offer_sha256", strC2);
                            jm.BG(b5Var5, "pulse", str);
                            nVarB = ((j11.j) p7Var4.D).B(new i50.b8((Object) new j11.bx(xVar.CF, xVar.CG, str16), j, (Object) b5Var5.B(), (byte) 3));
                            if (nVarB != null) {
                                if (nVarB instanceof j11.m) {
                                    mVar = (j11.m) nVarB;
                                    if (mVar.CF.equals(xVar.CH)) {
                                        String str17 = xVar.CG;
                                        Long lValueOf4 = Long.valueOf(j);
                                        Integer numValueOf7 = Integer.valueOf(i);
                                        Integer numValueOf8 = Integer.valueOf(length);
                                        byte[] bArr10 = mVar.CG;
                                        sVar = new j19.s(p52.b2.C9(p52.v.T("v2", str17, lValueOf4, numValueOf7, numValueOf8, strC, strC2, str, bVar.C(bArr10, 0, bArr10.length)), ".", null, null, null, 62));
                                    } else {
                                        sVar = rVar;
                                    }
                                } else {
                                    sVar = qVar;
                                    if (nVarB instanceof j11.l) {
                                        sVar = rVar;
                                    }
                                }
                                if (sVar instanceof j19.s) {
                                    str2 = ((j19.s) sVar).B;
                                    if (!pVar.D.S()) {
                                        return str2;
                                    }
                                } else if (sVar.equals(rVar)) {
                                    pVar.L(j19.k.K0, null);
                                } else if (!sVar.equals(qVar)) {
                                    o80.k.X();
                                }
                            } else {
                                o80.k.X();
                            }
                        }
                    }
                }
                return null;
            case 9:
                p51.j.F(obj);
                j77.b0.BN((l06.b) this.CJ, new j10.d((l05.c) this.CK, (SettingsAppScreen) this.CL, b));
                return p51.b2.B;
            case 10:
                p51.j.F(obj);
                if (((nc) this.CJ) != null) {
                    p90.b9.BF((p90.b8) this.CK, null, 0, new q4((q7) this.CL, (byte) 6), 3);
                }
                return p51.b2.B;
            case 11:
                p51.j.F(obj);
                w2 w2Var2 = (w2) this.CJ;
                if ((w2Var2 != null ? w2Var2.CK : null) != null && (list = (List) this.CK) != null) {
                    if (list.isEmpty()) {
                        wbVar = (wb) this.CL;
                        w3VarP = wbVar.P();
                        if (w3VarP instanceof w2) {
                            w2Var = (w2) w3VarP;
                        } else {
                            w2Var = null;
                        }
                        if (w2Var != null) {
                            wbVar.B9(new w2(w2Var.CF, w2Var.CG, w2Var.CH, w2Var.CJ, l8.B38(l8Var, p52.b2.CW(l8Var.JZ, l9.CG), null, false, 93), w2Var.CL, w2Var.CM, w2Var.CN));
                        }
                    } else {
                        for (pz pzVar : list) {
                            if (!p70.q.H(pzVar.B, w2Var2.CF.B) || !j24.d3.BJ(pzVar, w2Var2.CF)) {
                            }
                        }
                        wbVar = (wb) this.CL;
                        w3VarP = wbVar.P();
                        if (w3VarP instanceof w2) {
                            w2Var = (w2) w3VarP;
                        } else {
                            w2Var = null;
                        }
                        if (w2Var != null && (l8Var = w2Var.CK) != null) {
                            wbVar.B9(new w2(w2Var.CF, w2Var.CG, w2Var.CH, w2Var.CJ, l8.B38(l8Var, p52.b2.CW(l8Var.JZ, l9.CG), null, false, 93), w2Var.CL, w2Var.CM, w2Var.CN));
                        }
                    }
                }
                return p51.b2.B;
            case 12:
                p51.j.F(obj);
                j25.bc_ bc_Var = (j25.bc_) this.CJ;
                boolean z8 = ((p80.n) bc_Var.W.getValue()) != null;
                bc_Var.W.setValue(null);
                if (z8) {
                    ((p69.g) ((h9.c6) this.CL).getValue()).invoke((k42.m) this.CK);
                }
                return p51.b2.B;
            case 13:
                p51.j.F(obj);
                j29.bp bpVar = (j29.bp) this.CJ;
                Bitmap bitmap = (Bitmap) this.CK;
                try {
                    fileCreateTempFile = File.createTempFile("shake_" + bpVar.D.D() + "_", ".png", bpVar.C.B("feedback").toFile());
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                        try {
                            if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream)) {
                                throw new IllegalStateException("Bitmap.compress returned false");
                            }
                            fileOutputStream.close();
                            Context context = bpVar.B;
                            uriForFile = p5.d.getUriForFile(context, i93.b3.B1(context), fileCreateTempFile);
                            ((p70.b7) this.CL).CF = uriForFile;
                            return uriForFile;
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                p65.b.B(fileOutputStream, th2);
                                throw th3;
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        cVar = g31.c.CG;
                        mVar2 = g31.l.B;
                        if (mVar2 != null) {
                            ss.X(e, "Failed to write screenshot: ", mVar2, cVar, "ScreenshotTaker");
                        }
                        uriForFile = null;
                        if (fileCreateTempFile != null) {
                            fileCreateTempFile.delete();
                        }
                    }
                    e = e;
                } catch (Exception e14) {
                    e = e14;
                    fileCreateTempFile = null;
                }
                cVar = g31.c.CG;
                mVar2 = g31.l.B;
                if (mVar2 != null && mVar2.H(cVar)) {
                    ss.X(e, "Failed to write screenshot: ", mVar2, cVar, "ScreenshotTaker");
                }
                uriForFile = null;
                if (fileCreateTempFile != null) {
                    fileCreateTempFile.delete();
                }
                ((p70.b7) this.CL).CF = uriForFile;
                return uriForFile;
            case 14:
                p51.j.F(obj);
                List list4 = (List) this.CJ;
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = list4.iterator();
                while (it3.hasNext()) {
                    File[] fileArrListFiles = ((g25.l) it3.next()).C("camera").toFile().listFiles(new j07.cc((byte) 4));
                    if (fileArrListFiles == null) {
                        fileArrListFiles = new File[0];
                    }
                    p52.b7.BB(arrayList3, p52.t.B5(fileArrListFiles));
                }
                jd jdVar = (jd) this.CK;
                g33.n nVar = (g33.n) this.CL;
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i100 = 0;
                while (true) {
                    byte b44 = 2;
                    if (i100 >= size2) {
                        int size3 = arrayList3.size() - arrayList4.size();
                        int size4 = arrayList3.size();
                        String strC9 = p52.b2.C9(arrayList4, "", null, null, new j29.b2(b44), 30);
                        StringBuilder sbR = c68.p.R("Saved ", size3, size4, " of ", " to Downloads");
                        sbR.append(strC9);
                        return sbR.toString();
                    }
                    Object obj4 = arrayList3.get(i100);
                    i100++;
                    File file = (File) obj4;
                    try {
                        String str18 = q41.bf.CG;
                        file.getClass();
                        q41.bf bfVarF = q41.bd.F(file);
                        String name = file.getName();
                        name.getClass();
                        String strL = g25.b3.L(name, true);
                        if (strL == null) {
                            strL = "download";
                        }
                        jdVar.B(bfVarF, strL, new d68.r(nVar, (byte) 2));
                        strM = null;
                    } catch (IOException e97) {
                        strM = j1.M(e97);
                        if (strM == null) {
                            strM = "copying";
                        }
                    }
                    if (strM != null) {
                        arrayList4.add(strM);
                    }
                }
                break;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                j37.f fVar = (j37.f) this.CJ;
                LinkedHashSet linkedHashSetBT = fVar.CN.BT();
                String str19 = (String) this.CK;
                LinkedHashSet linkedHashSetB9 = p52.bs.B9(linkedHashSetBT, new k32.c(str19));
                String str20 = (String) this.CL;
                ArrayList arrayList5 = new ArrayList(p52.b3.B5(linkedHashSetB9, 10));
                Iterator it4 = linkedHashSetB9.iterator();
                while (it4.hasNext()) {
                    String str21 = ((k32.c) it4.next()).B;
                    boolean zH = p70.q.H(str21, str19);
                    g56.c cVarB = ((g56.bb) fVar.CG).B(str21);
                    String strB = str20;
                    if (!zH) {
                        strB = cVarB.B();
                    }
                    arrayList5.add(new j37.b(str21, strB, zH ? fVar.CJ.F : cVarB.D(), zH));
                }
                return p52.b2.DD(arrayList5, new h83.b8((byte) 19));
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                h9.c6 c6Var3 = (h9.c6) this.CL;
                p51.j.F(obj);
                if (((i35.f) this.CJ).C()) {
                    d15.t tVar5 = (d15.t) c6Var3.getValue();
                    if (tVar5 != null) {
                        j43.g gVar5 = (j43.g) this.CK;
                        tt ttVar = (tt) gVar5.K3.get(tVar5);
                        boolean z10 = true;
                        if (ttVar != null) {
                            c68.m.H(gVar5.CG, new c70.ct((Enum) ttVar, z10, (byte) 4));
                        }
                        p90.b9.BF(gVar5.CK, null, 0, new i82.dq(gVar5, tVar5, true), 3);
                    }
                    c6Var3.setValue(null);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p51.j.F(obj);
                g89.c cVar2 = (g89.c) this.CJ;
                if (cVar2.C() instanceof g89.j) {
                    String strD = cVar2.D();
                    if (strD != null) {
                        ((k61.cc) this.CK).B6(strD);
                    }
                    ((p69.b) this.CL).invoke();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p51.j.F(obj);
                ((j50.j) this.CJ).K.P(0);
                ((k61.cc) this.CK).B6((String) this.CL);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p51.j.F(obj);
                Iterator it5 = ((List) this.CJ).iterator();
                while (it5.hasNext()) {
                    ((File) it5.next()).delete();
                }
                g25.m mVar4 = (g25.m) this.CK;
                g62.c cVar3 = (g62.c) this.CL;
                Set set2 = j59.t.B;
                q41.bf bfVarC = mVar4.C("page_camera");
                long jD = cVar3.D();
                p80.h hVar = p80.j.CG;
                g25.b2.G(bfVarC, jD - p80.j.P(p80.l.W(1, p80.m.DAYS)));
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p51.j.F(obj);
                j59.w wVar = (j59.w) this.CJ;
                q41.bf bfVarF2 = (q41.bf) wVar.G;
                if (bfVarF2 == null) {
                    bfVarF2 = ((j59.x) this.CK).B.F("page_saves", "save_", ".tmp");
                    wVar.G = bfVarF2;
                }
                File file2 = bfVarF2.toFile();
                byte[] bArr11 = (byte[]) this.CL;
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2, true);
                try {
                    fileOutputStream2.write(bArr11);
                    fileOutputStream2.close();
                    return p51.b2.B;
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        p65.b.B(fileOutputStream2, th4);
                        throw th5;
                    }
                }
            case 21:
                p51.j.F(obj);
                qd qdVar = (qd) this.CJ;
                String str22 = (String) this.CK;
                boolean z11 = true;
                if (qdVar.G(str22)) {
                    e59.h hVar2 = (e59.h) this.CL;
                    if (!hVar2.Z(str22) && !hVar2.R(str22)) {
                        z11 = false;
                    }
                }
                return Boolean.valueOf(z11);
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p51.j.F(obj);
                e59.h hVar3 = (e59.h) this.CJ;
                String str23 = (String) this.CK;
                boolean z12 = true;
                if (!hVar3.R(str23)) {
                    if (hVar3.BK(str23) == e59.l.CG) {
                        ((j49.d3) this.CL).invoke();
                    } else {
                        z12 = false;
                    }
                }
                return Boolean.valueOf(z12);
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p51.j.F(obj);
                String str24 = (String) this.CJ;
                if (str24 != null) {
                    bn0.N(((wj) this.CK).B, null, p52.v.S(str24), (p69.g) this.CL, null, true, false, null, false, false, false, false, null, null, null, false, null, null, null, null, null, 0L, null, false, new c26.b5(b), 33554408);
                }
                return p51.b2.B;
            case 24:
                p51.j.F(obj);
                b04 b04Var = (b04) this.CJ;
                if (b04Var != null && !b04Var.M && ((l4.c) this.CK).B() == 2) {
                    k51.l.C6((k1.b2) this.CL);
                }
                if (b04Var != null) {
                    b04Var.M = true;
                }
                return p51.b2.B;
            case 25:
                p51.j.F(obj);
                Collection collectionValues = ((Map) this.CJ).values();
                bn0 bn0Var = (bn0) this.CL;
                if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
                    Iterator it6 = collectionValues.iterator();
                    while (it6.hasNext()) {
                        if (bn0Var.H((m1.bh) it6.next())) {
                            ((k61.cc) this.CK).J();
                        }
                    }
                }
                return p51.b2.B;
            case 26:
                p51.j.F(obj);
                bn0.N((bn0) this.CJ, null, p52.b2.DJ((List) this.CK, 1), (p69.g) this.CL, null, true, false, null, false, false, false, false, null, null, null, false, null, null, null, null, null, 0L, null, false, new c26.b5(b), 33554408);
                return p51.b2.B;
            case 27:
                p51.j.F(obj);
                String str25 = (String) this.CJ;
                if (str25 != null && (k2VarM = (xdVar = (xd) this.CK).M()) != null) {
                    if (k2VarM == xdVar.B2 || j77.f5.BM(k2VarM.C)) {
                        k2VarM = null;
                    }
                    if (k2VarM != null) {
                        xdVar.B2 = k2VarM;
                        ((k61.cc) this.CL).B6(str25);
                    }
                }
                return p51.b2.B;
            case 28:
                p51.j.F(obj);
                j85.dv dvVar = (j85.dv) this.CJ;
                if (!dvVar.equals(j85.dp.INSTANCE) && !dvVar.equals(j85.dt.INSTANCE)) {
                    fm fmVar = (fm) this.CK;
                    fmVar.B = false;
                    fmVar.C = null;
                    fmVar.F = null;
                    fmVar.G = null;
                    fmVar.H = 0;
                    fmVar.J = 0;
                    fm fmVar2 = (fm) this.CL;
                    fmVar2.B = false;
                    fmVar2.C = null;
                    fmVar2.F = null;
                    fmVar2.G = null;
                    fmVar2.H = 0;
                    fmVar2.J = 0;
                }
                return p51.b2.B;
            default:
                k61.cc ccVar = (k61.cc) this.CK;
                p51.j.F(obj);
                if (nm.BH((l4.c) this.CJ) && ccVar.Q() == null && (cmVarK = ccVar.K((k61.cp) this.CL)) != null) {
                    ccVar.L(cmVarK);
                }
                return p51.b2.B;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dq(Object obj, Object obj2, Object obj3, byte b) {
        super(2, null);
        this.CH = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CL = obj3;
    }
}
