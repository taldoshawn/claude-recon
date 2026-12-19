package d37;

import com.anthropic.claude.artifactapp.ArtifactAppActivity;
import d54.st;
import d98.b97;
import d98.cz3;
import d98.d45;
import d98.d63;
import d98.wt;
import f16.bm1;
import f16.cq3;
import f16.db4;
import f16.dd1;
import f16.p6;
import f16.xq;
import f33.b89;
import f33.b91;
import f33.bm3;
import f33.bt6;
import f33.sq;
import f33.xj;
import j18.b43;
import j18.d59;
import j18.f01;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public final class hw extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public boolean CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ boolean CL;
    public Object CM;
    public final /* synthetic */ Object CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw(h9.c6 c6Var, h9.c6 c6Var2, h9.cf cfVar, boolean z, boolean z8) {
        super(2, null);
        this.CH = (byte) 17;
        this.CJ = z;
        this.CL = z8;
        this.CM = c6Var;
        this.CK = cfVar;
        this.CN = c6Var2;
    }

    public static final void K(f34.p pVar, p90.b8 b8Var, String str) {
        if (p70.q.H(str, (String) pVar.M.getValue()) && pVar.F() == null) {
            return;
        }
        p90.b9.BF(b8Var, null, 4, new f19.h(pVar, str, (byte) 0), 1);
    }

    /* JADX WARN: Code duplicated, block: B:286:0x05fe A[PHI: r15
      0x05fe: PHI (r15v9 java.lang.Object) = (r15v0 java.lang.Object), (r15v14 java.lang.Object) binds: [B:283:0x05df, B:285:0x05fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:288:0x0604  */
    /* JADX WARN: Code duplicated, block: B:289:0x0607  */
    /* JADX WARN: Code duplicated, block: B:299:0x0624  */
    /* JADX WARN: Code duplicated, block: B:305:0x0638  */
    /* JADX WARN: Code duplicated, block: B:390:0x062c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:392:0x061e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:394:0x064c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x015b A[PHI: r15
      0x015b: PHI (r15v32 java.lang.Object) = (r15v0 java.lang.Object), (r15v34 java.lang.Object) binds: [B:54:0x0145, B:56:0x0159] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x0160  */
    /* JADX WARN: Code duplicated, block: B:66:0x0173  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) {
        h9.c6 c6Var;
        d27.g gVar;
        d27.f fVar;
        c79.bl blVar;
        p80.n nVarFH;
        g33.n nVar;
        c79.c3 c3Var;
        List list;
        ArrayList arrayList;
        int size;
        int i;
        Object obj2;
        k61.cm cmVarK;
        bm3 bm3Var;
        f33.b1 b1VarX;
        String str;
        b43 b43Var;
        byte b = this.CH;
        boolean z = this.CL;
        p51.b2 b2Var = p51.b2.B;
        Object obj3 = p59.b.CF;
        Object obj4 = this.CK;
        Object obj5 = this.CN;
        final byte b44 = 0;
        final byte b56 = 1;
        switch (b) {
            case 0:
                p51.j.F(obj);
                if (this.CJ) {
                    c6Var = (h9.c6) this.CM;
                } else {
                    c6Var = (h9.c6) obj5;
                    hk hkVar = (hk) obj4;
                    this.CM = c6Var;
                    this.CJ = true;
                    obj = hkVar.H(z, new hj(hkVar, this, (byte) 0));
                    if (obj == obj3) {
                        return obj3;
                    }
                }
                Boolean bool = (Boolean) obj;
                bool.getClass();
                c6Var.setValue(bool);
                return b2Var;
            case 1:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                hx hxVar = new hx(((g29.d) obj5).CN, b44);
                hw hwVar = new hw((hk) obj4, z, (h9.c6) this.CM);
                this.CJ = true;
                return p93.v.P(hxVar, hwVar, this) == obj3 ? obj3 : b2Var;
            case 2:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                d39.n nVar2 = (d39.n) this.CM;
                g12.z zVar = nVar2.C;
                d39.m mVar = new d39.m(nVar2, z, (Set) obj5, (String) obj4);
                this.CJ = true;
                return zVar.F(mVar, this) == obj3 ? obj3 : b2Var;
            case 3:
                p69.b bVar = (p69.b) obj5;
                p51.j.F(obj);
                if (!this.CJ) {
                    if (((Boolean) ((h9.c6) this.CM).getValue()).booleanValue() || z) {
                        return b2Var;
                    }
                    p93.cg cgVarBX = h9.j.BX(new d52.bf(bVar, (byte) 12));
                    d55.t tVar = new d55.t((byte) 7, 2, null);
                    this.CJ = true;
                    if (p93.v.B7(cgVarBX, tVar, this) == obj3) {
                        return obj3;
                    }
                }
                d68.l2 l2Var = (d68.l2) bVar.invoke();
                if (l2Var == null) {
                    return b2Var;
                }
                if (!l2Var.L) {
                    l2Var = null;
                }
                if (l2Var == null) {
                    return b2Var;
                }
                ((p69.j) obj4).invoke(l2Var, Boolean.FALSE);
                return b2Var;
            case 4:
                d72.cn cnVar = (d72.cn) this.CM;
                h9.cj cjVar = cnVar.B0;
                p51.j.F(obj);
                if (!this.CJ) {
                    long j = d72.d3.M;
                    d71.gz gzVar = new d71.gz((Set) obj5, cnVar, z, b56);
                    this.CJ = true;
                    obj = p90.b9.C2(j, gzVar, this);
                    if (obj == obj3) {
                        return obj3;
                    }
                }
                Set set = (Set) obj;
                if (set == null) {
                    set = p52.bc_.CF;
                }
                int size2 = set.size();
                for (int i24 = 0; i24 < size2; i24++) {
                    cnVar.S.invoke(Boolean.valueOf(z));
                }
                List<d72.cg> list2 = (List) cjVar.getValue();
                d72.cg cgVar = (d72.cg) obj4;
                ArrayList arrayList2 = new ArrayList(p52.b3.B5(list2, 10));
                for (d72.cg cgVar2 : list2) {
                    if (cgVar2 == cgVar) {
                        cgVar2 = new d72.cg(cgVar2.B, cgVar2.C, set, cgVar2.F);
                    }
                    arrayList2.add(cgVar2);
                }
                cjVar.setValue(arrayList2);
                cnVar.S(cnVar.B5.N() + 1);
                return b2Var;
            case 5:
                d79.r rVar = (d79.r) obj5;
                g16.b2 b2Var2 = (g16.b2) this.CM;
                ArtifactAppActivity artifactAppActivity = (ArtifactAppActivity) obj4;
                h9.cf cfVar = artifactAppActivity.KK;
                p51.j.F(obj);
                if (this.CJ) {
                    gVar = (d27.g) obj;
                    if (gVar instanceof d27.f) {
                        fVar = (d27.f) gVar;
                    } else {
                        fVar = null;
                    }
                    blVar = null;
                    if (fVar != null) {
                        arrayList = new ArrayList();
                        for (Object obj6 : list) {
                            if (obj6 instanceof c79.bl) {
                                arrayList.add(obj6);
                            }
                        }
                        size = arrayList.size();
                        i = 0;
                        do {
                            obj2 = null;
                            if (i < size) {
                                obj2 = arrayList.get(i);
                                i++;
                            }
                            blVar = (c79.bl) obj2;
                        } while (!p70.q.H(((c79.bl) obj2).ZL(), rVar.B));
                        blVar = (c79.bl) obj2;
                    }
                    obj3 = b2Var;
                    if (blVar != null) {
                        p80.n nVar3 = artifactAppActivity.KH;
                        if (!z) {
                            cfVar.P(cfVar.N() + 1);
                        }
                        artifactAppActivity.KH = nVarFH;
                    }
                } else {
                    c79.dd ddVar = (c79.dd) b2Var2.G(c79.dd.class, null);
                    String str2 = rVar.D;
                    List listS = p52.v.S(new k32.c2(rVar.B));
                    this.CJ = true;
                    obj = ((c79.dg) ddVar).N(str2, listS, c79.c2.ALL, true, this);
                    if (obj != obj3) {
                        gVar = (d27.g) obj;
                        if (gVar instanceof d27.f) {
                            fVar = (d27.f) gVar;
                        } else {
                            fVar = null;
                        }
                        blVar = null;
                        if (fVar != null && (c3Var = (c79.c3) fVar.CG) != null && (list = c3Var.B) != null) {
                            arrayList = new ArrayList();
                            while (r3.hasNext()) {
                                if (obj6 instanceof c79.bl) {
                                    arrayList.add(obj6);
                                }
                            }
                            size = arrayList.size();
                            i = 0;
                            do {
                                obj2 = null;
                                if (i < size) {
                                    obj2 = arrayList.get(i);
                                    i++;
                                }
                                blVar = (c79.bl) obj2;
                            } while (!p70.q.H(((c79.bl) obj2).ZL(), rVar.B));
                            blVar = (c79.bl) obj2;
                        }
                        obj3 = b2Var;
                        if (blVar != null && (nVarFH = blVar.FH()) != null && !b2Var2.K() && !artifactAppActivity.isFinishing() && ((nVar = artifactAppActivity.KM) == null || !nVar.D())) {
                            p80.n nVar4 = artifactAppActivity.KH;
                            if (!z && (nVar4 == null || nVarFH.compareTo(nVar4) > 0)) {
                                cfVar.P(cfVar.N() + 1);
                            }
                            artifactAppActivity.KH = nVarFH;
                        }
                    }
                }
                return obj3;
            case 6:
                d89.ds dsVar = (d89.ds) obj4;
                k61.cc ccVar = (k61.cc) obj5;
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    if (p90.b9.V(150L, this) == obj3) {
                        return obj3;
                    }
                }
                if (!z || !ccVar.D(dsVar.C)) {
                    k61.cm cmVarK2 = ccVar.K(z ? dsVar.J : dsVar.G);
                    if (cmVarK2 != null) {
                        if (!ccVar.B7(cmVarK2)) {
                            cmVarK2 = null;
                        }
                        if (cmVarK2 != null) {
                            ccVar.L(cmVarK2);
                        }
                    }
                }
                ((h9.c6) this.CM).setValue(Boolean.FALSE);
                return b2Var;
            case 7:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                d89.hv hvVar = (d89.hv) this.CM;
                d89.hr hrVar = new d89.hr(z, (p69.g) obj4, (byte) 0);
                this.CJ = true;
                return hvVar.J((d89.hf) obj5, hrVar, new c67.bp(hvVar, this, (byte) 20)) == obj3 ? obj3 : b2Var;
            case 8:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return b97.C3((e6.b8) this.CM, (d45) obj5, (cz3) obj4, z, new d38.gr(this, (byte) 4)) == obj3 ? obj3 : b2Var;
            case 9:
                k61.cc ccVar2 = (k61.cc) this.CM;
                p51.j.F(obj);
                if (!this.CJ) {
                    if (!z || !ccVar2.BD() || !((m4.dt) obj5).C() || ccVar2.BK() != null) {
                        return b2Var;
                    }
                    this.CJ = true;
                    obj = k61.ch.B(ccVar2, false, this);
                    if (obj == obj3) {
                        return obj3;
                    }
                }
                if (obj == null || (cmVarK = ccVar2.K((k61.cp) obj4)) == null) {
                    return b2Var;
                }
                ccVar2.L(cmVarK);
                return b2Var;
            case 10:
                p51.j.F(obj);
                if (!this.CJ) {
                    if (!z) {
                        return b2Var;
                    }
                    e36.bm bmVar = (e36.bm) this.CM;
                    this.CJ = true;
                    if (bmVar.B(this) == obj3) {
                        return obj3;
                    }
                }
                ((e36.p) obj5).F.invoke((String) obj4);
                return b2Var;
            case 11:
                p51.j.F(obj);
                if (!this.CJ) {
                    if (!z) {
                        return b2Var;
                    }
                    this.CJ = true;
                    if (((e36.bm) obj5).B(this) == obj3) {
                        return obj3;
                    }
                }
                ((p69.g) ((h9.c6) this.CM).getValue()).invoke(((d00.b5) obj4).B);
                return b2Var;
            case 12:
                e37.j jVar = (e37.j) obj4;
                e37.br brVar = (e37.br) obj5;
                e37.bb bbVar = (e37.bb) this.CM;
                p51.j.F(obj);
                boolean z8 = this.CJ;
                if (z8 || z) {
                    return bbVar.BM(brVar, new d63(z, z8, b56)) ? bbVar.CL(brVar, jVar, true, false) : e37.bl.B;
                }
                return bbVar.CL(brVar, jVar, true, false);
            case 13:
                h9.c6 c6Var2 = (h9.c6) obj5;
                p51.j.F(obj);
                if (!this.CJ) {
                    if (((e65.bm) obj4).X1()) {
                        ((h9.c6) this.CM).setValue(Boolean.TRUE);
                    }
                    c6Var2.setValue(Boolean.FALSE);
                    if (!z) {
                        return b2Var;
                    }
                    long j30 = e52.gq.B;
                    this.CJ = true;
                    if (p90.b9.W(j30, this) == obj3) {
                        return obj3;
                    }
                }
                c6Var2.setValue(Boolean.TRUE);
                return b2Var;
            case 14:
                e87.j jVar2 = (e87.j) obj4;
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    obj = k38.g.D((m4.cg) this.CM, (String) obj5, false, null, this, 6);
                    if (obj == obj3) {
                        return obj3;
                    }
                }
                k38.m mVar2 = (k38.m) obj;
                if (z) {
                    j78.c0.B8(mVar2, jVar2.M, R.string._0_resource_name_obfuscated_res_0x7f140c93, new e87.f(), null, 16);
                } else {
                    j78.c0.B8(mVar2, jVar2.M, 0, null, null, 28);
                }
                if (mVar2 instanceof k38.k) {
                    return b2Var;
                }
                c68.m.H(jVar2.D, new c70.ck(jVar2.H, (Object) new Integer(jVar2.J), (Enum) d74.x.BZ(jVar2.H()), 3, (byte) 3));
                return b2Var;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                this.CJ = true;
                return h29.b7.C4(((e92.bj) this.CM).C, (String) obj5, (h29.f) obj4, this.CL, this, 4) == obj3 ? obj3 : b2Var;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                h29.b7 b7Var = ((e92.kj) this.CM).G;
                this.CJ = true;
                Object objBC = b7Var.BC(b7Var.X, (String) obj5, (h29.f) obj4, "removed", this.CL, this);
                if (objBC != obj3) {
                    objBC = b2Var;
                }
                return objBC == obj3 ? obj3 : b2Var;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                h9.cf cfVar2 = (h9.cf) obj4;
                h9.c6 c6Var3 = (h9.c6) this.CM;
                p51.j.F(obj);
                boolean z10 = this.CJ;
                if (z10 && !((Boolean) c6Var3.getValue()).booleanValue() && z) {
                    b5.X(1, cfVar2);
                    ((h9.c6) obj5).setValue(Boolean.FALSE);
                }
                c6Var3.setValue(Boolean.valueOf(z10));
                return b2Var;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                h6.t tVar2 = (h6.t) obj4;
                h9.c6 c6Var4 = (h9.c6) obj5;
                p51.j.F(obj);
                boolean z11 = this.CJ;
                f16.cs csVar = f16.cs.CF;
                if (!z11) {
                    if (z && ((Boolean) ((h9.c6) this.CM).getValue()).booleanValue()) {
                        c6Var4.setValue(f16.cs.CH);
                    }
                    if (z || ((f16.cs) c6Var4.getValue()) == csVar) {
                        return b2Var;
                    }
                    c6Var4.setValue(f16.cs.CJ);
                    p70.b4 b4Var = new p70.b4();
                    b4Var.CF = tVar2.D();
                    p93.cg cgVarBX2 = h9.j.BX(new f16.cq(tVar2, (byte) 2));
                    c67.bm bmVar2 = new c67.bm(b4Var, (byte) 25);
                    this.CJ = true;
                    if (p93.v.B7(cgVarBX2, bmVar2, this) == obj3) {
                        return obj3;
                    }
                }
                c6Var4.setValue(csVar);
                return b2Var;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                String str3 = (String) obj5;
                f16.h1 h1Var = (f16.h1) this.CM;
                h9.cj cjVar2 = h1Var.LS;
                p51.j.F(obj);
                if (!this.CJ) {
                    xq xqVar = h1Var.CJ;
                    this.CJ = true;
                    obj = ((d40.p) xqVar).CF.DX(str3, z, this);
                    if (obj == obj3) {
                        return obj3;
                    }
                }
                d27.g gVar2 = (d27.g) obj;
                if (gVar2 == null) {
                    o80.k.X();
                    return null;
                }
                boolean z12 = gVar2 instanceof d27.f;
                if (z12) {
                    f15.fc fcVar = h1Var.LG.F;
                    d59 d59Var = (d59) e8.l.N(str3, fcVar.BC());
                    if (d59Var != null) {
                        d59 d59VarB49 = d59Var.B49(z);
                        if (!d59VarB49.equals(d59Var)) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap(fcVar.BC());
                            linkedHashMap.put(new k32.f5(str3), d59VarB49);
                            fcVar.CD(linkedHashMap);
                        }
                    }
                }
                f16.jl jlVar = (f16.jl) obj4;
                if (!z12) {
                    jlVar.invoke(cq3.CF((d27.d) gVar2, R.string._0_resource_name_obfuscated_res_0x7f1405d3));
                }
                if (p70.q.H(e8.l.N(str3, (Map) cjVar2.getValue()), Boolean.valueOf(z))) {
                    cjVar2.setValue(p52.bk.BF((Map) cjVar2.getValue(), new k32.f5(str3)));
                }
                return b2Var;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    obj = k38.g.D((m4.cg) this.CM, (String) obj5, this.CL, null, this, 4);
                    if (obj == obj3) {
                        return obj3;
                    }
                }
                j78.c0.B8((k38.m) obj, ((p6) obj4).B29, R.string._0_resource_name_obfuscated_res_0x7f140868, null, null, 24);
                return b2Var;
            case 21:
                p51.j.F(obj);
                if (this.CJ || !z) {
                    return b2Var;
                }
                p93.cg cgVarBX3 = h9.j.BX(new wt((byte) 3, (e6.b8) obj4, (h9.c6) this.CM));
                st stVar = new st((h9.c6) obj5, (byte) 16);
                this.CJ = true;
                return cgVarBX3.B(stVar, this) == obj3 ? obj3 : b2Var;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                k61.cc ccVar3 = (k61.cc) obj5;
                p51.j.F(obj);
                if (!this.CJ) {
                    if (!z) {
                        return b2Var;
                    }
                    if (ccVar3.BD()) {
                        this.CJ = true;
                        if (k61.ch.B(ccVar3, false, this) == obj3) {
                            return obj3;
                        }
                    }
                }
                String str4 = (String) ((h9.c6) this.CM).getValue();
                if (str4 != null) {
                    ccVar3.B6(str4);
                }
                ((p69.b) obj4).invoke();
                return b2Var;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                p90.b8 b8Var = (p90.b8) obj4;
                f34.p pVar = (f34.p) obj5;
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                g3.w wVar = (g3.w) this.CM;
                if (!z) {
                    g3.l.D(wVar);
                    K(pVar, b8Var, null);
                    return b2Var;
                }
                p93.p pVarB0 = p93.v.B0(p93.v.V(h9.j.BX(new d64.p(wVar, (byte) 9)), 300L));
                e71.cm cmVar = new e71.cm(pVar, b8Var, (byte) 21);
                this.CJ = true;
                return pVarB0.B(cmVar, this) == obj3 ? obj3 : b2Var;
            case 24:
                k08.bk bkVar = (k08.bk) obj5;
                p51.j.F(obj);
                if (this.CJ) {
                    return b2Var;
                }
                if (!(z && ((f15.gb) this.CM) == null) && bkVar.Q().C()) {
                    this.CJ = true;
                    return k08.bk.G(bkVar, false, null, this, 7) == obj3 ? obj3 : b2Var;
                }
                ((k19.d) obj4).F();
                return b2Var;
            case 25:
                p51.j.F(obj);
                if (!this.CJ) {
                    this.CJ = true;
                    obj = k38.g.D((m4.cg) this.CM, (String) obj5, this.CL, null, this, 4);
                    if (obj == obj3) {
                        return obj3;
                    }
                }
                j78.c0.B8((k38.m) obj, (p92.p) obj4, R.string._0_resource_name_obfuscated_res_0x7f140868, null, null, 24);
                return b2Var;
            case 26:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objBL = f07.b5.BL((e6.b8) this.CM, (String) obj5, z, (bt6) obj4, new sq(this));
                return objBL == obj3 ? obj3 : objBL;
            case 27:
                String str5 = (String) obj5;
                xj xjVar = (xj) this.CM;
                p51.j.F(obj);
                if (this.CJ) {
                    bm3Var = (bm3) obj;
                    obj3 = b2Var;
                    if (bm3Var != null) {
                        b1VarX = xjVar.X();
                        str = null;
                        if (b1VarX != null) {
                            str = b43Var.C;
                        }
                        if (p70.q.H(str, str5)) {
                            xjVar.C4((b43) obj4, bm3Var, z);
                        }
                    }
                } else {
                    db4 db4Var = xjVar.C2;
                    this.CJ = true;
                    db4Var.getClass();
                    obj = db4Var.W(str5, new f33.dc(db4Var, this, (byte) 24));
                    if (obj != obj3) {
                        bm3Var = (bm3) obj;
                        obj3 = b2Var;
                        if (bm3Var != null) {
                            b1VarX = xjVar.X();
                            str = null;
                            if (b1VarX != null && (b43Var = b1VarX.B) != null) {
                                str = b43Var.C;
                            }
                            if (p70.q.H(str, str5)) {
                                xjVar.C4((b43) obj4, bm3Var, z);
                            }
                        }
                    }
                }
                return obj3;
            case 28:
                String str6 = (String) obj5;
                f15.dh dhVar = (f15.dh) this.CM;
                try {
                    if (!this.CJ) {
                        p51.j.F(obj);
                        e78.p pVar2 = (e78.p) dhVar.F;
                        k32.fq fqVar = new k32.fq(str6);
                        Boolean boolValueOf = Boolean.valueOf(z);
                        this.CJ = true;
                        obj = pVar2.invoke(fqVar, boolValueOf, this);
                        if (obj != obj3) {
                        }
                        return obj3;
                    }
                    p51.j.F(obj);
                    d27.g gVar3 = (d27.g) obj;
                    ((h9.cj) dhVar.M).setValue(p52.bk.BF(dhVar.J(), new k32.fq(str6)));
                    obj3 = b2Var;
                    if (gVar3 instanceof d27.f) {
                        final f01 f01Var = (f01) ((d27.f) gVar3).CG;
                        LinkedHashMap linkedHashMap2 = (LinkedHashMap) dhVar.N;
                        if (linkedHashMap2 != null) {
                        }
                        dhVar.M(str6, new p69.g() { // from class: f33.b92
                            @Override // p69.g
                            public final Object invoke(Object obj7) {
                                byte b78 = b44;
                                f01 f01Var2 = f01Var;
                                switch (b78) {
                                    case 0:
                                        return f01Var2;
                                    default:
                                        return f01.B38((f01) obj7, f01Var2.F, null, null, null, null, null, 268435447);
                                }
                            }
                        });
                        ((dd1) dhVar.G).invoke(f01Var, Boolean.valueOf(z));
                    } else if ((gVar3 instanceof d27.d) && d27.n.T((d27.d) gVar3, "trigger")) {
                        LinkedHashMap linkedHashMap3 = (LinkedHashMap) dhVar.N;
                        if (linkedHashMap3 != null) {
                        }
                        b91 b91VarF = dhVar.F();
                        b89 b89Var = !(b91VarF instanceof b89) ? null : (b89) b91VarF;
                        if (b89Var != null) {
                            List list3 = b89Var.B;
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj7 : list3) {
                                if (!p70.q.H(((f01) obj7).B, str6)) {
                                    arrayList3.add(obj7);
                                }
                            }
                            ((h9.cj) dhVar.L).setValue(new b89(arrayList3));
                        }
                        dhVar.L();
                    } else {
                        final f01 f01Var2 = (f01) obj4;
                        dhVar.M(str6, new p69.g() { // from class: f33.b92
                            @Override // p69.g
                            public final Object invoke(Object obj8) {
                                byte b78 = b56;
                                f01 f01Var3 = f01Var2;
                                switch (b78) {
                                    case 0:
                                        return f01Var3;
                                    default:
                                        return f01.B38((f01) obj8, f01Var3.F, null, null, null, null, null, 268435447);
                                }
                            }
                        });
                        if (p90.b9.BC((p90.b8) dhVar.B)) {
                            ((bm1) dhVar.H).invoke();
                        }
                        dhVar.L();
                    }
                    return obj3;
                } catch (Throwable th) {
                    ((h9.cj) dhVar.M).setValue(p52.bk.BF(dhVar.J(), new k32.fq(str6)));
                    throw th;
                }
            default:
                p51.j.F(obj);
                if (this.CJ) {
                    return obj;
                }
                this.CJ = true;
                Object objCB = ((com.anthropic.claude.code.remote.stores.b) this.CM).CB((f34.b4) obj5, (String) obj4, this.CL, true, true, this);
                return objCB == obj3 ? obj3 : objCB;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw(boolean z, boolean z8, e37.bb bbVar, e37.br brVar, e37.j jVar) {
        super(2, null);
        this.CH = (byte) 12;
        this.CJ = z;
        this.CL = z8;
        this.CM = bbVar;
        this.CN = brVar;
        this.CK = jVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw(e65.bm bmVar, boolean z, h9.c6 c6Var, h9.c6 c6Var2) {
        super(2, null);
        this.CH = (byte) 13;
        this.CK = bmVar;
        this.CL = z;
        this.CM = c6Var;
        this.CN = c6Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw(g29.d dVar, hk hkVar, boolean z, h9.c6 c6Var) {
        super(2, null);
        this.CH = (byte) 1;
        this.CN = dVar;
        this.CK = hkVar;
        this.CL = z;
        this.CM = c6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw(boolean z, p69.b bVar, h9.c6 c6Var, p69.j jVar) {
        super(2, null);
        this.CH = (byte) 3;
        this.CL = z;
        this.CN = bVar;
        this.CM = c6Var;
        this.CK = jVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw(d39.n nVar, boolean z, Set set, String str) {
        super(2, null);
        this.CH = (byte) 2;
        this.CM = nVar;
        this.CL = z;
        this.CN = set;
        this.CK = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hw(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        super(2, null);
        this.CH = b;
        this.CM = obj;
        this.CN = obj2;
        this.CK = obj3;
        this.CL = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hw(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        super(2, null);
        this.CH = b;
        this.CM = obj;
        this.CN = obj2;
        this.CL = z;
        this.CK = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hw(boolean z, Object obj, h9.c6 c6Var, h9.c6 c6Var2, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = z;
        this.CK = obj;
        this.CM = c6Var;
        this.CN = c6Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hw(boolean z, Object obj, Object obj2, h9.c6 c6Var, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = z;
        this.CN = obj;
        this.CK = obj2;
        this.CM = c6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hw(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        super(2, null);
        this.CH = b;
        this.CL = z;
        this.CM = obj;
        this.CN = obj2;
        this.CK = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hw(hk hkVar, boolean z, h9.c6 c6Var) {
        super(2, null);
        this.CH = (byte) 0;
        this.CK = hkVar;
        this.CL = z;
        this.CN = c6Var;
    }
}
