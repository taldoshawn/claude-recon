package com.anthropic.claude.chat.bottomsheet;

import c70.pk;
import com.anthropic.claude.core.logging.EmptyDestination;

/* JADX INFO: loaded from: classes.dex */
public interface ChatScreenArtifactSheetDestination extends g32.j {
    public static final Closed B = null;
    public static final ViewArtifact C = null;
    public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenArtifactSheetDestination\nsm0m1";

    public static final class Closed extends g51.b implements ChatScreenArtifactSheetDestination, EmptyDestination {
        public static final Closed INSTANCE = new Closed(1076504134, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenArtifactSheetDestination.Closed\no";

        @Override // g51.b
        public final String toString() {
            return "Closed";
        }
    }

    @Override // g32.j
    default int B() {
        return 1;
    }

    public static final class ViewArtifact implements ChatScreenArtifactSheetDestination, l07.f {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenArtifactSheetDestination.ViewArtifact\nparams\nfallbackSheet\nopenedFrom\ncopyNumber\nsource\nc:Mn?Mn?MzI:?M";
        public final d77.m B;
        public final ChatScreenModalBottomSheetDestination C;
        public final pk D;
        public final int F;
        public final c70.cp G;

        public /* synthetic */ ViewArtifact(d77.m mVar, ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination, pk pkVar, int i, c70.cp cpVar, int i24) {
            this(mVar, (i24 & 2) != 0 ? null : chatScreenModalBottomSheetDestination, (i24 & 4) != 0 ? null : pkVar, (i24 & 8) != 0 ? 0 : i, cpVar);
        }

        public static ViewArtifact C(ViewArtifact viewArtifact, d77.m mVar, int i) {
            if ((i & 1) != 0) {
                mVar = viewArtifact.B;
            }
            return new ViewArtifact(mVar, viewArtifact.C, viewArtifact.D, (i & 8) != 0 ? viewArtifact.F : 0, viewArtifact.G);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ViewArtifact)) {
                return false;
            }
            ViewArtifact viewArtifact = (ViewArtifact) obj;
            return p70.q.H(this.B, viewArtifact.B) && p70.q.H(this.C, viewArtifact.C) && this.D == viewArtifact.D && this.F == viewArtifact.F;
        }

        public final int hashCode() {
            int iHashCode = this.B.hashCode() * 31;
            ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination = this.C;
            int iHashCode2 = (iHashCode + (chatScreenModalBottomSheetDestination != null ? chatScreenModalBottomSheetDestination.hashCode() : 0)) * 31;
            pk pkVar = this.D;
            return ((iHashCode2 + (pkVar != null ? pkVar.hashCode() : 0)) * 31) + this.F;
        }

        public ViewArtifact(d77.m mVar, ChatScreenModalBottomSheetDestination chatScreenModalBottomSheetDestination, pk pkVar, int i, c70.cp cpVar) {
            this.B = mVar;
            this.C = chatScreenModalBottomSheetDestination;
            this.D = pkVar;
            this.F = i;
            this.G = cpVar;
        }
    }
}
