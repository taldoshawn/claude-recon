package com.anthropic.claude.chat.bottomsheet;

import com.anthropic.claude.core.logging.EmptyDestination;

/* JADX INFO: loaded from: classes.dex */
public interface ChatScreenFileSheetDestination extends g32.j {
    public static final Closed B = null;
    public static final Media C = null;
    public static final b3 D = null;
    public static final OfficeFile F = null;
    public static final TextFile G = null;
    public static final Pdf H = null;
    public static final SentBlob J = null;
    public static final b4 K = null;
    public static final SentPdf L = null;
    public static final b5 M = null;
    public static final SessionEdits N = null;
    public static final b6 P = null;
    public static final ViewCollapsedTools Q = null;
    public static final b7 R = null;
    public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination\nsm0m1=m2m3m4m5m6=m7m8=m9m:=m;m<=m=";

    public static final class Closed extends g51.b implements ChatScreenFileSheetDestination, EmptyDestination {
        public static final Closed INSTANCE = new Closed(1993139676, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.Closed\no";

        @Override // g51.b
        public final String toString() {
            return "Closed";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Media extends g51.c implements ChatScreenFileSheetDestination, l07.f {
        public static final /* synthetic */ int JX = 0;
        public final ChatScreenModalBottomSheetDestination.PreviewMedia B;

        public Media(ChatScreenModalBottomSheetDestination.PreviewMedia previewMedia) {
            this.B = previewMedia;
        }

        public final ChatScreenModalBottomSheetDestination.PreviewMedia B38() {
            return this.B;
        }

        @Override // l07.f
        public final boolean CZ() {
            return true;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface OpenFile extends ChatScreenFileSheetDestination, l07.f {
        public static final OfficeFile B = null;
        public static final TextFile C = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.OpenFile\nsm0m1";

        k26.bb BW();

        @Override // l07.f
        default boolean CZ() {
            return true;
        }

        String HX();

        boolean VZ();

        String WQ();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Pdf extends g51.c implements ChatScreenFileSheetDestination, l07.f {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.Pdf\nallowDownload\nfile\nczZ:M";
        public final boolean B;
        public final d73.h C;

        public Pdf(d73.h hVar, boolean z) {
            this.B = z;
            this.C = hVar;
        }

        public final d73.h BW() {
            return this.C;
        }

        @Override // l07.f
        public final boolean CZ() {
            return true;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SentBlob extends g51.c implements ChatScreenFileSheetDestination, l07.f {
        public static final /* synthetic */ int JX = 0;
        public final ChatScreenModalBottomSheetDestination.PreviewBlob B;

        public SentBlob(ChatScreenModalBottomSheetDestination.PreviewBlob previewBlob) {
            this.B = previewBlob;
        }

        public final ChatScreenModalBottomSheetDestination.PreviewBlob B38() {
            return this.B;
        }

        @Override // l07.f
        public final boolean CZ() {
            return true;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class SentPdf extends g51.c implements ChatScreenFileSheetDestination, l07.f {
        public static final /* synthetic */ int JX = 0;
        public final ChatScreenModalBottomSheetDestination.PreviewDocument B;

        public SentPdf(ChatScreenModalBottomSheetDestination.PreviewDocument previewDocument) {
            this.B = previewDocument;
        }

        public final ChatScreenModalBottomSheetDestination.PreviewDocument B38() {
            return this.B;
        }

        @Override // l07.f
        public final boolean CZ() {
            return true;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SessionEdits extends g51.c implements SheetBesideTheChat {
        public static final /* synthetic */ int JX = 0;
        public final ChatScreenModalBottomSheetDestination.SessionEdits B;

        public SessionEdits(ChatScreenModalBottomSheetDestination.SessionEdits sessionEdits) {
            this.B = sessionEdits;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface SheetBesideTheChat extends ChatScreenFileSheetDestination {
        public static final SessionEdits B = null;
        public static final b6 C = null;
        public static final ViewCollapsedTools D = null;
        public static final b7 F = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.SheetBesideTheChat\nsm0=m1m2=m3";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ViewCollapsedTools extends g51.c implements SheetBesideTheChat {
        public final ChatScreenModalBottomSheetDestination.ViewCollapsedTools B;

        public ViewCollapsedTools(ChatScreenModalBottomSheetDestination.ViewCollapsedTools viewCollapsedTools) {
            this.B = viewCollapsedTools;
        }

        public final ChatScreenModalBottomSheetDestination.ViewCollapsedTools B38() {
            return this.B;
        }
    }

    @Override // g32.j
    default int B() {
        return 1;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class OfficeFile extends g51.c implements OpenFile {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.OfficeFile\nfile\nbytes\ndownloadableReplyFile\ndownloadPath\nclaudeFile\nfollowedDocument\nc:M:MzZnVä?æn?Mn?T";
        public final k26.bb B;
        public final h34.w C;
        public final boolean D;
        public final String F;
        public final d73.h G;
        public final String H;

        public OfficeFile(k26.bb bbVar, h34.w wVar, boolean z, String str, d73.h hVar, String str2) {
            this.B = bbVar;
            this.C = wVar;
            this.D = z;
            this.F = str;
            this.G = hVar;
            this.H = str2;
        }

        public final d73.h B38() {
            return this.G;
        }

        @Override // com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.OpenFile
        public final k26.bb BW() {
            return this.B;
        }

        @Override // com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.OpenFile
        public final String HX() {
            return this.F;
        }

        @Override // com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.OpenFile
        public final boolean VZ() {
            return this.D;
        }

        @Override // com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.OpenFile
        public final String WQ() {
            return this.H;
        }

        public /* synthetic */ OfficeFile(k26.bb bbVar, h34.w wVar, String str) {
            this(bbVar, wVar, false, str, null, null);
        }

        public /* synthetic */ OfficeFile(k26.bb bbVar, h34.w wVar, boolean z, String str, d73.h hVar, String str2, int i) {
            this(bbVar, wVar, z, str, hVar, str2);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class TextFile extends g51.c implements OpenFile {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.TextFile\nfile\ndownloadableReplyFile\ndownloadPath\nclaudeFile\nfollowedDocument\nc:MzZnVä?æn?Mn?T";
        public final k26.bb B;
        public final boolean C;
        public final String D;
        public final d73.h F;
        public final String G;

        public TextFile(k26.bb bbVar, boolean z, String str, d73.h hVar, String str2) {
            this.B = bbVar;
            this.C = z;
            this.D = str;
            this.F = hVar;
            this.G = str2;
        }

        public static TextFile B38(TextFile textFile, k26.bb bbVar, String str, d73.h hVar) {
            boolean z = textFile.C;
            String str2 = textFile.G;
            textFile.getClass();
            return new TextFile(bbVar, z, str, hVar, str2);
        }

        public final d73.h B39() {
            return this.F;
        }

        @Override // com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.OpenFile
        public final k26.bb BW() {
            return this.B;
        }

        @Override // com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.OpenFile
        public final String HX() {
            return this.D;
        }

        @Override // com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.OpenFile
        public final boolean VZ() {
            return this.C;
        }

        @Override // com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.OpenFile
        public final String WQ() {
            return this.G;
        }

        public /* synthetic */ TextFile(k26.bb bbVar, boolean z, String str, d73.h hVar, String str2, int i) {
            this(bbVar, z, str, hVar, str2);
        }
    }
}
