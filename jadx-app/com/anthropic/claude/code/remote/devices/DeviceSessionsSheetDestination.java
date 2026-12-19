package com.anthropic.claude.code.remote.devices;

import com.anthropic.claude.core.logging.EmptyDestination;
import g32.j;

/* JADX INFO: loaded from: classes4.dex */
public interface DeviceSessionsSheetDestination extends j {
    public static final DeviceDirectories B = null;
    public static final DeviceSessions C = null;
    public static final Dismissed D = null;
    public static final RemoteControlSetup F = null;
    public static final String a = "com.anthropic.claude.code.remote.devices.DeviceSessionsSheetDestination\nsm0m1m2m3";

    public static final class DeviceDirectories extends g51.b implements DeviceSessionsSheetDestination {
        public static final DeviceDirectories INSTANCE = new DeviceDirectories(456913602, "DeviceDirectories");
        public static final String a = "com.anthropic.claude.code.remote.devices.DeviceSessionsSheetDestination.DeviceDirectories\no";
    }

    public static final class DeviceSessions extends g51.b implements DeviceSessionsSheetDestination {
        public static final DeviceSessions INSTANCE = new DeviceSessions(-176971514, "DeviceSessions");
        public static final String a = "com.anthropic.claude.code.remote.devices.DeviceSessionsSheetDestination.DeviceSessions\no";
    }

    public static final class Dismissed extends g51.b implements DeviceSessionsSheetDestination, EmptyDestination {
        public static final Dismissed INSTANCE = new Dismissed(-897166122, "Dismissed");
        public static final String a = "com.anthropic.claude.code.remote.devices.DeviceSessionsSheetDestination.Dismissed\no";
    }

    public static final class RemoteControlSetup extends g51.b implements DeviceSessionsSheetDestination {
        public static final RemoteControlSetup INSTANCE = new RemoteControlSetup(-1805673223, "RemoteControlSetup");
        public static final String a = "com.anthropic.claude.code.remote.devices.DeviceSessionsSheetDestination.RemoteControlSetup\no";
    }

    @Override // g32.j
    default int B() {
        return 2;
    }
}
