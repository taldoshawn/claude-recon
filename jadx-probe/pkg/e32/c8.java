package e32;

import android.content.res.Configuration;
import android.os.DeadObjectException;
import android.webkit.MimeTypeMap;
import android.widget.photopicker.EmbeddedPhotoPickerSession;
import c70.sr;
import com.anthropic.claude.core.files.AccountFilesWiped;
import d98.bb8;
import d98.cf7;
import d98.cg8;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes4.dex */
public final class c8 extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c8(Object obj, Object obj2, byte b) {
        super(2, null);
        this.CH = b;
        this.CJ = obj;
        this.CK = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:175:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:273:0x05bf  */
    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        boolean z;
        Object obj2;
        Set set;
        q41.bf bfVar;
        boolean z8;
        boolean zBooleanValue;
        Boolean boolValueOf;
        List listD;
        d08.bg bgVar;
        k1.b2 b2Var;
        byte b = 1;
        switch (this.CH) {
            case 0:
                p51.j.F(obj);
                try {
                    ((c9) this.CJ).F.B4((q41.bf) this.CK, false);
                    break;
                } catch (IOException unused) {
                }
                return p51.b2.B;
            case 1:
                p51.j.F(obj);
                c9.B(((k0) this.CJ).RN(), p52.b9.CF, p52.v.S((c84.g6) this.CK), p52.bc_.CF, false, null, 24);
                return p51.b2.B;
            case 2:
                p51.j.F(obj);
                m3 m3Var = ((mb) this.CJ).B;
                String str = (String) this.CK;
                synchronized (m3Var.C) {
                    try {
                        m3Var.P.add(new k32.bp(str));
                        Set setKeySet = m3Var.M.keySet();
                        setKeySet.getClass();
                        Iterator it = setKeySet.iterator();
                        while (it.hasNext()) {
                            if (p70.q.H(((lz) it.next()).B, str)) {
                                it.remove();
                            }
                        }
                        Set setKeySet2 = m3Var.N.keySet();
                        setKeySet2.getClass();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : setKeySet2) {
                            if (p70.q.H(((lz) obj3).B, str)) {
                                arrayList.add(obj3);
                            }
                        }
                        int size = arrayList.size();
                        int i = 0;
                        while (i < size) {
                            Object obj4 = arrayList.get(i);
                            i++;
                            m1 m1Var = (m1) m3Var.N.remove((lz) obj4);
                            if (m1Var != null) {
                                m1Var.F();
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return p51.b2.B;
            case 3:
                p51.j.F(obj);
                e37.bb bbVar = (e37.bb) this.CJ;
                e37.bt btVar = (e37.bt) this.CK;
                e37.br brVar = (e37.br) btVar;
                if (!bbVar.H.B9(bbVar.B7(brVar))) {
                    z = bbVar.CG(brVar) != null;
                }
                boolean zB1 = bbVar.B1(brVar);
                Boolean boolValueOf2 = Boolean.valueOf(zB1);
                if (z) {
                    bbVar.J(btVar, zB1);
                }
                return boolValueOf2;
            case 4:
                p51.j.F(obj);
                return Boolean.valueOf(((e37.bb) this.CJ).Q((q41.bf) this.CK));
            case 5:
                p51.j.F(obj);
                return Boolean.valueOf(((e37.bb) this.CJ).B1((e37.br) this.CK));
            case 6:
                p51.j.F(obj);
                return Boolean.valueOf(!((e37.bb) this.CJ).H((String) this.CK).isEmpty());
            case 7:
                p51.j.F(obj);
                String str2 = (String) this.CJ;
                long j = ((e39.r) this.CK).K0;
                Set set2 = e38.j.B;
                int i24 = 0;
                for (int i39 = 0; i39 < str2.length(); i39++) {
                    if (str2.charAt(i39) == 65533) {
                        i24++;
                    }
                }
                int i100 = i24 * 2;
                int i101 = 0;
                for (int i102 = 0; i102 < str2.length(); i102++) {
                    if (str2.charAt(i102) >= 128) {
                        i101++;
                    }
                }
                boolean z10 = false;
                if (i100 > i101 && m90.l2.B8(str2) != j) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 8:
                p51.j.F(obj);
                o88.f fVar = e38.fp.B;
                e38.fn fnVar = (e38.fn) this.CJ;
                String str3 = fnVar.B;
                AtomicReference atomicReference = e38.fp.C;
                do {
                    obj2 = atomicReference.get();
                    set = (Set) obj2;
                } while (!b05.dg.W(atomicReference, obj2, p52.bs.B9(set, str3)));
                if (set.contains(str3)) {
                    return null;
                }
                try {
                    bfVar = (q41.bf) g25.j.L.BG(new e36.b9(this.CK, (Object) fnVar.C, (Object) fnVar, (byte) 4));
                    break;
                } catch (CancellationException e) {
                    o88.f fVar2 = e38.fp.B;
                    e38.fp.C(fnVar.B);
                    throw e;
                } catch (Exception e14) {
                    if (!(e14 instanceof AccountFilesWiped)) {
                        g59.b1 b1Var = g59.b1.B;
                        g59.b1.L(e14, "WorkManagerUploader: lost upload not claimed", g59.z.CG, 8);
                    }
                    bfVar = null;
                }
                if (bfVar == null) {
                    o88.f fVar3 = e38.fp.B;
                    e38.fp.C(fnVar.B);
                }
                if (bfVar != null) {
                    return new e38.fn(fnVar.B, bfVar, f04.dp.CL(bfVar), fnVar.F, fnVar.G, fnVar.H, fnVar.J, fnVar.K, fnVar.L, fnVar.M, fnVar.N, fnVar.P, fnVar.Q, fnVar.R);
                }
                return null;
            case 9:
                p51.j.F(obj);
                e38.f2 f2Var = (e38.f2) this.CJ;
                f2Var.B.D(new gf(f2Var, (Collection) this.CK, (byte) 21));
                return p51.b2.B;
            case 10:
                p51.j.F(obj);
                try {
                    InputStream inputStreamC = ((e38.b) ((e38.fk) this.CJ).B).C(f07.bv.C7(((e38.d7) this.CK).B43()), null);
                    q41.b5 b5VarB8 = inputStreamC != null ? m90.kb.B8(inputStreamC) : null;
                    if (b5VarB8 == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    b5VarB8.close();
                    z8 = true;
                    return Boolean.valueOf(z8);
                } catch (CancellationException e97) {
                    throw e97;
                } catch (Exception unused2) {
                    z8 = false;
                }
                break;
            case 11:
                p51.j.F(obj);
                Iterable iterable = (Iterable) ((p70.b7) this.CJ).CF;
                e38.fk fkVar = (e38.fk) this.CK;
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    fkVar.C((q41.bf) it2.next());
                }
                return p51.b2.B;
            case 12:
                p51.j.F(obj);
                e39.p pVar = (e39.p) this.CJ;
                Configuration configuration = (Configuration) this.CK;
                try {
                    EmbeddedPhotoPickerSession embeddedPhotoPickerSessionF = pVar.F();
                    if (embeddedPhotoPickerSessionF != null) {
                        embeddedPhotoPickerSessionF.notifyConfigurationChanged(configuration);
                    }
                    break;
                } catch (RuntimeException e100) {
                    if (!(e100.getCause() instanceof DeadObjectException)) {
                        throw e100;
                    }
                }
                return p51.b2.B;
            case 13:
                p51.j.F(obj);
                e39.bk bkVar = (e39.bk) this.CJ;
                e19.cs csVar = bkVar.C;
                Object objInvoke = bkVar.B.invoke();
                ((p70.b7) this.CK).CF = (File) objInvoke;
                return csVar.invoke(objInvoke);
            case 14:
                p51.j.F(obj);
                e39.b bVar = ((com.anthropic.claude.chat.input.images.f) this.CJ).B;
                String str4 = ((e38.d7) this.CK).B;
                String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(bVar.B.getContentResolver().getType(f07.bv.C7(str4)));
                String lowerCase = null;
                if (extensionFromMimeType != null) {
                    lowerCase = extensionFromMimeType.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                }
                boolean z11 = false;
                if (p70.q.H(lowerCase, "png") || p70.q.H(lowerCase, "webp")) {
                    try {
                        InputStream inputStreamC2 = bVar.C.C(f07.bv.C7(str4), null);
                        if (inputStreamC2 == null) {
                            throw new IllegalStateException("Local File URI returned null input stream");
                        }
                        q41.bj bjVar = new q41.bj(m90.kb.B8(inputStreamC2));
                        try {
                            bjVar.CR(16L);
                            byte[] bArrCW = bjVar.CW(Math.min(bjVar.CG.CG, 16L));
                            bjVar.close();
                            if (g25.bb.C(bArrCW)) {
                                z11 = true;
                            } else if (g25.bb.G(bArrCW)) {
                                q41.p pVar2 = e39.z.B;
                                try {
                                    q41.l lVar = new q41.l();
                                    lVar.write(bArrCW, 0, bArrCW.length);
                                    q41.bj bjVar2 = new q41.bj(lVar);
                                    try {
                                        boolValueOf = Boolean.valueOf(bjVar2.GM(8L, e39.z.B));
                                        try {
                                            bjVar2.close();
                                            th = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        boolValueOf = null;
                                        try {
                                            bjVar2.close();
                                        } catch (Throwable th4) {
                                            l58.b.C(th, th4);
                                        }
                                        break;
                                    }
                                    if (th != null) {
                                        throw th;
                                    }
                                    zBooleanValue = boolValueOf.booleanValue();
                                    if (zBooleanValue) {
                                        z11 = true;
                                    }
                                } catch (Exception e101) {
                                    g59.b1 b1Var2 = g59.b1.B;
                                    g59.b1.L(e101, "Failed to read WebP header data", g59.z.CG, 8);
                                    zBooleanValue = false;
                                }
                            }
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                p65.b.B(bjVar, th5);
                                throw th6;
                            }
                        }
                    } catch (Exception unused3) {
                    }
                }
                return Boolean.valueOf(z11);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                p51.j.F(obj);
                List list = (List) d98.fq.D((String) this.CK, ((e48.bh) this.CJ).B.B);
                if (list != null) {
                    Iterator itS = c68.p.S(list);
                    do {
                        ListIterator listIterator = ((p52.bm) itS).CG;
                        if (listIterator.hasPrevious()) {
                            e48.c1 c1Var = ((e48.c0) listIterator.previous()).B;
                            if (c1Var.BV.F > 0) {
                                d98.hp hpVar = c1Var.C3;
                                Set set3 = hpVar != null ? (Set) hpVar.invoke() : null;
                                if (set3 == null) {
                                    set3 = p52.bc_.CF;
                                }
                                listD = c1Var.D(set3);
                                if (listD == null) {
                                    listD = p52.b9.CF;
                                }
                            } else {
                                listD = null;
                            }
                        }
                    } while (listD == null);
                    return listD;
                }
                return null;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                p51.j.F(obj);
                e48.c1 c1Var2 = (e48.c1) this.CJ;
                String str5 = (String) this.CK;
                j4.b1 b1Var3 = c1Var2.W;
                for (Map.Entry entry : b1Var3.C().D.entrySet()) {
                    String str6 = ((k32.fm) entry.getKey()).B;
                    cg8 cg8Var = (cg8) entry.getValue();
                    String str7 = cg8Var.K4;
                    if (str7 != null ? str7.equals(str5) : false) {
                        i02.gg ggVar = cg8Var.JX;
                        if ((ggVar != null ? ggVar.B : null) != null) {
                            b1Var3.put(new k32.fm(str6), c1Var2.BR(cg8Var, str6));
                        }
                    }
                }
                d08.c6 c6VarJ = c1Var2.D.J(str5);
                if (c6VarJ != null ? p70.q.H(c6VarJ.G, Boolean.TRUE) : false) {
                    for (Map.Entry entry2 : b1Var3.C().D.entrySet()) {
                        String str8 = ((k32.fm) entry2.getKey()).B;
                        cg8 cg8Var2 = (cg8) entry2.getValue();
                        String str9 = cg8Var2.K4;
                        if ((str9 != null ? str9.equals(str5) : false) && p70.q.H(cg8Var2.K0, e71.bc_.CH) && !p70.q.H(cg8Var2.K1, cf7.CH) && (bgVar = (d08.bg) c1Var2.Z.get(new k32.fm(str8))) != null) {
                            if (!c1Var2.B0(bgVar)) {
                                bgVar = null;
                            }
                            if (bgVar != null) {
                                c1Var2.BD(bgVar, new fd(1, c1Var2.B9, null, "", "fc655073c13c", 0, (byte) 11));
                            }
                        }
                    }
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                p51.j.F(obj);
                e48.c1 c1Var3 = (e48.c1) this.CJ;
                LinkedHashMap linkedHashMap = c1Var3.C0;
                e48.q qVar = (e48.q) this.CK;
                Object obj5 = linkedHashMap.get(qVar);
                if (obj5 != null) {
                    return obj5;
                }
                p90.cx cxVarBF = p90.b9.BF(c1Var3.K, c1Var3.J.C(), 0, new bb8((Object) c1Var3, (byte) 18), 2);
                linkedHashMap.put(qVar, cxVarBF);
                return cxVarBF;
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                p51.j.F(obj);
                String str10 = (String) this.CJ;
                if (str10.length() > 0) {
                    k67.fx.C(((e51.g) this.CK).CJ.C, str10);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                p51.j.F(obj);
                if (((e63.b5) this.CJ) != e63.b5.CF) {
                    ((k51.gp) this.CK).D(k51.c1.CF);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                e67.w wVar = (e67.w) this.CK;
                p51.j.F(obj);
                String str11 = ((c91.cm) this.CJ).B;
                if (!b06.l.L(str11)) {
                    return null;
                }
                try {
                    return (c91.d) c92.bb.B(wVar.C, g51.p.B(c91.d.class), str11, "ArtifactToolInput.nesting", true);
                } catch (Exception e102) {
                    if (e102 instanceof SerializationException) {
                        return null;
                    }
                    e67.w.C("artifact_input", "Failed to parse artifact tool input", e102);
                    return null;
                }
            case 21:
                p51.j.F(obj);
                i99.bt btVarC = ((j01.c8) this.CJ).L.C();
                if (btVarC != null && btVarC.C8()) {
                    ((k1.p) this.CK).C(false);
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                p51.j.F(obj);
                if (((Long) this.CJ) != null) {
                    ((i97.c9) this.CK).M.C();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                d98.kv kvVar = (d98.kv) this.CK;
                p51.j.F(obj);
                e89.bn bnVar = (e89.bn) this.CJ;
                if (!bnVar.CL) {
                    bnVar.CL = true;
                    if (!kvVar.D()) {
                        kvVar.P.invoke();
                    }
                }
                return p51.b2.B;
            case 24:
                p51.j.F(obj);
                ((e92.lq) this.CJ).B.B((String) this.CK);
                return p51.b2.B;
            case 25:
                p51.j.F(obj);
                e98.b6 b6Var = (e98.b6) this.CJ;
                e92.gv gvVar = b6Var.B.RL;
                sr srVar = (sr) ((e98.bw) this.CK).KD.getValue();
                boolean z12 = b6Var.F;
                gvVar.C();
                gvVar.B.D(gvVar.D, srVar, z12 ? 3 : 2);
                return p51.b2.B;
            case 26:
                p51.j.F(obj);
                e99.bq bqVar = (e99.bq) this.CJ;
                if (bqVar.D && !bqVar.F && (b2Var = (k1.b2) d98.fq.G(bqVar.J, (String) this.CK)) != null) {
                    k1.b2 b2Var2 = k1.b2.C;
                    b2Var.B(7);
                }
                return p51.b2.B;
            case 27:
                p51.j.F(obj);
                ((f04.f5) this.CJ).K.invoke(((f04.f) this.CK).B0.B);
                return p51.b2.B;
            case 28:
                p51.j.F(obj);
                ((p69.g) this.CJ).invoke(((Boolean) ((p69.b) ((h9.c6) this.CK).getValue()).invoke()).booleanValue() ? d89.cl.CH : d89.cl.CJ);
                return p51.b2.B;
            default:
                p51.j.F(obj);
                h9.c6 c6Var = (h9.c6) this.CK;
                if (!((Boolean) c6Var.getValue()).booleanValue()) {
                    f09.s sVar = ((f09.cj) this.CJ).B;
                    if (!sVar.PF()) {
                        sVar.PQ();
                    } else if (!sVar.PK() && !sVar.KR.K()) {
                        p90.b9.BF(sVar.CF, null, 0, new f09.l(sVar, b), 3);
                    }
                }
                c6Var.setValue(Boolean.TRUE);
                return p51.b2.B;
        }
    }
}
