package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;

/* renamed from: Yb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2501Yb implements InterfaceC4283gH2 {
    public final Range N;
    public float O = 1.0f;

    public C2501Yb(C7199rx c7199rx) {
        CameraCharacteristics.Key key;
        key = CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE;
        this.N = (Range) c7199rx.a(key);
    }

    @Override // defpackage.InterfaceC4283gH2
    public final void a(TotalCaptureResult totalCaptureResult) {
    }

    @Override // defpackage.InterfaceC4283gH2
    public final float f() {
        return ((Float) this.N.getUpper()).floatValue();
    }

    @Override // defpackage.InterfaceC4283gH2
    public final void i(C2273Vw c2273Vw) {
        CaptureRequest.Key key;
        key = CaptureRequest.CONTROL_ZOOM_RATIO;
        c2273Vw.d(key, Float.valueOf(this.O));
    }

    @Override // defpackage.InterfaceC4283gH2
    public final float l() {
        return ((Float) this.N.getLower()).floatValue();
    }

    @Override // defpackage.InterfaceC4283gH2
    public final void m() {
        this.O = 1.0f;
    }
}
