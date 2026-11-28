package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageReader;
import android.media.ImageWriter;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* renamed from: Ss0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1946Ss0 implements InterfaceC7438su0 {
    public InterfaceC1115Ks0 N;
    public volatile int O;
    public volatile int P;
    public volatile boolean R;
    public volatile boolean S;
    public Executor T;
    public NM1 U;
    public ImageWriter V;
    public ByteBuffer a0;
    public ByteBuffer b0;
    public ByteBuffer c0;
    public ByteBuffer d0;
    public volatile int Q = 1;
    public Rect W = new Rect();
    public Rect X = new Rect();
    public Matrix Y = new Matrix();
    public Matrix Z = new Matrix();
    public final Object e0 = new Object();
    public boolean f0 = true;

    public abstract InterfaceC7188ru0 a(InterfaceC7688tu0 interfaceC7688tu0);

    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceFutureC8790yJ0 b(final InterfaceC7188ru0 interfaceC7188ru0) {
        final Executor executor;
        InterfaceC1115Ks0 interfaceC1115Ks0;
        boolean z;
        NM1 nm1;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        C2466Xs0 c2466Xs0;
        int i = this.R ? this.O : 0;
        synchronized (this.e0) {
            try {
                executor = this.T;
                interfaceC1115Ks0 = this.N;
                z = this.R && i != this.P;
                if (z) {
                    h(interfaceC7188ru0, i);
                }
                if (this.R) {
                    e(interfaceC7188ru0);
                }
                nm1 = this.U;
                imageWriter = this.V;
                byteBuffer = this.a0;
                byteBuffer2 = this.b0;
                byteBuffer3 = this.c0;
                byteBuffer4 = this.d0;
            } finally {
            }
        }
        if (interfaceC1115Ks0 == null || executor == null || !this.f0) {
            return new C5196jw0(new TL("No analyzer or executor currently set."), 1);
        }
        if (nm1 != null) {
            if (this.Q == 2) {
                c2466Xs0 = ImageProcessingUtil.d(interfaceC7188ru0, nm1, byteBuffer, i, this.S);
            } else if (this.Q == 1) {
                if (this.S) {
                    ImageProcessingUtil.a(interfaceC7188ru0);
                }
                if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                    c2466Xs0 = ImageProcessingUtil.h(interfaceC7188ru0, nm1, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i);
                }
            }
            boolean z2 = c2466Xs0 == null;
            final InterfaceC7188ru0 interfaceC7188ru02 = !z2 ? interfaceC7188ru0 : c2466Xs0;
            final Rect rect = new Rect();
            final Matrix matrix = new Matrix();
            synchronized (this.e0) {
                if (z && !z2) {
                    try {
                        g(interfaceC7188ru0.b(), interfaceC7188ru0.a(), interfaceC7188ru02.b(), interfaceC7188ru02.a());
                    } finally {
                    }
                }
                this.P = i;
                rect.set(this.X);
                matrix.set(this.Z);
            }
            final N2 n2 = (N2) interfaceC1115Ks0;
            return AbstractC4853iY2.b(new InterfaceC2269Vv() { // from class: Qs0
                @Override // defpackage.InterfaceC2269Vv
                public final Object p(final C2165Uv c2165Uv) {
                    final AbstractC1946Ss0 abstractC1946Ss0 = AbstractC1946Ss0.this;
                    abstractC1946Ss0.getClass();
                    final Rect rect2 = rect;
                    final InterfaceC1115Ks0 interfaceC1115Ks02 = n2;
                    final InterfaceC7188ru0 interfaceC7188ru03 = interfaceC7188ru0;
                    final Matrix matrix2 = matrix;
                    final InterfaceC7188ru0 interfaceC7188ru04 = interfaceC7188ru02;
                    executor.execute(new Runnable() { // from class: Rs0
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractC1946Ss0 abstractC1946Ss02 = AbstractC1946Ss0.this;
                            InterfaceC7188ru0 interfaceC7188ru05 = interfaceC7188ru03;
                            Matrix matrix3 = matrix2;
                            InterfaceC7188ru0 interfaceC7188ru06 = interfaceC7188ru04;
                            Rect rect3 = rect2;
                            InterfaceC1115Ks0 interfaceC1115Ks03 = interfaceC1115Ks02;
                            C2165Uv c2165Uv2 = c2165Uv;
                            if (!abstractC1946Ss02.f0) {
                                c2165Uv2.c(new TL("ImageAnalysis is detached"));
                                return;
                            }
                            C8335wU1 c8335wU1 = new C8335wU1(interfaceC7188ru06, null, new C5652ll(interfaceC7188ru05.p().d(), interfaceC7188ru05.p().e(), abstractC1946Ss02.R ? 0 : abstractC1946Ss02.O, matrix3));
                            if (!rect3.isEmpty()) {
                                c8335wU1.d(rect3);
                            }
                            interfaceC1115Ks03.d(c8335wU1);
                            c2165Uv2.b(null);
                        }
                    });
                    return "analyzeImage";
                }
            });
        }
        c2466Xs0 = null;
        if (c2466Xs0 == null) {
        }
        if (!z2) {
        }
        final Rect rect2 = new Rect();
        final Matrix matrix2 = new Matrix();
        synchronized (this.e0) {
        }
    }

    @Override // defpackage.InterfaceC7438su0
    public final void c(InterfaceC7688tu0 interfaceC7688tu0) {
        try {
            InterfaceC7188ru0 a = a(interfaceC7688tu0);
            if (a != null) {
                f(a);
            }
        } catch (IllegalStateException unused) {
        }
    }

    public abstract void d();

    public final void e(InterfaceC7188ru0 interfaceC7188ru0) {
        if (this.Q != 1) {
            if (this.Q == 2 && this.a0 == null) {
                this.a0 = ByteBuffer.allocateDirect(interfaceC7188ru0.a() * interfaceC7188ru0.b() * 4);
                return;
            }
            return;
        }
        if (this.b0 == null) {
            this.b0 = ByteBuffer.allocateDirect(interfaceC7188ru0.a() * interfaceC7188ru0.b());
        }
        this.b0.position(0);
        if (this.c0 == null) {
            this.c0 = ByteBuffer.allocateDirect((interfaceC7188ru0.a() * interfaceC7188ru0.b()) / 4);
        }
        this.c0.position(0);
        if (this.d0 == null) {
            this.d0 = ByteBuffer.allocateDirect((interfaceC7188ru0.a() * interfaceC7188ru0.b()) / 4);
        }
        this.d0.position(0);
    }

    public abstract void f(InterfaceC7188ru0 interfaceC7188ru0);

    public final void g(int i, int i2, int i3, int i4) {
        int i5 = this.O;
        Matrix matrix = new Matrix();
        if (i5 > 0) {
            RectF rectF = new RectF(0.0f, 0.0f, i, i2);
            RectF rectF2 = AbstractC0373Do2.a;
            Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
            matrix.postRotate(i5);
            RectF rectF3 = new RectF(0.0f, 0.0f, i3, i4);
            Matrix matrix2 = new Matrix();
            matrix2.setRectToRect(rectF2, rectF3, scaleToFit);
            matrix.postConcat(matrix2);
        }
        RectF rectF4 = new RectF(this.W);
        matrix.mapRect(rectF4);
        Rect rect = new Rect();
        rectF4.round(rect);
        this.X = rect;
        this.Z.setConcat(this.Y, matrix);
    }

    public final void h(InterfaceC7188ru0 interfaceC7188ru0, int i) {
        NM1 nm1 = this.U;
        if (nm1 == null) {
            return;
        }
        nm1.c();
        int b = interfaceC7188ru0.b();
        int a = interfaceC7188ru0.a();
        int m = this.U.m();
        int u = this.U.u();
        boolean z = i == 90 || i == 270;
        int i2 = z ? a : b;
        if (!z) {
            b = a;
        }
        this.U = new NM1(new C4862ib(ImageReader.newInstance(i2, b, m, u)));
        if (this.Q == 1) {
            ImageWriter imageWriter = this.V;
            if (imageWriter != null) {
                imageWriter.close();
            }
            this.V = ImageWriter.newInstance(this.U.f(), this.U.u());
        }
    }
}
