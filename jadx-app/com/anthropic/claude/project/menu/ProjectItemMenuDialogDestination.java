package com.anthropic.claude.project.menu;

import com.anthropic.claude.core.logging.EmptyDestination;
import g32.j;

/* JADX INFO: loaded from: classes5.dex */
public interface ProjectItemMenuDialogDestination extends j {
    public static final Archive B = null;
    public static final ChangeVisibility C = null;
    public static final Delete D = null;
    public static final Dismissed F = null;
    public static final EditDetails G = null;
    public static final String a = "com.anthropic.claude.project.menu.ProjectItemMenuDialogDestination\nsm0m1m2m3m4";

    public static final class Archive extends g51.b implements ProjectItemMenuDialogDestination {
        public static final Archive INSTANCE = new Archive(1098768648, "Archive");
        public static final String a = "com.anthropic.claude.project.menu.ProjectItemMenuDialogDestination.Archive\no";
    }

    public static final class ChangeVisibility extends g51.b implements ProjectItemMenuDialogDestination {
        public static final ChangeVisibility INSTANCE = new ChangeVisibility(-188848804, "ChangeVisibility");
        public static final String a = "com.anthropic.claude.project.menu.ProjectItemMenuDialogDestination.ChangeVisibility\no";
    }

    public static final class Delete extends g51.b implements ProjectItemMenuDialogDestination {
        public static final Delete INSTANCE = new Delete(-1691523931, "Delete");
        public static final String a = "com.anthropic.claude.project.menu.ProjectItemMenuDialogDestination.Delete\no";
    }

    public static final class Dismissed extends g51.b implements ProjectItemMenuDialogDestination, EmptyDestination {
        public static final Dismissed INSTANCE = new Dismissed(1180126063, "Dismissed");
        public static final String a = "com.anthropic.claude.project.menu.ProjectItemMenuDialogDestination.Dismissed\no";
    }

    public static final class EditDetails extends g51.b implements ProjectItemMenuDialogDestination {
        public static final EditDetails INSTANCE = new EditDetails(746949150, "EditDetails");
        public static final String a = "com.anthropic.claude.project.menu.ProjectItemMenuDialogDestination.EditDetails\no";
    }

    @Override // g32.j
    default int B() {
        return 3;
    }
}
