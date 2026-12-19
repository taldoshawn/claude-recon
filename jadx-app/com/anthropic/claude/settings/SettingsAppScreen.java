package com.anthropic.claude.settings;

import c70.pf;
import com.anthropic.claude.core.logging.UntrackedDestination;
import d08.r;
import d08.x;
import j20.t;
import java.util.List;
import k32.cc;
import k32.cd;
import p70.b8;

/* JADX INFO: loaded from: classes6.dex */
public interface SettingsAppScreen extends g32.j {
    public static final AccountPhoneScreen B = null;
    public static final LicenseTextScreen B0 = null;
    public static final LicensesScreen B1 = null;
    public static final LocationPermissionScreen B2 = null;
    public static final McpServerToolsScreen B3 = null;
    public static final MemoryFileDetailScreen B4 = null;
    public static final MemoryFilesScreen B5 = null;
    public static final MobileAppFeedbackScreen B6 = null;
    public static final NotificationSettingsScreen B7 = null;
    public static final PasskeysScreen B8 = null;
    public static final PrivacyScreen B9 = null;
    public static final ProfileScreen BB = null;
    public static final ReflectScreen BC = null;
    public static final SavedLoginsScreen BD = null;
    public static final SettingsScreen BF = null;
    public static final SharedLinksScreen BG = null;
    public static final SharingScreen BH = null;
    public static final ThisComputerScreen BJ = null;
    public static final TimeLimitsScreen BK = null;
    public static final TrainingSettingWebScreen BL = null;
    public static final TwoStepVerificationSetUpScreen BM = null;
    public static final UsageScreen BN = null;
    public static final UsageTransactionsScreen BP = null;
    public static final VoiceSettingsScreen BQ = null;
    public static final WellbeingScreen BR = null;
    public static final YourClaudeScreen BS = null;
    public static final AddCustomConnectorWebScreen C = null;
    public static final AppSettingsScreen D = null;
    public static final AppUsagePermissionScreen F = null;
    public static final AppearanceScreen G = null;
    public static final BillingScreen H = null;
    public static final BrowserAllowedSitesScreen J = null;
    public static final CalendarPermissionScreen K = null;
    public static final CapabilitiesScreen L = null;
    public static final CloudEnvironmentsScreen M = null;
    public static final CodeSettingsScreen N = null;
    public static final ConnectDirectoryEntryWebScreen P = null;
    public static final ConnectorDirectory Q = null;
    public static final ConnectorDirectoryDetail R = null;
    public static final ConnectorDirectoryDetailById S = null;
    public static final ConnectorDirectoryNames T = null;
    public static final ConnectorsScreen V = null;
    public static final DomainAllowlistScreen W = null;
    public static final ExternalLinksScreen X = null;
    public static final HealthPermissionScreen Z = null;
    public static final String a = "com.anthropic.claude.settings.SettingsAppScreen\nsm0m1m2m3m4m5m6m7m8m9m:m;m<m=m>m?m@mAmBmCmDmEmFmGmHmImJmKmLmMmNmOmPmQmRmSmTmUmVmWmXmYmZm[m\\";

    public static final class AccountPhoneScreen extends g51.b implements SettingsAppScreen {
        public static final AccountPhoneScreen INSTANCE = new AccountPhoneScreen(119073435, "AccountPhoneScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.AccountPhoneScreen\no";
    }

    public static final class AppSettingsScreen extends g51.b implements SettingsAppScreen {
        public static final AppSettingsScreen INSTANCE = new AppSettingsScreen(-1762921054, "AppSettingsScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.AppSettingsScreen\no";
    }

    public static final class AppUsagePermissionScreen extends g51.b implements SettingsAppScreen {
        public static final AppUsagePermissionScreen INSTANCE = new AppUsagePermissionScreen(-1269098423, "AppUsagePermissionScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.AppUsagePermissionScreen\no";
    }

    public static final class AppearanceScreen extends g51.c implements SettingsAppScreen {
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.AppearanceScreen\nopensAtAccessibility\nczZ";
        public final boolean B;

        public AppearanceScreen(boolean z) {
            this.B = z;
        }
    }

    public static final class BillingScreen extends g51.b implements SettingsAppScreen {
        public static final BillingScreen INSTANCE = new BillingScreen(-1360598407, "BillingScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.BillingScreen\no";
    }

    public static final class BrowserAllowedSitesScreen extends g51.b implements SettingsAppScreen {
        public static final BrowserAllowedSitesScreen INSTANCE = new BrowserAllowedSitesScreen(1859657930, null);
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.BrowserAllowedSitesScreen\no";

        @Override // g51.b
        public final String toString() {
            return "BrowserAllowedSitesScreen";
        }
    }

    public static final class CalendarPermissionScreen extends g51.b implements SettingsAppScreen {
        public static final CalendarPermissionScreen INSTANCE = new CalendarPermissionScreen(1660524423, "CalendarPermissionScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.CalendarPermissionScreen\no";
    }

    public static final class CapabilitiesScreen extends g51.b implements SettingsAppScreen {
        public static final CapabilitiesScreen INSTANCE = new CapabilitiesScreen(-1852311728, "CapabilitiesScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.CapabilitiesScreen\no";
    }

    public static final class CloudEnvironmentsScreen extends g51.b implements SettingsAppScreen {
        public static final CloudEnvironmentsScreen INSTANCE = new CloudEnvironmentsScreen(-2101071469, "CloudEnvironmentsScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.CloudEnvironmentsScreen\no";
    }

    public static final class CodeSettingsScreen extends g51.b implements SettingsAppScreen {
        public static final CodeSettingsScreen INSTANCE = new CodeSettingsScreen(-1296042678, null);
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.CodeSettingsScreen\no";

        @Override // g51.b
        public final String toString() {
            return "CodeSettingsScreen";
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class ConnectDirectoryEntryWebScreen extends g51.c implements SettingsAppScreen {
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.ConnectDirectoryEntryWebScreen\nentry\nc:M";
        public final f51.f B;

        public ConnectDirectoryEntryWebScreen(f51.f fVar) {
            this.B = fVar;
        }
    }

    public static final class ConnectorDirectory extends g51.b implements SettingsAppScreen {
        public static final ConnectorDirectory INSTANCE = new ConnectorDirectory(-1003279314, "ConnectorDirectory");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.ConnectorDirectory\no";
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class ConnectorDirectoryDetail extends g51.c implements SettingsAppScreen {
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.ConnectorDirectoryDetail\nserver\nc:M";
        public final x B;

        public ConnectorDirectoryDetail(x xVar) {
            this.B = xVar;
        }
    }

    public static final class ConnectorDirectoryDetailById extends g51.c implements SettingsAppScreen {
        public static final cd C = null;
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.ConnectorDirectoryDetailById\nid\nc:Vm1#0";
        public final String B;

        public ConnectorDirectoryDetailById(String str) {
            this.B = str;
        }

        public static Object a(int i, Object obj) {
            return cc.B;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class ConnectorDirectoryNames extends g51.c implements SettingsAppScreen {
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.ConnectorDirectoryNames\nlist\nnames\nc:M:[T";
        public final r B;
        public final List C;

        public ConnectorDirectoryNames(r rVar, List list) {
            this.B = rVar;
            this.C = list;
        }
    }

    public static final class ConnectorsScreen extends g51.b implements SettingsAppScreen {
        public static final ConnectorsScreen INSTANCE = new ConnectorsScreen(1850490080, "ConnectorsScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.ConnectorsScreen\no";
    }

    public static final class DomainAllowlistScreen extends g51.b implements SettingsAppScreen {
        public static final DomainAllowlistScreen INSTANCE = new DomainAllowlistScreen(1731878657, "DomainAllowlistScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.DomainAllowlistScreen\no";
    }

    public static final class ExternalLinksScreen extends g51.b implements SettingsAppScreen {
        public static final ExternalLinksScreen INSTANCE = new ExternalLinksScreen(-1047254292, "ExternalLinksScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.ExternalLinksScreen\no";
    }

    public static final class HealthPermissionScreen extends g51.b implements SettingsAppScreen {
        public static final HealthPermissionScreen INSTANCE = new HealthPermissionScreen(-1385132507, "HealthPermissionScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.HealthPermissionScreen\no";
    }

    public static final class LicenseTextScreen extends g51.c implements SettingsAppScreen {
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.LicenseTextScreen\nlibraryId\nc:T";
        public final String B;

        public LicenseTextScreen(String str) {
            this.B = str;
        }
    }

    public static final class LicensesScreen extends g51.b implements SettingsAppScreen {
        public static final LicensesScreen INSTANCE = new LicensesScreen(80739820, "LicensesScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.LicensesScreen\no";
    }

    public static final class LocationPermissionScreen extends g51.b implements SettingsAppScreen {
        public static final LocationPermissionScreen INSTANCE = new LocationPermissionScreen(1343778302, "LocationPermissionScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.LocationPermissionScreen\no";
    }

    public static final class McpServerToolsScreen extends g51.c implements SettingsAppScreen {
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.McpServerToolsScreen\nserverId\nc:VÙ×";
        public final String B;

        public McpServerToolsScreen(String str) {
            this.B = str;
        }
    }

    public static final class MemoryFileDetailScreen extends g51.c implements SettingsAppScreen {
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.MemoryFileDetailScreen\npath\nc:T";
        public final String B;

        public MemoryFileDetailScreen(String str) {
            this.B = str;
        }
    }

    public static final class MobileAppFeedbackScreen extends g51.b implements SettingsAppScreen {
        public static final MobileAppFeedbackScreen INSTANCE = new MobileAppFeedbackScreen(-466547326, "MobileAppFeedbackScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.MobileAppFeedbackScreen\no";
    }

    public static final class NotificationSettingsScreen extends g51.b implements SettingsAppScreen {
        public static final NotificationSettingsScreen INSTANCE = new NotificationSettingsScreen(660884936, "NotificationSettingsScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.NotificationSettingsScreen\no";
    }

    public static final class PasskeysScreen extends g51.b implements SettingsAppScreen, UntrackedDestination {
        public static final PasskeysScreen INSTANCE = new PasskeysScreen(-590862113, "PasskeysScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.PasskeysScreen\no";
    }

    public static final class PrivacyScreen extends g51.b implements SettingsAppScreen {
        public static final PrivacyScreen INSTANCE = new PrivacyScreen(1793076678, "PrivacyScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.PrivacyScreen\no";
    }

    public static final class ReflectScreen implements SettingsAppScreen {
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.ReflectScreen\nentry\nck0M";
        public final t B;

        public ReflectScreen(t tVar) {
            this.B = tVar;
        }

        public static Object a(int i, Object obj) {
            return t.CF;
        }

        public final boolean equals(Object obj) {
            return obj instanceof ReflectScreen;
        }

        public final int hashCode() {
            return b8.B(ReflectScreen.class).hashCode();
        }

        public final String toString() {
            return "ReflectScreen";
        }
    }

    public static final class SavedLoginsScreen extends g51.b implements SettingsAppScreen, UntrackedDestination {
        public static final SavedLoginsScreen INSTANCE = new SavedLoginsScreen(110169615, "SavedLoginsScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.SavedLoginsScreen\no";
    }

    public static final class SharedLinksScreen extends g51.b implements SettingsAppScreen {
        public static final SharedLinksScreen INSTANCE = new SharedLinksScreen(754795154, "SharedLinksScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.SharedLinksScreen\no";
    }

    public static final class SharingScreen extends g51.b implements SettingsAppScreen {
        public static final SharingScreen INSTANCE = new SharingScreen(-775050214, "SharingScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.SharingScreen\no";
    }

    public static final class ThisComputerScreen extends g51.b implements SettingsAppScreen {
        public static final ThisComputerScreen INSTANCE = new ThisComputerScreen(1876604211, "ThisComputerScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.ThisComputerScreen\no";
    }

    public static final class TimeLimitsScreen extends g51.b implements SettingsAppScreen {
        public static final TimeLimitsScreen INSTANCE = new TimeLimitsScreen(1854351647, "TimeLimitsScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.TimeLimitsScreen\no";
    }

    public static final class TrainingSettingWebScreen extends g51.b implements SettingsAppScreen {
        public static final TrainingSettingWebScreen INSTANCE = new TrainingSettingWebScreen(-1691670920, "TrainingSettingWebScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.TrainingSettingWebScreen\no";
    }

    public static final class TwoStepVerificationSetUpScreen extends g51.b implements SettingsAppScreen {
        public static final TwoStepVerificationSetUpScreen INSTANCE = new TwoStepVerificationSetUpScreen(-1717783420, "TwoStepVerificationSetUpScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.TwoStepVerificationSetUpScreen\no";
    }

    public static final class UsageScreen implements SettingsAppScreen {
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.UsageScreen\nfromWidget\nczZ";
        public final boolean B;

        public UsageScreen(boolean z) {
            this.B = z;
        }

        public final boolean equals(Object obj) {
            return obj instanceof UsageScreen;
        }

        public final int hashCode() {
            return b8.B(UsageScreen.class).hashCode();
        }

        public final String toString() {
            return "UsageScreen";
        }
    }

    public static final class UsageTransactionsScreen extends g51.b implements SettingsAppScreen {
        public static final UsageTransactionsScreen INSTANCE = new UsageTransactionsScreen(1817658068, "UsageTransactionsScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.UsageTransactionsScreen\no";
    }

    public static final class VoiceSettingsScreen extends g51.b implements SettingsAppScreen {
        public static final VoiceSettingsScreen INSTANCE = new VoiceSettingsScreen(2140882547, "VoiceSettingsScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.VoiceSettingsScreen\no";
    }

    public static final class WellbeingScreen extends g51.b implements SettingsAppScreen {
        public static final WellbeingScreen INSTANCE = new WellbeingScreen(2070795183, "WellbeingScreen");
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.WellbeingScreen\no";
    }

    public static final class YourClaudeScreen extends g51.c implements SettingsAppScreen {
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.YourClaudeScreen\nopensAtMemory\nopensAtMemoryApps\nczZzZ";
        public final boolean B;
        public final boolean C;

        public YourClaudeScreen(int i) {
            boolean z = (i & 1) == 0;
            boolean z8 = (i & 2) == 0;
            this.B = z;
            this.C = z8;
        }
    }

    @Override // g32.j
    default int B() {
        return 3;
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class AddCustomConnectorWebScreen extends g51.c implements SettingsAppScreen {
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.AddCustomConnectorWebScreen\nsource\nC:M";
        public final f52.b8 B;
        public String JX;

        public AddCustomConnectorWebScreen(f52.b8 b8Var, String str) {
            this.B = b8Var;
            this.JX = str;
        }

        public static Object a(int i, Object obj) {
            ((AddCustomConnectorWebScreen) obj).JX = null;
            return null;
        }

        @Override // g51.c
        public final Object B37() {
            f52.b8 b8Var = this.B;
            return new Object[]{b8Var != null ? Integer.valueOf(b8Var.ordinal() + 1) : null, this.JX};
        }

        public final String toString() {
            return "AddCustomConnectorWebScreen(source=" + this.B + ", formQuery=" + (this.JX != null ? "██" : null) + ")";
        }

        public /* synthetic */ AddCustomConnectorWebScreen(f52.b8 b8Var) {
            this(b8Var, null);
        }
    }

    public static final class MemoryFilesScreen extends g51.c implements SettingsAppScreen {
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.MemoryFilesScreen\nsource\nC:M";
        public final pf B;
        public String JX;

        public MemoryFilesScreen(pf pfVar, String str) {
            this.B = pfVar;
            this.JX = str;
        }

        public static Object a(int i, Object obj) {
            ((MemoryFilesScreen) obj).JX = null;
            return null;
        }

        @Override // g51.c
        public final Object B37() {
            pf pfVar = this.B;
            return new Object[]{pfVar != null ? Integer.valueOf(pfVar.ordinal() + 1) : null, this.JX};
        }

        public /* synthetic */ MemoryFilesScreen(pf pfVar) {
            this(pfVar, null);
        }
    }

    public static final class ProfileScreen implements SettingsAppScreen {
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.ProfileScreen\nopenedByTwoPanes\nczZ";
        public final boolean B;

        public ProfileScreen(boolean z) {
            this.B = z;
        }

        public final boolean equals(Object obj) {
            return obj instanceof ProfileScreen;
        }

        public final int hashCode() {
            return b8.B(ProfileScreen.class).hashCode();
        }

        public final String toString() {
            return "ProfileScreen";
        }

        public /* synthetic */ ProfileScreen() {
            this(false);
        }
    }

    public static final class SettingsScreen extends g51.c implements SettingsAppScreen {
        public static final String a = "com.anthropic.claude.settings.SettingsAppScreen.SettingsScreen\nshowReferralSheet\nbackLeavesFrom\nczZn?M";
        public final boolean B;
        public final SettingsAppScreen C;

        public SettingsScreen(boolean z, SettingsAppScreen settingsAppScreen) {
            this.B = z;
            this.C = settingsAppScreen;
        }

        public /* synthetic */ SettingsScreen() {
            this(false, null);
        }
    }
}
