package com.anthropic.claude.design.draganddrop;

import android.net.Uri;
import e32.dc;
import f44.pw;
import g25.bv;
import g25.v;
import g59.b1;
import g59.b2;
import g59.m;
import g90.n;
import g92.c4;
import g92.c7;
import g92.c8;
import g92.c9;
import g92.cb;
import g92.cd;
import g92.cf;
import g92.cg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m06.d;
import m90.jm;
import p52.b3;
import p69.g;
import p70.q;
import p80.j;
import p90.b8;
import p90.cx;
import p92.k;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public final b8 B;
    public final d C;
    public final dc D;
    public final k F = jm.B(Integer.MAX_VALUE, 0, null, 6);
    public cx G;

    public c(b8 b8Var, d dVar, dc dcVar) {
        this.B = b8Var;
        this.C = dVar;
        this.D = dcVar;
    }

    public static void F(ReceivedContentLookup$Clip receivedContentLookup$Clip, m mVar) {
        b1 b1Var = b1.B;
        b1.C("ContentReceiver: provider did not answer in time", new b2[]{new b2("limit_s", Long.valueOf(j.B6(bv.B(), p80.m.SECONDS))), g04.b.BF("source", receivedContentLookup$Clip.H()), g04.b.BC("question", mVar)}, "Log");
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    /* JADX WARN: Code duplicated, block: B:46:0x0103  */
    /* JADX WARN: Code duplicated, block: B:48:0x010b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0115  */
    /* JADX WARN: Code duplicated, block: B:56:0x0128  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00bc, code lost:
    
        if (r3 == r7) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object B(g92.c6 r13, com.anthropic.claude.design.draganddrop.ReceivedContentLookup$Clip r14, f66.b r15) {
        /*
            Method dump skipped, instruction units count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.design.draganddrop.c.B(g92.c6, com.anthropic.claude.design.draganddrop.ReceivedContentLookup$Clip, f66.b):java.lang.Object");
    }

    public final void C(ReceivedContentLookup$Clip receivedContentLookup$Clip, List list) {
        p69.k kVarD;
        g gVarF;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                cf cfVar = (cf) it.next();
                c7 c7Var = c7.CH;
                if (!q.H(cfVar, c7Var)) {
                    boolean zBooleanValue = ((Boolean) ((pw) receivedContentLookup$Clip.G().D()).invoke()).booleanValue();
                    dc dcVar = this.D;
                    if (!zBooleanValue) {
                        dcVar.invoke(c4.C);
                        return;
                    }
                    boolean z = ((pw) receivedContentLookup$Clip.G().L()).invoke() != null;
                    boolean z8 = ((n) receivedContentLookup$Clip.G().M()).invoke() != null;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    StringBuilder sb = new StringBuilder();
                    Iterator it2 = list.iterator();
                    boolean z10 = false;
                    boolean z11 = false;
                    while (it2.hasNext()) {
                        cf cfVar2 = (cf) it2.next();
                        if (!q.H(cfVar2, c7Var)) {
                            if (q.H(cfVar2, c9.CH)) {
                                z11 = true;
                            } else {
                                if (!q.H(cfVar2, cd.CH)) {
                                    if (cfVar2 instanceof cg) {
                                        String text = ((cg) cfVar2).getText();
                                        if (text != null && z8) {
                                            sb.append(text);
                                        }
                                    } else if (cfVar2 instanceof cb) {
                                        cb cbVar = (cb) cfVar2;
                                        if (z) {
                                            arrayList.add(cbVar.B38());
                                        } else {
                                            String text2 = cbVar.getText();
                                            if (text2 != null && z8) {
                                                sb.append(text2);
                                            }
                                        }
                                    } else if (!(cfVar2 instanceof c8)) {
                                        o80.k.X();
                                        return;
                                    } else if (z) {
                                        arrayList2.add(cfVar2);
                                    } else {
                                        String text3 = ((c8) cfVar2).getText();
                                        if (text3 != null && z8) {
                                            sb.append(text3);
                                        }
                                    }
                                }
                                z10 = true;
                            }
                        }
                    }
                    if (sb.length() > 0 && (gVarF = receivedContentLookup$Clip.F()) != null) {
                        gVarF.invoke(sb.toString());
                    }
                    int size = arrayList2.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList2.get(i);
                        i++;
                        b1 b1Var = b1.B;
                        b2 b2VarBF = g04.b.BF("source", receivedContentLookup$Clip.H());
                        boolean z12 = false;
                        if (((c8) obj).getText() != null) {
                            z12 = true;
                        }
                        b1.C("ContentReceiver took a file", new b2[]{b2VarBF, new b2("has_text", Boolean.valueOf(z12))}, "Log");
                    }
                    if ((!arrayList.isEmpty() || !arrayList2.isEmpty()) && (kVarD = receivedContentLookup$Clip.D()) != null) {
                        ArrayList arrayList3 = new ArrayList(b3.B5(arrayList, 10));
                        int size2 = arrayList.size();
                        int i24 = 0;
                        while (i24 < size2) {
                            Object obj2 = arrayList.get(i24);
                            i24++;
                            arrayList3.add(new v(f07.bv.C9((Uri) obj2)));
                        }
                        ArrayList arrayList4 = new ArrayList(b3.B5(arrayList2, 10));
                        int size3 = arrayList2.size();
                        int i39 = 0;
                        while (i39 < size3) {
                            Object obj3 = arrayList2.get(i39);
                            i39++;
                            arrayList4.add(new v(f07.bv.C9(((c8) obj3).B38())));
                        }
                        kVarD.invoke(arrayList3, arrayList4, receivedContentLookup$Clip.H());
                    }
                    if (z11) {
                        dcVar.invoke(c4.B);
                        return;
                    } else {
                        if (z10) {
                            dcVar.invoke(c4.C);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a5 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:7:0x0039, B:31:0x00e4, B:33:0x00ed, B:22:0x009f, B:24:0x00a5, B:28:0x00b5, B:32:0x00e7, B:34:0x00f2, B:35:0x00f7, B:36:0x00f8, B:19:0x006e, B:21:0x0076, B:12:0x0045), top: B:56:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #1 {all -> 0x003e, blocks: (B:7:0x0039, B:31:0x00e4, B:33:0x00ed, B:22:0x009f, B:24:0x00a5, B:28:0x00b5, B:32:0x00e7, B:34:0x00f2, B:35:0x00f7, B:36:0x00f8, B:19:0x006e, B:21:0x0076, B:12:0x0045), top: B:56:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00e7 A[Catch: all -> 0x003e, TryCatch #1 {all -> 0x003e, blocks: (B:7:0x0039, B:31:0x00e4, B:33:0x00ed, B:22:0x009f, B:24:0x00a5, B:28:0x00b5, B:32:0x00e7, B:34:0x00f2, B:35:0x00f7, B:36:0x00f8, B:19:0x006e, B:21:0x0076, B:12:0x0045), top: B:56:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00f8 A[Catch: all -> 0x003e, TRY_LEAVE, TryCatch #1 {all -> 0x003e, blocks: (B:7:0x0039, B:31:0x00e4, B:33:0x00ed, B:22:0x009f, B:24:0x00a5, B:28:0x00b5, B:32:0x00e7, B:34:0x00f2, B:35:0x00f7, B:36:0x00f8, B:19:0x006e, B:21:0x0076, B:12:0x0045), top: B:56:0x0012 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0076 -> B:22:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00e1 -> B:31:0x00e4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00e7 -> B:33:0x00ed). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object D(d71.kb r19) {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.anthropic.claude.design.draganddrop.c.D(d71.kb):java.lang.Object");
    }
}
