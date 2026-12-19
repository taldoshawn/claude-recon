package com.anthropic.claude.filedownload;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ContentResolver;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import c68.b1;
import c70.cg;
import c70.pj;
import c70.pk;
import com.anthropic.claude.core.telemetry.SilentException;
import d2.fn;
import d48.cm;
import d54.ss;
import g16.m;
import g25.b4;
import g56.b9;
import g59.b2;
import g59.z;
import g72.l;
import h34.cd;
import h34.j1;
import j77.w;
import j78.cf;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import k64.n;
import org.chromium.net.R;
import p51.k;
import p52.bk;
import p52.v;
import p70.q;
import p80.j;

/* JADX INFO: loaded from: classes5.dex */
public final class OpenDownloadActivity extends Activity {
    public static final /* synthetic */ int CF = 0;

    public final pk B() {
        Intent intent = getIntent();
        intent.getClass();
        String strQ = g28.c.Q(intent, "com.anthropic.claude.filedownload.extra.SOURCE");
        Object obj = null;
        if (strQ == null) {
            return null;
        }
        p52.d dVar = new p52.d(pk.KG, (byte) 0);
        while (dVar.hasNext()) {
            Object next = dVar.next();
            if (q.H(((pk) next).name(), strQ)) {
                obj = next;
                break;
            }
        }
        return (pk) obj;
    }

    public final boolean C(m mVar) {
        g53.m mVar2;
        Intent intent = getIntent();
        intent.getClass();
        String strQ = g28.c.Q(intent, "com.anthropic.claude.intent.extra.ACCOUNT_ID");
        if (strQ == null) {
            return true;
        }
        Intent intent2 = getIntent();
        intent2.getClass();
        String strQ2 = g28.c.Q(intent2, "com.anthropic.claude.intent.extra.ORGANIZATION_ID");
        if (strQ2 == null) {
            return true;
        }
        boolean z = false;
        if (mVar != null && (mVar2 = (g53.m) mVar.J().J(g53.m.class, null)) != null && !mVar2.BB(strQ, strQ2)) {
            z = true;
        }
        return !z;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0079  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final void D(int i, m mVar) {
        b1 b1Var;
        Object next;
        pk pkVarB;
        String strL;
        cg cgVar;
        int i24;
        if (mVar == null || (b1Var = (b1) mVar.J().J(b1.class, null)) == null) {
            return;
        }
        String strN = b1Var.N();
        if (strN == null) {
            strN = null;
        } else {
            Intent intent = getIntent();
            intent.getClass();
            if (q.H(g28.c.Q(intent, "com.anthropic.claude.intent.extra.ACCOUNT_ID"), strN)) {
                g56.g gVar = (g56.g) mVar.J().J(g56.g.class, null);
                if (gVar == null) {
                    g59.b1 b1Var2 = g59.b1.B;
                    g59.b1.K(z.CG, "Download notification tap not reported: no record of who is signed in", new b2[0], null, null, 56);
                } else {
                    b9 b9Var = (b9) gVar;
                    if (z7.d.B6(b9Var.W(), strN)) {
                        if (b9Var.H(strN) != null) {
                            String strP = b1Var.P();
                            if (!(strP != null ? strP.equals(strN) : false)) {
                            }
                        }
                    }
                }
                strN = null;
            } else {
                strN = null;
            }
        }
        if (strN != null) {
            Intent intent2 = getIntent();
            intent2.getClass();
            String strQ = g28.c.Q(intent2, "com.anthropic.claude.intent.extra.ORGANIZATION_ID");
            if (strQ == null) {
                cgVar = null;
            } else {
                Intent intent3 = getIntent();
                intent3.getClass();
                String strQ2 = g28.c.Q(intent3, "com.anthropic.claude.filedownload.extra.NOTIFICATION");
                if (strQ2 != null) {
                    Iterator it = pj.CL.iterator();
                    do {
                        next = null;
                        if (!it.hasNext()) {
                            break;
                        } else {
                            next = it.next();
                        }
                    } while (!q.H(((pj) next).name(), strQ2));
                    pj pjVar = (pj) next;
                    if (pjVar == null || (pkVarB = B()) == null) {
                        cgVar = null;
                    } else {
                        Intent intent4 = getIntent();
                        intent4.getClass();
                        String strQ3 = g28.c.Q(intent4, "com.anthropic.claude.filedownload.extra.FILE_EXTENSION");
                        if (strQ3 != null) {
                            Set set = b4.B;
                            if (strQ3.length() == 0) {
                                strL = "";
                            } else {
                                strL = null;
                                if (b4.D(strQ3)) {
                                    strL = b4.L(strQ3);
                                }
                            }
                            if (strL == null) {
                                p53.d dVarP = v.P();
                                for (int i39 = 0; i39 < strQ3.length(); i39++) {
                                    char cCharAt = strQ3.charAt(i39);
                                    if ('A' <= cCharAt && cCharAt < '[') {
                                        dVarP.add("uppercase letters");
                                        break;
                                    }
                                }
                                int i100 = 0;
                                while (true) {
                                    if (i100 >= strQ3.length()) {
                                        break;
                                    }
                                    if (strQ3.charAt(i100) > 127) {
                                        dVarP.add("non-ASCII characters");
                                        break;
                                    }
                                    i100++;
                                }
                                for (i24 = 0; i24 < strQ3.length(); i24++) {
                                    char cCharAt2 = strQ3.charAt(i24);
                                    if (cCharAt2 <= 127 && (('a' > cCharAt2 || cCharAt2 >= '{') && (('A' > cCharAt2 || cCharAt2 >= '[') && ('0' > cCharAt2 || cCharAt2 >= ':')))) {
                                        dVarP.add("other symbols or spaces");
                                        break;
                                    }
                                }
                                p53.d dVarJ = v.J(dVarP);
                                SilentException.B(new SilentException(ss.N("Download notification tap not reported to analytics: the notification's file extension is not 1 to 10 lowercase letters or digits (", dVarJ.isEmpty() ? z7.d.J(strQ3.length(), " characters") : strQ3.length() + " characters, with " + p52.b2.C9(dVarJ, null, null, null, null, 63), "). Check the code that posts download notifications.")), null, null, 7);
                                strL = null;
                            }
                            if (strL != null) {
                                cgVar = new cg(pjVar, i, strL, pkVarB, strQ);
                            } else {
                                cgVar = null;
                            }
                        } else {
                            cgVar = null;
                        }
                    }
                } else {
                    cgVar = null;
                }
            }
            if (cgVar != null) {
                b1Var.L(cgVar, new c68.b9(strN, null));
            }
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        char c;
        String str;
        String lowerCase;
        k kVar;
        String strName;
        g62.c cVar;
        int i;
        super.onCreate(bundle);
        Uri data = getIntent().getData();
        String type = getIntent().getType();
        Intent intent = getIntent();
        intent.getClass();
        if (q.H(g28.c.Q(intent, "com.anthropic.claude.filedownload.extra.NOTIFICATION"), "READY_TO_SAVE")) {
            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
            if (launchIntentForPackage == null) {
                p99.d.Q("Required value was null.");
                return;
            }
            Intent intentAddFlags = launchIntentForPackage.setPackage(null).addFlags(2097152);
            intentAddFlags.getClass();
            w.BS(this, intentAddFlags);
            D(2, g16.q.C);
        } else if (data == null || type == null) {
            g59.b1 b1Var = g59.b1.B;
            g59.b1.K(z.CH, "Download notification tapped without its file", new b2[0], null, null, 56);
        } else {
            m mVar = g16.q.C;
            k64.k kVar2 = k64.k.CG;
            n nVar = mVar != null ? (n) mVar.J().J(n.class, null) : null;
            Intent intentAddFlags2 = new Intent("android.intent.action.VIEW").setDataAndType(data, type).addFlags(268435457);
            intentAddFlags2.getClass();
            try {
                try {
                    if (l.L(data, this) && C(mVar)) {
                        if (nVar != null) {
                            cf.CK(nVar, R.string._0_resource_name_obfuscated_res_0x7f1428db, null, kVar2, null, false, 26);
                        }
                        i = 4;
                    } else {
                        try {
                            try {
                                startActivity(intentAddFlags2);
                                i = 2;
                            } catch (ActivityNotFoundException unused) {
                                startActivity(k28.b.R(this, data, type, l.L(data, this), null));
                                if (nVar != null) {
                                    cf.CK(nVar, R.string._0_resource_name_obfuscated_res_0x7f1428da, null, kVar2, null, false, 26);
                                }
                                i = 3;
                            }
                        } catch (SecurityException e) {
                            e = e;
                            c = 2;
                            String strW = j1.W(data);
                            String strB4 = i3.b.B4(e);
                            StringBuilder sbP = fn.P("Download notification: file no longer readable: mimeType=", type, ", uriAuthority=", strW, ", cause=");
                            sbP.append(strB4);
                            SilentException silentException = new SilentException(sbP.toString());
                            ContentResolver contentResolver = getApplicationContext().getContentResolver();
                            Intent intent2 = getIntent();
                            intent2.getClass();
                            if (!g28.c.R(intent2, "com.anthropic.claude.filedownload.extra.POSTED_AT")) {
                                intent2 = null;
                            }
                            Long lValueOf = intent2 != null ? Long.valueOf(g28.c.J(intent2, "com.anthropic.claude.filedownload.extra.POSTED_AT", 0L)) : null;
                            Long lValueOf2 = null;
                            if (mVar != null && (cVar = (g62.c) mVar.J().J(g62.c.class, null)) != null) {
                                lValueOf2 = Long.valueOf(cVar.D());
                            }
                            pk pkVarB = B();
                            if (c == 1) {
                                str = "VIEWER";
                            } else {
                                if (c != 2) {
                                    throw null;
                                }
                                str = "SHARE_SHEET";
                            }
                            Locale locale = Locale.ROOT;
                            String lowerCase2 = str.toLowerCase(locale);
                            lowerCase2.getClass();
                            k kVar3 = new k("download_refused_start", lowerCase2);
                            if (pkVarB == null || (strName = pkVarB.name()) == null) {
                                lowerCase = "unknown";
                            } else {
                                lowerCase = strName.toLowerCase(locale);
                                lowerCase.getClass();
                            }
                            k kVar4 = new k("download_tap_source", lowerCase);
                            int i24 = cd.C;
                            if (lValueOf == null) {
                                kVar = new k("posted_age_unknown", "not_recorded");
                            } else if (lValueOf2 == null) {
                                kVar = new k("posted_age_unknown", "no_clock");
                            } else if (lValueOf2.longValue() < lValueOf.longValue()) {
                                kVar = new k("posted_age_unknown", "clock_moved_back");
                            } else {
                                p80.h hVar = j.CG;
                                kVar = new k("posted_minutes_ago", Long.valueOf(j.B6(p80.l.X(lValueOf2.longValue() - lValueOf.longValue(), p80.m.MILLISECONDS), p80.m.MINUTES)));
                            }
                            Map mapBC = bk.BC(kVar3, kVar4, kVar);
                            g12.b bVar = mVar != null ? (g12.b) mVar.J().J(g12.b.class, null) : null;
                            g12.j jVar = mVar != null ? (g12.j) mVar.J().J(g12.j.class, null) : null;
                            if (bVar == null || jVar == null) {
                                j1.B6(silentException, mapBC, 0, nVar);
                            } else {
                                p90.b9.BF(bVar, jVar.C(), 0, new cm((Object) silentException, (Object) mapBC, (Object) contentResolver, (Object) data, (Object) nVar, (byte) 22), 2);
                            }
                            i = 4;
                        }
                    }
                } catch (SecurityException e14) {
                    e = e14;
                    c = 1;
                }
            } catch (Exception e97) {
                String strW2 = j1.W(data);
                String strB5 = i3.b.B4(e97);
                StringBuilder sbP2 = fn.P("Download notification: failed to open or share the file: mimeType=", type, ", uriAuthority=", strW2, ", cause=");
                sbP2.append(strB5);
                SilentException.B(new SilentException(sbP2.toString()), null, null, 7);
                if (nVar != null) {
                    cf.CK(nVar, R.string._0_resource_name_obfuscated_res_0x7f1428db, null, kVar2, null, false, 26);
                }
            }
            D(i, mVar);
        }
        finish();
    }
}
