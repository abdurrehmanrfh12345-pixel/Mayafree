package defpackage;

import android.os.Bundle;
import android.speech.RecognitionListener;

/* renamed from: yu, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8937yu implements RecognitionListener {
    public final /* synthetic */ C0082Au a;

    public C8937yu(C0082Au c0082Au) {
        this.a = c0082Au;
    }

    @Override // android.speech.RecognitionListener
    public final void onBeginningOfSpeech() {
    }

    @Override // android.speech.RecognitionListener
    public final void onBufferReceived(byte[] bArr) {
    }

    @Override // android.speech.RecognitionListener
    public final void onEndOfSpeech() {
    }

    @Override // android.speech.RecognitionListener
    public final void onError(int i) {
        C0082Au c0082Au = this.a;
        c0082Au.getClass();
        if (i != 9) {
            C0082Au.b(c0082Au);
        } else {
            c0082Au.b.post(new D7(8, c0082Au, EnumC6938qu.P));
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onEvent(int i, Bundle bundle) {
    }

    @Override // android.speech.RecognitionListener
    public final void onPartialResults(Bundle bundle) {
        C0082Au.a(this.a, bundle);
    }

    @Override // android.speech.RecognitionListener
    public final void onReadyForSpeech(Bundle bundle) {
        this.a.j = true;
    }

    @Override // android.speech.RecognitionListener
    public final void onResults(Bundle bundle) {
        C0082Au c0082Au = this.a;
        if (C0082Au.a(c0082Au, bundle) == null) {
            C0082Au.b(c0082Au);
        }
    }

    @Override // android.speech.RecognitionListener
    public final void onRmsChanged(float f) {
    }
}
