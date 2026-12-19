package com.anthropic.claude.artifact.navigation;

import com.anthropic.router.model.Destination;
import g51.b;
import k58.d0;
import k58.l;
import l04.c;

/* JADX INFO: loaded from: classes.dex */
public final class ArtifactGallery extends b implements Destination, l, d0 {
    public static final ArtifactGallery INSTANCE = new ArtifactGallery(-1955672447, null);
    public static final String a = "com.anthropic.claude.artifact.navigation.ArtifactGallery\no";

    @Override // g32.j
    public final int B() {
        return 3;
    }

    @Override // com.anthropic.router.model.Destination
    public final int BD() {
        return 1;
    }

    @Override // com.anthropic.router.model.Destination
    public final c CT() {
        return j67.b.CH;
    }

    @Override // com.anthropic.router.model.Destination
    public final boolean VM() {
        return true;
    }

    @Override // g51.b
    public final String toString() {
        return "ArtifactGallery";
    }
}
