package com.anthropic.voice;

import c70.wq;
import l09.fb;
import l09.fn;
import l09.q;
import p52.v;
import p80.j;
import p80.n;

/* JADX INFO: loaded from: classes6.dex */
public abstract class VoiceError extends Exception {
    public final String CF;
    public final boolean CG;
    public Throwable CH;

    public static final class AudioFocusDenied extends VoiceError {
        public final boolean equals(Object obj) {
            if (!(obj instanceof AudioFocusDenied)) {
                return false;
            }
            AudioFocusDenied audioFocusDenied = (AudioFocusDenied) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG)).equals(v.T(audioFocusDenied.CF, Boolean.valueOf(audioFocusDenied.CG)));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG)).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.AudioFocusDenied(retryable=", ")", this.CG);
        }
    }

    public static final class AudioOutputUnavailable extends VoiceError {
        public final boolean equals(Object obj) {
            if (!(obj instanceof AudioOutputUnavailable)) {
                return false;
            }
            AudioOutputUnavailable audioOutputUnavailable = (AudioOutputUnavailable) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG)).equals(v.T(audioOutputUnavailable.CF, Boolean.valueOf(audioOutputUnavailable.CG)));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG)).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.AudioOutputUnavailable(retryable=", ")", this.CG);
        }
    }

    public static final class AuthFailed extends VoiceError {
        public final q CJ;

        public AuthFailed(String str, q qVar, boolean z) {
            super(str, z);
            this.CJ = qVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof AuthFailed)) {
                return false;
            }
            AuthFailed authFailed = (AuthFailed) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG), this.CJ).equals(v.T(authFailed.CF, Boolean.valueOf(authFailed.CG), authFailed.CJ));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG), this.CJ).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.AuthFailed(retryable=", ")", this.CG);
        }
    }

    public static final class Busy extends VoiceError {
        public final boolean equals(Object obj) {
            if (!(obj instanceof Busy)) {
                return false;
            }
            Busy busy = (Busy) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG)).equals(v.T(busy.CF, Boolean.valueOf(busy.CG)));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG)).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.Busy(retryable=", ")", this.CG);
        }
    }

    public static final class CodecUnavailable extends VoiceError {
        public final boolean equals(Object obj) {
            if (!(obj instanceof CodecUnavailable)) {
                return false;
            }
            CodecUnavailable codecUnavailable = (CodecUnavailable) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG)).equals(v.T(codecUnavailable.CF, Boolean.valueOf(codecUnavailable.CG)));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG)).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.CodecUnavailable(retryable=", ")", this.CG);
        }
    }

    public static final class ConnectionLost extends VoiceError {
        public final boolean equals(Object obj) {
            if (!(obj instanceof ConnectionLost)) {
                return false;
            }
            ConnectionLost connectionLost = (ConnectionLost) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG)).equals(v.T(connectionLost.CF, Boolean.valueOf(connectionLost.CG)));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG)).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.ConnectionLost(retryable=", ")", this.CG);
        }
    }

    public static final class ContextTooLong extends VoiceError {
        public final boolean equals(Object obj) {
            if (!(obj instanceof ContextTooLong)) {
                return false;
            }
            ContextTooLong contextTooLong = (ContextTooLong) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG)).equals(v.T(contextTooLong.CF, Boolean.valueOf(contextTooLong.CG)));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG)).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.ContextTooLong(retryable=", ")", this.CG);
        }
    }

    public static final class MediaUnavailable extends VoiceError {
        public final boolean equals(Object obj) {
            if (!(obj instanceof MediaUnavailable)) {
                return false;
            }
            MediaUnavailable mediaUnavailable = (MediaUnavailable) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG)).equals(v.T(mediaUnavailable.CF, Boolean.valueOf(mediaUnavailable.CG)));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG)).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.MediaUnavailable(retryable=", ")", this.CG);
        }
    }

    public static final class MicrophoneBusy extends VoiceError {
        public final boolean equals(Object obj) {
            if (!(obj instanceof MicrophoneBusy)) {
                return false;
            }
            MicrophoneBusy microphoneBusy = (MicrophoneBusy) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG)).equals(v.T(microphoneBusy.CF, Boolean.valueOf(microphoneBusy.CG)));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG)).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.MicrophoneBusy(retryable=", ")", this.CG);
        }
    }

    public static final class MicrophoneDenied extends VoiceError {
        public final boolean equals(Object obj) {
            if (!(obj instanceof MicrophoneDenied)) {
                return false;
            }
            MicrophoneDenied microphoneDenied = (MicrophoneDenied) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG)).equals(v.T(microphoneDenied.CF, Boolean.valueOf(microphoneDenied.CG)));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG)).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.MicrophoneDenied(retryable=", ")", this.CG);
        }
    }

    public static final class MicrophoneLost extends VoiceError {
        public final fn CJ;

        public MicrophoneLost(String str, fn fnVar) {
            super(str, true);
            this.CJ = fnVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof MicrophoneLost)) {
                return false;
            }
            MicrophoneLost microphoneLost = (MicrophoneLost) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG), this.CJ).equals(v.T(microphoneLost.CF, Boolean.valueOf(microphoneLost.CG), microphoneLost.CJ));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG), this.CJ).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.MicrophoneLost(retryable=", ")", this.CG);
        }
    }

    public static final class Offline extends VoiceError {
        public Offline() {
            super("The server could not be reached.", true);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Offline)) {
                return false;
            }
            Offline offline = (Offline) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG)).equals(v.T(offline.CF, Boolean.valueOf(offline.CG)));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG)).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.Offline(retryable=", ")", this.CG);
        }
    }

    public static final class Server extends VoiceError {
        public final String CJ;

        public Server(String str, String str2, boolean z) {
            super(str, z);
            this.CJ = str2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Server)) {
                return false;
            }
            Server server = (Server) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG), this.CJ).equals(v.T(server.CF, Boolean.valueOf(server.CG), server.CJ));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG), this.CJ).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.Server(retryable=", ")", this.CG);
        }
    }

    public static final class Unsupported extends VoiceError {
        public final boolean equals(Object obj) {
            if (!(obj instanceof Unsupported)) {
                return false;
            }
            Unsupported unsupported = (Unsupported) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG)).equals(v.T(unsupported.CF, Boolean.valueOf(unsupported.CG)));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG)).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.Unsupported(retryable=", ")", this.CG);
        }
    }

    public VoiceError(String str, boolean z) {
        this.CF = str;
        this.CG = z;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        Throwable th = this.CH;
        return th == null ? super.getCause() : th;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return toString();
    }

    public static final class AccessDenied extends VoiceError {
        public final String CJ;

        public /* synthetic */ AccessDenied(String str, String str2, int i) {
            this(str, (i & 2) != 0 ? null : str2, false);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof AccessDenied)) {
                return false;
            }
            AccessDenied accessDenied = (AccessDenied) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG), this.CJ).equals(v.T(accessDenied.CF, Boolean.valueOf(accessDenied.CG), accessDenied.CJ));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG), this.CJ).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.AccessDenied(retryable=", ")", this.CG);
        }

        public AccessDenied(String str, String str2, boolean z) {
            super(str, z);
            this.CJ = str2;
        }
    }

    public static final class RateLimited extends VoiceError {
        public final fb CJ;
        public final n CK;
        public final j CL;

        public /* synthetic */ RateLimited(String str, fb fbVar, n nVar, j jVar, boolean z, int i) {
            this(str, (i & 2) != 0 ? null : fbVar, (i & 4) != 0 ? null : nVar, (i & 8) != 0 ? null : jVar, (i & 16) != 0 ? false : z);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof RateLimited)) {
                return false;
            }
            RateLimited rateLimited = (RateLimited) obj;
            return v.T(this.CF, Boolean.valueOf(this.CG), this.CJ, this.CK, this.CL).equals(v.T(rateLimited.CF, Boolean.valueOf(rateLimited.CG), rateLimited.CJ, rateLimited.CK, rateLimited.CL));
        }

        public final int hashCode() {
            return v.T(this.CF, Boolean.valueOf(this.CG), this.CJ, this.CK, this.CL).hashCode();
        }

        @Override // java.lang.Throwable
        public final String toString() {
            return wq.M("VoiceError.RateLimited(retryable=", ")", this.CG);
        }

        public RateLimited(String str, fb fbVar, n nVar, j jVar, boolean z) {
            super(str, z);
            this.CJ = fbVar;
            this.CK = nVar;
            this.CL = jVar;
        }
    }
}
