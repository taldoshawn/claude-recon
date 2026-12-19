package e66;

import c84.bn;
import c84.f;
import c84.h;
import d71.p7;
import e32.fs;
import f92.gt;
import k08.t;
import k08.v;
import p69.g;
import p93.p;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    static p B(c cVar, h hVar, String str, String str2, boolean z, bn bnVar, gt gtVar, g gVar, f93.d dVar, boolean z8, boolean z10, int i) {
        if ((i & 32) != 0) {
            gtVar = null;
        }
        if ((i & 128) != 0) {
            dVar = null;
        }
        if ((i & 512) != 0) {
            z8 = false;
        }
        if ((i & 1024) != 0) {
            z10 = false;
        }
        b bVar = (b) cVar;
        d dVar2 = bVar.B;
        String str3 = ((t) ((v) dVar2.B).B.get()).C;
        if (str3 == null) {
            str3 = null;
        }
        p7 p7Var = new p7(str3, bnVar, z8, z10, dVar2);
        return p93.v.BB(p93.v.H(p93.v.M(new fs(bVar, gtVar, z ? f.D("organizations/{organization}/chat_conversations/{chat}/retry_completion", str, str2, hVar, p7Var) : f.D("organizations/{organization}/chat_conversations/{chat}/completion", str, str2, hVar, p7Var), gVar, dVar, null)), Integer.MAX_VALUE), bVar.G.C());
    }
}
