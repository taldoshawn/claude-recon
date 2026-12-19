package com.anthropic.claude.artifact.navigation;

import d68.gl;
import d68.jd;
import d74.b2;
import d74.b3;
import g51.c;
import l04.d0;

/* JADX INFO: loaded from: classes3.dex */
public final class ArtifactLinkHint extends c implements d0 {
    public final b3 B;
    public final boolean C;
    public final jd D;
    public final gl F;

    public ArtifactLinkHint(b3 b3Var, boolean z, jd jdVar, gl glVar) {
        this.B = b3Var;
        this.C = z;
        this.D = jdVar;
        this.F = glVar;
    }

    public static ArtifactLinkHint B38(ArtifactLinkHint artifactLinkHint, b2 b2Var, jd jdVar, gl glVar, int i) {
        b3 b3Var = b2Var;
        if ((i & 1) != 0) {
            b3Var = artifactLinkHint.B;
        }
        boolean z = (i & 2) != 0 ? artifactLinkHint.C : true;
        if ((i & 4) != 0) {
            jdVar = artifactLinkHint.D;
        }
        if ((i & 8) != 0) {
            glVar = artifactLinkHint.F;
        }
        return new ArtifactLinkHint(b3Var, z, jdVar, glVar);
    }

    public final b3 B39() {
        return this.B;
    }

    public final gl B40() {
        return this.F;
    }

    public /* synthetic */ ArtifactLinkHint(b3 b3Var) {
        this(b3Var, false, null, null);
    }
}
