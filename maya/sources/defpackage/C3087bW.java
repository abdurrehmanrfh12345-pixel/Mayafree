package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: bW, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3087bW implements SurfaceTexture.OnFrameAvailableListener {
    public final C1919Sl1 a;
    public final HandlerThread b;
    public final ScheduledExecutorServiceC3653dm0 c;
    public final Handler d;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final float[] f = new float[16];
    public final float[] g = new float[16];
    public final LinkedHashMap h = new LinkedHashMap();
    public int i = 0;
    public boolean j = false;
    public final ArrayList k = new ArrayList();

    public C3087bW(V10 v10) {
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.d = handler;
        this.c = new ScheduledExecutorServiceC3653dm0(handler);
        this.a = new C1919Sl1();
        try {
            try {
                AbstractC4853iY2.b(new C6958qz(this, v10)).get();
            } catch (InterruptedException | ExecutionException e) {
                e = e;
                e = e instanceof ExecutionException ? e.getCause() : e;
                if (!(e instanceof RuntimeException)) {
                    throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
                }
                throw ((RuntimeException) e);
            }
        } catch (RuntimeException e2) {
            if (!this.e.getAndSet(true)) {
                b(new Q9(this, 21), new RunnableC4695hw(0));
            }
            throw e2;
        }
    }

    public final void a() {
        if (this.j && this.i == 0) {
            LinkedHashMap linkedHashMap = this.h;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((C3619dd2) it.next()).close();
            }
            Iterator it2 = this.k.iterator();
            while (it2.hasNext()) {
                ((C3147bl) it2.next()).c.c(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            linkedHashMap.clear();
            C1919Sl1 c1919Sl1 = this.a;
            if (c1919Sl1.a.getAndSet(false)) {
                c1919Sl1.c();
                c1919Sl1.q();
            }
            this.b.quit();
        }
    }

    public final void b(Runnable runnable, Runnable runnable2) {
        try {
            this.c.execute(new RunnableC3221c3(this, runnable2, runnable, 6));
        } catch (RejectedExecutionException unused) {
            runnable2.run();
        }
    }

    public final void c(Exception exc) {
        ArrayList arrayList = this.k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C3147bl) it.next()).c.c(exc);
        }
        arrayList.clear();
    }

    public final Bitmap d(Size size, float[] fArr, int i) {
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        H03.d(fArr2);
        H03.c(fArr2, i);
        Matrix.multiplyMM(fArr2, 0, fArr2, 0, fArr, 0);
        Size f = AbstractC0373Do2.f(size, i);
        C1919Sl1 c1919Sl1 = this.a;
        c1919Sl1.getClass();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(f.getHeight() * f.getWidth() * 4);
        AbstractC9082zT2.d("ByteBuffer capacity is not equal to width * height * 4.", allocateDirect.capacity() == (f.getHeight() * f.getWidth()) * 4);
        AbstractC9082zT2.d("ByteBuffer is not direct.", allocateDirect.isDirect());
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        C1919Sl1.b("glGenTextures");
        int i2 = iArr[0];
        GLES20.glActiveTexture(33985);
        C1919Sl1.b("glActiveTexture");
        GLES20.glBindTexture(3553, i2);
        C1919Sl1.b("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, f.getWidth(), f.getHeight(), 0, 6407, 5121, null);
        C1919Sl1.b("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int[] iArr2 = new int[1];
        GLES20.glGenFramebuffers(1, iArr2, 0);
        C1919Sl1.b("glGenFramebuffers");
        int i3 = iArr2[0];
        GLES20.glBindFramebuffer(36160, i3);
        C1919Sl1.b("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i2, 0);
        C1919Sl1.b("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        C1919Sl1.b("glActiveTexture");
        GLES20.glBindTexture(36197, c1919Sl1.i);
        C1919Sl1.b("glBindTexture");
        c1919Sl1.h = null;
        GLES20.glViewport(0, 0, f.getWidth(), f.getHeight());
        GLES20.glScissor(0, 0, f.getWidth(), f.getHeight());
        GLES20.glUniformMatrix4fv(c1919Sl1.k, 1, false, fArr2, 0);
        C1919Sl1.b("glUniformMatrix4fv");
        GLES20.glDrawArrays(5, 0, 4);
        C1919Sl1.b("glDrawArrays");
        GLES20.glReadPixels(0, 0, f.getWidth(), f.getHeight(), 6408, 5121, allocateDirect);
        C1919Sl1.b("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, new int[]{i2}, 0);
        C1919Sl1.b("glDeleteTextures");
        GLES20.glDeleteFramebuffers(1, new int[]{i3}, 0);
        C1919Sl1.b("glDeleteFramebuffers");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, c1919Sl1.i);
        Bitmap createBitmap = Bitmap.createBitmap(f.getWidth(), f.getHeight(), Bitmap.Config.ARGB_8888);
        allocateDirect.rewind();
        ImageProcessingUtil.f(createBitmap, allocateDirect, f.getWidth() * 4);
        return createBitmap;
    }

    public final void e(C7420sp2 c7420sp2) {
        ArrayList arrayList = this.k;
        if (arrayList.isEmpty()) {
            return;
        }
        if (c7420sp2 == null) {
            c(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = arrayList.iterator();
                int i = -1;
                int i2 = -1;
                Bitmap bitmap = null;
                byte[] bArr = null;
                while (it.hasNext()) {
                    C3147bl c3147bl = (C3147bl) it.next();
                    int i3 = c3147bl.b;
                    if (i != i3 || bitmap == null) {
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                        bitmap = d((Size) c7420sp2.O, (float[]) c7420sp2.P, i3);
                        i2 = -1;
                        i = i3;
                    }
                    int i4 = c3147bl.a;
                    if (i2 != i4) {
                        byteArrayOutputStream.reset();
                        bitmap.compress(Bitmap.CompressFormat.JPEG, i4, byteArrayOutputStream);
                        bArr = byteArrayOutputStream.toByteArray();
                        i2 = i4;
                    }
                    Surface surface = (Surface) c7420sp2.N;
                    Objects.requireNonNull(bArr);
                    ImageProcessingUtil.i(bArr, surface);
                    c3147bl.c.b(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } finally {
            }
        } catch (IOException e) {
            c(e);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(this.f);
        C7420sp2 c7420sp2 = null;
        for (Map.Entry entry : this.h.entrySet()) {
            Surface surface = (Surface) entry.getValue();
            C3619dd2 c3619dd2 = (C3619dd2) entry.getKey();
            Matrix.multiplyMM(this.g, 0, this.f, 0, c3619dd2.R, 0);
            float[] fArr = this.g;
            int i = c3619dd2.P;
            if (i == 34) {
                try {
                    this.a.s(surfaceTexture.getTimestamp(), fArr, surface);
                } catch (RuntimeException unused) {
                }
            } else {
                AbstractC9082zT2.h("Unsupported format: " + i, i == 256);
                AbstractC9082zT2.h("Only one JPEG output is supported.", c7420sp2 == null);
                c7420sp2 = new C7420sp2(surface, c3619dd2.Q, (float[]) fArr.clone());
            }
        }
        try {
            e(c7420sp2);
        } catch (RuntimeException e) {
            c(e);
        }
    }
}
