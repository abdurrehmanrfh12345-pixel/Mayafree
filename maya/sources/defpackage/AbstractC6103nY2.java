package defpackage;

/* renamed from: nY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6103nY2 {
    public static final boolean a(int i, int i2) {
        return i == i2;
    }

    public static int b(int i, int i2, boolean z) {
        int i3 = z ? ((i2 - i) + 360) % 360 : (i2 + i) % 360;
        if (YZ2.a(3, "CameraOrientationUtil")) {
            StringBuilder p = AbstractC5894mj.p(i, i2, "getRelativeImageRotation: destRotationDegrees=", ", sourceRotationDegrees=", ", isOppositeFacing=");
            p.append(z);
            p.append(", result=");
            p.append(i3);
        }
        return i3;
    }

    public static int c(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 90;
        }
        if (i == 2) {
            return 180;
        }
        if (i == 3) {
            return 270;
        }
        throw new IllegalArgumentException(AbstractC4244g8.j("Unsupported surface rotation: ", i));
    }
}
