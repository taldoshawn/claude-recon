package com.anthropic.claude.firebase.fcm;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import b70.j;
import c08.z;
import com.anthropic.claude.core.telemetry.SilentException;
import d54.ss;
import g16.p;
import g29.d;
import g59.b1;
import h01.bz;
import h02.g;
import h43.bh;
import h44.t;
import h45.w;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import k32.c;
import m90.jk;
import o09.m;
import p52.v;
import p58.f;
import p59.b;
import p90.b9;

/* JADX INFO: loaded from: classes5.dex */
public final class PushTokenDeleteWorker extends CoroutineWorker implements p {
    public PushTokenDeleteWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.CoroutineWorker
    public final Object H(f fVar) {
        return L(new bh(this, (j) fVar, (byte) 2));
    }

    public final Object L(bh bhVar) {
        int i = this.CG.F;
        Object obj = bhVar.CG;
        try {
            if (bhVar.CH) {
                p51.j.F(obj);
            } else {
                p51.j.F(obj);
                if (M()) {
                    return z.C();
                }
                if (((d) p.J().J().G(d.class, null)).C().B) {
                    g.C1(this.CF);
                    return z.C();
                }
                m mVarB = ((w) p.J().J().G(w.class, null)).B();
                bhVar.CH = true;
                Object objBK = jk.BK(mVarB, null, bhVar);
                b bVar = b.CF;
                if (objBK == bVar) {
                    return bVar;
                }
            }
            b1 b1Var = b1.B;
            Map mapSingletonMap = Collections.singletonMap("attempt", new Integer(i));
            mapSingletonMap.getClass();
            b1.V("push_token_delete.retry_succeeded", mapSingletonMap);
            if (M()) {
                ((t) ((i92.d) p.J().J().G(i92.d.class, null))).G();
            }
            return z.C();
        } catch (Exception e) {
            b9.X(bhVar.getContext());
            if (i < 9) {
                return new c08.w();
            }
            SilentException.B(new SilentException(ss.N("FCM token deletion failed on every retry (", i3.b.B4(e), "); the signed-out account's pushes may still arrive")), g59.z.CG, v.S("fcm_token_deletion_given_up"), 2);
            return new c08.v();
        }
    }

    public final boolean M() {
        g56.g gVar = (g56.g) ss.H(g56.g.class, null);
        h45.b1 b1VarBM = bz.BM(this, "PushAccountVeto could not be built or threw in the FCM token delete job; a saved account counted as refused, so it may get no pushes until the app is opened");
        g56.b9 b9Var = (g56.b9) gVar;
        LinkedHashSet linkedHashSetW = b9Var.W();
        if (linkedHashSetW.isEmpty()) {
            return b1VarBM == null && b9Var.B5("");
        }
        if (!linkedHashSetW.isEmpty()) {
            Iterator it = linkedHashSetW.iterator();
            while (it.hasNext()) {
                String str = ((c) it.next()).B;
                if (b1VarBM == null || !b1VarBM.B()) {
                }
            }
        }
    }
}
