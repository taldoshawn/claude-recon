package j82;

import d54.ss;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d1 implements c0.c, p70.k {
    public final /* synthetic */ d2 CF;

    public d1(d2 d2Var) {
        this.CF = d2Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:113:0x0202  */
    /* JADX WARN: Code duplicated, block: B:140:0x012e A[EDGE_INSN: B:140:0x012e->B:76:0x012e BREAK  A[LOOP:0: B:71:0x0118->B:74:0x0122], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:6:0x001a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0122 A[Catch: all -> 0x00fb, LOOP:0: B:71:0x0118->B:74:0x0122, LOOP_END, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x00fb, blocks: (B:61:0x00f3, B:74:0x0122, B:82:0x0155), top: B:138:0x00f3 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0141  */
    /* JADX WARN: Code duplicated, block: B:82:0x0155 A[Catch: all -> 0x00fb, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x00fb, blocks: (B:61:0x00f3, B:74:0x0122, B:82:0x0155), top: B:138:0x00f3 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0178 A[Catch: all -> 0x01d3, TryCatch #1 {all -> 0x01d3, blocks: (B:58:0x00eb, B:69:0x0101, B:76:0x012e, B:79:0x0142, B:80:0x014f, B:84:0x0170, B:86:0x0178, B:90:0x0180, B:93:0x018a), top: B:130:0x00eb }] */
    /* JADX WARN: Code duplicated, block: B:89:0x017e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0188  */
    /* JADX WARN: Code duplicated, block: B:97:0x019d  */
    /* JADX WARN: Instruction removed from duplicated block: B:82:0x0155, please report this as an issue */
    @Override // c0.c
    public final void B(Object obj) {
        boolean z;
        i52.z xVar;
        int i;
        String str;
        boolean z8;
        boolean z10;
        ArrayList arrayList;
        ListIterator listIterator;
        p53.c cVar;
        List listBS;
        ArrayList arrayList2;
        Iterator it;
        g59.z zVar;
        String str2;
        Object g5Var = (g7) obj;
        d2 d2Var = this.CF;
        String str3 = d2Var.CK;
        byte b = 0;
        d2Var.CK = null;
        d2Var.CL = str3;
        if (str3 != null) {
            z = d2Var.CG.remove(str3);
        }
        i52.f fVar = d2Var.CH;
        if (p90.b9.BC(fVar.J)) {
            l79.k kVar = fVar.R;
            fVar.R = null;
            if (g5Var instanceof g5) {
                if (kVar != null) {
                    g3 g3Var = (g3) kVar.CH;
                    String str4 = (String) kVar.CJ;
                    String str5 = null;
                    if (str3 != null) {
                        g8 g8Var = new g8(str3);
                        if (z) {
                            g8Var = null;
                        }
                        if (g8Var != null) {
                            str5 = g8Var.B;
                        }
                    }
                    b70.bb bbVarB = str5 != null ? ((i52.j) fVar.K.getValue()).B(str5) : null;
                    if (str5 == null || bbVarB == null) {
                        int i24 = i52.b4.P;
                        if (str4 != null) {
                            i = str4.length() == 0 ? 4 : 3;
                        }
                        xVar = new i52.x(6, i, 0);
                    } else {
                        int i39 = i52.b4.P;
                        String str6 = bbVarB.D;
                        boolean z11 = bbVarB.C;
                        i52.b4 b4Var = new i52.b4(fVar.B, null);
                        i52.b3 b2Var = new i52.b2(str6);
                        b4Var.F = b2Var;
                        if (z11) {
                            b2Var = i52.b0.CH;
                        }
                        b4Var.G = b2Var;
                        b4Var.M = Boolean.valueOf(z11);
                        synchronized (b4Var.D) {
                            b4Var.C(str4, false, true);
                            xVar = b4Var.B(str4);
                        }
                    }
                    if (xVar instanceof i52.w) {
                        str = ((i52.w) xVar).B;
                    } else {
                        fVar.B(g3Var, (i52.x) xVar);
                        str = null;
                    }
                    if (!z) {
                        String str7 = (String) kVar.CJ;
                        boolean z12 = str5 != null;
                        boolean z13 = kVar.CG;
                        List listC = ((i52.b6) fVar.L.getValue()).C();
                        g59.z zVar2 = g59.z.CH;
                        b05.bv bvVar = i52.bc_.B;
                        i52.bc_.B = null;
                        if (bvVar != null && z12) {
                            try {
                                try {
                                    p53.d dVarD = bvVar.D(g3Var, str7, bbVarB, i52.t.CK, z13);
                                    if (!z13 || str7 == null) {
                                        List listT = p52.v.T("native_link", "restored_screens");
                                        arrayList = new ArrayList(p52.b3.B5(dVarD, 10));
                                        try {
                                            listIterator = dVarD.listIterator(0);
                                            while (true) {
                                                try {
                                                    cVar = (p53.c) listIterator;
                                                    if (cVar.hasNext()) {
                                                        break;
                                                    } else {
                                                        arrayList.add(((i52.bd) cVar.next()).CF);
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    String strB4 = i3.b.B4(th);
                                                    f04.dp.C8(p52.v.T("native_link", "restored_screens", "not_reported", strB4), zVar2, ss.N("Part of the app's count of Plaid's bank-link screens that Android restores in a new process failed with ", strB4, " (step: not_reported). Only the count is affected: the link goes on. If many phones send this, stop the count: serve false for the flag claudeai_section_k_restored_count with production switched on. A phone stops once it opens Plaid's screens with flags that serve false."), th, false, null, null, 232);
                                                }
                                                String strB5 = i3.b.B4(th);
                                                f04.dp.C8(p52.v.T("native_link", "restored_screens", "not_reported", strB5), zVar2, ss.N("Part of the app's count of Plaid's bank-link screens that Android restores in a new process failed with ", strB5, " (step: not_reported). Only the count is affected: the link goes on. If many phones send this, stop the count: serve false for the flag claudeai_section_k_restored_count with production switched on. A phone stops once it opens Plaid's screens with flags that serve false."), th, false, null, null, 232);
                                            }
                                            ArrayList arrayListCZ = p52.b2.CZ(listT, arrayList);
                                            listBS = p52.b2.BS(p52.b2.BT(listC, 1));
                                            if (!listBS.isEmpty()) {
                                                listC = listBS;
                                            }
                                            arrayList2 = new ArrayList(p52.b3.B5(listC, 10));
                                            it = listC.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add("back_" + ((String) it.next()));
                                            }
                                            ArrayList arrayListCZ2 = p52.b2.CZ(arrayListCZ, arrayList2);
                                            zVar = zVar2;
                                            if (!z10) {
                                                zVar = g59.z.CF;
                                            }
                                            String str8 = z10 ? "" : "A count, not a fault. ";
                                            String str9 = dVarD.contains(i52.bd.NoEvent) ? "" : "\"The heard id\" is the OPEN event's session id or, with no OPEN event, the first session id that an event gave. ";
                                            String strC9 = p52.b2.C9(dVarD, " ", null, null, new i52.b9(b), 30);
                                            if (z10) {
                                                str2 = " After the app's own close Plaid should give no session id. If it gave one other than the kept id, the link's finish named no session, and the bank server may remove the link's banks. To arm no more screens for the close, serve false for the flag claudeai_section_k_close_restored.";
                                            } else {
                                                str2 = " This report changes nothing in the link. No action is needed.";
                                            }
                                            f04.dp.C8(arrayListCZ2, zVar, str8 + "The app's process ended while Plaid's bank-link screens were open, and Android restored the screens in a new process, where the app listened to Plaid's events. " + str9 + strC9 + " The key's last words say how Android brought the screens back, the first time and, where it differs, the last time: back_by_hand (such as the launcher or the app switcher), back_redirect (a bank's return), back_remade (made anew again in the process that had restored them, as at a switch to dark mode) or back_none (the app has no note of it)." + str2, null, false, null, null, 248);
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } else {
                                        try {
                                            z10 = str7.length() != 0;
                                            List listT2 = p52.v.T("native_link", "restored_screens");
                                            arrayList = new ArrayList(p52.b3.B5(dVarD, 10));
                                            listIterator = dVarD.listIterator(0);
                                            while (true) {
                                                cVar = (p53.c) listIterator;
                                                if (cVar.hasNext()) {
                                                    break;
                                                    break;
                                                }
                                                arrayList.add(((i52.bd) cVar.next()).CF);
                                                String strB6 = i3.b.B4(th);
                                                f04.dp.C8(p52.v.T("native_link", "restored_screens", "not_reported", strB6), zVar2, ss.N("Part of the app's count of Plaid's bank-link screens that Android restores in a new process failed with ", strB6, " (step: not_reported). Only the count is affected: the link goes on. If many phones send this, stop the count: serve false for the flag claudeai_section_k_restored_count with production switched on. A phone stops once it opens Plaid's screens with flags that serve false."), th, false, null, null, 232);
                                            }
                                            ArrayList arrayListCZ3 = p52.b2.CZ(listT2, arrayList);
                                            listBS = p52.b2.BS(p52.b2.BT(listC, 1));
                                            if (!listBS.isEmpty()) {
                                                listC = listBS;
                                            }
                                            arrayList2 = new ArrayList(p52.b3.B5(listC, 10));
                                            it = listC.iterator();
                                            while (it.hasNext()) {
                                                arrayList2.add("back_" + ((String) it.next()));
                                            }
                                            ArrayList arrayListCZ4 = p52.b2.CZ(arrayListCZ3, arrayList2);
                                            zVar = zVar2;
                                            if (!z10) {
                                                zVar = g59.z.CF;
                                            }
                                            if (z10) {
                                            }
                                            if (dVarD.contains(i52.bd.NoEvent)) {
                                            }
                                            String strC10 = p52.b2.C9(dVarD, " ", null, null, new i52.b9(b), 30);
                                            if (z10) {
                                                str2 = " After the app's own close Plaid should give no session id. If it gave one other than the kept id, the link's finish named no session, and the bank server may remove the link's banks. To arm no more screens for the close, serve false for the flag claudeai_section_k_close_restored.";
                                            } else {
                                                str2 = " This report changes nothing in the link. No action is needed.";
                                            }
                                            f04.dp.C8(arrayListCZ4, zVar, str8 + "The app's process ended while Plaid's bank-link screens were open, and Android restored the screens in a new process, where the app listened to Plaid's events. " + str9 + strC10 + " The key's last words say how Android brought the screens back, the first time and, where it differs, the last time: back_by_hand (such as the launcher or the app switcher), back_redirect (a bank's return), back_remade (made anew again in the process that had restored them, as at a switch to dark mode) or back_none (the app has no note of it)." + str2, null, false, null, null, 248);
                                        } catch (Throwable th3) {
                                            th = th3;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        }
                    }
                    g5 g5Var2 = (g5) g5Var;
                    if (str != null) {
                        z8 = bbVarB != null;
                    }
                    i52.x xVar2 = xVar instanceof i52.x ? (i52.x) xVar : null;
                    g5Var = new g5(str, g5Var2.JZ, z8, xVar2 != null ? new g4(i46.bl.L(xVar2.B), i46.bl.K(xVar2.C), p52.b2.C9(((i52.b6) fVar.L.getValue()).C(), ".", null, null, null, 62)) : null);
                    ((i52.b6) fVar.L.getValue()).D();
                } else if (!z) {
                    g5Var = new g5((String) null, ((g5) g5Var).JZ, false, (g4) null);
                }
            }
        } else {
            g5Var = null;
        }
        if (g5Var != null) {
            ((d0) p52.b2.CC(d2Var.CN)).C.invoke(g5Var, str3 != null ? new g8(str3) : null);
        }
    }

    @Override // p70.k
    public final p51.d F() {
        return new p70.n(1, this.CF, null, "", "f4060ce1ea91", 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof c0.c) && (obj instanceof p70.k)) {
            return p70.q.H(F(), ((p70.k) obj).F());
        }
        return false;
    }

    public final int hashCode() {
        return F().hashCode();
    }
}
