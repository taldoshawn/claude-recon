package j10;

import android.os.Bundle;
import com.anthropic.claude.settings.SettingsAppScreen;
import d72.rl;
import f33.c49;
import i97.wb;
import j18.cc3;
import j18.cg9;
import j18.d50;
import j18.d59;
import j18.df4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ Object CG;
    public final /* synthetic */ Object CH;

    public /* synthetic */ d(List list, j15.f fVar, j15.g gVar) {
        this.CF = (byte) 8;
        this.CG = list;
        this.CH = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0516  */
    /* JADX WARN: Code duplicated, block: B:50:0x0189  */
    @Override // p69.g
    public final Object invoke(Object obj) {
        boolean z;
        g6 g6Var;
        boolean z8;
        j77.h hVarF;
        byte b = 10;
        switch (this.CF) {
            case 0:
                ((p92.k) this.CG).D((Throwable) ((p70.b7) this.CH).CF, false);
                return p51.b2.B;
            case 1:
                p69.b bVar = (p69.b) this.CH;
                p92.k kVar = (p92.k) this.CG;
                bVar.invoke();
                kVar.G(md.CH);
                return p51.b2.B;
            case 2:
                cc3 cc3Var = (cc3) obj;
                return ((Boolean) ((h50.bj) this.CG).invoke(cc3Var)).booleanValue() ? cc3Var : (cg9) this.CH;
            case 3:
                p69.g gVar = (p69.g) this.CG;
                j03.n nVar = (j03.n) this.CH;
                if (((Boolean) gVar.invoke((d27.d) obj)).booleanValue()) {
                    Long l = (Long) nVar.invoke();
                    z = (l != null ? l.longValue() : 1L) > 0;
                }
                return Boolean.valueOf(z);
            case 4:
                AtomicReference atomicReference = (AtomicReference) this.CG;
                l6 l6Var = (l6) this.CH;
                g3 g3Var = (g3) obj;
                atomicReference.set(g3Var);
                if (l6Var.C5 && (g6Var = l6Var.Q) != null) {
                    g6Var.D(g3Var);
                }
                return p51.b2.B;
            case 5:
                return ((mk) this.CG).G(((i22.bl) obj).F2(), (fq) this.CH);
            case 6:
                return nf.D((g16.b2) this.CG, (j9) obj, (g73.b) this.CH);
            case 7:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.CG;
                n0 n0Var = (n0) this.CH;
                atomicBoolean.set((n0Var != null ? n0Var.G : null) != null);
                return p51.b2.B;
            case 8:
                List<d59> list = (List) this.CG;
                j15.g gVar2 = (j15.g) this.CH;
                List list2 = (List) obj;
                ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                for (d59 d59Var : list) {
                    arrayList.add(new j15.h(d59Var.C, d59Var.K.K(), d59Var.B48(), df4.B(d59Var)));
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (gVar2.B42(((j15.h) obj2).F)) {
                        arrayList2.add(obj2);
                    }
                }
                HashSet hashSet = new HashSet();
                int size2 = arrayList2.size();
                int i24 = 0;
                while (i24 < size2) {
                    Object obj3 = arrayList2.get(i24);
                    i24++;
                    hashSet.add(new k32.f5(((j15.h) obj3).B));
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj4 : list2) {
                    j15.h hVar = (j15.h) obj4;
                    if (!gVar2.B42(hVar.F) && !hashSet.contains(new k32.f5(hVar.B))) {
                        arrayList3.add(obj4);
                    }
                }
                return p52.b2.CZ(arrayList3, arrayList2);
            case 9:
                com.anthropic.claude.sessions.store.f fVar = (com.anthropic.claude.sessions.store.f) this.CG;
                d27.d dVar = (d27.d) this.CH;
                int iOrdinal = ((j11.v) obj).ordinal();
                if (iOrdinal != 0 && iOrdinal != 1) {
                    fVar.D.MH(dVar);
                }
                return p51.b2.B;
            case 10:
                com.anthropic.claude.sessions.store.f fVar2 = (com.anthropic.claude.sessions.store.f) this.CG;
                j18.mc mcVar = (j18.mc) this.CH;
                if (((j11.v) obj).ordinal() != 0) {
                    fVar2.B2(mcVar);
                }
                return p51.b2.B;
            case 11:
                j16.bz bzVar = (j16.bz) this.CG;
                if (bzVar.J == ((p90.bf) this.CH)) {
                    bzVar.J = null;
                }
                return p51.b2.B;
            case 12:
                String str = (String) this.CG;
                d27.f fVar3 = (d27.f) this.CH;
                List<d50> list3 = (List) obj;
                ArrayList arrayList4 = new ArrayList(p52.b3.B5(list3, 10));
                for (d50 d50Var : list3) {
                    if (p70.q.H(d50Var.B, str)) {
                        d50Var = new d50(d50Var.B, ((d50) fVar3.CG).C, d50Var.D, d50Var.F, d50Var.G);
                    }
                    arrayList4.add(d50Var);
                }
                return arrayList4;
            case 13:
                l05.c cVar = (l05.c) this.CG;
                SettingsAppScreen settingsAppScreen = (SettingsAppScreen) this.CH;
                l05.n nVar2 = (l05.n) obj;
                List list4 = nVar2.JZ;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj5 : list4) {
                    if (!p70.q.H((SettingsAppScreen) obj5, settingsAppScreen)) {
                        arrayList5.add(obj5);
                    }
                }
                return l05.n.B38(nVar2, null, arrayList5, null, cVar, 5);
            case 14:
                j20.br brVar = (j20.br) this.CG;
                ArrayList arrayList6 = (ArrayList) this.CH;
                l05.n nVar3 = (l05.n) obj;
                boolean z10 = brVar.JZ;
                Object objC3 = p52.b2.C3(arrayList6);
                if (!brVar.K1) {
                    objC3 = null;
                }
                SettingsAppScreen.SettingsScreen settingsScreen = new SettingsAppScreen.SettingsScreen(z10, (SettingsAppScreen) objC3);
                if (brVar.K2) {
                    settingsScreen = null;
                }
                return l05.n.B38(nVar3, p52.v.V(settingsScreen), arrayList6, null, null, 12);
            case androidx.health.platform.client.proto.j.SERIES_VALUES_FIELD_NUMBER /* 15 */:
                d59.t tVar = d59.t.CH;
                j20.c7 c7Var = (j20.c7) this.CG;
                d59.j jVar = (d59.j) this.CH;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                d59.z zVar = c7Var.CP;
                g21.k kVar2 = jVar.B;
                d59.b1.C.getClass();
                boolean z11 = true;
                if (!g21.p.C(kVar2, d59.b1.J()) && !zBooleanValue) {
                    z11 = false;
                }
                d59.p pVar = ((d59.h) zVar).B;
                return ((z11 || pVar.D()) && !pVar.B()) ? pVar.F() : tVar;
            case androidx.health.platform.client.proto.j.MIN_FIELD_NUMBER /* 16 */:
                g16.b2 b2Var = (g16.b2) this.CG;
                j20.c cVar2 = (j20.c) this.CH;
                return new j20.c7((c68.b1) b2Var.G(c68.b1.class, null), (g56.b9) b2Var.G(g56.b9.class, null), cVar2 == null ? j20.bt.B(b2Var) : new i02.dl(i93.b3.J(b2Var), cVar2), cVar2 == null ? new c49((h32.h) b2Var.G(h32.h.class, null), (g66.b2) b2Var.G(g66.b2.class, null), (k12.v) b2Var.G(k12.v.class, null), (g66.bg) b2Var.G(g66.bg.class, null), (i68.l) b2Var.G(i68.l.class, null), (i68.k) b2Var.G(i68.k.class, null), (j20.ch) b2Var.G(j20.ch.class, null), (j53.d) b2Var.G(j53.d.class, null)) : null, (g07.b) b2Var.G(g07.b.class, null), (g14.b) b2Var.G(g14.b.class, null), (j22.v) b2Var.G(j22.v.class, null), (d59.j) b2Var.G(d59.j.class, null), (d59.z) b2Var.G(d59.z.class, null), (k88.f3) b2Var.G(k88.f3.class, null), new c62.b((g21.k) b2Var.G(g21.k.class, null)), new f33.kr(0, b2Var, "3ed36ff861f4", 1, (byte) 11), (c72.f) b2Var.G(c72.f.class, null), (g12.j) b2Var.G(g12.j.class, null));
            case androidx.health.platform.client.proto.j.MAX_FIELD_NUMBER /* 17 */:
                i97.l4 l4Var = (i97.l4) this.CG;
                h9.c6 c6Var = (h9.c6) this.CH;
                l4Var.CB = new d37.g4(c6Var, (byte) 5);
                return new i63.g((Object) l4Var, (Object) c6Var, (byte) 6);
            case androidx.health.platform.client.proto.j.AVG_FIELD_NUMBER /* 18 */:
                i97.c cVar3 = (i97.c) this.CG;
                h9.c6 c6Var2 = (h9.c6) this.CH;
                c70.mb mbVar = (c70.mb) obj;
                if (cVar3 != null) {
                    cVar3.F.invoke(new i79.b1(cVar3, (c70.mc) c6Var2.getValue(), mbVar, b));
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.START_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 19 */:
                h9.c6 c6Var3 = (h9.c6) this.CG;
                wb wbVar = (wb) this.CH;
                p69.b bVar2 = (p69.b) obj;
                i97.pz pzVar = (i97.pz) c6Var3.getValue();
                if (pzVar != null && wbVar != null) {
                    wbVar.BG.remove(pzVar.B);
                }
                bVar2.invoke();
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.END_ZONE_OFFSET_SECONDS_FIELD_NUMBER /* 20 */:
                i97.nh nhVar = (i97.nh) this.CG;
                i49.n nVar4 = (i49.n) this.CH;
                i97.pz pzVar2 = (i97.pz) obj;
                if (nhVar != null) {
                    if (nVar4 != null) {
                        z8 = nVar4.D();
                    }
                    nhVar.B(pzVar2, z8, false);
                }
                return p51.b2.B;
            case 21:
                j25.f9 f9Var = (j25.f9) this.CG;
                k1.b6 b6Var = (k1.b6) obj;
                if (((Boolean) ((h9.c6) this.CH).getValue()).booleanValue()) {
                    f9Var.D = b6Var.B();
                }
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.SUB_TYPE_DATA_LISTS_FIELD_NUMBER /* 22 */:
                ((j25.bc_) this.CG).N((j25.cw) this.CH, (j25.cv) obj);
                return p51.b2.B;
            case androidx.health.platform.client.proto.j.RECORDING_METHOD_FIELD_NUMBER /* 23 */:
                ((j25.cl) this.CG).R((String) this.CH);
                return p51.b2.B;
            case 24:
                rl rlVar = (rl) this.CG;
                j28.b bVar3 = (j28.b) this.CH;
                if (((Boolean) obj).booleanValue()) {
                    rlVar.invoke();
                } else {
                    j78.cf.CK(bVar3.CK, R.string._0_resource_name_obfuscated_res_0x7f1412db, null, null, null, false, 30);
                }
                return p51.b2.B;
            case 25:
                boolean[] zArr = (boolean[]) this.CG;
                j29.w wVar = (j29.w) this.CH;
                m1.bh bhVar = (m1.bh) obj;
                k2.f fVarBV = m1.x.M(bhVar).BV(bhVar, true);
                boolean z12 = (fVarBV.F - fVarBV.C) * 2.0f > ((float) ((int) (bhVar.P() & 4294967295L)));
                if (zArr[0] && !z12 && (hVarF = wVar.K2.F()) != null) {
                    hVarF.B.P3();
                }
                zArr[0] = z12;
                return p51.b2.B;
            case 26:
                j29.w wVar2 = (j29.w) this.CG;
                k64.n nVar5 = (k64.n) this.CH;
                List list5 = (List) obj;
                d70.bc_ bc_Var = new d70.bc_(nVar5, (byte) 3);
                List listDJ = p52.b2.DJ(list5, 3 - wVar2.K6.size());
                ArrayList arrayList7 = new ArrayList(p52.b3.B5(listDJ, 10));
                Iterator it = listDJ.iterator();
                while (it.hasNext()) {
                    arrayList7.add(new g25.v((String) it.next()));
                }
                p90.b9.BF(wVar2.CF, null, 0, new d68.kk(arrayList7, wVar2, bc_Var), 3);
                if (arrayList7.size() != list5.size()) {
                    j78.cf.CK(nVar5, R.string._0_resource_name_obfuscated_res_0x7f141261, p52.v.S(3), null, null, false, 28);
                }
                return p51.b2.B;
            case 27:
                return new b84.h((Bundle) obj, (b84.f) this.CH).B2((q09.d) this.CG);
            case 28:
                j34.n nVar6 = (j34.n) this.CG;
                j34.b8 b8Var = (j34.b8) this.CH;
                String str2 = ((j34.g) obj).B;
                nVar6.getClass();
                Map mapSingletonMap = Collections.singletonMap(str2, null);
                mapSingletonMap.getClass();
                i93.b5.BJ(nVar6.CM, mapSingletonMap.keySet(), b8Var, new j24.cm(nVar6, new e81.gh(mapSingletonMap, nVar6), (byte) 28));
                return p51.b2.B;
            default:
                p69.j jVar2 = (p69.j) this.CG;
                j34.x.c cVar4 = (j34.x.c) this.CH;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                jVar2.invoke(cVar4, bool);
                return p51.b2.B;
        }
    }

    public /* synthetic */ d(p69.b bVar, p92.k kVar) {
        this.CF = (byte) 1;
        this.CH = bVar;
        this.CG = kVar;
    }

    public /* synthetic */ d(Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = obj;
        this.CH = obj2;
    }
}
