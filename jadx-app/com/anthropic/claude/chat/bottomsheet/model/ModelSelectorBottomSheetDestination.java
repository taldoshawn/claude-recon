package com.anthropic.claude.chat.bottomsheet.model;

import com.anthropic.claude.core.logging.EmptyDestination;
import g32.j;

/* JADX INFO: loaded from: classes.dex */
public interface ModelSelectorBottomSheetDestination extends j {
    public static final Closed B = null;
    public static final MoreModels C = null;
    public static final BuyCredits D = null;
    public static final Plans F = null;
    public static final SelectEffort G = null;
    public static final SelectModel H = null;
    public static final String a = "com.anthropic.claude.chat.bottomsheet.model.ModelSelectorBottomSheetDestination\nsm0m1m2m3m4m5";

    /* JADX INFO: loaded from: classes4.dex */
    public static final class BuyCredits extends g51.c implements Purchase {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.model.ModelSelectorBottomSheetDestination.BuyCredits\nmodel\nc:VÚÛ";
        public final String B;

        public BuyCredits(String str) {
            this.B = str;
        }

        public final String B38() {
            return this.B;
        }
    }

    public static final class Closed extends g51.b implements ModelSelectorBottomSheetDestination, EmptyDestination {
        public static final Closed INSTANCE = new Closed(-1257353684, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.model.ModelSelectorBottomSheetDestination.Closed\no";

        @Override // g51.b
        public final String toString() {
            return "Closed";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class MoreModels extends g51.b implements ModelSelectorBottomSheetDestination {
        public static final MoreModels INSTANCE = new MoreModels(1043401439, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.model.ModelSelectorBottomSheetDestination.MoreModels\no";

        @Override // g51.b
        public final String toString() {
            return "MoreModels";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Plans extends g51.b implements Purchase {
        public static final Plans INSTANCE = new Plans(-582756950, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.model.ModelSelectorBottomSheetDestination.Plans\no";

        @Override // g51.b
        public final String toString() {
            return "Plans";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface Purchase extends ModelSelectorBottomSheetDestination {
        public static final BuyCredits B = null;
        public static final Plans C = null;
        public static final String a = "com.anthropic.claude.chat.bottomsheet.model.ModelSelectorBottomSheetDestination.Purchase\nsm0m1";
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SelectEffort extends g51.b implements ModelSelectorBottomSheetDestination {
        public static final SelectEffort INSTANCE = new SelectEffort(-627428920, null);
        public static final String a = "com.anthropic.claude.chat.bottomsheet.model.ModelSelectorBottomSheetDestination.SelectEffort\no";

        @Override // g51.b
        public final String toString() {
            return "SelectEffort";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class SelectModel implements ModelSelectorBottomSheetDestination {
        public static final String a = "com.anthropic.claude.chat.bottomsheet.model.ModelSelectorBottomSheetDestination.SelectModel\nvoiceScoped\nc:Z";
        public final boolean B;

        public SelectModel(boolean z) {
            this.B = z;
        }

        public final boolean C() {
            return this.B;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SelectModel) && this.B == ((SelectModel) obj).B;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.B);
        }
    }

    @Override // g32.j
    default int B() {
        return 1;
    }
}
