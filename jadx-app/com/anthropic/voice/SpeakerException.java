package com.anthropic.voice;

/* JADX INFO: loaded from: classes6.dex */
public final class SpeakerException extends Exception {
    public final int CF;

    /* JADX WARN: Illegal instructions before constructor call */
    public SpeakerException(int i, Throwable th) {
        String str;
        switch (i) {
            case 1:
                str = "NotAModel";
                break;
            case 2:
                str = "NotAProfile";
                break;
            case 3:
                str = "TooNew";
                break;
            case 4:
                str = "OtherModel";
                break;
            case 5:
                str = "BadOptions";
                break;
            case 6:
                str = "TooLittleSpeech";
                break;
            case 7:
                str = "NoMemory";
                break;
            case 8:
                str = "Unavailable";
                break;
            case 9:
                str = "MicrophoneFailed";
                break;
            case 10:
                str = "NoSoftwareProcessing";
                break;
            case 11:
                str = "NotThePhonesMicrophone";
                break;
            default:
                throw null;
        }
        super(str, th);
        this.CF = i;
    }
}
