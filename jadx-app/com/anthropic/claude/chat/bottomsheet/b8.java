package com.anthropic.claude.chat.bottomsheet;

import d98.b75;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b8 {
    public static final void B(l08.j jVar) {
        jVar.H(new e00.bl((byte) 7), new b75(new ChatScreenFileSheetDestination[]{ChatScreenFileSheetDestination.Closed.INSTANCE}, (byte) 20));
    }

    public static final boolean C(ChatScreenFileSheetDestination chatScreenFileSheetDestination) {
        if ((chatScreenFileSheetDestination instanceof ChatScreenFileSheetDestination.SentPdf) || (chatScreenFileSheetDestination instanceof ChatScreenFileSheetDestination.SentBlob)) {
            return true;
        }
        if (chatScreenFileSheetDestination instanceof ChatScreenFileSheetDestination.OfficeFile) {
            return ((ChatScreenFileSheetDestination.OfficeFile) chatScreenFileSheetDestination).B38() == null;
        }
        if (chatScreenFileSheetDestination.equals(ChatScreenFileSheetDestination.Closed.INSTANCE) || (chatScreenFileSheetDestination instanceof ChatScreenFileSheetDestination.TextFile) || (chatScreenFileSheetDestination instanceof ChatScreenFileSheetDestination.Pdf) || (chatScreenFileSheetDestination instanceof ChatScreenFileSheetDestination.Media) || (chatScreenFileSheetDestination instanceof ChatScreenFileSheetDestination.SheetBesideTheChat)) {
            return false;
        }
        o80.k.X();
        return false;
    }
}
