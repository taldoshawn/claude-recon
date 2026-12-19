package com.anthropic.claude.chat.bottomsheet;

import com.anthropic.claude.core.logging.EmptyDestination;

/* JADX INFO: loaded from: classes4.dex */
public interface LinkedComputerPage extends g32.j {
    public static final Closed B = null;
    public static final LinkedComputer C = null;
    public static final LocalDevices D = null;
    public static final String a = "com.anthropic.claude.chat.bottomsheet.LinkedComputerPage\nsm0m1m2";

    public static final class Closed extends g51.b implements LinkedComputerPage, EmptyDestination {
        public static final Closed INSTANCE = new Closed(-1267020120, "Closed");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.LinkedComputerPage.Closed\no";
    }

    public static final class LinkedComputer extends g51.b implements LinkedComputerPage {
        public static final LinkedComputer INSTANCE = new LinkedComputer(1329942928, "LinkedComputer");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.LinkedComputerPage.LinkedComputer\no";
    }

    public static final class LocalDevices extends g51.b implements LinkedComputerPage {
        public static final LocalDevices INSTANCE = new LocalDevices(-53127378, "LocalDevices");
        public static final String a = "com.anthropic.claude.chat.bottomsheet.LinkedComputerPage.LocalDevices\no";
    }

    @Override // g32.j
    default int B() {
        return 1;
    }
}
