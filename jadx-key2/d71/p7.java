package d71;

import com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p7 implements p69.g {
    public final /* synthetic */ byte CF;
    public final /* synthetic */ boolean CG;
    public final /* synthetic */ boolean CH;
    public final /* synthetic */ Object CJ;
    public final /* synthetic */ Object CK;

    public /* synthetic */ p7(f3.d dVar, boolean z, boolean z8, j93.x xVar) {
        this.CF = (byte) 7;
        this.CJ = dVar;
        this.CG = z;
        this.CH = z8;
        this.CK = xVar;
    }

    @Override // p69.g
    public final Object invoke(Object obj) {
        h87.b bVar;
        h85.d6 d6Var;
        byte b = this.CF;
        p51.b2 b2Var = p51.b2.B;
        Object obj2 = this.CK;
        Object obj3 = this.CJ;
        boolean z = this.CH;
        boolean z8 = this.CG;
        Float fValueOf = null;
        byte b44 = 14;
        switch (b) {
            case 0:
                h9.c6 c6Var = (h9.c6) obj2;
                c27.k kVar = (c27.k) obj;
                ((h9.c6) obj3).setValue(Boolean.valueOf(kVar.B() != null));
                if ((kVar instanceof c27.g) && z8 && !z) {
                    c6Var.setValue(Boolean.TRUE);
                }
                return b2Var;
            case 1:
                p69.j jVar = (p69.j) obj2;
                e55.b7 b7Var = (e55.b7) obj;
                e00.gs gsVarB4 = d74.x.B4(b7Var, z8, z, (p83.g) obj3);
                if (gsVarB4 instanceof e00.gr) {
                    e00.gr grVar = (e00.gr) gsVarB4;
                    Object objInvoke = jVar.invoke(grVar.B, grVar.C);
                    if (!(((CollapsedToolsSheetDestination) objInvoke) instanceof CollapsedToolsSheetDestination.StepTask) && !(d74.x.B4(b7Var, z8, z, p88.c.CJ) instanceof e00.gr)) {
                        objInvoke = null;
                    }
                    return (CollapsedToolsSheetDestination) objInvoke;
                }
                if (gsVarB4 instanceof e00.gp) {
                    e00.gp gpVar = (e00.gp) gsVarB4;
                    return new CollapsedToolsSheetDestination.Sources(gpVar.B, gpVar.C);
                }
                if ((gsVarB4 instanceof e00.gn) || (gsVarB4 instanceof e00.gm) || (gsVarB4 instanceof e00.gq) || (gsVarB4 instanceof e00.gk) || gsVarB4.equals(e00.gl.CH)) {
                    return null;
                }
                o80.k.X();
                return null;
            case 2:
                String str = (String) obj3;
                c84.bn bnVar = (c84.bn) obj2;
                i22.m mVar = (i22.m) obj;
                if (str != null) {
                    mVar.H("Anthropic-Mcp-Client-Roster", str);
                }
                if (bnVar != null) {
                    mVar.H("Anthropic-Client-Content-Width", String.valueOf(bnVar.B));
                }
                mVar.H("anthropic-client-capabilities", p52.b2.C9(p52.t.C0(new String[]{"reply_cards_v1", "builtin_tool_card_phone_v2", "session_survey_v1", z8 ? "end_of_chat_send_v1" : null, z ? "step_prompt_send_v1" : null, null}), ",", null, null, null, 62));
                mVar.W = true;
                return b2Var;
            case 3:
                String str2 = (String) obj3;
                p69.b bVar2 = (p69.b) obj2;
                n1.b9 b9Var = (n1.b9) obj;
                if (z8) {
                    n1.b6.D(b9Var);
                }
                if (z) {
                    n1.b6.B6(b9Var, p52.v.S(new n1.k(str2, new d52.b9(z8, bVar2, (byte) 14))));
                }
                return b2Var;
            case 4:
                k1.b2 b2Var2 = (k1.b2) obj3;
                k1.b2 b2Var3 = (k1.b2) obj2;
                k1.t tVar = (k1.t) obj;
                if (z8) {
                    tVar.D(b2Var2);
                }
                if (z) {
                    tVar.J(b2Var3);
                }
                return b2Var;
            case 5:
                p69.g gVar = (p69.g) obj3;
                h0.j8 j8Var = (h0.j8) obj2;
                n1.b9 b9Var2 = (n1.b9) obj;
                if (z8 && z) {
                    n1.b6.BD(b9Var2, 0);
                }
                n1.b6.F(b9Var2, new h14.h(gVar, j8Var, b44));
                return b2Var;
            case 6:
                List<h85.c5> list = (List) obj3;
                h87.b bVar3 = (h87.b) obj2;
                h85.l lVar = (h85.l) obj;
                ArrayList arrayList = new ArrayList(p52.b3.B5(list, 10));
                for (h85.c5 c5Var : list) {
                    if (c5Var.H) {
                        c5Var = null;
                    }
                    h85.bn bnVarD = null;
                    if (c5Var != null && (d6Var = c5Var.B) != null) {
                        h85.l lVarB38 = lVar;
                        if (!z8) {
                            lVarB38 = h85.l.B38(lVarB38, 0.0f, 0.0f, 0.0f, 0.0f, 26);
                        }
                        bnVarD = d6Var.D(lVarB38);
                    }
                    arrayList.add(bnVarD);
                }
                float f = lVar.B;
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    h85.bn bnVar2 = (h85.bn) it.next();
                    float fMax = bnVar2 != null ? bnVar2.B : 0.0f;
                    while (it.hasNext()) {
                        h85.bn bnVar3 = (h85.bn) it.next();
                        float f22 = 0.0f;
                        if (bnVar3 != null) {
                            f22 = bnVar3.B;
                        }
                        fMax = Math.max(fMax, f22);
                    }
                    fValueOf = Float.valueOf(fMax);
                }
                float fMax2 = Math.max(f, fValueOf != null ? fValueOf.floatValue() : 0.0f);
                float f59 = lVar.D;
                Iterator it2 = arrayList.iterator();
                Float fValueOf2 = null;
                if (it2.hasNext()) {
                    h85.bn bnVar4 = (h85.bn) it2.next();
                    float fMax3 = bnVar4 != null ? bnVar4.C : 0.0f;
                    while (it2.hasNext()) {
                        h85.bn bnVar5 = (h85.bn) it2.next();
                        float f83 = 0.0f;
                        if (bnVar5 != null) {
                            f83 = bnVar5.C;
                        }
                        fMax3 = Math.max(fMax3, f83);
                    }
                    fValueOf2 = Float.valueOf(fMax3);
                }
                float fMax4 = Math.max(f59, fValueOf2 != null ? fValueOf2.floatValue() : 0.0f);
                Iterator it3 = list.iterator();
                Iterator it4 = arrayList.iterator();
                ArrayList arrayList2 = new ArrayList(Math.min(p52.b3.B5(list, 10), p52.b3.B5(arrayList, 10)));
                while (it3.hasNext() && it4.hasNext()) {
                    Object next = it3.next();
                    h85.bn bnVarD2 = (h85.bn) it4.next();
                    h85.c5 c5Var2 = (h85.c5) next;
                    if (bnVarD2 == null) {
                        bnVarD2 = c5Var2.B.D(lVar.B39(Float.valueOf(fMax2), Float.valueOf(fMax4)));
                    }
                    if (c5Var2.H) {
                        bVar = h87.b.JZ;
                    } else {
                        bVar = c5Var2.F;
                        if (bVar == null) {
                            bVar = bVar3;
                        }
                    }
                    float f100 = fMax2 - bnVarD2.B;
                    Float f101 = bVar.B;
                    float fB6 = f100 * h02.bk.B6(f101 != null ? f101.floatValue() : 0.0f, z);
                    float f102 = fMax4 - bnVarD2.C;
                    Float f103 = bVar.C;
                    float fFloatValue = 0.0f;
                    if (f103 != null) {
                        fFloatValue = f103.floatValue();
                    }
                    arrayList2.add(new h85.c7(bnVarD2, fB6, f102 * fFloatValue));
                }
                return h04.h.BT(fMax2, fMax4, arrayList2);
            case 7:
                j93.x xVar = (j93.x) obj2;
                k6.h hVar = (k6.h) obj;
                float F = ((f3.d) obj3).F(hVar.J(), hVar);
                float fD9 = hVar.D9(1.0f);
                float f104 = z8 ? 0.0f : (-F) - fD9;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (hVar.J() >> 32));
                float fIntBitsToFloat2 = z ? Float.intBitsToFloat((int) (hVar.J() & 4294967295L)) : Float.intBitsToFloat((int) (hVar.J() & 4294967295L)) + F + fD9;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (hVar.J() >> 32));
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (hVar.J() & 4294967295L));
                j7.c cVarDG = hVar.DG();
                long jS = cVarDG.S();
                cVarDG.L().B();
                try {
                    try {
                        ((k6.d) cVarDG.CG).C(0.0f, 0.0f, fIntBitsToFloat3, fIntBitsToFloat4, 1);
                        k6.h.BZ(hVar, xVar.B.B3(), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f104)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat - 0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - f104)) & 4294967295L), (((long) Float.floatToRawIntBits(F)) << 32) | (((long) Float.floatToRawIntBits(F)) & 4294967295L), null, 0.0f, 240);
                        if (xVar.D1) {
                            float f105 = -(fD9 / 2.0f);
                            float f106 = 0.0f - f105;
                            float f107 = f104 - f105;
                            k6.h.BZ(hVar, xVar.DH, (((long) Float.floatToRawIntBits(f107)) & 4294967295L) | (((long) Float.floatToRawIntBits(f106)) << 32), (((long) Float.floatToRawIntBits((fIntBitsToFloat2 + f105) - f107)) & 4294967295L) | (((long) Float.floatToRawIntBits((fIntBitsToFloat + f105) - f106)) << 32), (((long) Float.floatToRawIntBits(F)) & 4294967295L) | (((long) Float.floatToRawIntBits(F)) << 32), new k6.m(fD9, 0.0f, 0, 0, null, 30), 0.0f, 224);
                            break;
                        }
                        d37.b5.B1(cVarDG, jS);
                        return b2Var;
                    } catch (Throwable th) {
                        th = th;
                        d37.b5.B1(cVarDG, jS);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                break;
            default:
                h9.c6 c6Var2 = (h9.c6) obj3;
                j6.s sVar = j6.s.CF;
                if (z8) {
                    return sVar;
                }
                d3.d9 d9Var = j84.js.B;
                d3.d9 d9Var2 = j84.js.C;
                if (z || c6Var2.getValue() == obj2) {
                    d9Var2 = null;
                }
                return (d9Var == null && d9Var2 == null && d9Var == null) ? sVar : new e8.v(d9Var, d9Var2, d9Var);
        }
    }

    public /* synthetic */ p7(String str, c84.bn bnVar, boolean z, boolean z8, e66.d dVar) {
        this.CF = (byte) 2;
        this.CJ = str;
        this.CK = bnVar;
        this.CG = z;
        this.CH = z8;
    }

    public /* synthetic */ p7(List list, boolean z, h87.b bVar, boolean z8) {
        this.CF = (byte) 6;
        this.CJ = list;
        this.CG = z;
        this.CK = bVar;
        this.CH = z8;
    }

    public /* synthetic */ p7(boolean z, k1.b2 b2Var, boolean z8, k1.b2 b2Var2) {
        this.CF = (byte) 4;
        this.CG = z;
        this.CJ = b2Var;
        this.CH = z8;
        this.CK = b2Var2;
    }

    public /* synthetic */ p7(boolean z, boolean z8, Object obj, Object obj2, byte b) {
        this.CF = b;
        this.CG = z;
        this.CH = z8;
        this.CJ = obj;
        this.CK = obj2;
    }
}
