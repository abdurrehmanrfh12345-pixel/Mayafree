package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.os.Process;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

/* renamed from: bg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3128bg0 extends Thread {
    public final GLSurfaceView.Renderer N;
    public final InterfaceC0439Ef0 O;
    public volatile int P;
    public final Object Q;
    public SurfaceTexture R;
    public int S;
    public int T;
    public boolean U;
    public boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public volatile boolean Z;
    public EGL10 a0;
    public EGLDisplay b0;
    public EGLConfig c0;
    public EGLContext d0;
    public EGLSurface e0;
    public boolean f0;

    public C3128bg0(GLSurfaceView.Renderer renderer, C8461x c8461x) {
        super("Live2DGLTexture");
        this.N = renderer;
        this.O = c8461x;
        this.P = 33;
        this.Q = new Object();
        this.Y = true;
        this.Z = true;
    }

    public final C2877ag0 a() {
        synchronized (this.Q) {
            while (this.Z) {
                boolean z = this.V;
                SurfaceTexture surfaceTexture = this.R;
                if (z || surfaceTexture != null || (this.X && !this.W)) {
                    this.V = false;
                    this.R = null;
                    boolean z2 = this.U;
                    this.U = false;
                    return new C2877ag0(z, surfaceTexture, z2, this.S, this.T);
                }
                try {
                    this.Q.wait();
                } catch (InterruptedException unused) {
                }
            }
            return null;
        }
    }

    public final boolean b(SurfaceTexture surfaceTexture) {
        EGLSurface eGLSurface;
        EGL10 egl10 = this.a0;
        if (egl10 == null) {
            return false;
        }
        try {
            eGLSurface = egl10.eglCreateWindowSurface(this.b0, this.c0, surfaceTexture, null);
        } catch (Throwable unused) {
            eGLSurface = null;
        }
        if (eGLSurface == null || eGLSurface.equals(EGL10.EGL_NO_SURFACE)) {
            this.e0 = null;
            return false;
        }
        if (!egl10.eglMakeCurrent(this.b0, eGLSurface, eGLSurface, this.d0)) {
            try {
                egl10.eglDestroySurface(this.b0, eGLSurface);
            } catch (Throwable unused2) {
            }
            this.e0 = null;
            return false;
        }
        this.e0 = eGLSurface;
        if (!this.f0) {
            this.N.onSurfaceCreated(null, null);
            this.f0 = true;
        }
        return true;
    }

    public final void c() {
        EGL10 egl10 = this.a0;
        if (egl10 == null) {
            return;
        }
        try {
            EGLContext eGLContext = this.d0;
            if (eGLContext != null) {
                egl10.eglDestroyContext(this.b0, eGLContext);
            }
        } catch (Throwable unused) {
        }
        this.d0 = null;
    }

    public final void d() {
        EGL10 egl10 = this.a0;
        if (egl10 == null) {
            return;
        }
        EGLSurface eGLSurface = this.e0;
        this.e0 = null;
        if (eGLSurface != null) {
            EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
            if (eGLSurface.equals(eGLSurface2)) {
                return;
            }
            try {
                egl10.eglMakeCurrent(this.b0, eGLSurface2, eGLSurface2, EGL10.EGL_NO_CONTEXT);
            } catch (Throwable unused) {
            }
            try {
                egl10.eglDestroySurface(this.b0, eGLSurface);
            } catch (Throwable unused2) {
            }
        }
    }

    public final boolean e() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.a0 = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.b0 = eglGetDisplay;
        egl10.eglInitialize(eglGetDisplay, new int[2]);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        if (!egl10.eglChooseConfig(eglGetDisplay, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 16, 12326, 8, 12344}, eGLConfigArr, 1, iArr) || iArr[0] <= 0) {
            return false;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        this.c0 = eGLConfig;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        EGLContext eglCreateContext = egl10.eglCreateContext(eglGetDisplay, eGLConfig, eGLContext, new int[]{12440, 2, 12344});
        this.d0 = eglCreateContext;
        return (eglCreateContext == null || TX2.b(eglCreateContext, eGLContext)) ? false : true;
    }

    public final void f(boolean z) {
        synchronized (this.Q) {
            this.X = z;
            this.Q.notifyAll();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e A[SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        C2877ag0 a;
        EGLSurface eGLSurface;
        boolean z;
        int eglGetError;
        try {
            Process.setThreadPriority(-4);
        } catch (Throwable unused) {
        }
        try {
            try {
            } catch (Throwable unused2) {
                d();
                try {
                    c();
                } catch (Throwable unused3) {
                }
                synchronized (this.Q) {
                    this.X = false;
                    this.Y = false;
                    this.Z = false;
                    this.Q.notifyAll();
                }
                try {
                    this.O.a();
                } catch (Throwable unused4) {
                    return;
                }
            }
        } catch (Throwable unused5) {
            c();
            synchronized (this.Q) {
            }
        }
        if (!e()) {
            try {
                d();
            } catch (Throwable unused6) {
            }
            try {
                c();
            } catch (Throwable unused7) {
            }
            synchronized (this.Q) {
                this.X = false;
                this.Y = false;
                this.Z = false;
                this.Q.notifyAll();
            }
            try {
                this.O.a();
                return;
            } catch (Throwable unused8) {
                return;
            }
        }
        while (this.Z && (a = a()) != null) {
            if (a.a) {
                d();
                f(false);
            }
            SurfaceTexture surfaceTexture = a.b;
            if (surfaceTexture != null) {
                if (this.e0 != null) {
                    d();
                }
                f(b(surfaceTexture));
            }
            if (this.e0 != null) {
                if (a.c || a.b != null) {
                    this.N.onSurfaceChanged(null, a.d, a.e);
                }
                this.N.onDrawFrame(null);
                EGL10 egl10 = this.a0;
                if (egl10 != null && (eGLSurface = this.e0) != null && (egl10.eglSwapBuffers(this.b0, eGLSurface) || ((eglGetError = egl10.eglGetError()) != 12299 && eglGetError != 12301))) {
                    z = true;
                    if (z) {
                        d();
                        f(false);
                    } else {
                        Thread.sleep(this.P);
                    }
                }
                z = false;
                if (z) {
                }
            }
        }
        try {
            d();
        } catch (Throwable unused9) {
        }
        try {
            c();
        } catch (Throwable unused10) {
        }
        synchronized (this.Q) {
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.Q.notifyAll();
        }
        this.O.a();
    }
}
