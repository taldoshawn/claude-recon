package com.anthropic.claude.chat.dialogs;

import com.anthropic.claude.core.logging.EmptyDestination;
import com.anthropic.claude.core.logging.UntrackedDestination;
import d77.s;
import g32.j;
import k26.bl;

/* JADX INFO: loaded from: classes.dex */
public interface ChatScreenDialog extends j {
    public static final Delete B = null;
    public static final Dismissed C = null;
    public static final EndIncognitoChat D = null;
    public static final MoveVoiceCallHere F = null;
    public static final Rename G = null;
    public static final SaveIncognitoChat H = null;
    public static final ShareArtifact J = null;
    public static final StopResearch K = null;
    public static final Unasked L = null;
    public static final VoiceShortcut M = null;
    public static final String a = "com.anthropic.claude.chat.dialogs.ChatScreenDialog\nsm0m1m2m3m4m5m6m7m8m9";

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Delete extends g51.b implements ChatScreenDialog {
        public static final Delete INSTANCE = new Delete(477638229, "Delete");
        public static final String a = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.Delete\no";
    }

    public static final class Dismissed extends g51.b implements ChatScreenDialog, EmptyDestination {
        public static final Dismissed INSTANCE = new Dismissed(612099007, null);
        public static final String a = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.Dismissed\no";

        @Override // g51.b
        public final String toString() {
            return "Dismissed";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class MoveVoiceCallHere extends g51.b implements ChatScreenDialog {
        public static final MoveVoiceCallHere INSTANCE = new MoveVoiceCallHere(-422777979, "MoveVoiceCallHere");
        public static final String a = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.MoveVoiceCallHere\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Rename extends g51.b implements ChatScreenDialog {
        public static final Rename INSTANCE = new Rename(878501864, "Rename");
        public static final String a = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.Rename\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SaveIncognitoChat extends g51.b implements ChatScreenDialog, UntrackedDestination {
        public static final SaveIncognitoChat INSTANCE = new SaveIncognitoChat(-1763299139, "SaveIncognitoChat");
        public static final String a = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.SaveIncognitoChat\no";
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class ShareArtifact extends g51.c implements ChatScreenDialog {
        public static final String a = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.ShareArtifact\nparams\nc:M";
        public final s B;

        public ShareArtifact(s sVar) {
            this.B = sVar;
        }

        public final s B38() {
            return this.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class StopResearch extends g51.b implements ChatScreenDialog {
        public static final StopResearch INSTANCE = new StopResearch(943590631, "StopResearch");
        public static final String a = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.StopResearch\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Unasked extends g51.b implements ChatScreenDialog {
        public static final Unasked INSTANCE = new Unasked(77488757, "Unasked");
        public static final String a = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.Unasked\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class VoiceShortcut extends g51.b implements ChatScreenDialog {
        public static final VoiceShortcut INSTANCE = new VoiceShortcut(249099182, "VoiceShortcut");
        public static final String a = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.VoiceShortcut\no";
    }

    @Override // g32.j
    default int B() {
        return 1;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class EndIncognitoChat extends g51.c implements ChatScreenDialog {
        public static final String a = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.EndIncognitoChat\nvia\nswitch\nmore\nc:Mn?MzI";
        public final b B;
        public final bl C;
        public final int D;

        public EndIncognitoChat(b bVar, bl blVar, int i) {
            this.B = bVar;
            this.C = blVar;
            this.D = i;
        }

        public final int B38() {
            return this.D;
        }

        public final bl B39() {
            return this.C;
        }

        public final b B40() {
            return this.B;
        }

        public /* synthetic */ EndIncognitoChat(b bVar) {
            this(bVar, null, 0);
        }
    }
}
