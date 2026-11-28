package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* renamed from: xl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8651xl {
    public final Object a;
    public final Y50 b;
    public final int c;
    public final Size d;
    public final Rect e;
    public final int f;
    public final Matrix g;
    public final InterfaceC4197fx h;

    public C8651xl(Object obj, Y50 y50, int i, Size size, Rect rect, int i2, Matrix matrix, InterfaceC4197fx interfaceC4197fx) {
        if (obj == null) {
            throw new NullPointerException("Null data");
        }
        this.a = obj;
        this.b = y50;
        this.c = i;
        this.d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.e = rect;
        this.f = i2;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.g = matrix;
        if (interfaceC4197fx == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.h = interfaceC4197fx;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8651xl)) {
            return false;
        }
        C8651xl c8651xl = (C8651xl) obj;
        if (this.a.equals(c8651xl.a)) {
            Y50 y50 = c8651xl.b;
            Y50 y502 = this.b;
            if (y502 != null ? y502.equals(y50) : y50 == null) {
                if (this.c == c8651xl.c && this.d.equals(c8651xl.d) && this.e.equals(c8651xl.e) && this.f == c8651xl.f && this.g.equals(c8651xl.g) && this.h.equals(c8651xl.h)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Y50 y50 = this.b;
        return ((((((((((((hashCode ^ (y50 == null ? 0 : y50.hashCode())) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h.hashCode();
    }

    public final String toString() {
        return "Packet{data=" + this.a + ", exif=" + this.b + ", format=" + this.c + ", size=" + this.d + ", cropRect=" + this.e + ", rotationDegrees=" + this.f + ", sensorToBufferTransform=" + this.g + ", cameraCaptureResult=" + this.h + "}";
    }
}
