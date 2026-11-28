package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.TotalCaptureResult;
import android.view.Surface;
import com.google.crypto.tink.Key;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.mac.AesCmacKey;
import com.google.crypto.tink.mac.HmacKey;
import com.google.crypto.tink.mac.internal.ChunkedAesCmacImpl;
import com.google.crypto.tink.mac.internal.ChunkedHmacImpl;

/* renamed from: c5, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3229c5 implements PrimitiveConstructor.PrimitiveConstructionFunction, YB1, CZ, InterfaceC5223k20, InterfaceC2376Wv2 {
    public static final /* synthetic */ int O = 0;
    public final /* synthetic */ int N;

    public /* synthetic */ C3229c5(int i) {
        this.N = i;
    }

    @Override // defpackage.YB1
    public void a(C5373kd2 c5373kd2) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(c5373kd2.b.getWidth(), c5373kd2.b.getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        c5373kd2.b(surface, AbstractC7102rY2.k(), new C8953yy(0, surface, surfaceTexture));
    }

    @Override // defpackage.InterfaceC2376Wv2
    public C0477Eo2 b(C9119zd c9119zd) {
        return new C0477Eo2(c9119zd, C8391wi1.a);
    }

    @Override // defpackage.InterfaceC5223k20
    public float c(float f) {
        return f;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public Object constructPrimitive(Key key) {
        switch (this.N) {
            case 0:
                return new ChunkedAesCmacImpl((AesCmacKey) key);
            default:
                return new ChunkedHmacImpl((HmacKey) key);
        }
    }

    @Override // defpackage.CZ
    public double d(double d) {
        double d2;
        switch (this.N) {
            case 4:
                double d3 = d < 0.0d ? -d : d;
                if (d3 >= 0.0031308049535603718d) {
                    d3 = Math.pow(d3, 0.4166666666666667d) - 0.05213270142180095d;
                    d2 = 0.9478672985781991d;
                } else {
                    d2 = 0.07739938080495357d;
                }
                return Math.copySign(d3 / d2, d);
            case 5:
                double d4 = d < 0.0d ? -d : d;
                return Math.copySign(d4 >= 0.04045d ? Math.pow((0.9478672985781991d * d4) + 0.05213270142180095d, 2.4d) : d4 * 0.07739938080495357d, d);
            default:
                return d;
        }
    }

    public boolean e(TotalCaptureResult totalCaptureResult) {
        switch (this.N) {
            case 1:
                return C1753Qw.a(totalCaptureResult, false);
            default:
                return C1753Qw.a(totalCaptureResult, true);
        }
    }

    public boolean f(WF1 wf1, WF1 wf12) {
        switch (this.N) {
            case 9:
                return wf1.j(wf12);
            default:
                return wf12.a(wf1.c());
        }
    }
}
