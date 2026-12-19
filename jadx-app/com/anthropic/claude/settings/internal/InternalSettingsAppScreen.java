package com.anthropic.claude.settings.internal;

import g32.j;

/* JADX INFO: loaded from: classes5.dex */
public interface InternalSettingsAppScreen extends j {
    public static final ContributedToolScreen B = null;
    public static final MapsFromPlaceIdsScreen C = null;
    public static final SwitchPageScreen D = null;
    public static final GrowthBookFeatureJsonEditor F = null;
    public static final GrowthBookOverrideScreen G = null;
    public static final InternalSettings H = null;
    public static final NetworkSimulationScreen J = null;
    public static final EndpointSelectionScreen K = null;
    public static final PushSettingsScreen L = null;
    public static final UsageSimulationScreen M = null;
    public static final String a = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen\nsm0m1m2m3m4m5m6m7m8m9";

    /* JADX INFO: loaded from: classes6.dex */
    public interface AppPage extends InternalSettingsAppScreen {
        public static final ContributedToolScreen B = null;
        public static final MapsFromPlaceIdsScreen C = null;
        public static final SwitchPageScreen D = null;
        public static final String a = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.AppPage\nsm0m1m2";
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class ContributedToolScreen extends g51.b implements AppPage {
        public static final ContributedToolScreen INSTANCE = new ContributedToolScreen(-464470733, "ContributedToolScreen");
        public static final String a = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.ContributedToolScreen\no";
    }

    public static final class EndpointSelectionScreen extends g51.b implements PlatformPage {
        public static final EndpointSelectionScreen INSTANCE = new EndpointSelectionScreen(1592134363, "EndpointSelectionScreen");
        public static final String a = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.EndpointSelectionScreen\no";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class GrowthBookFeatureJsonEditor extends g51.c implements InternalSettingsAppScreen {
        public static final String a = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.GrowthBookFeatureJsonEditor\nfeatureId\nc:T";
        public final String B;

        public GrowthBookFeatureJsonEditor(String str) {
            this.B = str;
        }
    }

    public static final class GrowthBookOverrideScreen extends g51.b implements InternalSettingsAppScreen {
        public static final GrowthBookOverrideScreen INSTANCE = new GrowthBookOverrideScreen(-1305006160, "GrowthBookOverrideScreen");
        public static final String a = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.GrowthBookOverrideScreen\no";
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class InternalSettings extends g51.b implements InternalSettingsAppScreen {
        public static final InternalSettings INSTANCE = new InternalSettings(1965038824, "InternalSettings");
        public static final String a = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.InternalSettings\no";
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class MapsFromPlaceIdsScreen extends g51.b implements AppPage {
        public static final MapsFromPlaceIdsScreen INSTANCE = new MapsFromPlaceIdsScreen(67201574, "MapsFromPlaceIdsScreen");
        public static final String a = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.MapsFromPlaceIdsScreen\no";
    }

    public static final class NetworkSimulationScreen extends g51.b implements InternalSettingsAppScreen {
        public static final NetworkSimulationScreen INSTANCE = new NetworkSimulationScreen(2025429945, "NetworkSimulationScreen");
        public static final String a = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.NetworkSimulationScreen\no";
    }

    public interface PlatformPage extends InternalSettingsAppScreen {
        public static final EndpointSelectionScreen B = null;
        public static final PushSettingsScreen C = null;
        public static final String a = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.PlatformPage\nsm0m1";
    }

    public static final class PushSettingsScreen extends g51.b implements PlatformPage {
        public static final PushSettingsScreen INSTANCE = new PushSettingsScreen(2119086353, "PushSettingsScreen");
        public static final String a = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.PushSettingsScreen\no";
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class SwitchPageScreen extends g51.b implements AppPage {
        public static final SwitchPageScreen INSTANCE = new SwitchPageScreen(242552087, "SwitchPageScreen");
        public static final String a = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.SwitchPageScreen\no";
    }

    public static final class UsageSimulationScreen extends g51.b implements InternalSettingsAppScreen {
        public static final UsageSimulationScreen INSTANCE = new UsageSimulationScreen(-1031626964, "UsageSimulationScreen");
        public static final String a = "com.anthropic.claude.settings.internal.InternalSettingsAppScreen.UsageSimulationScreen\no";
    }

    @Override // g32.j
    default int B() {
        return 3;
    }
}
