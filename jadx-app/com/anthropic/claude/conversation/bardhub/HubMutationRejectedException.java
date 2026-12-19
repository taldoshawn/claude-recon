package com.anthropic.claude.conversation.bardhub;

import c61.b7;
import c61.bn0;
import c61.bx4;
import c61.cb8;
import c61.dt2;
import f63.m;
import p52.d;
import p70.q;

/* JADX INFO: loaded from: classes5.dex */
public final class HubMutationRejectedException extends Exception {
    public final cb8 CF;

    public HubMutationRejectedException(cb8 cb8Var) {
        this.CF = cb8Var;
    }

    public final cb8 B() {
        return this.CF;
    }

    public final m C() {
        Object next;
        dt2 dt2Var = this.CF.CK;
        String str = dt2Var != null ? dt2Var.CK : null;
        d dVar = new d(m.CK, (byte) 0);
        do {
            next = null;
            if (!dVar.hasNext()) {
                break;
            }
            next = dVar.next();
        } while (!((m) next).CF.equals(str));
        return (m) next;
    }

    public final boolean D() {
        b7 b7Var;
        dt2 dt2Var = this.CF.CK;
        bn0 bn0Var = null;
        if (dt2Var != null && (b7Var = dt2Var.JZ) != null) {
            bn0Var = b7Var.CK;
        }
        return bn0Var == bn0.KJ;
    }

    public final boolean F() {
        dt2 dt2Var = this.CF.CK;
        return q.H(dt2Var != null ? dt2Var.JX : null, new bx4());
    }

    public final boolean G() {
        dt2 dt2Var = this.CF.CK;
        return dt2Var != null && dt2Var.CN;
    }

    public final boolean H() {
        dt2 dt2Var = this.CF.CK;
        return q.H(dt2Var != null ? dt2Var.CK : null, "send_cancelled_by_user");
    }

    public final boolean J() {
        b7 b7Var;
        dt2 dt2Var = this.CF.CK;
        bn0 bn0Var = null;
        if (dt2Var != null && (b7Var = dt2Var.JZ) != null) {
            bn0Var = b7Var.CK;
        }
        if (bn0Var != bn0.KL) {
            return q.H(dt2Var != null ? dt2Var.CK : null, "ccrproxy_rewind_cancelled");
        }
        return true;
    }
}
