package f78;

import android.content.Context;
import android.graphics.drawable.Drawable;
import c70.gg;
import com.anthropic.claude.networking.sse.SseStreamException;
import d2.c5;
import d98.dj7;
import d98.sz;
import e65.c6;
import f04.ds;
import f07.bv;
import f14.c4;
import f60.d4;
import f60.fl;
import f60.fp;
import f60.fq;
import f60.fr;
import f60.fs;
import f60.fv;
import f60.hh;
import f60.jt;
import f60.jv;
import f60.jw;
import f60.jx;
import f60.k0;
import f84.bs;
import f84.d6;
import f84.d7;
import f84.dj;
import f84.dl;
import f88.cq;
import f88.cw;
import f88.f1;
import f88.hn;
import f88.kt;
import f88.kw;
import f88.m1;
import f88.v4;
import f91.c9;
import f91.cc;
import f91.cf;
import f91.cv;
import f92.g1;
import f92.g4;
import f92.gk;
import f94.cd;
import f94.cl;
import g00.c7;
import h9.cj;
import j11.ct;
import j93.cp;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k09.m7;
import k3.bx;
import k32.dx;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b7 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;

    public /* synthetic */ b7(Object obj, byte b) {
        this.CF = b;
        this.CG = obj;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:116:0x0335  */
    /* JADX WARN: Code duplicated, block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x00fa  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        v4 v4Var;
        boolean z;
        List listJ;
        Object next;
        f89.b bVar;
        Throwable iOException;
        boolean z8;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CG;
        switch (b) {
            case 0:
                d32.b1 b1Var = (d32.b1) obj2;
                i22.bk bkVar = (i22.bk) obj;
                String[] strArr = bkVar.D;
                ArrayList arrayList = new ArrayList();
                int length = strArr.length;
                int i = 0;
                int i24 = 0;
                while (i24 < length) {
                    String str = strArr[i24];
                    int i39 = i + 1;
                    if (!strArr[(i / 2) * 2].equals("x-headers-wait-ms")) {
                        arrayList.add(str);
                    }
                    i24++;
                    i = i39;
                }
                i22.bk bkVarC = i22.bk.C(bkVar, (String[]) arrayList.toArray(new String[0]));
                boolean zD = bd.D(bkVar.F("Cookie"));
                String[] strArr2 = bkVarC.D;
                ArrayList arrayList2 = new ArrayList();
                int length2 = strArr2.length;
                int i100 = 0;
                int i101 = 0;
                while (i101 < length2) {
                    String str2 = strArr2[i101];
                    int i102 = i100 + 1;
                    if (!p79.b5.C5(strArr2[(i100 / 2) * 2], "X-Trusted-Device-", true)) {
                        arrayList2.add(str2);
                    }
                    i101++;
                    i100 = i102;
                }
                i22.bk bkVarC2 = i22.bk.C(bkVarC, (String[]) arrayList2.toArray(new String[0]));
                String strD = zD ? ((ct) b1Var).D() : null;
                return strD != null ? bkVarC2.G("X-Trusted-Device-Token", strD) : bkVarC2;
            case 1:
                f84.b0 b0Var = (f84.b0) obj2;
                g04.bf bfVar = (g04.bf) obj;
                bfVar.B();
                return Boolean.valueOf(((dl) bfVar.C).FP() == b0Var);
            case 2:
                fp fpVar = (fp) obj2;
                g04.bf bfVar2 = (g04.bf) obj;
                bfVar2.B();
                dl dlVar = (dl) bfVar2.C;
                boolean z10 = dlVar.B.CP() instanceof fr;
                g04.f fVar = dlVar.B;
                if (dlVar.FQ() || (z10 && fpVar.equals(fl.CH))) {
                    bfVar2.C(g04.bd.JX);
                    throw null;
                }
                dlVar.B3.setValue(Boolean.TRUE);
                if (!z10) {
                    fv fvVarCP = fVar.CP();
                    fq fqVar = fvVarCP instanceof fq ? (fq) fvVarCP : null;
                    fVar.B2.setValue(new fs(fqVar != null ? fqVar.JX : null, 1));
                }
                bfVar2.D(new d7(z10, false));
                return b2Var;
            case 3:
                d6 d6Var = (d6) obj2;
                com.anthropic.claude.conversation.channel.f.BZ((g04.bf) obj, d6Var, new d4(d6Var.CF, (com.anthropic.claude.api.errors.b) null, (cw) new cq(new IllegalArgumentException(), Boolean.FALSE, null, null, 12), (f60.d6) null, false, false, false, false, 502));
                return b2Var;
            case 4:
                jx jxVar = (jx) obj2;
                g04.bf bfVar3 = (g04.bf) obj;
                bfVar3.B();
                dl dlVar2 = (dl) bfVar3.C;
                if (jxVar instanceof jv) {
                    v4Var = ((jv) jxVar).B;
                } else {
                    if (!p70.q.H(jxVar, jt.CH)) {
                        if (p70.q.H(jxVar, jw.CH)) {
                            dlVar2.BT.setValue(Boolean.FALSE);
                            return b2Var;
                        }
                        o80.k.X();
                        return null;
                    }
                    v4Var = v4.G;
                }
                g04.b9.C(dlVar2, v4Var.B);
                g04.b9.B(dlVar2);
                com.anthropic.claude.conversation.channel.f.CX(dlVar2);
                dlVar2.BS.setValue(v4Var);
                return b2Var;
            case 5:
                cj cjVar = ((dl) obj).BQ;
                cjVar.setValue(((p83.n) cjVar.getValue()).B5((dj) obj2));
                return b2Var;
            case 6:
                Long l = (Long) obj2;
                bs bsVar = (bs) obj;
                if (l != null) {
                    z = l.longValue() >= bsVar.G;
                }
                return Boolean.valueOf(z);
            case 7:
                Drawable drawable = (Drawable) obj2;
                k6.h hVar = (k6.h) obj;
                k3.b0 b0VarL = hVar.DG().L();
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (hVar.J() >> 32)), (int) Float.intBitsToFloat((int) (hVar.J() & 4294967295L)));
                drawable.draw(k3.d.D(b0VarL));
                return b2Var;
            case 8:
                c6 c6Var = (c6) obj;
                cf cfVar = ((c9) obj2).CP;
                cc ccVarG = cfVar.G(c6Var.B);
                if (ccVarG == null || (listJ = cfVar.J(ccVarG)) == null) {
                    return null;
                }
                Iterator it = listJ.iterator();
                do {
                    next = null;
                    if (it.hasNext()) {
                        next = it.next();
                    }
                    bVar = (f89.b) next;
                    if (bVar != null) {
                        return (f88.v) p52.b2.C4(bVar.C, c6Var.C);
                    }
                    return null;
                } while (!p70.q.H(((f89.b) next).B.B, c6Var.B));
                bVar = (f89.b) next;
                if (bVar != null) {
                    return (f88.v) p52.b2.C4(bVar.C, c6Var.C);
                }
                return null;
            case 9:
                ((cv) obj2).J.G(b2Var);
                return b2Var;
            case 10:
                f92.dl dlVar3 = (f92.dl) obj2;
                c4 c4Var = (c4) obj;
                if (dlVar3 != null) {
                    Throwable th = dlVar3.P;
                    iOException = new SseStreamException(th != null ? f70.v.BR(th) : dlVar3.C());
                } else {
                    iOException = new IOException("the stream ended before its first event");
                }
                c4Var.C(iOException, true);
                return b2Var;
            case 11:
                g4 g4Var = (g4) obj2;
                g1 g1Var = g4Var.H;
                if (g1Var != null) {
                    c68.m.H(g4Var.D.B, g4Var.F(g1Var, gg.CLOSED, null));
                }
                g4Var.C();
                return b2Var;
            case 12:
                hn hnVar = (hn) obj2;
                String str3 = hnVar.B;
                String str4 = hnVar.C;
                f70.bl blVar = f70.bl.B;
                List list = f70.bl.BK(hnVar, 0L).CM;
                f92.bm bmVar = new f92.bm();
                bmVar.M(21);
                bmVar.H(str3);
                bmVar.H(str4);
                bmVar.J(list);
                bmVar.H((String) obj);
                return new f92.s(0L, 40, bmVar.L());
            case 13:
                gk gkVar = (gk) obj2;
                kw kwVar = (kw) obj;
                boolean z11 = false;
                if ((kwVar instanceof kt) && p70.q.H(((kt) kwVar).CG.B, gkVar.C)) {
                    z11 = true;
                }
                return Boolean.valueOf(z11);
            case 14:
                f94.bc_.DD((g04.bf) obj, ((f94.cj) ((f94.bm) obj2)).B);
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                hh hhVar = (hh) obj2;
                g04.bf bfVar4 = (g04.bf) obj;
                bfVar4.B();
                cl clVar = (cl) bfVar4.C;
                clVar.D.setValue(Boolean.valueOf(hhVar.B));
                clVar.F.setValue(hhVar.C);
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                cd cdVar = (cd) obj2;
                g04.bf bfVar5 = (g04.bf) obj;
                bfVar5.B();
                if (((cl) bfVar5.C).B().contains(new dx(cdVar.B))) {
                    f94.bc_.BH(bfVar5, cdVar.B);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g04.bf bfVar6 = (g04.bf) obj;
                if (!((k0) obj2).C()) {
                    return b2Var;
                }
                bfVar6.C(g04.bd.K9);
                throw null;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                m1 m1Var = (m1) obj2;
                g04.bf bfVar7 = (g04.bf) obj;
                bfVar7.B();
                cl clVar2 = (cl) bfVar7.C;
                f1 f1VarM = clVar2.B.M();
                if (f1VarM != null) {
                    bfVar7.B();
                    bfVar7.B();
                    clVar2.D2(ds.F0(f1VarM, m1Var, (Set) clVar2.B1.getValue()));
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                g04.bf bfVar8 = (g04.bf) obj;
                bfVar8.B();
                ((dj7) ((f95.p) obj2).H).invoke(bfVar8, new f96.j(new f60.d7("polling_recovery_server_error", bv.BW(bfVar8.C))));
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                m7 m7Var = (m7) obj2;
                f98.f fVar2 = (f98.f) obj;
                if (fVar2 != null) {
                    return new f98.f(fVar2.B, fVar2.C, fVar2.D, fVar2.F, new f98.c(m7Var), fVar2.H);
                }
                return null;
            case 21:
                n1.b9 b9Var = (n1.b9) obj;
                String str5 = ((f99.h) ((f99.j) obj2)).CF;
                if (str5 != null) {
                    n1.b6.B4(str5, b9Var);
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                g0.f fVar3 = (g0.f) obj2;
                f6.b bVar2 = (f6.b) obj;
                p69.j jVar = fVar3.K5;
                Context context = (Context) fVar3.K7.getValue();
                if (context == null) {
                    context = (Context) m3.d.F(fVar3, m4.bf.C);
                }
                jVar.invoke(bVar2, context);
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((p69.g) obj).invoke((f6.b) obj2);
                return b2Var;
            case 24:
                b7 b7Var = (b7) obj2;
                m3.cl clVar3 = (m3.cl) obj;
                if (clVar3 instanceof g0.b) {
                    b7Var.invoke(((g0.b) clVar3).K3);
                    return Boolean.TRUE;
                }
                p99.d.Q("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                return null;
            case 25:
                g00.z zVar = (g00.z) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                e99.b9 b9Var2 = zVar.B;
                if (zBooleanValue ? b9Var2.Q() : b9Var2.R()) {
                    z8 = b9Var2.S() != ((List) zVar.F.J);
                }
                return Boolean.valueOf(z8);
            case 26:
                d2.x xVar = (d2.x) obj;
                g01.d dVar = (g01.d) ((g01.f) obj2).D.getValue();
                g01.b bVar3 = dVar instanceof g01.b ? (g01.b) dVar : null;
                if (bVar3 == null || bVar3.B != ((Number) xVar.F()).intValue()) {
                    return j93.b1.P;
                }
                d3.b1 b1Var2 = cp.R;
                d2.cc ccVarV = c5.V(d3.h.B7(220, 0, b1Var2, 2), new sz((byte) 18));
                d3.b1 b1Var3 = cp.Q;
                return new d2.bs(ccVarV.B(c5.H(d3.h.B7(160, 0, b1Var3, 2), 0.01f)), c5.B0(d3.h.B7(220, 0, b1Var2, 2), new c7((byte) 8)).B(c5.K(d3.h.B7(120, 0, b1Var3, 2), 0.0f, 2)), d2.r.T(null, 2), 4);
            case 27:
                g01.b1 b1Var4 = (g01.b1) obj2;
                bx bxVar = (bx) obj;
                bxVar.B8(((Number) b1Var4.G.G()).floatValue());
                d3.g gVar = b1Var4.H;
                bxVar.X(((Number) gVar.G()).floatValue());
                bxVar.Z(((Number) gVar.G()).floatValue());
                bxVar.W(((Number) b1Var4.J.G()).floatValue());
                return b2Var;
            case 28:
                k1.t tVar = (k1.t) obj;
                if (((g02.bc_) obj2).F) {
                    tVar.F(true);
                }
                return b2Var;
            default:
                ((e58.b0) obj2).H = (int[]) obj;
                return b2Var;
        }
    }

    public /* synthetic */ b7(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj2;
    }

    public /* synthetic */ b7(Object obj, Object obj2, boolean z, byte b) {
        this.CF = b;
        this.CG = obj;
    }
}
