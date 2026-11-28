package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: zl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9154zl2 extends AbstractC6514pC1 {
    public TextureView e;
    public SurfaceTexture f;
    public C2477Xv g;
    public C5373kd2 h;
    public boolean i;
    public SurfaceTexture j;
    public AtomicReference k;
    public C6958qz l;

    @Override // defpackage.AbstractC6514pC1
    public final View a() {
        return this.e;
    }

    @Override // defpackage.AbstractC6514pC1
    public final Bitmap b() {
        TextureView textureView = this.e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.e.getBitmap();
    }

    @Override // defpackage.AbstractC6514pC1
    public final void c() {
        if (!this.i || this.j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.j;
        if (surfaceTexture != surfaceTexture2) {
            this.e.setSurfaceTexture(surfaceTexture2);
            this.j = null;
            this.i = false;
        }
    }

    @Override // defpackage.AbstractC6514pC1
    public final void d() {
        this.i = true;
    }

    @Override // defpackage.AbstractC6514pC1
    public final void e(C5373kd2 c5373kd2, C6958qz c6958qz) {
        this.a = c5373kd2.b;
        this.l = c6958qz;
        FrameLayout frameLayout = this.b;
        frameLayout.getClass();
        this.a.getClass();
        TextureView textureView = new TextureView(frameLayout.getContext());
        this.e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.a.getWidth(), this.a.getHeight()));
        this.e.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC8904yl2(this));
        frameLayout.removeAllViews();
        frameLayout.addView(this.e);
        C5373kd2 c5373kd22 = this.h;
        if (c5373kd22 != null) {
            c5373kd22.d();
        }
        this.h = c5373kd2;
        Executor c = RQ2.c(this.e.getContext());
        c5373kd2.j.a(new RunnableC4731i40(29, this, c5373kd2), c);
        h();
    }

    @Override // defpackage.AbstractC6514pC1
    public final InterfaceFutureC8790yJ0 g() {
        return AbstractC4853iY2.b(new N2(this, 29));
    }

    public final void h() {
        SurfaceTexture surfaceTexture;
        Size size = this.a;
        if (size == null || (surfaceTexture = this.f) == null || this.h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), this.a.getHeight());
        Surface surface = new Surface(this.f);
        C5373kd2 c5373kd2 = this.h;
        C2477Xv b = AbstractC4853iY2.b(new C0922Iw(8, this, surface));
        this.g = b;
        b.O.a(new RunnableC6946qw(this, surface, b, c5373kd2, 7), RQ2.c(this.e.getContext()));
        this.d = true;
        f();
    }
}
