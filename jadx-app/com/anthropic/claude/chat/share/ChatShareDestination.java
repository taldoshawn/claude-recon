package com.anthropic.claude.chat.share;

import com.anthropic.claude.core.logging.EmptyDestination;

/* JADX INFO: loaded from: classes4.dex */
public interface ChatShareDestination extends g32.j {
    public static final Access B = null;
    public static final Closed C = null;
    public static final GeneralAccess D = null;
    public static final PublicLinkNotice F = null;
    public static final Settings G = null;
    public static final String a = "com.anthropic.claude.chat.share.ChatShareDestination\nsm0m1m2m3m4";

    public static final class Access extends g51.b implements ChatShareDestination {
        public static final Access INSTANCE = new Access(2039331911, "Access");
        public static final String a = "com.anthropic.claude.chat.share.ChatShareDestination.Access\no";
    }

    public static final class Closed extends g51.b implements ChatShareDestination, EmptyDestination {
        public static final Closed INSTANCE = new Closed(2105272399, "Closed");
        public static final String a = "com.anthropic.claude.chat.share.ChatShareDestination.Closed\no";
    }

    public static final class GeneralAccess extends g51.b implements ChatShareDestination {
        public static final GeneralAccess INSTANCE = new GeneralAccess(974610473, "GeneralAccess");
        public static final String a = "com.anthropic.claude.chat.share.ChatShareDestination.GeneralAccess\no";
    }

    public static final class PublicLinkNotice extends g51.b implements ChatShareDestination {
        public static final PublicLinkNotice INSTANCE = new PublicLinkNotice(498939358, "PublicLinkNotice");
        public static final String a = "com.anthropic.claude.chat.share.ChatShareDestination.PublicLinkNotice\no";
    }

    public static final class Settings extends g51.b implements ChatShareDestination {
        public static final Settings INSTANCE = new Settings(578983494, "Settings");
        public static final String a = "com.anthropic.claude.chat.share.ChatShareDestination.Settings\no";
    }

    @Override // g32.j
    default int B() {
        return 1;
    }
}
