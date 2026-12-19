package c84;

import com.anthropic.claude.core.telemetry.SilentException;
import d54.ss;
import f33.rc;
import j18.d15;
import j84.cq6;
import j84.km;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k51.k7;
import l19.kq;
import l19.vp;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ p70.b7 CG;

    public /* synthetic */ d(p70.b7 b7Var, kq kqVar) {
        this.CF = (byte) 29;
        this.CG = b7Var;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        p70.b7 b7Var = this.CG;
        switch (b) {
            case 0:
                Set set = (Set) b7Var.CF;
                List listG = ((i22.bm) obj).G("X-Deleted-Chat-Copies");
                ArrayList arrayList = new ArrayList();
                Iterator it = listG.iterator();
                while (it.hasNext()) {
                    p52.b7.BB(arrayList, p79.x.DQ((String) it.next(), new char[]{','}, 0, 6));
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    String string = p79.x.FG((String) obj2).toString();
                    k32.cm cmVar = k32.cm.B;
                    if (!k32.cm.C(string)) {
                        string = null;
                    }
                    if (string == null) {
                        string = null;
                    }
                    k32.bp bpVar = string != null ? new k32.bp(string) : null;
                    if (bpVar != null) {
                        arrayList2.add(bpVar);
                    }
                }
                b7Var.CF = p52.bs.B8(set, arrayList2);
                return b2Var;
            case 1:
                b7Var.CF = (p80.j) obj;
                return b2Var;
            case 2:
                d5.bt btVar = (d5.bt) obj;
                boolean z = true;
                if (p70.q.H(btVar.BG(), "waiting")) {
                    b7Var.CF = btVar;
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                String str = (String) obj;
                if (!str.equals(b7Var.CF)) {
                    b7Var.CF = str;
                    SilentException.B(new SilentException(ss.N("Artifact viewer: ignored a page message on the shell-state channel (", str, ")")), g59.z.CG, null, 6);
                }
                return b2Var;
            case 4:
                b7Var.CF = (d27.d) obj;
                return b2Var;
            case 5:
                k6.h hVar = (k6.h) obj;
                k6.f fVar = (k6.f) b7Var.CF;
                if (fVar != null) {
                    o6.d dVarP = hVar.DG().P();
                    o6.r rVarR = hVar.DG().R();
                    k3.b0 b0VarL = hVar.DG().L();
                    long jS = hVar.DG().S();
                    k7.c cVar = (k7.c) hVar.DG().CH;
                    o6.d dVarP2 = fVar.DG().P();
                    o6.r rVarR2 = fVar.DG().R();
                    k3.b0 b0VarL2 = fVar.DG().L();
                    long jS2 = fVar.DG().S();
                    k7.c cVar2 = (k7.c) fVar.DG().CH;
                    j7.c cVarDG = fVar.DG();
                    cVarDG.B7(dVarP);
                    cVarDG.B8(rVarR);
                    cVarDG.B6(b0VarL);
                    cVarDG.B9(jS);
                    cVarDG.CH = cVar;
                    b0VarL.B();
                    try {
                        fVar.F1();
                    } finally {
                        b0VarL.M();
                        j7.c cVarDG2 = fVar.DG();
                        cVarDG2.B7(dVarP2);
                        cVarDG2.B8(rVarR2);
                        cVarDG2.B6(b0VarL2);
                        cVarDG2.B9(jS2);
                        cVarDG2.CH = cVar2;
                    }
                }
                return b2Var;
            case 6:
                b7Var.CF = (e37.br) obj;
                return b2Var;
            case 7:
                b7Var.CF = (e37.j) obj;
                return Boolean.TRUE;
            case 8:
                b7Var.CF = (p90.c7) obj;
                return b2Var;
            case 9:
                b7Var.CF = (String) obj;
                return b2Var;
            case 10:
                b7Var.CF = (e65.c5) obj;
                return b2Var;
            case 11:
                List list = (List) obj;
                Object obj3 = b7Var.CF;
                if (obj3 == null) {
                    p70.q.M("seat");
                    throw null;
                }
                e77.bs bsVar = (e77.bs) obj3;
                h9.cj cjVar = bsVar.S;
                LinkedHashMap linkedHashMap = bsVar.R;
                if (!bsVar.R()) {
                    cjVar.setValue(p52.b2.CW(list, bsVar.C.B));
                    for (String str2 : (List) cjVar.getValue()) {
                        if (linkedHashMap.get(str2) == null) {
                            linkedHashMap.put(str2, Integer.valueOf(linkedHashMap.size() + 1));
                        }
                    }
                }
                return b2Var;
            case 12:
                m3.cl clVar = (m3.cl) obj;
                clVar.getClass();
                e8.c2 c2Var = ((e8.cs) clVar).K3;
                List listX = (List) b7Var.CF;
                if (listX != null) {
                    listX.add(c2Var);
                } else {
                    listX = p52.v.X(c2Var);
                }
                b7Var.CF = listX;
                return m3.ck.CG;
            case 13:
                b7Var.CF = (d27.d) obj;
                return b2Var;
            case 14:
                b7Var.CF = (d15) obj;
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                b7Var.CF = (String) obj;
                return b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                rc rcVar = (rc) obj;
                if (rcVar != rc.CL || b7Var.CF == null) {
                    b7Var.CF = rcVar;
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                g00.c3 c3Var = (g00.c3) obj;
                boolean z8 = c3Var == b7Var.CF;
                b7Var.CF = c3Var;
                return Boolean.valueOf(z8);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                b7Var.CF = (k42.t) obj;
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                b7Var.CF = (p51.m) obj;
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                b7Var.CF = (j63.bd) obj;
                return b2Var;
            case 21:
                b7Var.CF = (List) obj;
                return b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                b7Var.CF = (String) obj;
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                b7Var.CF = (e37.j) obj;
                return Boolean.FALSE;
            case 24:
                return Boolean.valueOf(p70.q.H((e37.j) obj, b7Var.CF));
            case 25:
                boolean z10 = ((km) obj) != km.CG;
                if (!z10) {
                    Object obj4 = b7Var.CF;
                    if (obj4 == null) {
                        p70.q.M("listener");
                        throw null;
                    }
                    ((cq6) obj4).C();
                }
                return Boolean.valueOf(z10);
            case 26:
                b7Var.CF = (File) obj;
                return b2Var;
            case 27:
                b7Var.CF = (k7) ((m3.cl) obj);
                return Boolean.FALSE;
            case 28:
                b7Var.CF = (m1.bh) obj;
                return b2Var;
            default:
                long jLongValue = ((Long) obj).longValue();
                vp vpVar = (vp) b7Var.CF;
                if (vpVar != null) {
                    String str3 = vpVar.CF;
                    long j = jLongValue / 1000;
                    Map mapSingletonMap = Collections.singletonMap("took_s", Long.valueOf(j));
                    mapSingletonMap.getClass();
                    kq.D("released_late_at_".concat(str3), null, "the slow end of a call finished about " + j + " s after the call was ended. It was last seen waiting at the step " + str3 + ".", mapSingletonMap);
                }
                return b2Var;
        }
    }

    public /* synthetic */ d(p70.b7 b7Var, byte b) {
        this.CF = b;
        this.CG = b7Var;
    }
}
