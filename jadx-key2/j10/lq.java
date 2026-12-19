package j10;

import com.anthropic.claude.core.telemetry.SilentException;
import j18.d96;
import j83.t7;
import j83.t9;
import j83.tf;
import j83.vx;
import j84.b52;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes6.dex */
public final class lq extends g51.f implements p69.j {
    public final /* synthetic */ byte CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;
    public final /* synthetic */ Object CL;
    public final /* synthetic */ Object CM;
    public final /* synthetic */ Object CN;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lq(Object obj, Object obj2, p69.g gVar, Object obj3, Object obj4, byte b) {
        super(2, null);
        this.CH = b;
        this.CJ = obj;
        this.CK = obj2;
        this.CL = gVar;
        this.CM = obj3;
        this.CN = obj4;
    }

    @Override // p60.b
    public final Object invokeSuspend(Object obj) throws Throwable {
        t9 t9Var;
        byte b = 0;
        switch (this.CH) {
            case 0:
                p51.j.F(obj);
                List list = (List) this.CJ;
                int size = list.size();
                p70.b5 b5Var = (p70.b5) this.CK;
                if (size < b5Var.CF) {
                    g59.b1 b1Var = g59.b1.B;
                    SilentException silentException = new SilentException("Dropped undecodable shared-session v2 events");
                    g59.z zVar = g59.z.CG;
                    p51.k kVar = new p51.k("outcome", "salvaged");
                    p51.k kVar2 = new p51.k("dropped_events", new Integer(b5Var.CF - list.size()));
                    p51.k kVar3 = new p51.k("total_events", new Integer(b5Var.CF));
                    String str = (String) ((p70.b7) this.CL).CF;
                    if (str == null) {
                        str = "";
                    }
                    g59.b1.M(b1Var, silentException, null, zVar, p52.bk.BC(kVar, kVar2, kVar3, new p51.k("first_class", str)), p52.v.S("shared-session-v2-event-decode-drop"), 18);
                }
                lr lrVar = (lr) this.CN;
                p53.d dVarC6 = new js(lrVar.H, lrVar.G, null, ((j11.bk) lrVar.C).H(), null, false, 3572).C6(list, (d27.d) ((p70.b7) this.CM).CF, p52.bc_.CF);
                ArrayList arrayList = new ArrayList();
                ListIterator listIterator = dVarC6.listIterator(0);
                while (true) {
                    p53.c cVar = (p53.c) listIterator;
                    if (!cVar.hasNext()) {
                        return p52.b2.D7(arrayList);
                    }
                    Object next = cVar.next();
                    if (next instanceof d96) {
                        arrayList.add(next);
                    }
                }
                break;
            case 1:
                vx vxVar = vx.CH;
                p51.j.F(obj);
                tf tfVar = (tf) this.CJ;
                if (tfVar != null) {
                    t7 t7Var = (t7) this.CK;
                    boolean zContains = t7Var.D().contains(tfVar);
                    t7Var.G.setValue(p52.bs.B9(t7Var.D(), tfVar));
                    if (!zContains && t7Var.C != 1) {
                        ((p69.g) this.CL).invoke(tfVar);
                        int iOrdinal = tfVar.ordinal();
                        if (iOrdinal == 1) {
                            t9 t9Var2 = (t9) this.CM;
                            if (t9Var2 != null) {
                                t9Var2.F.invoke(vxVar);
                            }
                        } else if ((iOrdinal == 2 || iOrdinal == 3) && (t9Var = (t9) this.CN) != null) {
                            t9Var.F.invoke(vxVar);
                        }
                    }
                }
                return p51.b2.B;
            case 2:
                p51.j.F(obj);
                l35.c1 c1Var = ((l25.dk) this.CK).KP;
                boolean z = false;
                if (c1Var != null && !l25.c7.B.contains(c1Var)) {
                    z = true;
                }
                l26.l lVarB2 = null;
                if (((com.anthropic.voice.internal.readaloud.h) this.CL).BC == ((l25.dk) this.CK)) {
                    l26.l lVar = ((com.anthropic.voice.internal.readaloud.h) this.CL).B3;
                    l26.l lVar2 = (l26.l) this.CM;
                    if (lVar == lVar2 && !z) {
                        lVar2.cancel();
                        p90.cx cxVar = ((l25.dk) this.CK).KX;
                        if (cxVar != null) {
                            cxVar.J(null);
                        }
                        ((l25.dk) this.CK).KW = null;
                        b52 b52Var = ((com.anthropic.voice.internal.readaloud.h) this.CL).B;
                        l25.dk dkVar = (l25.dk) this.CK;
                        l33.b bVar = dkVar.CK;
                        p80.j jVar = dkVar.CL;
                        String str2 = dkVar.K5;
                        Float f = ((l25.dk) this.CK).K6;
                        com.anthropic.voice.internal.readaloud.h hVar = (com.anthropic.voice.internal.readaloud.h) this.CL;
                        l25.dk dkVar2 = (l25.dk) this.CK;
                        lVarB2 = b52Var.B2(bVar, jVar, str2, f, new l25.dh(dkVar2, hVar), new l25.dh(hVar, dkVar2, b), dkVar2.K3 != null ? new b09.b((String) null, (byte) 16) : null);
                        com.anthropic.voice.internal.readaloud.h hVar2 = (com.anthropic.voice.internal.readaloud.h) this.CL;
                        l25.dk dkVar3 = (l25.dk) this.CK;
                        k57.b bVar2 = (k57.b) this.CN;
                        List list2 = (List) this.CJ;
                        hVar2.B3 = lVarB2;
                        dkVar3.KK = lVarB2;
                        if (dkVar3.KH == null) {
                            dkVar3.KH = bVar2;
                        }
                        dkVar3.KG++;
                        com.anthropic.voice.internal.readaloud.h.B4(lVarB2, list2);
                        if (hVar2.K() && !dkVar3.H9()) {
                            lVarB2.X(true);
                        }
                    }
                }
                return lVarB2;
            default:
                p51.j.F(obj);
                l35.c1 c1Var2 = ((l25.dk) this.CJ).KP;
                boolean z8 = false;
                if (c1Var2 != null && !l25.c7.B.contains(c1Var2)) {
                    z8 = true;
                }
                l25.dk dkVar4 = ((com.anthropic.voice.internal.readaloud.h) this.CK).BC;
                l25.dk dkVar5 = (l25.dk) this.CJ;
                if (dkVar4 != dkVar5 || z8 || dkVar5.KJ.S()) {
                    return null;
                }
                b52 b52Var2 = ((com.anthropic.voice.internal.readaloud.h) this.CK).B;
                l25.dk dkVar6 = (l25.dk) this.CJ;
                l26.l lVarB3 = b52Var2.B2(dkVar6.CK, dkVar6.CL, dkVar6.K5, ((l25.dk) this.CJ).K6, (p69.g) this.CL, new l25.dh((com.anthropic.voice.internal.readaloud.h) this.CK, (l25.dk) this.CJ, b), (b09.b) this.CM);
                com.anthropic.voice.internal.readaloud.h hVar3 = (com.anthropic.voice.internal.readaloud.h) this.CK;
                l25.dk dkVar7 = (l25.dk) this.CJ;
                p69.g gVar = (p69.g) this.CN;
                hVar3.B3 = lVarB3;
                dkVar7.KK = lVarB3;
                gVar.invoke(lVarB3);
                return lVarB3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq(List list, p70.b5 b5Var, p70.b7 b7Var, lr lrVar, p70.b7 b7Var2) {
        super(2, null);
        this.CH = (byte) 0;
        this.CJ = list;
        this.CK = b5Var;
        this.CL = b7Var;
        this.CN = lrVar;
        this.CM = b7Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lq(l25.dk dkVar, com.anthropic.voice.internal.readaloud.h hVar, l26.l lVar, k57.b bVar, List list) {
        super(2, null);
        this.CH = (byte) 2;
        this.CK = dkVar;
        this.CL = hVar;
        this.CM = lVar;
        this.CN = bVar;
        this.CJ = list;
    }
}
