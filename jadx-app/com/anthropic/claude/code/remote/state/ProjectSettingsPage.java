package com.anthropic.claude.code.remote.state;

import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ProjectSettingsPage implements ProjectSettingsSheetPage {
    public final int CF;

    public static final class AddPeople extends ProjectSettingsPage {
        public static final AddPeople CG = new AddPeople(R.string._0_resource_name_obfuscated_res_0x7f140eb3);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof AddPeople);
        }

        public final int hashCode() {
            return -548282168;
        }

        public final String toString() {
            return "AddPeople";
        }
    }

    public static final class BuyUsageCredits extends ProjectSettingsPage {
        public static final BuyUsageCredits CG = new BuyUsageCredits(R.string._0_resource_name_obfuscated_res_0x7f140df5);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BuyUsageCredits);
        }

        public final int hashCode() {
            return -1279910505;
        }

        public final String toString() {
            return "BuyUsageCredits";
        }
    }

    public static final class CodeProjectMemory extends ProjectSettingsPage {
        public static final CodeProjectMemory CG = new CodeProjectMemory(R.string._0_resource_name_obfuscated_res_0x7f141759);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CodeProjectMemory);
        }

        public final int hashCode() {
            return 1159665349;
        }

        public final String toString() {
            return "CodeProjectMemory";
        }
    }

    public static final class Members extends ProjectSettingsPage {
        public static final Members CG = new Members(R.string._0_resource_name_obfuscated_res_0x7f140ec8);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Members);
        }

        public final int hashCode() {
            return -1442644655;
        }

        public final String toString() {
            return "Members";
        }
    }

    public static final class Notifications extends ProjectSettingsPage {
        public static final Notifications CG = new Notifications(R.string._0_resource_name_obfuscated_res_0x7f140ee8);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof Notifications);
        }

        public final int hashCode() {
            return 749780768;
        }

        public final String toString() {
            return "Notifications";
        }
    }

    public static final class ProjectUsage extends ProjectSettingsPage {
        public static final ProjectUsage CG = new ProjectUsage(R.string._0_resource_name_obfuscated_res_0x7f140f37);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ProjectUsage);
        }

        public final int hashCode() {
            return -1441859376;
        }

        public final String toString() {
            return "ProjectUsage";
        }
    }

    public static final class ReportProblem extends ProjectSettingsPage {
        public static final ReportProblem CG = new ReportProblem(R.string._0_resource_name_obfuscated_res_0x7f140f07);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ReportProblem);
        }

        public final int hashCode() {
            return -1720275709;
        }

        public final String toString() {
            return "ReportProblem";
        }
    }

    public ProjectSettingsPage(int i) {
        this.CF = i;
    }

    @Override // com.anthropic.claude.code.remote.state.ProjectSheetPage
    public final int DC() {
        return this.CF;
    }
}
