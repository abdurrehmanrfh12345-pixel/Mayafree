package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* renamed from: Nx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1448Nx2 extends AudioDeviceCallback {
    public final /* synthetic */ C1552Ox2 a;

    public C1448Nx2(C1552Ox2 c1552Ox2) {
        this.a = c1552Ox2;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.l0 = true;
        this.a.k0.incrementAndGet();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.l0 = true;
        this.a.k0.incrementAndGet();
    }
}
