package defpackage;

import android.hardware.camera2.CameraDevice;

/* loaded from: classes.dex */
public abstract class M0 {
    public Object a;
    public final Object b;

    public M0(CameraDevice cameraDevice, C0198Bx c0198Bx) {
        cameraDevice.getClass();
        this.a = cameraDevice;
        this.b = c0198Bx;
    }

    public abstract int[] a(int i);

    public int[] b(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = (int[]) this.b;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public abstract int[] c(int i);

    public M0() {
        this.b = new int[2];
    }
}
