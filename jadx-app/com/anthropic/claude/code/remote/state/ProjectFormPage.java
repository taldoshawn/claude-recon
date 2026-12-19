package com.anthropic.claude.code.remote.state;

import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ProjectFormPage implements NewProjectSheetPage, ProjectSettingsSheetPage {
    public final int CF;

    public static final class ProjectDriveLink extends ProjectFormPage {
        public static final ProjectDriveLink CG = new ProjectDriveLink(R.string._0_resource_name_obfuscated_res_0x7f140e02);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ProjectDriveLink);
        }

        public final int hashCode() {
            return -477370286;
        }

        public final String toString() {
            return "ProjectDriveLink";
        }
    }

    public static final class ProjectIcon extends ProjectFormPage {
        public static final ProjectIcon CG = new ProjectIcon(R.string._0_resource_name_obfuscated_res_0x7f140e27);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ProjectIcon);
        }

        public final int hashCode() {
            return 997369867;
        }

        public final String toString() {
            return "ProjectIcon";
        }
    }

    public static final class ProjectRepositories extends ProjectFormPage {
        public static final ProjectRepositories CG = new ProjectRepositories(R.string._0_resource_name_obfuscated_res_0x7f140eff);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ProjectRepositories);
        }

        public final int hashCode() {
            return 296401658;
        }

        public final String toString() {
            return "ProjectRepositories";
        }
    }

    public ProjectFormPage(int i) {
        this.CF = i;
    }

    @Override // com.anthropic.claude.code.remote.state.ProjectSheetPage
    public final int DC() {
        return this.CF;
    }
}
