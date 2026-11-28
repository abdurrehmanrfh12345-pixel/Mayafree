package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import java.util.Objects;

/* renamed from: yl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class TextureViewSurfaceTextureListenerC8904yl2 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ C9154zl2 N;

    public TextureViewSurfaceTextureListenerC8904yl2(C9154zl2 c9154zl2) {
        this.N = c9154zl2;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        C9154zl2 c9154zl2 = this.N;
        c9154zl2.f = surfaceTexture;
        if (c9154zl2.g == null) {
            c9154zl2.h();
            return;
        }
        c9154zl2.h.getClass();
        Objects.toString(c9154zl2.h);
        c9154zl2.h.k.a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C9154zl2 c9154zl2 = this.N;
        c9154zl2.f = null;
        C2477Xv c2477Xv = c9154zl2.g;
        if (c2477Xv == null) {
            return true;
        }
        OJ2.a(c2477Xv, new C6510pB1(this, surfaceTexture, false, 17), RQ2.c(c9154zl2.e.getContext()));
        c9154zl2.j = surfaceTexture;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        C2165Uv c2165Uv = (C2165Uv) this.N.k.getAndSet(null);
        if (c2165Uv != null) {
            c2165Uv.b(null);
        }
    }
}
