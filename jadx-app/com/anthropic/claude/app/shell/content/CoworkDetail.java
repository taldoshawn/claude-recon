package com.anthropic.claude.app.shell.content;

import k32.fq;

/* JADX INFO: loaded from: classes.dex */
public interface CoworkDetail extends CoworkPage {
    public static final CoworkScheduledTask B = null;
    public static final CoworkScheduledTaskHistory C = null;
    public static final String a = "com.anthropic.claude.app.shell.content.CoworkDetail\nsm0m1";

    public static final class CoworkScheduledTask extends g51.c implements CoworkDetail {
        public static final String a = "cowork/ClaudeAppDestination.Detail.CoworkScheduledTask\ntriggerId\ntaskName\nc:Vîï:T";
        public final String B;
        public final String C;

        public CoworkScheduledTask(String str, String str2) {
            this.B = str;
            this.C = str2;
        }

        @Override // com.anthropic.router.model.Destination
        public final Object getKey() {
            return fq.B(this.B);
        }
    }

    public static final class CoworkScheduledTaskHistory extends g51.c implements CoworkDetail {
        public static final String a = "cowork/ClaudeAppDestination.Detail.CoworkScheduledTaskHistory\ntriggerId\nc:Vîï";
        public final String B;

        public CoworkScheduledTaskHistory(String str) {
            this.B = str;
        }
    }

    @Override // com.anthropic.router.model.Destination
    default int BD() {
        return 2;
    }
}
