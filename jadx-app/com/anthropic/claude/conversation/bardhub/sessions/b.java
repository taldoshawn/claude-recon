package com.anthropic.claude.conversation.bardhub.sessions;

import f60.hk;
import f60.hl;
import f60.hp;
import g59.m;
import i22.bl;
import p69.g;
import p70.n;
import p79.b5;
import p79.x;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b extends n implements g {
    @Override // p69.g
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final hp invoke(bl blVar) {
        ((c) this.receiver).getClass();
        String strD = blVar.D("Content-Type");
        String string = strD != null ? x.FG(x.F2(strD, ';', strD)).toString() : null;
        if (string == null) {
            string = "";
        }
        boolean zC5 = b5.C5(string, "image/", false);
        hk hkVar = hk.CH;
        if (!zC5 && !c.J.contains(string)) {
            c.D(new HubSessionImageReader$NoPictureInAnswer(), "not an image");
            return hkVar;
        }
        if (blVar.F2().CR(8388609L)) {
            c.C(new m("too large"), null);
            return hl.CH;
        }
        byte[] bArrDV = blVar.F2().DV();
        if (bArrDV.length != 0) {
            return c.B(bArrDV, string);
        }
        c.D(new HubSessionImageReader$NoPictureInAnswer(), "empty");
        return hkVar;
    }
}
