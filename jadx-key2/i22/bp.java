package i22;

/* JADX INFO: loaded from: classes5.dex */
public enum bp {
    PermissionDenied(true),
    PendingOrTrashed(true),
    UnknownUri(true),
    NoProvider(true),
    Missing(true),
    Changed(true),
    LongerThanStated(true),
    NoMediaItem(false),
    NotFound(false),
    ProviderReturnedNull(false),
    Other(false);

    public final boolean CF;

    bp(boolean z) {
        this.CF = z;
    }
}
