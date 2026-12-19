package com.anthropic.claude.code.remote.bottomsheet;

import com.anthropic.claude.core.logging.EmptyDestination;
import com.anthropic.claude.core.logging.UntrackedDestination;
import f33.ct2;
import f33.z1;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface PickerSheetDestination extends g32.j {

    public static final class AddAnotherRepositoryToSession extends g51.b implements AddRepositoryPicker {
        public static final AddAnotherRepositoryToSession CH = new AddAnotherRepositoryToSession(691755264, "AddAnotherRepositoryToSession");

        @Override // com.anthropic.claude.code.remote.bottomsheet.PickerSheetDestination.AddRepositoryPicker
        public final z1 D5() {
            return z1.CL;
        }
    }

    public static final class AddRepositoryAfterConnectCard extends g51.b implements AddRepositoryPicker, UntrackedDestination {
        public static final AddRepositoryAfterConnectCard CH = new AddRepositoryAfterConnectCard(1201672346, null);

        @Override // com.anthropic.claude.code.remote.bottomsheet.PickerSheetDestination.AddRepositoryPicker
        public final z1 D5() {
            return z1.CM;
        }

        @Override // g51.b
        public final String toString() {
            return g32.k.C(this);
        }
    }

    public interface AddRepositoryPicker extends PickerSheetDestination {
        z1 D5();
    }

    public static final class AddRepositoryToSession extends g51.b implements AddRepositoryPicker {
        public static final AddRepositoryToSession CH = new AddRepositoryToSession(-781340129, "AddRepositoryToSession");

        @Override // com.anthropic.claude.code.remote.bottomsheet.PickerSheetDestination.AddRepositoryPicker
        public final z1 D5() {
            return z1.CK;
        }
    }

    public static final class BranchRepoSelection extends g51.b implements PickerSheetDestination {
        public static final BranchRepoSelection CH = new BranchRepoSelection(362417417, "BranchRepoSelection");
    }

    public static final class BranchSelection extends g51.c implements PickerSheetDestination {
        public final String B;

        public BranchSelection(String str) {
            this.B = str;
        }
    }

    public static final class Closed extends g51.b implements PickerSheetDestination, EmptyDestination {
        public static final Closed CH = new Closed(-1070318469, "Closed");
    }

    public static final class ConnectGitHub extends g51.c implements PickerSheetDestination {
        public final z1 JX;

        public ConnectGitHub(z1 z1Var) {
            this.JX = z1Var;
        }

        @Override // g51.c
        public final Object B37() {
            return Integer.valueOf(this.JX.ordinal() + 1);
        }
    }

    public static final class CreateCloudEnvironment extends g51.b implements PickerSheetDestination {
        public static final CreateCloudEnvironment CH = new CreateCloudEnvironment(1255293641, "CreateCloudEnvironment");
    }

    public static final class EditCloudEnvironment extends g51.c implements PickerSheetDestination {
        public final String B;

        public EditCloudEnvironment(String str) {
            this.B = str;
        }
    }

    public static final class EnvironmentSelection extends g51.c implements PickerSheetDestination {
        public final z1 JX;

        public EnvironmentSelection(z1 z1Var) {
            this.JX = z1Var;
        }

        @Override // g51.c
        public final Object B37() {
            return Integer.valueOf(this.JX.ordinal() + 1);
        }
    }

    public static final class NetworkAccess extends g51.c implements PickerSheetDestination {
        public final EditCloudEnvironment B;

        public NetworkAccess(EditCloudEnvironment editCloudEnvironment) {
            this.B = editCloudEnvironment;
        }
    }

    public static final class NetworkSecrets extends g51.c implements PickerSheetDestination {
        public final EditCloudEnvironment B;
        public final String C;

        public NetworkSecrets(EditCloudEnvironment editCloudEnvironment, String str) {
            this.B = editCloudEnvironment;
            this.C = str;
        }
    }

    public static final class PairedActiveSessions extends g51.c implements PickerSheetDestination {
        public final String B;

        public PairedActiveSessions(String str) {
            this.B = str;
        }
    }

    public static final class RemoteControlSetup extends g51.c implements PickerSheetDestination {
        public final String B;

        public RemoteControlSetup(String str) {
            this.B = str;
        }
    }

    public static final class RepositorySelection extends g51.c implements PickerSheetDestination {
        public final z1 JX;

        public RepositorySelection(z1 z1Var) {
            this.JX = z1Var;
        }

        @Override // g51.c
        public final Object B37() {
            return Integer.valueOf(this.JX.ordinal() + 1);
        }
    }

    public static final class SubfolderSelection extends g51.c implements PickerSheetDestination {
        public final ct2 B;
        public final List C;

        public SubfolderSelection(ct2 ct2Var, List list) {
            this.B = ct2Var;
            this.C = list;
        }

        public final String toString() {
            return e8.l.P(this.C.size(), "SubfolderSelection(depth=", ")");
        }
    }

    @Override // g32.j
    default int B() {
        return 2;
    }
}
