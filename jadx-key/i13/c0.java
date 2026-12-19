package i13;

import d98.ll;
import e92.hm;
import h91.f3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import m90.kb;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements i22.bf {
    public final /* synthetic */ byte B;
    public final Object C;
    public final Object D;

    public c0(OkHttpClient okHttpClient, p69.b bVar) {
        this.B = (byte) 4;
        this.D = bVar;
        q20.bn bnVarC = okHttpClient.C();
        bnVarC.L = false;
        bnVarC.M = false;
        bnVarC.D.add(0, i23.b7.B);
        this.C = new OkHttpClient(bnVarC);
    }

    @Override // i22.bf
    public final Object B(i22.bk bkVar, p69.g gVar, p58.f fVar) {
        byte b = this.B;
        Object obj = this.C;
        switch (b) {
            case 0:
                return ((i22.bf) obj).B(bkVar, new h4.bw(this, gVar, (byte) 18), fVar);
            case 1:
                return D(bkVar, gVar, new f3(this, fVar, (byte) 9));
            case 2:
                return C(bkVar, gVar, new c62.bj(this, fVar, (byte) 2));
            case 3:
                return ((c0) obj).B(bkVar, new h91.c5(bkVar, gVar, this, (byte) 12), fVar);
            default:
                p90.b9.X(fVar.getContext());
                q20.l lVarB = ((q20.k) obj).B(i23.m.C(bkVar, ((Boolean) ((p69.b) this.D).invoke()).booleanValue()));
                p80.j jVar = bkVar.G.C;
                if (jVar != null) {
                    lVarB.T().L(p80.j.P(jVar.CF), TimeUnit.MILLISECONDS);
                }
                i23.c cVar = (i23.c) fVar.getContext().F0(i23.c.CH);
                if (cVar != null) {
                    ((q24.q) lVarB).D(cVar.CG);
                }
                p90.s sVar = new p90.s(1, kb.Z(fVar));
                sVar.B0();
                sVar.B2(new c09.bh(sVar, lVarB, (byte) 24));
                lVarB.C4(new hm((Object) sVar, (Object) gVar, (byte) 26));
                return sVar.V();
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00cb A[LOOP:0: B:27:0x00c5->B:29:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:39:0x0117 A[RETURN] */
    public Object C(i22.bk bkVar, p69.g gVar, c62.bj bjVar) {
        q20.bf bfVarC0;
        List listC;
        p70.b2 b2Var;
        i21.v vVar;
        List list;
        i21.k kVar;
        ArrayList arrayList;
        Iterator it;
        Object objB;
        Object objB2 = bjVar.CN;
        p59.b bVar = p59.b.CF;
        p51.j.F(objB2);
        byte b = bjVar.CH;
        if (b == 0) {
            bfVarC0 = f89.t.C0(bkVar.C);
            i21.k kVar2 = (i21.k) this.D;
            short s = kVar2.KL;
            bjVar.CJ = bkVar;
            bjVar.CK = gVar;
            bjVar.CL = bfVarC0;
            bjVar.CH = (byte) 1;
            if (kVar2.BG(bfVarC0, s, new i21.g(kVar2, bjVar)) != bVar) {
            }
            return bVar;
        }
        if (b == 1) {
            bfVarC0 = (q20.bf) bjVar.CL;
            gVar = (p69.g) bjVar.CK;
            bkVar = (i22.bk) bjVar.CJ;
        } else {
            if (b == 2) {
                b2Var = (p70.b2) bjVar.CM;
                listC = (List) bjVar.CG;
                bfVarC0 = (q20.bf) bjVar.CL;
                gVar = (p69.g) bjVar.CK;
                bkVar = (i22.bk) bjVar.CJ;
                list = (List) objB2;
                if (b2Var.CF) {
                    i21.k kVar3 = (i21.k) this.D;
                    arrayList = new ArrayList(p52.b3.B5(listC, 10));
                    it = listC.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((q20.w) it.next()).C);
                    }
                    kVar3.C6(arrayList);
                }
                if (list != null) {
                    return p52.b2.D7(list);
                }
                kVar = (i21.k) this.D;
                bjVar.CJ = bkVar;
                bjVar.CK = gVar;
                bjVar.CL = null;
                bjVar.CG = null;
                bjVar.CM = null;
                bjVar.CH = (byte) 3;
                kVar.getClass();
                if (kVar.BC(bfVarC0, new h95.c3(kVar, bjVar, (byte) 4)) != bVar) {
                }
                return bVar;
            }
            if (b != 3) {
                return objB2;
            }
            gVar = (p69.g) bjVar.CK;
            bkVar = (i22.bk) bjVar.CJ;
        }
        i22.bf bfVar = (i22.bf) this.C;
        bjVar.CJ = null;
        bjVar.CK = null;
        bjVar.CL = null;
        bjVar.CG = null;
        bjVar.CM = null;
        bjVar.CH = (byte) 4;
        objB = bfVar.B(bkVar, gVar, bjVar);
        if (objB != bVar) {
            return bVar;
        }
        return objB;
        i21.b bVarC3 = ((i21.k) this.D).C3();
        listC = null;
        if (bVarC3 != null && (vVar = bVarC3.D) != null) {
            listC = vVar.C(((i21.k) this.D).CF.J(bfVarC0));
        }
        if (listC == null) {
            listC = p52.b9.CF;
        }
        b2Var = new p70.b2();
        i22.bf bfVar2 = (i22.bf) this.C;
        e54.cm cmVar = new e54.cm(bkVar, (i21.k) this.D, b2Var, gVar, (byte) 22);
        bjVar.CJ = bkVar;
        bjVar.CK = gVar;
        bjVar.CL = bfVarC0;
        bjVar.CG = listC;
        bjVar.CM = b2Var;
        bjVar.CH = (byte) 2;
        objB2 = bfVar2.B(bkVar, cmVar, bjVar);
        if (objB2 != bVar) {
            list = (List) objB2;
            if (b2Var.CF) {
                i21.k kVar4 = (i21.k) this.D;
                arrayList = new ArrayList(p52.b3.B5(listC, 10));
                it = listC.iterator();
                while (it.hasNext()) {
                    arrayList.add(((q20.w) it.next()).C);
                }
                kVar4.C6(arrayList);
            }
            if (list != null) {
                return p52.b2.D7(list);
            }
            kVar = (i21.k) this.D;
            bjVar.CJ = bkVar;
            bjVar.CK = gVar;
            bjVar.CL = null;
            bjVar.CG = null;
            bjVar.CM = null;
            bjVar.CH = (byte) 3;
            kVar.getClass();
            if (kVar.BC(bfVarC0, new h95.c3(kVar, bjVar, (byte) 4)) != bVar) {
                i22.bf bfVar3 = (i22.bf) this.C;
                bjVar.CJ = null;
                bjVar.CK = null;
                bjVar.CL = null;
                bjVar.CG = null;
                bjVar.CM = null;
                bjVar.CH = (byte) 4;
                objB = bfVar3.B(bkVar, gVar, bjVar);
                if (objB != bVar) {
                    return objB;
                }
            }
        }
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0099 A[PHI: r13 r14
      0x0099: PHI (r13v1 i22.bk) = (r13v0 i22.bk), (r13v2 i22.bk) binds: [B:9:0x0025, B:13:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0099: PHI (r14v1 p69.g) = (r14v0 p69.g), (r14v2 p69.g) binds: [B:9:0x0025, B:13:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a7 A[RETURN] */
    public Object D(i22.bk bkVar, p69.g gVar, f3 f3Var) {
        Object objB;
        i22.bf bfVar = (i22.bf) this.C;
        Object objInvoke = f3Var.CG;
        p51.j.F(objInvoke);
        byte b = f3Var.CH;
        p59.b bVar = p59.b.CF;
        if (b == 0) {
            if (i22.b9.H(bkVar.J.C)) {
                f3Var.CJ = null;
                f3Var.CK = null;
                f3Var.CH = (byte) 2;
                objB = bfVar.B(bkVar, gVar, f3Var);
                if (objB == bVar) {
                    return objB;
                }
            } else {
                ll llVar = (ll) this.D;
                f3Var.CJ = bkVar;
                f3Var.CK = gVar;
                f3Var.CH = (byte) 1;
                objInvoke = llVar.invoke(f3Var);
                if (objInvoke != bVar) {
                }
            }
            return bVar;
        }
        gVar = (p69.g) f3Var.CK;
        if (b != 1) {
            return objInvoke;
        }
        bkVar = (i22.bk) f3Var.CJ;
        if (((Boolean) objInvoke).booleanValue()) {
            int i = 0;
            String strC9 = p52.b2.C9(p52.t.C0(new String[]{bkVar.F("Anthropic-Client-Capabilities"), "device_binding_v1"}), ",", null, null, null, 62);
            String[] strArr = bkVar.D;
            ArrayList arrayList = new ArrayList();
            int length = strArr.length;
            int i24 = 0;
            while (i < length) {
                String str = strArr[i];
                int i39 = i24 + 1;
                if (!strArr[(i24 / 2) * 2].equalsIgnoreCase("Anthropic-Client-Capabilities")) {
                    arrayList.add(str);
                }
                i++;
                i24 = i39;
            }
            i22.bk bkVarG = i22.bk.C(bkVar, (String[]) arrayList.toArray(new String[0])).G("Anthropic-Client-Capabilities", strC9);
            f3Var.CJ = null;
            f3Var.CK = null;
            f3Var.CH = (byte) 3;
            Object objB2 = bfVar.B(bkVarG, gVar, f3Var);
            if (objB2 != bVar) {
                return objB2;
            }
        } else {
            f3Var.CJ = null;
            f3Var.CK = null;
            f3Var.CH = (byte) 2;
            objB = bfVar.B(bkVar, gVar, f3Var);
            if (objB == bVar) {
                return objB;
            }
        }
        return bVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(OkHttpClient okHttpClient) {
        this(okHttpClient, new c26.b5((byte) 13));
        this.B = (byte) 4;
    }

    public c0(i21.k kVar, i22.bf bfVar) {
        this.B = (byte) 2;
        this.D = kVar;
        this.C = bfVar;
    }

    public /* synthetic */ c0(i22.bf bfVar, Object obj, byte b) {
        this.B = b;
        this.C = bfVar;
        this.D = obj;
    }
}
