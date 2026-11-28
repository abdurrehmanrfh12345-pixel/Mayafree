package defpackage;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Size;

/* renamed from: Ia2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0837Ia2 {
    public static Size[] a(StreamConfigurationMap streamConfigurationMap, int i) {
        return streamConfigurationMap.getHighResolutionOutputSizes(i);
    }
}
