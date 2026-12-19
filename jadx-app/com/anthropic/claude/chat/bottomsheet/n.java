package com.anthropic.claude.chat.bottomsheet;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n {
    public static final d73.h B(ds dsVar) {
        ChatScreenFileSheetDestination.OpenFile openFileB = dsVar.B();
        if (!p70.q.H((ChatScreenFileSheetDestination.TextFile) openFileB, dsVar.F())) {
            openFileB = null;
        }
        ChatScreenFileSheetDestination.TextFile textFile = (ChatScreenFileSheetDestination.TextFile) openFileB;
        if (textFile != null) {
            return textFile.F;
        }
        return null;
    }
}
