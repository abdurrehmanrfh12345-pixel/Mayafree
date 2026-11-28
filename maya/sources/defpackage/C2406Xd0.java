package defpackage;

import java.util.Arrays;

/* renamed from: Xd0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2406Xd0 implements InterfaceC2198Vd0 {
    public final float[] a;
    public final float[] b;

    public C2406Xd0(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero".toString());
        }
        this.a = fArr;
        this.b = fArr2;
    }

    @Override // defpackage.InterfaceC2198Vd0
    public final float a(float f) {
        return C8356wZ2.j(f, this.b, this.a);
    }

    @Override // defpackage.InterfaceC2198Vd0
    public final float b(float f) {
        return C8356wZ2.j(f, this.a, this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2406Xd0)) {
            return false;
        }
        C2406Xd0 c2406Xd0 = (C2406Xd0) obj;
        return Arrays.equals(this.a, c2406Xd0.a) && Arrays.equals(this.b, c2406Xd0.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "FontScaleConverter{fromSpValues=" + Arrays.toString(this.a) + ", toDpValues=" + Arrays.toString(this.b) + '}';
    }
}
