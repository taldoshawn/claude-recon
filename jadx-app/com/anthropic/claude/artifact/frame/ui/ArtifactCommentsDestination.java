package com.anthropic.claude.artifact.frame.ui;

import com.anthropic.claude.core.logging.EmptyDestination;
import d64.bk;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes3.dex */
public interface ArtifactCommentsDestination extends g32.j {

    public static final class ArtifactCommentDraft extends g51.c implements ArtifactCommentsDestination {
        public final bk B;

        public ArtifactCommentDraft(bk bkVar) {
            this.B = bkVar;
        }

        @Override // g32.j
        public final /* bridge */ int B() {
            return 3;
        }
    }

    public static final class ArtifactComments extends g51.b implements ArtifactCommentsDestination {
        public static final ArtifactComments CH = new ArtifactComments(1631967594, "ArtifactComments");

        @Override // g32.j
        public final /* bridge */ int B() {
            return 3;
        }
    }

    public static final class Dismissed extends g51.b implements ArtifactCommentsDestination, EmptyDestination {
        public static final Dismissed CH = new Dismissed(645459365, "Dismissed");

        @Override // g32.j
        public final /* bridge */ int B() {
            return 3;
        }
    }
}
