package com.anthropic.claude.project.details.custominstructions;

import com.anthropic.claude.core.logging.EmptyDestination;
import p70.q;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CustomInstructionsDialogRoute implements g32.j {
    public static final Closed B = null;
    public static final EditCustomInstructions C = null;
    public static final ReadCustomInstructions D = null;
    public static final String a = "com.anthropic.claude.project.details.custominstructions.CustomInstructionsDialogRoute\nsm0m1m2";

    public static final class Closed extends CustomInstructionsDialogRoute implements EmptyDestination {
        public static final Closed INSTANCE = new Closed();
        public static final String a = "com.anthropic.claude.project.details.custominstructions.CustomInstructionsDialogRoute.Closed\no";

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Closed);
        }

        public final int hashCode() {
            return 807123397;
        }

        public final String toString() {
            return "Closed";
        }
    }

    public static final class EditCustomInstructions extends CustomInstructionsDialogRoute {
        public static final String a = "com.anthropic.claude.project.details.custominstructions.CustomInstructionsDialogRoute.EditCustomInstructions\nprojectId\nc:VÏÐ";
        public final String B;

        public EditCustomInstructions(String str) {
            this.B = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof EditCustomInstructions) && q.H(this.B, ((EditCustomInstructions) obj).B);
        }

        public final int hashCode() {
            return this.B.hashCode();
        }
    }

    public static final class ReadCustomInstructions extends CustomInstructionsDialogRoute {
        public static final ReadCustomInstructions INSTANCE = new ReadCustomInstructions();
        public static final String a = "com.anthropic.claude.project.details.custominstructions.CustomInstructionsDialogRoute.ReadCustomInstructions\no";

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ReadCustomInstructions);
        }

        public final int hashCode() {
            return 1070728773;
        }

        public final String toString() {
            return "ReadCustomInstructions";
        }
    }

    @Override // g32.j
    public final int B() {
        return 3;
    }
}
