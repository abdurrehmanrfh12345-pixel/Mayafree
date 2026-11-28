package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* renamed from: od2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6373od2 extends AbstractC6514pC1 {
    public SurfaceView e;
    public final SurfaceHolderCallbackC6123nd2 f;

    public C6373od2(FrameLayout frameLayout, CE0 ce0) {
        super(frameLayout, ce0);
        this.f = new SurfaceHolderCallbackC6123nd2(this);
    }

    @Override // defpackage.AbstractC6514pC1
    public final View a() {
        return this.e;
    }

    @Override // defpackage.AbstractC6514pC1
    public final Bitmap b() {
        SurfaceView surfaceView = this.e;
        if (surfaceView == null || surfaceView.getHolder().getSurface() == null || !this.e.getHolder().getSurface().isValid()) {
            return null;
        }
        final Semaphore semaphore = new Semaphore(0);
        Bitmap createBitmap = Bitmap.createBitmap(this.e.getWidth(), this.e.getHeight(), Bitmap.Config.ARGB_8888);
        HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
        handlerThread.start();
        AbstractC5873md2.a(this.e, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: ld2
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                semaphore.release();
            }
        }, new Handler(handlerThread.getLooper()));
        try {
            semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        } catch (Throwable th) {
            handlerThread.quitSafely();
            throw th;
        }
        handlerThread.quitSafely();
        return createBitmap;
    }

    @Override // defpackage.AbstractC6514pC1
    public final void c() {
    }

    @Override // defpackage.AbstractC6514pC1
    public final void d() {
    }

    @Override // defpackage.AbstractC6514pC1
    public final void e(C5373kd2 c5373kd2, C6958qz c6958qz) {
        SurfaceView surfaceView = this.e;
        boolean equals = Objects.equals(this.a, c5373kd2.b);
        if (surfaceView == null || !equals) {
            this.a = c5373kd2.b;
            FrameLayout frameLayout = this.b;
            frameLayout.getClass();
            this.a.getClass();
            SurfaceView surfaceView2 = new SurfaceView(frameLayout.getContext());
            this.e = surfaceView2;
            surfaceView2.setLayoutParams(new FrameLayout.LayoutParams(this.a.getWidth(), this.a.getHeight()));
            frameLayout.removeAllViews();
            frameLayout.addView(this.e);
            this.e.getHolder().addCallback(this.f);
        }
        Executor c = RQ2.c(this.e.getContext());
        c5373kd2.j.a(new WB1(c6958qz, 10), c);
        this.e.post(new RunnableC3221c3(this, c5373kd2, c6958qz, 19));
    }

    @Override // defpackage.AbstractC6514pC1
    public final InterfaceFutureC8790yJ0 g() {
        return C5196jw0.P;
    }
}
