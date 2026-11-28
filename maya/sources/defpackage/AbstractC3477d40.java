package defpackage;

import android.media.MediaCodec;
import android.view.Surface;

/* renamed from: d40, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3477d40 {
    public static Surface a() {
        return MediaCodec.createPersistentInputSurface();
    }

    public static void b(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setInputSurface(surface);
    }
}
