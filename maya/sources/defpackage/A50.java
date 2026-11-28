package defpackage;

import android.speech.tts.UtteranceProgressListener;

/* loaded from: classes.dex */
public final class A50 extends UtteranceProgressListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ A50(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    private final void a(String str) {
    }

    private final void b(String str) {
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onDone(String str) {
        switch (this.a) {
            case 0:
                C50 c50 = (C50) this.b;
                c50.b.post(new RunnableC8484x50(c50, 1));
                return;
            default:
                ((NL) ((ML) this.b)).h0(Boolean.TRUE);
                return;
        }
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str) {
        switch (this.a) {
            case 0:
                C50 c50 = (C50) this.b;
                c50.b.post(new RunnableC8484x50(c50, 1));
                return;
            default:
                ((NL) ((ML) this.b)).h0(Boolean.FALSE);
                return;
        }
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onStart(String str) {
        int i = this.a;
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public final void onError(String str, int i) {
        switch (this.a) {
            case 0:
                C50 c50 = (C50) this.b;
                c50.b.post(new RunnableC8484x50(c50, 1));
                return;
            default:
                ((NL) ((ML) this.b)).h0(Boolean.FALSE);
                return;
        }
    }
}
