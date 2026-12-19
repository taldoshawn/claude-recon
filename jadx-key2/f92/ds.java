package f92;

/* JADX INFO: loaded from: classes5.dex */
public enum ds {
    CALL(null, null),
    ACK("hub pending send got no ack and was handed back", "SendAbandoned"),
    BEHIND(null, null),
    RESENT("hub send got no ack in time and was sent again with the same message id", "SendResent"),
    ROWS("hub send acked applied but its rows were never stated", "AppliedSendNotEchoed"),
    IN_A_TURN("hub send still has no ack ten minutes after its re-send while the server runs a turn", "SendUnackedInRunningTurn");

    public final String CF;
    public final String CG;

    ds(String str, String str2) {
        this.CF = str;
        this.CG = str2;
    }
}
