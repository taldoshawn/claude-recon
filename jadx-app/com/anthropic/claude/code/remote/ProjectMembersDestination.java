package com.anthropic.claude.code.remote;

import com.anthropic.claude.core.logging.EmptyDestination;
import g32.j;

/* JADX INFO: loaded from: classes4.dex */
public interface ProjectMembersDestination extends j {
    public static final AddPeople B = null;
    public static final Dismissed C = null;
    public static final Members D = null;
    public static final String a = "com.anthropic.claude.code.remote.ProjectMembersDestination\nsm0m1m2";

    public static final class AddPeople extends g51.b implements ProjectMembersDestination {
        public static final AddPeople INSTANCE = new AddPeople(-473132344, "AddPeople");
        public static final String a = "com.anthropic.claude.code.remote.ProjectMembersDestination.AddPeople\no";
    }

    public static final class Dismissed extends g51.b implements ProjectMembersDestination, EmptyDestination {
        public static final Dismissed INSTANCE = new Dismissed(-214696735, "Dismissed");
        public static final String a = "com.anthropic.claude.code.remote.ProjectMembersDestination.Dismissed\no";
    }

    public static final class Members extends g51.b implements ProjectMembersDestination {
        public static final Members INSTANCE = new Members(-1853739183, "Members");
        public static final String a = "com.anthropic.claude.code.remote.ProjectMembersDestination.Members\no";
    }

    @Override // g32.j
    default int B() {
        return 2;
    }
}
