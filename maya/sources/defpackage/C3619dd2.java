package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: dd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3619dd2 implements Closeable {
    public final Surface O;
    public final int P;
    public final Size Q;
    public final float[] R;
    public PQ S;
    public Executor T;
    public final C2477Xv W;
    public C2165Uv X;
    public final Object N = new Object();
    public boolean U = false;
    public boolean V = false;

    public C3619dd2(Surface surface, int i, Size size, Size size2, Rect rect, int i2, boolean z, InterfaceC1030Jx interfaceC1030Jx) {
        float[] fArr = new float[16];
        this.R = fArr;
        float[] fArr2 = new float[16];
        this.O = surface;
        this.P = i;
        this.Q = size;
        Rect rect2 = new Rect(rect);
        Matrix.setIdentityM(fArr, 0);
        H03.d(fArr);
        H03.c(fArr, i2);
        if (z) {
            Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size f = AbstractC0373Do2.f(size2, i2);
        float f2 = 0;
        android.graphics.Matrix a = AbstractC0373Do2.a(new RectF(f2, f2, size2.getWidth(), size2.getHeight()), new RectF(f2, f2, f.getWidth(), f.getHeight()), i2, z);
        RectF rectF = new RectF(rect2);
        a.mapRect(rectF);
        float width = rectF.left / f.getWidth();
        float height = ((f.getHeight() - rectF.height()) - rectF.top) / f.getHeight();
        float width2 = rectF.width() / f.getWidth();
        float height2 = rectF.height() / f.getHeight();
        Matrix.translateM(fArr, 0, width, height, 0.0f);
        Matrix.scaleM(fArr, 0, width2, height2, 1.0f);
        Matrix.setIdentityM(fArr2, 0);
        H03.d(fArr2);
        if (interfaceC1030Jx != null) {
            AbstractC9082zT2.h("Camera has no transform.", interfaceC1030Jx.g());
            H03.c(fArr2, interfaceC1030Jx.h().b());
            if (interfaceC1030Jx.h().c() == 0) {
                Matrix.translateM(fArr2, 0, 1.0f, 0.0f, 0.0f);
                Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        Matrix.invertM(fArr2, 0, fArr2, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
        this.W = AbstractC4853iY2.b(new N2(this, 26));
    }

    public final void c() {
        Executor executor;
        PQ pq;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.N) {
            try {
                if (this.T != null && (pq = this.S) != null) {
                    if (!this.V) {
                        atomicReference.set(pq);
                        executor = this.T;
                        this.U = false;
                    }
                    executor = null;
                }
                this.U = true;
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new RunnableC4731i40(24, this, atomicReference));
            } catch (RejectedExecutionException unused) {
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.N) {
            try {
                if (!this.V) {
                    this.V = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.X.b(null);
    }
}
