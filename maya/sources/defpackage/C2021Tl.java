package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: Tl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2021Tl {
    public int a;
    public final Executor b;
    public final TU2 c;
    public final InterfaceC3430ct0 d;
    public final C1476Oe2 e;
    public final Rect f;
    public final Matrix g;
    public final int h;
    public final int i;
    public final int j;
    public final List k;

    public C2021Tl(Executor executor, TU2 tu2, InterfaceC3430ct0 interfaceC3430ct0, C1476Oe2 c1476Oe2, Rect rect, Matrix matrix, int i, int i2, int i3, List list) {
        this.a = ((C5708lz) JX.a.b(C5708lz.class)) == null ? 0 : 1;
        if (executor == null) {
            throw new NullPointerException("Null appExecutor");
        }
        this.b = executor;
        this.c = tu2;
        this.d = interfaceC3430ct0;
        this.e = c1476Oe2;
        this.f = rect;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.g = matrix;
        this.h = i;
        this.i = i2;
        this.j = i3;
        if (list == null) {
            throw new NullPointerException("Null sessionConfigCameraCaptureCallbacks");
        }
        this.k = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2021Tl)) {
            return false;
        }
        C2021Tl c2021Tl = (C2021Tl) obj;
        if (this.b.equals(c2021Tl.b)) {
            TU2 tu2 = c2021Tl.c;
            TU2 tu22 = this.c;
            if (tu22 != null ? tu22.equals(tu2) : tu2 == null) {
                InterfaceC3430ct0 interfaceC3430ct0 = c2021Tl.d;
                InterfaceC3430ct0 interfaceC3430ct02 = this.d;
                if (interfaceC3430ct02 != null ? interfaceC3430ct02.equals(interfaceC3430ct0) : interfaceC3430ct0 == null) {
                    C1476Oe2 c1476Oe2 = c2021Tl.e;
                    C1476Oe2 c1476Oe22 = this.e;
                    if (c1476Oe22 != null ? c1476Oe22.equals(c1476Oe2) : c1476Oe2 == null) {
                        if (this.f.equals(c2021Tl.f) && this.g.equals(c2021Tl.g) && this.h == c2021Tl.h && this.i == c2021Tl.i && this.j == c2021Tl.j && this.k.equals(c2021Tl.k)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.b.hashCode() ^ 1000003) * 1000003;
        TU2 tu2 = this.c;
        int hashCode2 = (hashCode ^ (tu2 == null ? 0 : tu2.hashCode())) * 1000003;
        InterfaceC3430ct0 interfaceC3430ct0 = this.d;
        int hashCode3 = (hashCode2 ^ (interfaceC3430ct0 == null ? 0 : interfaceC3430ct0.hashCode())) * 1000003;
        C1476Oe2 c1476Oe2 = this.e;
        return ((((((((((((hashCode3 ^ (c1476Oe2 != null ? c1476Oe2.hashCode() : 0)) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g.hashCode()) * 1000003) ^ this.h) * 1000003) ^ this.i) * 1000003) ^ this.j) * 1000003) ^ this.k.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TakePictureRequest{appExecutor=");
        sb.append(this.b);
        sb.append(", inMemoryCallback=");
        sb.append(this.c);
        sb.append(", onDiskCallback=");
        sb.append(this.d);
        sb.append(", outputFileOptions=");
        sb.append(this.e);
        sb.append(", cropRect=");
        sb.append(this.f);
        sb.append(", sensorToBufferTransform=");
        sb.append(this.g);
        sb.append(", rotationDegrees=");
        sb.append(this.h);
        sb.append(", jpegQuality=");
        sb.append(this.i);
        sb.append(", captureMode=");
        sb.append(this.j);
        sb.append(", sessionConfigCameraCaptureCallbacks=");
        return AbstractC5894mj.o(sb, this.k, "}");
    }
}
