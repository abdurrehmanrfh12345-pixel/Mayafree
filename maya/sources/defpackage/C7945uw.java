package defpackage;

import android.hardware.camera2.CameraManager;

/* renamed from: uw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7945uw extends CameraManager.AvailabilityCallback implements InterfaceC6954qy {
    public final String a;
    public boolean b = true;
    public final /* synthetic */ C8945yw c;

    public C7945uw(C8945yw c8945yw, String str) {
        this.c = c8945yw;
        this.a = str;
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraAvailable(String str) {
        if (this.a.equals(str)) {
            this.b = true;
            if (this.c.m0 == 2) {
                this.c.H(false);
            }
        }
    }

    @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
    public final void onCameraUnavailable(String str) {
        if (this.a.equals(str)) {
            this.b = false;
        }
    }
}
