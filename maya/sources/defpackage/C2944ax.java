package defpackage;

import android.hardware.camera2.CameraAccessException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* renamed from: ax, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2944ax extends Exception {
    public static final Set O = Collections.unmodifiableSet(new HashSet(Arrays.asList(4, 5, 1, 2, 3)));
    public final int N;

    static {
        Collections.unmodifiableSet(new HashSet(Arrays.asList(10001, 10002)));
    }

    public C2944ax(RuntimeException runtimeException) {
        super("Some API 28 devices cannot access the camera when the device is in \"Do Not Disturb\" mode. The camera will not be accessible until \"Do Not Disturb\" mode is disabled.", runtimeException);
        this.N = 10001;
        if (O.contains(10001)) {
            new CameraAccessException(10001, null, runtimeException);
        }
    }

    public static C2944ax a(CameraAccessException cameraAccessException) {
        return new C2944ax(cameraAccessException);
    }

    public C2944ax(CameraAccessException cameraAccessException) {
        super(cameraAccessException.getMessage(), cameraAccessException.getCause());
        this.N = cameraAccessException.getReason();
    }

    public C2944ax(String str, AssertionError assertionError) {
        super(String.format("%s (%d): %s", "CAMERA_CHARACTERISTICS_CREATION_ERROR", 10002, str), assertionError);
        this.N = 10002;
        if (O.contains(10002)) {
            new CameraAccessException(10002, str, assertionError);
        }
    }
}
