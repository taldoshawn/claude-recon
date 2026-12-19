package com.anthropic.claude.project.details;

import com.anthropic.claude.core.logging.EmptyDestination;
import g32.j;

/* JADX INFO: loaded from: classes5.dex */
public interface ProjectDetailsDialogDestination extends j {
    public static final Archive B = null;
    public static final ChangeVisibility C = null;
    public static final Delete D = null;
    public static final Dismissed F = null;
    public static final EditDetails G = null;
    public static final String a = "com.anthropic.claude.project.details.ProjectDetailsDialogDestination\nsm0m1m2m3m4";

    public static final class Archive extends g51.c implements ProjectDetailsDialogDestination {
        public static final String a = "com.anthropic.claude.project.details.ProjectDetailsDialogDestination.Archive\nprojectName\nc:T";
        public final String B;

        public Archive(String str) {
            this.B = str;
        }
    }

    public static final class ChangeVisibility extends g51.b implements ProjectDetailsDialogDestination {
        public static final ChangeVisibility INSTANCE = new ChangeVisibility(1816793397, "ChangeVisibility");
        public static final String a = "com.anthropic.claude.project.details.ProjectDetailsDialogDestination.ChangeVisibility\no";
    }

    public static final class Delete extends g51.c implements ProjectDetailsDialogDestination {
        public static final String a = "com.anthropic.claude.project.details.ProjectDetailsDialogDestination.Delete\nprojectName\nc:T";
        public final String B;

        public Delete(String str) {
            this.B = str;
        }
    }

    public static final class Dismissed extends g51.b implements ProjectDetailsDialogDestination, EmptyDestination {
        public static final Dismissed INSTANCE = new Dismissed(732713398, "Dismissed");
        public static final String a = "com.anthropic.claude.project.details.ProjectDetailsDialogDestination.Dismissed\no";
    }

    public static final class EditDetails extends g51.b implements ProjectDetailsDialogDestination {
        public static final EditDetails INSTANCE = new EditDetails(280107685, "EditDetails");
        public static final String a = "com.anthropic.claude.project.details.ProjectDetailsDialogDestination.EditDetails\no";
    }

    @Override // g32.j
    default int B() {
        return 3;
    }
}
