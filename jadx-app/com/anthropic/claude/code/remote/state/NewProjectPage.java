package com.anthropic.claude.code.remote.state;

import j18.dg8;
import org.chromium.net.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NewProjectPage implements NewProjectSheetPage {
    public final int CF;

    public static final class ProjectTemplateDetails extends NewProjectPage {
        public final dg8 CG;

        public ProjectTemplateDetails(dg8 dg8Var) {
            super(R.string._0_resource_name_obfuscated_res_0x7f140f12);
            this.CG = dg8Var;
        }

        public final boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof ProjectTemplateDetails) && this.CG.equals(((ProjectTemplateDetails) obj).CG);
            }
            return true;
        }

        public final int hashCode() {
            return this.CG.hashCode();
        }
    }

    public static final class ProjectTemplates extends NewProjectPage {
        public static final ProjectTemplates CG = new ProjectTemplates(R.string._0_resource_name_obfuscated_res_0x7f140f16);

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ProjectTemplates);
        }

        public final int hashCode() {
            return 1343499425;
        }

        public final String toString() {
            return "ProjectTemplates";
        }
    }

    public NewProjectPage(int i) {
        this.CF = i;
    }

    @Override // com.anthropic.claude.code.remote.state.ProjectSheetPage
    public final int DC() {
        return this.CF;
    }
}
