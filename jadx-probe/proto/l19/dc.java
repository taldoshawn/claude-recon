package l19;

import com.anthropic.voice.internal.support.SilentException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class dc implements p69.b {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;
    public final /* synthetic */ Object CJ;

    public /* synthetic */ dc(l21.bm bmVar, l21.bk bkVar, Boolean bool, Boolean bool2) {
        this.CF = (byte) 12;
        this.CG = bkVar;
        this.CH = bool;
        this.CJ = bool2;
    }

    /* JADX WARN: Code duplicated, block: B:228:0x072c  */
    /* JADX WARN: Code duplicated, block: B:22:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:239:0x0757  */
    /* JADX WARN: Code duplicated, block: B:270:0x083e  */
    /* JADX WARN: Code duplicated, block: B:272:0x0846  */
    /* JADX WARN: Code duplicated, block: B:275:0x084d  */
    /* JADX WARN: Code duplicated, block: B:276:0x0850  */
    /* JADX WARN: Code duplicated, block: B:279:0x0864  */
    /* JADX WARN: Code duplicated, block: B:314:0x0902  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v19 */
    @Override // p69.b
    public final Object invoke() {
        j84.b52 b52Var;
        boolean z;
        Long lH4;
        vr vrVar;
        r1 r1VarG;
        r0 r0VarG;
        boolean z8;
        boolean z10;
        boolean zH7;
        String strC9;
        p51.q qVar;
        byte b = 0;
        byte b44 = 1;
        byte b56 = 13;
        switch (this.CF) {
            case 0:
                return Boolean.valueOf(((gj) this.CG).G(new d0((l33.x) this.CH, (l11.f) this.CJ, b)));
            case 1:
                b85 b85Var = (b85) this.CG;
                ArrayList arrayList = (ArrayList) this.CH;
                p90.b8 b8Var = (p90.b8) this.CJ;
                try {
                    l32.w wVar = b85Var instanceof l32.w ? (l32.w) b85Var : null;
                    if (wVar != null) {
                        try {
                            b52Var = new j84.b52(wVar, (l32.j) wVar.CM.invoke(null));
                        } catch (Throwable th) {
                            th = th;
                            j77.f5.C5(th, "MakesCallObjects.forACall threw", 2, null, null, 120);
                            b52Var = null;
                        }
                    } else {
                        b52Var = null;
                    }
                    break;
                } catch (Throwable th2) {
                    th = th2;
                }
                if (b52Var == null) {
                    return b85Var;
                }
                byte b78 = 16;
                arrayList.add(new j20.cd(b52Var, b78));
                p90.b9.B5(b8Var.CG()).BM(new l17.bg(b52Var, b78));
                return (l32.w) b52Var.CG;
            case 2:
                dj djVar = (dj) this.CG;
                sp spVar = (sp) this.CH;
                l24.k kVar = (l24.k) this.CJ;
                try {
                    synchronized (spVar) {
                        spVar.CK = true;
                        spVar.CJ.B5(true);
                    }
                } catch (Throwable unused) {
                }
                j78.k.B6(djVar.C, new fb(kVar, (byte) 1));
                return p51.b2.B;
            case 3:
                w2 w2Var = (w2) this.CG;
                sf sfVar = (sf) this.CH;
                p93.cl clVar = (p93.cl) this.CJ;
                long jH9 = sfVar.H9();
                synchronized (w2Var) {
                    try {
                        if (!w2Var.KF || w2Var.KT == 3) {
                            z = false;
                        } else {
                            z = true;
                            if (w2Var.KH) {
                                z = false;
                            }
                        }
                        w2Var.KF = false;
                        if (z) {
                            lH4 = null;
                        } else {
                            if (w2Var.KT != 3) {
                                w2Var.KG = true;
                                w2Var.HL(jH9);
                                w2Var.H9(jH9);
                                w2Var.K3 = null;
                                if (w2Var.K9) {
                                    w2Var.HD();
                                }
                                w2Var.KD = w2Var.CM != null;
                            }
                            lH4 = w2Var.H4(jH9);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (lH4 != null) {
                    clVar.C(Long.valueOf(lH4.longValue()));
                }
                return p51.b2.B;
            case 4:
                l24.bc_ bc_Var = (l24.bc_) this.CG;
                l15.w wVar2 = (l15.w) this.CH;
                l09.k8 k8Var = (l09.k8) this.CJ;
                l24.g gVar = bc_Var instanceof l24.g ? (l24.g) bc_Var : null;
                if (gVar != null) {
                    gVar.B(wVar2, !(k8Var instanceof l24.c));
                }
                return p51.b2.B;
            case 5:
                j83.s6 s6Var = (j83.s6) this.CG;
                f80.m mVar = (f80.m) this.CH;
                l24.k kVar2 = (l24.k) this.CJ;
                if (s6Var != null) {
                    return ((l13.l) s6Var.CG).BX(mVar != null);
                }
                t3 t3Var = new t3(l35.bq.C);
                if (kVar2 != null) {
                    return null;
                }
                return t3Var;
            case 6:
                g8 g8Var = (g8) this.CG;
                fv fvVar = (fv) this.CH;
                l17.b5 b5Var = (l17.b5) this.CJ;
                p77.h[] hVarArr = g8.BK;
                g8Var.N(fvVar, b5Var);
                return p51.b2.B;
            case 7:
                ((q0) this.CG).JX.invoke((Integer) this.CH, new l20.w(new l20.w.b((String) this.CJ)));
                return p51.b2.B;
            case 8:
                r5 r5Var = (r5) this.CG;
                l20.bq bqVar = (l20.bq) this.CH;
                bc4 bc4Var = (bc4) this.CJ;
                vx vxVar = r5Var.L;
                String str = bqVar.B.B;
                r1 r1Var = r5Var.R;
                vxVar.getClass();
                if (r1Var == null) {
                    if (str.equals("message_start")) {
                        vxVar.C(bc4Var);
                    }
                    vrVar = vxVar.H;
                    if (vrVar != null) {
                        r1VarG = vrVar.C;
                    } else {
                        r1VarG = vxVar.G();
                    }
                    r0VarG = r1VarG.G(bc4Var, new d50.v(b44), new l04.b4(b56));
                    if (r0VarG != null) {
                        return vxVar.J(str, r1VarG, r0VarG);
                    }
                } else {
                    if (r1Var.G.isEmpty()) {
                        vr vrVar2 = vxVar.H;
                        if (r1Var != (vrVar2 != null ? vrVar2.C : null)) {
                            if (str.equals("message_start")) {
                                vxVar.C(bc4Var);
                            }
                            vrVar = vxVar.H;
                            if (vrVar != null) {
                                r1VarG = vrVar.C;
                            } else {
                                r1VarG = vxVar.G();
                            }
                            r0VarG = r1VarG.G(bc4Var, new d50.v(b44), new l04.b4(b56));
                            if (r0VarG != null) {
                                return vxVar.J(str, r1VarG, r0VarG);
                            }
                        }
                    }
                    vxVar.B();
                }
                return null;
            case 9:
                r5 r5Var2 = (r5) this.CG;
                l20.b9 b9Var = (l20.b9) this.CH;
                bc4 bc4Var2 = (bc4) this.CJ;
                vx vxVar2 = r5Var2.L;
                String str2 = b9Var.B;
                vxVar2.W.add(new sc(str2));
                ArrayList arrayListB = null;
                if (bc4Var2 != null) {
                    p51.k kVar3 = (p51.k) vxVar2.V.get(new sc(str2));
                    if (kVar3 == null) {
                        kVar3 = new p51.k(new r1(vxVar2.C, vxVar2.B), new vv(vxVar2));
                        vxVar2.V = p52.bk.BL(vxVar2.V, new p51.k(new sc(str2), kVar3));
                    }
                    r1 r1Var2 = (r1) kVar3.CF;
                    vv vvVar = (vv) kVar3.CG;
                    r0 r0VarG2 = r1Var2.G(bc4Var2, new d50.v(b44), new l04.b4(b56));
                    if (r0VarG2 != null) {
                        List list = r0VarG2.B;
                        ArrayList arrayList2 = new ArrayList(p52.b3.B5(list, 10));
                        int i = 0;
                        for (Object obj : list) {
                            int i24 = i + 1;
                            if (i < 0) {
                                p52.v.B3();
                                throw null;
                            }
                            arrayList2.add(new p51.k((qz) obj, Boolean.valueOf(r0VarG2.G.contains(Integer.valueOf(i)))));
                            i = i24;
                        }
                        arrayListB = vvVar.B(arrayList2);
                    }
                }
                return new k51.kf((Object) vxVar2, (Object) str2, (Object) bc4Var2, (Object) arrayListB, (byte) 16);
            case 10:
                f15.dh dhVar = (f15.dh) this.CG;
                j83.s6 s6Var2 = (j83.s6) this.CH;
                l13.b3 b3Var = (l13.b3) this.CJ;
                boolean zKF = ((j6) dhVar.B).B.KF();
                if (!zKF) {
                    try {
                        l13.dd ddVar = b3Var.P;
                        if (ddVar != null) {
                            ddVar.N(true);
                        }
                        break;
                    } catch (Throwable unused2) {
                    }
                }
                if (zKF && (((j6) dhVar.B).B.K8() || ((g8) dhVar.C).K() == null || ((j6) dhVar.B).B())) {
                    if (s6Var2 == null) {
                        p99.d.Q("Required value was null.");
                        return null;
                    }
                    t0 t0Var = (t0) s6Var2.CF;
                    l13.b3 b3Var2 = (l13.b3) s6Var2.CG;
                    sz szVar = t0Var.B;
                    sv svVar = szVar instanceof sv ? (sv) szVar : null;
                    if ((svVar != null ? svVar.CF : null) == b3Var2) {
                        sf sfVar2 = (sf) s6Var2.CH;
                        try {
                            synchronized (sfVar2) {
                                boolean z11 = sfVar2.K6;
                                zH7 = sfVar2.H7();
                                if (!zH7 && !z11) {
                                    sfVar2.KB++;
                                }
                                break;
                            }
                            if (!Thread.holdsLock(sfVar2)) {
                                sfVar2.HF();
                            }
                            if (zH7) {
                                z10 = ((Boolean) ((pc) s6Var2.CJ).invoke()).booleanValue();
                            }
                        } catch (Throwable th4) {
                            if (!Thread.holdsLock(sfVar2)) {
                                sfVar2.HF();
                            }
                            throw th4;
                        }
                    }
                    if (z10) {
                        t0 t0Var2 = (t0) s6Var2.CF;
                        pc pcVar = (pc) s6Var2.CJ;
                        sf sfVar3 = t0Var2.C;
                        if (sfVar3 == null) {
                            p70.q.M("gate");
                            throw null;
                        }
                        sfVar3.HJ(new kn(t0Var2, pcVar, (byte) 14));
                    }
                    z8 = z10;
                }
                return Boolean.valueOf(z8);
            case 11:
                Throwable th5 = (Throwable) this.CG;
                d5 d5Var = (d5) this.CH;
                k51.kf kfVar = (k51.kf) this.CJ;
                j77.f5.C5(th5, "A native capture's lease could not be revoked", 0, null, null, 124);
                d5Var.invoke();
                kfVar.invoke();
                return p51.b2.B;
            case 12:
                l21.bk bkVar = (l21.bk) this.CG;
                Boolean bool = (Boolean) this.CH;
                Boolean bool2 = (Boolean) this.CJ;
                p80.t tVar = bkVar.KD;
                p51.k kVar4 = new p51.k("ms_since_stop", tVar != null ? d26.g.F(tVar) : null);
                p51.k kVar5 = new p51.k("mic_job_completed", bool);
                p51.k kVar6 = new p51.k("transcript_job_completed", bool2);
                Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
                allStackTraces.getClass();
                ArrayList arrayList3 = new ArrayList();
                for (Map.Entry<Thread, StackTraceElement[]> entry : allStackTraces.entrySet()) {
                    Thread key = entry.getKey();
                    StackTraceElement[] value = entry.getValue();
                    value.getClass();
                    int length = value.length;
                    int i39 = 0;
                    while (true) {
                        strC9 = null;
                        if (i39 < length) {
                            String className = value[i39].getClassName();
                            className.getClass();
                            if (p79.b5.C5(className, "android.media.", false)) {
                                strC9 = p52.b2.C9(p52.t.D0(value, 8), " < ", key.getName() + " (" + key.getState() + "): ", null, new xs((byte) 11), 28);
                            } else {
                                i39++;
                            }
                        }
                    }
                    if (strC9 != null) {
                        arrayList3.add(strC9);
                    }
                }
                Map mapBC = p52.bk.BC(kVar4, kVar5, kVar6, new p51.k("audio_threads", p52.b2.DJ(arrayList3, 6)));
                List listS = p52.v.S("dictation_recording_left_behind");
                l28.bf bfVar = l28.bc_.B;
                l28.bc_.G(new SilentException("Dictation recording outlived cancellation; left it behind"), null, 2, mapBC, listS, 2);
                return p51.b2.B;
            case 13:
                l33.p pVar = (l33.p) this.CG;
                l33.r rVar = (l33.r) this.CH;
                String str3 = (String) this.CJ;
                pVar.F();
                rVar.D.H(rVar, str3);
                return p51.b2.B;
            case 14:
                l33.p pVar2 = (l33.p) this.CG;
                l33.r rVar2 = (l33.r) this.CH;
                byte[] bArr = (byte[]) this.CJ;
                pVar2.F();
                rVar2.D.W(rVar2, bArr);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p69.j jVar = (p69.j) this.CG;
                p70.b7 b7Var = (p70.b7) this.CH;
                m1.b7 b7Var2 = (m1.b7) this.CJ;
                m3.bk bkVar2 = (m3.bk) b7Var.CF;
                d0.bt btVar = bkVar2.K1;
                if (btVar == null) {
                    long[] jArr = d0.c2.B;
                    btVar = new d0.bt();
                    bkVar2.K1 = btVar;
                }
                Object objJ = btVar.J(b7Var2);
                if (objJ == null) {
                    objJ = new m3.bg(bkVar2, b7Var2);
                    btVar.Q(b7Var2, objJ);
                }
                m3.bg bgVar = (m3.bg) objJ;
                bgVar.CG = false;
                jVar.invoke(bgVar, b7Var2);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                return m73.j.F((String) ((m73.j) this.CG).CH, (String) this.CH, this.CJ);
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                return m73.j.F((String) ((m73.j) this.CG).CH, "Finished span ({}): {}", (n22.k) this.CH, (n22.h) this.CJ);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                return new p05.r(((p05.q) this.CG).G, (p69.j) this.CH, this.CJ);
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                h9.dq dqVar = (h9.dq) this.CG;
                o6.d dVar = (o6.d) this.CH;
                m4.dp dpVar = (m4.dp) this.CJ;
                p52.b9 b9Var2 = p52.b9.CF;
                n4.bn bnVar = dqVar != null ? (n4.bn) dqVar.getValue() : null;
                ArrayList arrayList4 = new ArrayList(p52.b3.B5(b9Var2, 10));
                Iterator it = b9Var2.iterator();
                while (it.hasNext()) {
                    ((p26.c) it.next()).getClass();
                    arrayList4.add(null);
                }
                ?? arrayList5 = 0;
                if (bnVar != null) {
                    n4.w wVar3 = bnVar.C;
                    long jDS = dVar.DS(dpVar.G());
                    n4.l lVar = bnVar.B.B;
                    int i100 = wVar3.H;
                    if (i100 < 2) {
                        arrayList5 = b9Var2;
                    } else {
                        int i101 = i100 - 1;
                        int iD = wVar3.D(i101, false);
                        List listB = lVar.B(lVar.CG.length());
                        ArrayList arrayList6 = new ArrayList();
                        for (Object obj2 : listB) {
                            n4.j jVar2 = (n4.j) obj2;
                            int i102 = jVar2.C;
                            if (i102 < jVar2.D && i102 < iD) {
                                arrayList6.add(obj2);
                            }
                        }
                        if (arrayList6.isEmpty()) {
                            arrayList5 = b9Var2;
                        } else {
                            p76.n nVarX = p76.v.X(0, i100);
                            ArrayList arrayList7 = new ArrayList(p52.b3.B5(nVarX, 10));
                            Iterator it2 = nVarX.iterator();
                            while (((p76.m) it2).CH) {
                                int iNextInt = ((p52.bh) it2).nextInt();
                                arrayList7.add(new k2.f(bnVar.K(iNextInt), wVar3.H(iNextInt), bnVar.L(iNextInt), wVar3.C(iNextInt)));
                            }
                            ArrayList arrayList8 = new ArrayList(p52.b3.B5(arrayList6, 10));
                            int size = arrayList6.size();
                            int i103 = 0;
                            while (i103 < size) {
                                Object obj3 = arrayList6.get(i103);
                                i103++;
                                n4.j jVar3 = (n4.j) obj3;
                                int i104 = jVar3.D;
                                int i105 = jVar3.C;
                                int iMin = Math.min(i104, iD);
                                int iF = wVar3.F(i105);
                                int iF2 = wVar3.F(iMin - 1);
                                p76.n nVar = new p76.n(iF, iF2, 1);
                                ArrayList arrayList9 = new ArrayList(p52.b3.B5(nVar, 10));
                                Iterator it3 = nVar.iterator();
                                while (((p76.m) it3).CH) {
                                    int iNextInt2 = ((p52.bh) it3).nextInt();
                                    k3.l lVarP = bnVar.P(Math.max(i105, bnVar.M(iNextInt2)), Math.min(iMin, wVar3.D(iNextInt2, false)));
                                    if (iMin >= wVar3.D(iNextInt2, false) && iNextInt2 < i101) {
                                        k3.l lVarB = k3.p.B();
                                        k3.l.F(lVarB, (k2.f) arrayList7.get(iNextInt2));
                                        lVarP.N(lVarP, lVarB, 1);
                                    }
                                    k2.f fVarK = lVarP.K();
                                    arrayList9.add(new p51.k(Float.valueOf(fVarK.B), Float.valueOf(fVarK.D)));
                                }
                                arrayList8.add(new p25.b2(o6.p.B3(o6.p.B0(bnVar.P(i105, iMin).K())), iF, iF2, arrayList9));
                            }
                            ArrayList arrayListCZ = p52.b2.CZ(p52.b2.BX(bnVar.H), arrayList4);
                            p25.b0 b0Var = p25.b0.CG;
                            p25.b0 b0Var2 = p25.b0.CJ;
                            p25.b0 b0Var3 = p25.b0.CF;
                            ArrayList arrayList10 = new ArrayList();
                            int size2 = arrayList8.size();
                            int i106 = 0;
                            while (i106 < size2) {
                                Object obj4 = arrayList8.get(i106);
                                i106++;
                                p25.b2 b2Var = (p25.b2) obj4;
                                k2.f fVarD = p25.bj.D(b2Var, jDS);
                                p51.k kVar7 = fVarD != null ? new p51.k(b2Var, fVarD) : null;
                                if (kVar7 != null) {
                                    arrayList10.add(kVar7);
                                }
                            }
                            arrayList5 = b9Var2;
                            if (!arrayList10.isEmpty()) {
                                arrayList5 = new ArrayList();
                                int size3 = arrayList7.size();
                                int i107 = 0;
                                int i108 = 0;
                                while (true) {
                                    int i109 = i108;
                                    if (i109 < size3) {
                                        Object obj5 = arrayList7.get(i109);
                                        i108 = i109 + 1;
                                        int i110 = i107 + 1;
                                        if (i107 < 0) {
                                            p52.v.B3();
                                            throw null;
                                        }
                                        k2.f fVar = (k2.f) obj5;
                                        ArrayList arrayList11 = new ArrayList();
                                        int size4 = arrayList10.size();
                                        int i111 = 0;
                                        while (i111 < size4) {
                                            Object obj6 = arrayList10.get(i111);
                                            i111++;
                                            p51.k kVar8 = (p51.k) obj6;
                                            p25.b2 b2Var2 = (p25.b2) kVar8.CF;
                                            k2.f fVar2 = (k2.f) kVar8.CG;
                                            int i112 = b2Var2.C;
                                            if (i107 > b2Var2.D || i112 > i107) {
                                                if (fVar2.C < fVar.F && fVar2.F >= fVar.C) {
                                                    arrayList11.add(obj6);
                                                }
                                            }
                                        }
                                        if (!arrayList11.isEmpty()) {
                                            float f = fVar.D;
                                            float f22 = fVar.C;
                                            float f59 = fVar.F;
                                            float f83 = fVar.B;
                                            if (f - f83 > 0.0f) {
                                                ArrayList arrayList12 = new ArrayList();
                                                int size5 = arrayList8.size();
                                                int i113 = 0;
                                                while (i113 < size5) {
                                                    Object obj7 = arrayList8.get(i113);
                                                    i113++;
                                                    p25.b2 b2Var3 = (p25.b2) obj7;
                                                    int i114 = b2Var3.C;
                                                    if (i107 <= b2Var3.D && i114 <= i107) {
                                                        arrayList12.add(obj7);
                                                    }
                                                }
                                                ArrayList arrayList13 = new ArrayList(p52.b3.B5(arrayList12, 10));
                                                int size6 = arrayList12.size();
                                                int i115 = 0;
                                                while (i115 < size6) {
                                                    Object obj8 = arrayList12.get(i115);
                                                    i115++;
                                                    p25.b2 b2Var4 = (p25.b2) obj8;
                                                    k2.f fVarD2 = p25.bj.D(b2Var4, jDS);
                                                    int i116 = b2Var4.C;
                                                    ArrayList arrayList14 = b2Var4.F;
                                                    k2.f fVar3 = b2Var4.B;
                                                    float f100 = fVar3.D;
                                                    if (fVarD2 == null) {
                                                        int i117 = i107 - i116;
                                                        qVar = new p51.q(((p51.k) arrayList14.get(i117)).CF, ((p51.k) arrayList14.get(i117)).CG, b0Var);
                                                    } else {
                                                        float fIntBitsToFloat = Float.intBitsToFloat((int) (jDS >> 32));
                                                        float f101 = fVar3.B;
                                                        float fMax = Math.max(0.0f, (fIntBitsToFloat - (f100 - f101)) / 2.0f);
                                                        qVar = new p51.q(Float.valueOf(f101 - fMax), Float.valueOf(fMax + f100), p25.b0.CH);
                                                    }
                                                    arrayList13.add(qVar);
                                                }
                                                ArrayList arrayList15 = new ArrayList();
                                                int size7 = arrayListCZ.size();
                                                int i118 = 0;
                                                while (i118 < size7) {
                                                    Object obj9 = arrayListCZ.get(i118);
                                                    i118++;
                                                    k2.f fVar4 = (k2.f) obj9;
                                                    if (fVar4.C < f59 && fVar4.F > f22) {
                                                        arrayList15.add(obj9);
                                                    }
                                                }
                                                ArrayList arrayList16 = new ArrayList(p52.b3.B5(arrayList15, 10));
                                                int size8 = arrayList15.size();
                                                int i119 = 0;
                                                while (i119 < size8) {
                                                    Object obj10 = arrayList15.get(i119);
                                                    i119++;
                                                    k2.f fVar5 = (k2.f) obj10;
                                                    arrayList16.add(new p51.q(Float.valueOf(fVar5.B), Float.valueOf(fVar5.D), b0Var));
                                                }
                                                List listDD = p52.b2.DD(p52.b2.CZ(arrayList13, arrayList16), new p25.bh());
                                                int size9 = arrayList11.size();
                                                int i120 = 0;
                                                while (true) {
                                                    int i121 = i120;
                                                    if (i121 < size9) {
                                                        i120++;
                                                        k2.f fVar6 = (k2.f) ((p51.k) arrayList11.get(i121)).CG;
                                                        float f102 = fVar6.C;
                                                        p51.k kVar9 = f102 > f22 ? new p51.k(Float.valueOf(f102), b0Var3) : new p51.k(Float.valueOf(f22), b0Var2);
                                                        float fFloatValue = ((Number) kVar9.CF).floatValue();
                                                        p25.b0 b0Var4 = (p25.b0) kVar9.CG;
                                                        float f103 = fVar6.F;
                                                        p51.k kVar10 = f103 < f59 ? new p51.k(Float.valueOf(f103), b0Var3) : new p51.k(Float.valueOf(f59), b0Var2);
                                                        float fFloatValue2 = ((Number) kVar10.CF).floatValue();
                                                        p25.b0 b0Var5 = (p25.b0) kVar10.CG;
                                                        float f104 = fVar6.B;
                                                        p51.k kVar11 = f104 > f83 ? new p51.k(Float.valueOf(f104), b0Var3) : new p51.k(Float.valueOf(f83), b0Var2);
                                                        float fFloatValue3 = ((Number) kVar11.CF).floatValue();
                                                        p25.b0 b0Var6 = (p25.b0) kVar11.CG;
                                                        float f105 = fVar6.D;
                                                        float f106 = fVar.D;
                                                        p51.k kVar12 = f105 < f106 ? new p51.k(Float.valueOf(f105), b0Var3) : new p51.k(Float.valueOf(f106), b0Var2);
                                                        float fFloatValue4 = ((Number) kVar12.CF).floatValue();
                                                        p25.b0 b0Var7 = (p25.b0) kVar12.CG;
                                                        if (fFloatValue < fFloatValue2 && fFloatValue3 < fFloatValue4) {
                                                            p51.k kVar13 = new p51.k(Float.valueOf(fFloatValue3), b0Var6);
                                                            Iterator it4 = listDD.iterator();
                                                            while (true) {
                                                                Object obj11 = kVar13.CG;
                                                                Object obj12 = kVar13.CF;
                                                                if (it4.hasNext()) {
                                                                    p51.q qVar2 = (p51.q) it4.next();
                                                                    float fFloatValue5 = ((Number) qVar2.CF).floatValue();
                                                                    float fFloatValue6 = ((Number) qVar2.CG).floatValue();
                                                                    p25.b0 b0Var8 = (p25.b0) qVar2.CH;
                                                                    Number number = (Number) obj12;
                                                                    if (fFloatValue6 >= number.floatValue() && fFloatValue5 < fFloatValue4) {
                                                                        if (fFloatValue5 > number.floatValue()) {
                                                                            arrayList5.add(new p25.b1(new k2.f(number.floatValue(), fFloatValue, fFloatValue5, fFloatValue2), (p25.b0) obj11, b0Var4, b0Var, b0Var5));
                                                                        }
                                                                        if (fFloatValue6 >= number.floatValue()) {
                                                                            kVar13 = new p51.k(Float.valueOf(fFloatValue6), b0Var8);
                                                                        }
                                                                    }
                                                                } else {
                                                                    Number number2 = (Number) obj12;
                                                                    if (number2.floatValue() < fFloatValue4) {
                                                                        arrayList5.add(new p25.b1(new k2.f(number2.floatValue(), fFloatValue, fFloatValue4, fFloatValue2), (p25.b0) obj11, b0Var4, b0Var7, b0Var5));
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        i107 = i110;
                                    }
                                }
                            }
                        }
                    }
                }
                return arrayList5 != 0 ? arrayList5 : b9Var2;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                m3.cf cfVar = (m3.cf) this.CG;
                p25.d3 d3Var = (p25.d3) this.CH;
                p25.d9 d9Var = (p25.d9) this.CJ;
                if (cfVar.B != d3Var) {
                    d9Var.B.G.invoke();
                }
                cfVar.B = d3Var;
                return p51.b2.B;
            default:
                return "Attempting to assign conflicting values '" + this.CG + "' and '" + this.CH + "' to field '" + ((q07.b) this.CJ).getName() + '\'';
        }
    }

    public /* synthetic */ dc(Object obj, Object obj2, Object obj3, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
        this.CJ = obj3;
    }
}
