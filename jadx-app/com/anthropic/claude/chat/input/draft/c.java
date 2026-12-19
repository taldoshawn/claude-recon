package com.anthropic.claude.chat.input.draft;

import g51.n;
import kotlinx.serialization.json.JsonDecodingException;
import m90.jk;
import m90.l2;
import p70.b6;
import q09.d;
import q41.bf;
import q41.bh;
import q41.bj;
import q41.g;
import q41.j;
import q41.w;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c {
    public static Object B(w wVar, bf bfVar, q14.c cVar, n nVar) throws Throwable {
        Object objP;
        bj bjVar = new bj(wVar.BX(bfVar));
        try {
            try {
                objP = l2.P(cVar, nVar, new j(bjVar, (byte) 1));
                try {
                    bjVar.close();
                    th = null;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                objP = null;
                try {
                    bjVar.close();
                } catch (Throwable th3) {
                    l58.b.C(th, th3);
                }
            }
            if (th == null) {
                return objP;
            }
            throw th;
        } catch (JsonDecodingException e) {
            Throwable cause = e.getCause();
            if (cause != null) {
                throw cause;
            }
            throw e;
        }
    }

    public static Long C(long j, q14.c cVar, d dVar, Object obj) throws Exception {
        Throwable th;
        b6 b6Var = new b6();
        try {
            bh bhVar = new bh(new b(new g(), b6Var, j));
            try {
                jk.BP(cVar, dVar, obj, bhVar);
                try {
                    bhVar.close();
                    th = null;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                try {
                    bhVar.close();
                } catch (Throwable th4) {
                    l58.b.C(th3, th4);
                }
                th = th3;
            }
            if (th == null) {
                return Long.valueOf(b6Var.CF);
            }
            throw th;
        } catch (Exception e) {
            if ((e instanceof StreamedJsonFile$OverTheLimit) || (e.getCause() instanceof StreamedJsonFile$OverTheLimit)) {
                return null;
            }
            throw e;
        }
    }

    public static void D(w wVar, bf bfVar, q14.c cVar, d dVar, Object obj) throws Throwable {
        bh bhVar = new bh(wVar.BV(bfVar, false));
        try {
            jk.BP(cVar, dVar, obj, bhVar);
            try {
                bhVar.close();
                th = null;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                bhVar.close();
            } catch (Throwable th3) {
                l58.b.C(th, th3);
            }
        }
        if (th != null) {
            throw th;
        }
    }
}
