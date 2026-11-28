package defpackage;

import android.media.AudioManager;
import android.telephony.TelephonyCallback;
import android.view.ScrollCaptureSession;
import android.view.autofill.AutofillId;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import java.util.List;

/* loaded from: classes.dex */
public abstract /* synthetic */ class M9 {
    public static /* bridge */ /* synthetic */ boolean C(R01 r01) {
        return r01 instanceof TelephonyCallback;
    }

    public static /* bridge */ /* synthetic */ ScrollCaptureSession f(Object obj) {
        return (ScrollCaptureSession) obj;
    }

    public static /* synthetic */ ViewTranslationRequest.Builder j(AutofillId autofillId, long j) {
        return new ViewTranslationRequest.Builder(autofillId, j);
    }

    public static /* bridge */ /* synthetic */ ViewTranslationResponse l(Object obj) {
        return (ViewTranslationResponse) obj;
    }

    public static /* bridge */ /* synthetic */ List p(AudioManager audioManager) {
        return audioManager.getAvailableCommunicationDevices();
    }

    public static /* synthetic */ void q() {
    }

    public static /* bridge */ /* synthetic */ void v(AudioManager audioManager) {
        audioManager.clearCommunicationDevice();
    }
}
