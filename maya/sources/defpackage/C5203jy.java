package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import java.util.Set;

/* renamed from: jy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5203jy extends C4952iy {
    @Override // defpackage.WW
    public final Set l() {
        try {
            return ((CameraManager) this.O).getConcurrentCameraIds();
        } catch (CameraAccessException e) {
            throw C2944ax.a(e);
        }
    }
}
