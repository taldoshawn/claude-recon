package com.anthropic.claude.chat.bottomsheet;

import java.util.ArrayList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class dq implements l55.c {
    public final g51.n CF;
    public final String CG;
    public final p69.g CH;
    public final h9.cj CJ;
    public final ArrayList CK;
    public final h9.cj CL = h9.j.BH(Boolean.FALSE);
    public final h9.cj CM = h9.j.BH(null);
    public final h9.cj CN;

    public dq(ChatScreenFileSheetDestination.OpenFile openFile, g51.n nVar, String str, p69.g gVar) {
        this.CF = nVar;
        this.CG = str;
        this.CH = gVar;
        this.CJ = h9.j.BH(openFile);
        this.CK = p52.v.X(openFile);
        this.CN = h9.j.BH(openFile);
    }

    public final ChatScreenFileSheetDestination.OpenFile B() {
        return (ChatScreenFileSheetDestination.OpenFile) this.CN.getValue();
    }

    public final ChatScreenFileSheetDestination.OpenFile C() {
        return F();
    }

    public final boolean D() {
        return ((Boolean) this.CL.getValue()).booleanValue();
    }

    public final ChatScreenFileSheetDestination.OpenFile F() {
        return (ChatScreenFileSheetDestination.OpenFile) this.CJ.getValue();
    }

    public final ChatScreenFileSheetDestination.OpenFile G() {
        return (ChatScreenFileSheetDestination.OpenFile) this.CM.getValue();
    }

    public final void H(k26.bb bbVar) {
        int iNextIndex;
        int iNextIndex2;
        ArrayList arrayList = this.CK;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            iNextIndex = -1;
            if (!listIterator.hasPrevious()) {
                break;
            } else if (p70.q.H(((ChatScreenFileSheetDestination.OpenFile) listIterator.previous()).BW(), bbVar)) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(iNextIndex);
        if (iNextIndex < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iNextIndex2 = numValueOf.intValue();
        } else {
            ListIterator listIterator2 = arrayList.listIterator(arrayList.size());
            while (true) {
                iNextIndex2 = -1;
                if (!listIterator2.hasPrevious()) {
                    break;
                } else if (((ChatScreenFileSheetDestination.OpenFile) listIterator2.previous()).BW().B40(bbVar)) {
                    iNextIndex2 = listIterator2.nextIndex();
                    break;
                }
            }
        }
        if (iNextIndex2 < 0) {
            return;
        }
        this.CN.setValue((ChatScreenFileSheetDestination.OpenFile) arrayList.get(iNextIndex2));
        arrayList.subList(0, iNextIndex2).clear();
    }

    public final void J(ChatScreenFileSheetDestination.OpenFile openFile, ChatScreenFileSheetDestination.OpenFile openFile2) {
        if (!openFile.BW().B40(F().BW())) {
            this.CH.invoke(openFile);
            this.CJ.setValue(openFile);
            this.CK.add(openFile);
        }
        this.CL.setValue(Boolean.FALSE);
        if (openFile.BW().B40(openFile2.BW())) {
            return;
        }
        this.CM.setValue(openFile);
    }
}
