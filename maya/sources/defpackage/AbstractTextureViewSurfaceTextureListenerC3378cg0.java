package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.view.TextureView;

/* renamed from: cg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractTextureViewSurfaceTextureListenerC3378cg0 extends TextureView implements TextureView.SurfaceTextureListener {
    public GLSurfaceView.Renderer N;
    public C3128bg0 O;
    public int P;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0011, code lost:
    
        if (r1 == null) goto L12;
     */
    @Override // android.view.TextureView.SurfaceTextureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        GLSurfaceView.Renderer renderer = this.N;
        if (renderer == null) {
            return;
        }
        C3128bg0 c3128bg0 = this.O;
        if (c3128bg0 != null) {
            if (!c3128bg0.isAlive()) {
                c3128bg0 = null;
            }
        }
        c3128bg0 = new C3128bg0(renderer, new C8461x(this, 25));
        this.O = c3128bg0;
        c3128bg0.start();
        synchronized (c3128bg0.Q) {
            c3128bg0.R = surfaceTexture;
            c3128bg0.S = i;
            c3128bg0.T = i2;
            c3128bg0.U = true;
            c3128bg0.Q.notifyAll();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        C3128bg0 c3128bg0 = this.O;
        if (c3128bg0 != null) {
            long currentTimeMillis = System.currentTimeMillis() + 600;
            synchronized (c3128bg0.Q) {
                c3128bg0.V = true;
                c3128bg0.Q.notifyAll();
                while (c3128bg0.X && c3128bg0.Y) {
                    long currentTimeMillis2 = currentTimeMillis - System.currentTimeMillis();
                    if (currentTimeMillis2 <= 0) {
                        break;
                    }
                    try {
                        c3128bg0.Q.wait(currentTimeMillis2);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        C3128bg0 c3128bg0 = this.O;
        if (c3128bg0 != null) {
            synchronized (c3128bg0.Q) {
                c3128bg0.S = i;
                c3128bg0.T = i2;
                c3128bg0.U = true;
                c3128bg0.Q.notifyAll();
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public final void setActiveFrameRate(boolean z) {
        C3128bg0 c3128bg0 = this.O;
        if (c3128bg0 == null) {
            return;
        }
        c3128bg0.P = z ? 16 : 33;
    }

    public final void setRenderer(GLSurfaceView.Renderer renderer) {
        this.N = renderer;
    }
}
