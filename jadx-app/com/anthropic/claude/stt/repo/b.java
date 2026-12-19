package com.anthropic.claude.stt.repo;

import c34.n;
import com.anthropic.claude.api.errors.ClaudeApiError$CloudflareChallengeError;
import com.anthropic.claude.api.errors.ClaudeApiError$OtherApiError;
import com.anthropic.claude.api.errors.ClaudeApiErrorException;
import com.anthropic.claude.audio.input.MicrophoneAudioException;
import com.anthropic.claude.core.telemetry.ClaudeRegionUnavailableException;
import com.anthropic.voice.VoiceError;
import d2.fn;
import d54.ss;
import e8.l;
import g59.q;
import j73.b7;
import java.io.IOException;
import l35.cf;
import p51.p;
import p70.b8;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    public static final b7 B(cf cfVar) {
        Integer num = cfVar.JX;
        int i = cfVar.JZ;
        int i24 = 0;
        if (i != 0) {
            int iX = fn.X(i);
            i24 = 1;
            if (iX != 0) {
                i24 = 2;
                if (iX != 1) {
                    i24 = 3;
                }
            }
        }
        String str = cfVar.K0;
        Integer num2 = cfVar.KB;
        Integer num3 = cfVar.KC;
        Integer num4 = cfVar.K1;
        Integer num5 = cfVar.K2;
        Boolean bool = cfVar.K3;
        int i39 = cfVar.K4;
        int i100 = 0;
        if (i39 != 0) {
            int iX2 = fn.X(i39);
            i100 = 1;
            if (iX2 != 0) {
                i100 = 2;
                if (iX2 != 1) {
                    i100 = 3;
                    if (iX2 != 2) {
                        i100 = 4;
                        if (iX2 != 3) {
                            i100 = 5;
                            if (iX2 != 4) {
                                i100 = 6;
                            }
                        }
                    }
                }
            }
        }
        Boolean bool2 = cfVar.K5;
        int i101 = 3;
        if (bool2 != null) {
            i101 = 2;
            if (bool2.booleanValue()) {
                i101 = 1;
            }
        }
        boolean z = cfVar.K6;
        Integer num6 = cfVar.K7;
        boolean z8 = cfVar.K8;
        boolean z10 = cfVar.K9;
        return new b7(i24, i100, i101, 9273600, bool, cfVar.KH, cfVar.KD, num, num2, num3, num4, num5, num6, cfVar.KF, cfVar.KG, str, z, z8, z10);
    }

    public static final Exception C(n nVar) {
        com.anthropic.claude.api.errors.b claudeApiError$OtherApiError;
        int i = nVar.B;
        Integer num = (Integer) nVar.H;
        Exception exc = (VoiceError) nVar.D;
        Throwable th = (Throwable) nVar.F;
        switch (fn.X(i)) {
            case 0:
                return new SpeechToTextRecorderBusyException(null, null);
            case 1:
                Throwable th2 = exc;
                if (th != null) {
                    th2 = th;
                }
                return new SpeechToTextEncoderUnavailableException(new VoiceSdkDictationException(i3.b.B4(th2)));
            case 2:
            case 3:
                Exception exc2 = !(th instanceof Exception) ? null : (Exception) th;
                if (exc2 != null) {
                    exc = exc2;
                }
                return new MicrophoneAudioException(exc, i == 3);
            case 4:
                return new MicrophoneInputLostException(1);
            case 5:
                return new MicrophoneInputLostException(2);
            case 6:
                return new MicrophoneInputLostException(3);
            case 7:
                return new SpeechToTextConnectionStalledException("Speech-to-text server sent nothing for too long, so the app gave the connection up");
            case 8:
            default:
                if (num != null) {
                    if (th != null) {
                        p pVar = q.B;
                        if (!(th instanceof ClaudeRegionUnavailableException)) {
                            th = null;
                        }
                        if (th != null) {
                            return (Exception) th;
                        }
                    }
                    if (nVar.C) {
                        claudeApiError$OtherApiError = new ClaudeApiError$CloudflareChallengeError("", num.intValue());
                    } else {
                        claudeApiError$OtherApiError = new ClaudeApiError$OtherApiError("stt_connect_failed_" + num, null, num, null, null, null, null, null, null, null, null, 8184);
                    }
                    return new ClaudeApiErrorException(claudeApiError$OtherApiError, "Speech-to-text upgrade rejected", 4);
                }
                Integer num2 = (Integer) nVar.G;
                if (num2 != null) {
                    return new SpeechToTextServerClosedException(num2.intValue());
                }
                Integer num3 = (Integer) nVar.J;
                if (num3 != null) {
                    return new SpeechToTextServerFailuresException(num3.intValue());
                }
                IOException iOException = th instanceof IOException ? (IOException) th : null;
                if (iOException != null) {
                    return iOException;
                }
                if (th == null) {
                    return new IOException(l.W("The dictation ended with ", b8.B(exc.getClass()).D()));
                }
                Throwable th3 = exc;
                if (th != null) {
                    th3 = th;
                }
                return new VoiceSdkDictationException(i3.b.B4(th3));
            case 9:
                return new SpeechToTextMessageUnreadableException(ss.N("Speech-to-text server sent a message the app could not read (", i3.b.B4(exc), ")"));
        }
    }
}
