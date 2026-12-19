package com.anthropic.claude.chat.menu;

import com.anthropic.claude.core.logging.EmptyDestination;
import g32.j;

/* JADX INFO: loaded from: classes4.dex */
public interface ChatItemMenuDialogDestination extends j {
    public static final ChangeProject B = null;
    public static final Delete C = null;
    public static final Dismissed D = null;
    public static final Rename F = null;
    public static final String a = "com.anthropic.claude.chat.menu.ChatItemMenuDialogDestination\nsm0m1m2m3";

    public static final class ChangeProject extends g51.b implements ChatItemMenuDialogDestination {
        public static final ChangeProject INSTANCE = new ChangeProject(944979613, "ChangeProject");
        public static final String a = "com.anthropic.claude.chat.menu.ChatItemMenuDialogDestination.ChangeProject\no";
    }

    public static final class Delete extends g51.b implements ChatItemMenuDialogDestination {
        public static final Delete INSTANCE = new Delete(930424535, "Delete");
        public static final String a = "com.anthropic.claude.chat.menu.ChatItemMenuDialogDestination.Delete\no";
    }

    public static final class Dismissed extends g51.b implements ChatItemMenuDialogDestination, EmptyDestination {
        public static final Dismissed INSTANCE = new Dismissed(-923335683, "Dismissed");
        public static final String a = "com.anthropic.claude.chat.menu.ChatItemMenuDialogDestination.Dismissed\no";
    }

    public static final class Rename extends g51.b implements ChatItemMenuDialogDestination {
        public static final Rename INSTANCE = new Rename(1331288170, "Rename");
        public static final String a = "com.anthropic.claude.chat.menu.ChatItemMenuDialogDestination.Rename\no";
    }

    @Override // g32.j
    default int B() {
        return 1;
    }
}
