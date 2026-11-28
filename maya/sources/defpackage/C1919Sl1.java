package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Size;
import android.view.Surface;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Sl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1919Sl1 {
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final FloatBuffer r;
    public static final FloatBuffer s;
    public static final C8151vl t;
    public Thread c;
    public EGLConfig f;
    public Surface h;
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final HashMap b = new HashMap();
    public EGLDisplay d = EGL14.EGL_NO_DISPLAY;
    public EGLContext e = EGL14.EGL_NO_CONTEXT;
    public EGLSurface g = EGL14.EGL_NO_SURFACE;
    public int i = -1;
    public int j = -1;
    public int k = -1;
    public int l = -1;
    public int m = -1;

    static {
        Locale locale = Locale.US;
        n = "uniform mat4 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";
        o = "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nuniform mat4 uTexMatrix;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";
        p = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n    gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
        q = "#version 300 es\n#extension GL_OES_EGL_image_external : require\n#extension GL_EXT_YUV_target : require\nprecision mediump float;\nuniform __samplerExternal2DY2YEXT sTexture;\nin vec2 vTextureCoord;\nout vec4 outColor;\n\nvec3 yuvToRgb(vec3 yuv) {\n  const vec3 yuvOffset = vec3(0.0625, 0.5, 0.5);\n  const mat3 yuvToRgbColorTransform = mat3(\n    1.1689f, 1.1689f, 1.1689f,\n    0.0000f, -0.1881f, 2.1502f,\n    1.6853f, -0.6530f, 0.0000f\n  );\n  return clamp(yuvToRgbColorTransform * (yuv - yuvOffset), 0.0, 1.0);\n}\n\nvoid main() {\n  vec3 srcYuv = texture(sTexture, vTextureCoord).xyz;\n  outColor = vec4(yuvToRgb(srcYuv), 1.0);\n}";
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        asFloatBuffer.position(0);
        r = asFloatBuffer;
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(32);
        allocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer2 = allocateDirect2.asFloatBuffer();
        asFloatBuffer2.put(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
        asFloatBuffer2.position(0);
        s = asFloatBuffer2;
        t = new C8151vl(EGL14.EGL_NO_SURFACE, 0, 0);
    }

    public static void a(String str) {
        int eglGetError = EGL14.eglGetError();
        if (eglGetError == 12288) {
            return;
        }
        StringBuilder i = AbstractC1815Rl1.i(str, ": EGL error: 0x");
        i.append(Integer.toHexString(eglGetError));
        throw new IllegalStateException(i.toString());
    }

    public static void b(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError == 0) {
            return;
        }
        StringBuilder i = AbstractC1815Rl1.i(str, ": GL error 0x");
        i.append(Integer.toHexString(glGetError));
        throw new IllegalStateException(i.toString());
    }

    public static void e(int i, String str) {
        if (i < 0) {
            throw new IllegalStateException(AbstractC1815Rl1.g("Unable to locate '", str, "' in program"));
        }
    }

    public static EGLSurface j(EGLDisplay eGLDisplay, EGLConfig eGLConfig, Surface surface) {
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, new int[]{12344}, 0);
        a("eglCreateWindowSurface");
        if (eglCreateWindowSurface != null) {
            return eglCreateWindowSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    public static int m(V10 v10, UG ug) {
        if (ug == UG.b0) {
            return o(35632, v10.a() ? q : p);
        }
        try {
            ug.getClass();
            throw new IllegalArgumentException("Invalid fragment shader");
        } catch (Throwable th) {
            if (th instanceof IllegalArgumentException) {
                throw th;
            }
            throw new IllegalArgumentException("Unable to compile fragment shader", th);
        }
    }

    public static int o(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        b("glCreateShader type=" + i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        GLES20.glDeleteShader(glCreateShader);
        StringBuilder h = AbstractC1815Rl1.h("Could not compile shader type ", i, ":");
        h.append(GLES20.glGetShaderInfoLog(glCreateShader));
        throw new IllegalStateException(h.toString());
    }

    public final void c() {
        AbstractC9082zT2.h("Method call must be called on the GL thread.", this.c == Thread.currentThread());
    }

    public final void d(boolean z) {
        AbstractC9082zT2.h(z ? "OpenGlRenderer is not initialized" : "OpenGlRenderer is already initialized", z == this.a.get());
    }

    public final void f(V10 v10) {
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        this.d = eglGetDisplay;
        if (Objects.equals(eglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            throw new IllegalStateException("Unable to get EGL14 display");
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.d, iArr, 0, iArr, 1)) {
            this.d = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        int i = v10.a() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.d, new int[]{12324, i, 12323, i, 12322, i, 12321, v10.a() ? 2 : 8, 12325, 0, 12326, 0, 12352, v10.a() ? 64 : 4, 12610, !v10.a() ? 1 : 0, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            throw new IllegalStateException("Unable to find a suitable EGLConfig");
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eglCreateContext = EGL14.eglCreateContext(this.d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, v10.a() ? 3 : 2, 12344}, 0);
        a("eglCreateContext");
        this.f = eGLConfig;
        this.e = eglCreateContext;
        EGL14.eglQueryContext(this.d, eglCreateContext, 12440, new int[1], 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(V10 v10, UG ug) {
        int i;
        int i2;
        int i3;
        int m;
        int glCreateProgram;
        try {
            i3 = o(35633, v10.a() ? o : n);
            try {
                m = m(v10, ug);
                try {
                    glCreateProgram = GLES20.glCreateProgram();
                } catch (IllegalArgumentException | IllegalStateException e) {
                    i2 = -1;
                    i = m;
                    e = e;
                }
            } catch (IllegalArgumentException | IllegalStateException e2) {
                e = e2;
                i = -1;
                i2 = -1;
            }
            try {
                b("glCreateProgram");
                GLES20.glAttachShader(glCreateProgram, i3);
                b("glAttachShader");
                GLES20.glAttachShader(glCreateProgram, m);
                b("glAttachShader");
                GLES20.glLinkProgram(glCreateProgram);
                int[] iArr = new int[1];
                GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
                if (iArr[0] == 1) {
                    this.j = glCreateProgram;
                } else {
                    throw new IllegalStateException("Could not link program: " + GLES20.glGetProgramInfoLog(glCreateProgram));
                }
            } catch (IllegalArgumentException e3) {
                e = e3;
                i = m;
                e = e;
                i2 = glCreateProgram;
                if (i3 != -1) {
                    GLES20.glDeleteShader(i3);
                }
                if (i != -1) {
                    GLES20.glDeleteShader(i);
                }
                if (i2 != -1) {
                    GLES20.glDeleteProgram(i2);
                }
                throw e;
            } catch (IllegalStateException e4) {
                e = e4;
                i = m;
                e = e;
                i2 = glCreateProgram;
                if (i3 != -1) {
                }
                if (i != -1) {
                }
                if (i2 != -1) {
                }
                throw e;
            }
        } catch (IllegalArgumentException e5) {
            e = e5;
            i = -1;
            i2 = -1;
            i3 = -1;
            if (i3 != -1) {
            }
            if (i != -1) {
            }
            if (i2 != -1) {
            }
            throw e;
        } catch (IllegalStateException e6) {
            e = e6;
            i = -1;
            i2 = -1;
            i3 = -1;
            if (i3 != -1) {
            }
            if (i != -1) {
            }
            if (i2 != -1) {
            }
            throw e;
        }
    }

    public final void h() {
        EGLDisplay eGLDisplay = this.d;
        EGLConfig eGLConfig = this.f;
        Objects.requireNonNull(eGLConfig);
        EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
        a("eglCreatePbufferSurface");
        if (eglCreatePbufferSurface == null) {
            throw new IllegalStateException("surface was null");
        }
        this.g = eglCreatePbufferSurface;
    }

    public final void i() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        b("glGenTextures");
        int i = iArr[0];
        GLES20.glBindTexture(36197, i);
        b("glBindTexture " + i);
        GLES20.glTexParameterf(36197, 10241, 9728.0f);
        GLES20.glTexParameterf(36197, 10240, 9729.0f);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        b("glTexParameter");
        this.i = i;
    }

    public final String k(V10 v10) {
        d(false);
        try {
            f(v10);
            h();
            p(this.g);
            String glGetString = GLES20.glGetString(7939);
            return glGetString != null ? glGetString : "";
        } catch (IllegalStateException e) {
            e.getMessage();
            return "";
        } finally {
            q();
        }
    }

    public final void l(V10 v10, UG ug) {
        d(false);
        try {
            if (v10.a() && !k(v10).contains("GL_EXT_YUV_target")) {
                v10 = V10.d;
            }
            f(v10);
            h();
            p(this.g);
            g(v10, ug);
            n();
            i();
            t();
            this.c = Thread.currentThread();
            this.a.set(true);
        } catch (IllegalArgumentException e) {
            e = e;
            q();
            throw e;
        } catch (IllegalStateException e2) {
            e = e2;
            q();
            throw e;
        }
    }

    public final void n() {
        int glGetAttribLocation = GLES20.glGetAttribLocation(this.j, "aPosition");
        this.l = glGetAttribLocation;
        e(glGetAttribLocation, "aPosition");
        int glGetAttribLocation2 = GLES20.glGetAttribLocation(this.j, "aTextureCoord");
        this.m = glGetAttribLocation2;
        e(glGetAttribLocation2, "aTextureCoord");
        int glGetUniformLocation = GLES20.glGetUniformLocation(this.j, "uTexMatrix");
        this.k = glGetUniformLocation;
        e(glGetUniformLocation, "uTexMatrix");
    }

    public final void p(EGLSurface eGLSurface) {
        this.d.getClass();
        this.e.getClass();
        if (!EGL14.eglMakeCurrent(this.d, eGLSurface, eGLSurface, this.e)) {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    public final void q() {
        int i = this.j;
        if (i != -1) {
            GLES20.glDeleteProgram(i);
            this.j = -1;
        }
        if (!Objects.equals(this.d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            HashMap hashMap = this.b;
            for (C8151vl c8151vl : hashMap.values()) {
                if (!Objects.equals(c8151vl.a, EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.d, c8151vl.a)) {
                    try {
                        a("eglDestroySurface");
                    } catch (IllegalStateException e) {
                        e.toString();
                    }
                }
            }
            hashMap.clear();
            if (!Objects.equals(this.g, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.d, this.g);
                this.g = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.d, this.e);
                this.e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.d);
            this.d = EGL14.EGL_NO_DISPLAY;
        }
        this.f = null;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.m = -1;
        this.i = -1;
        this.h = null;
        this.c = null;
    }

    public final void r(Surface surface, boolean z) {
        if (this.h == surface) {
            this.h = null;
            p(this.g);
        }
        HashMap hashMap = this.b;
        C8151vl c8151vl = t;
        C8151vl c8151vl2 = z ? (C8151vl) hashMap.remove(surface) : (C8151vl) hashMap.put(surface, c8151vl);
        if (c8151vl2 == null || c8151vl2 == c8151vl) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.d, c8151vl2.a);
        } catch (RuntimeException e) {
            e.getMessage();
        }
    }

    public final void s(long j, float[] fArr, Surface surface) {
        d(true);
        c();
        HashMap hashMap = this.b;
        AbstractC9082zT2.h("The surface is not registered.", hashMap.containsKey(surface));
        C8151vl c8151vl = (C8151vl) hashMap.get(surface);
        Objects.requireNonNull(c8151vl);
        if (c8151vl == t) {
            try {
                EGLDisplay eGLDisplay = this.d;
                EGLConfig eGLConfig = this.f;
                Objects.requireNonNull(eGLConfig);
                EGLSurface j2 = j(eGLDisplay, eGLConfig, surface);
                int[] iArr = new int[1];
                EGL14.eglQuerySurface(this.d, j2, 12375, iArr, 0);
                int i = iArr[0];
                int[] iArr2 = new int[1];
                EGL14.eglQuerySurface(this.d, j2, 12374, iArr2, 0);
                Size size = new Size(i, iArr2[0]);
                c8151vl = new C8151vl(j2, size.getWidth(), size.getHeight());
            } catch (IllegalArgumentException | IllegalStateException e) {
                e.getMessage();
                c8151vl = null;
            }
            if (c8151vl == null) {
                return;
            } else {
                hashMap.put(surface, c8151vl);
            }
        }
        Surface surface2 = this.h;
        EGLSurface eGLSurface = c8151vl.a;
        if (surface != surface2) {
            p(eGLSurface);
            this.h = surface;
            int i2 = c8151vl.b;
            int i3 = c8151vl.c;
            GLES20.glViewport(0, 0, i2, i3);
            GLES20.glScissor(0, 0, i2, i3);
        }
        GLES20.glUniformMatrix4fv(this.k, 1, false, fArr, 0);
        b("glUniformMatrix4fv");
        GLES20.glDrawArrays(5, 0, 4);
        b("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.d, eGLSurface, j);
        if (EGL14.eglSwapBuffers(this.d, eGLSurface)) {
            return;
        }
        Integer.toHexString(EGL14.eglGetError());
        r(surface, false);
    }

    public final void t() {
        GLES20.glUseProgram(this.j);
        b("glUseProgram");
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.i);
        GLES20.glEnableVertexAttribArray(this.l);
        b("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.l, 2, 5126, false, 0, (Buffer) r);
        b("glVertexAttribPointer");
        GLES20.glEnableVertexAttribArray(this.m);
        b("glEnableVertexAttribArray");
        GLES20.glVertexAttribPointer(this.m, 2, 5126, false, 0, (Buffer) s);
        b("glVertexAttribPointer");
    }
}
