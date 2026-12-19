package com.anthropic.claude.artifact.navigation;

import com.anthropic.router.model.Destination;
import d68.c2;
import d68.fc;
import d68.gl;
import e57.j;
import g51.c;
import j67.b;
import k58.bm;
import k58.bn;

/* JADX INFO: loaded from: classes.dex */
public final class ArtifactDetailPage extends c implements Destination, bn, bm {
    public static final String a = "com.anthropic.claude.artifact.navigation.ArtifactDetailPage\nlink\ntitle\nisOwn\nc:#0:?T:Z";
    public final d68.bm B;
    public final String C;
    public final boolean D;

    public ArtifactDetailPage(d68.bm bmVar, String str, boolean z) {
        this.B = bmVar;
        this.C = str;
        this.D = z;
    }

    public static Object a(int i, Object obj) {
        return d68.bn.B;
    }

    @Override // g32.j
    public final int B() {
        return 3;
    }

    public final gl B38() {
        return new gl(new fc(this.C, this.B, null, null, 28), new c2(this.D), null, false, false, false, null, null, 2097148);
    }

    @Override // com.anthropic.router.model.Destination
    public final l04.c CT() {
        return b.CH;
    }

    @Override // k58.bm
    public final Object Q8() {
        return k32.c2.B(this.B.ZL());
    }

    @Override // com.anthropic.router.model.Destination
    public final Object getKey() {
        return this.B.B48();
    }

    public final String toString() {
        d68.bm bmVar = this.B;
        boolean z = this.C != null;
        boolean z8 = this.D;
        StringBuilder sb = new StringBuilder("ArtifactDetailPage(link=");
        sb.append(bmVar);
        sb.append(", hasTitle=");
        sb.append(z);
        sb.append(", isOwn=");
        return j.D(sb, z8, ")");
    }
}
