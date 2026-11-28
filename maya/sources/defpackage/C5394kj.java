package defpackage;

import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import java.util.Iterator;
import java.util.List;

/* renamed from: kj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5394kj extends AudioManager.AudioRecordingCallback {
    public final /* synthetic */ C5644lj a;

    public C5394kj(C5644lj c5644lj) {
        this.a = c5644lj;
    }

    @Override // android.media.AudioManager.AudioRecordingCallback
    public final void onRecordingConfigChanged(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AudioRecordingConfiguration audioRecordingConfiguration = (AudioRecordingConfiguration) it.next();
            int a = AbstractC1781Rd.a(audioRecordingConfiguration);
            C5644lj c5644lj = this.a;
            if (a == c5644lj.a.getAudioSessionId()) {
                c5644lj.b(AbstractC2301Wd.b(audioRecordingConfiguration));
                return;
            }
        }
    }
}
