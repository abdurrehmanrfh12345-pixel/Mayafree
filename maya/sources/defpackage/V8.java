package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: classes.dex */
public final class V8 implements GLSurfaceView.Renderer {
    public static final float[] w = {-1.0f, -1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};
    public final InterfaceC0543Ff0 a;
    public final InterfaceC0439Ef0 b;
    public int c;
    public int d;
    public SurfaceTexture e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final float[] k = new float[16];
    public int l = 1;
    public int m = 1;
    public volatile int n;
    public volatile int o;
    public volatile boolean p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public final FloatBuffer v;

    public V8(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.a = interfaceC0543Ff0;
        this.b = interfaceC0439Ef0;
        FloatBuffer asFloatBuffer = ByteBuffer.allocateDirect(64).order(ByteOrder.nativeOrder()).asFloatBuffer();
        asFloatBuffer.put(w);
        asFloatBuffer.position(0);
        this.v = asFloatBuffer;
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onDrawFrame(GL10 gl10) {
        float f;
        float f2;
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16384);
        SurfaceTexture surfaceTexture = this.e;
        if (surfaceTexture == null) {
            return;
        }
        if (this.f) {
            this.f = false;
            try {
                surfaceTexture.updateTexImage();
                surfaceTexture.getTransformMatrix(this.k);
            } catch (Throwable unused) {
            }
        }
        if (this.n <= 0 || this.o <= 0) {
            return;
        }
        float f3 = 1.0f;
        if (this.p) {
            GLES20.glDisable(3042);
            GLES20.glUseProgram(this.q);
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(36197, this.d);
            GLES20.glUniformMatrix4fv(this.t, 1, false, this.k, 0);
            float f4 = this.n / this.o;
            float f5 = this.l / this.m;
            if (f5 > f4) {
                f2 = f5 / f4;
            } else {
                float f6 = f4 / f5;
                f2 = 1.0f;
                f3 = f6;
            }
            GLES20.glUniform2f(this.u, f3, f2);
            this.v.position(0);
            GLES20.glVertexAttribPointer(this.r, 2, 5126, false, 16, (Buffer) this.v);
            GLES20.glEnableVertexAttribArray(this.r);
            this.v.position(2);
            GLES20.glVertexAttribPointer(this.s, 2, 5126, false, 16, (Buffer) this.v);
            GLES20.glEnableVertexAttribArray(this.s);
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.r);
            GLES20.glDisableVertexAttribArray(this.s);
            return;
        }
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        GLES20.glUseProgram(this.c);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, this.d);
        GLES20.glUniformMatrix4fv(this.i, 1, false, this.k, 0);
        float f7 = this.n / (this.o / 2.0f);
        float f8 = this.l / this.m;
        if (f8 > f7) {
            f = f8 / f7;
        } else {
            float f9 = f7 / f8;
            f = 1.0f;
            f3 = f9;
        }
        GLES20.glUniform2f(this.j, f3, f);
        this.v.position(0);
        GLES20.glVertexAttribPointer(this.g, 2, 5126, false, 16, (Buffer) this.v);
        GLES20.glEnableVertexAttribArray(this.g);
        this.v.position(2);
        GLES20.glVertexAttribPointer(this.h, 2, 5126, false, 16, (Buffer) this.v);
        GLES20.glEnableVertexAttribArray(this.h);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisableVertexAttribArray(this.g);
        GLES20.glDisableVertexAttribArray(this.h);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceChanged(GL10 gl10, int i, int i2) {
        this.l = Math.max(1, i);
        int max = Math.max(1, i2);
        this.m = max;
        GLES20.glViewport(0, 0, this.l, max);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public final void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        int glCreateShader = GLES20.glCreateShader(35633);
        GLES20.glShaderSource(glCreateShader, "\n            attribute vec4 aPosition;\n            attribute vec2 aTexCoord;\n            uniform mat4 uStMatrix;\n            uniform vec2 uScale;\n            varying vec2 vColour;\n            varying vec2 vAlpha;\n            void main() {\n                // Multiplied, not divided: centre-crop means the content spills\n                // past the viewport on one axis and gets clipped, rather than\n                // being squeezed to fit inside it.\n                gl_Position = vec4(aPosition.xy * uScale, 0.0, 1.0);\n                // Both halves are read bottom-up.\n                //\n                // The file is unambiguous - colour in the top half, matte in\n                // the bottom - but between GL's texture origin and the\n                // SurfaceTexture transform, our v runs the opposite way to the\n                // frame. Two device builds established it rather than theory:\n                // sampling [0, 0.5] drew the matte (a white silhouette), and\n                // sampling [0.5, 1] upward drew her upside down. So the colour\n                // is [0.5, 1] traversed downward, and the matte is the same\n                // traversal one half-frame below it.\n                //\n                // If a future device ever shows the silhouette or an upside\n                // down Maya, these two lines are the whole bug.\n                vColour = (uStMatrix * vec4(aTexCoord.x, 1.0 - aTexCoord.y * 0.5, 0.0, 1.0)).xy;\n                vAlpha  = (uStMatrix * vec4(aTexCoord.x, 0.5 - aTexCoord.y * 0.5, 0.0, 1.0)).xy;\n            }\n        ");
        GLES20.glCompileShader(glCreateShader);
        int glCreateShader2 = GLES20.glCreateShader(35632);
        GLES20.glShaderSource(glCreateShader2, "\n            #extension GL_OES_EGL_image_external : require\n            precision mediump float;\n            uniform samplerExternalOES uTexture;\n            varying vec2 vColour;\n            varying vec2 vAlpha;\n            void main() {\n                vec3 c = texture2D(uTexture, vColour).rgb;\n                float a = texture2D(uTexture, vAlpha).r;\n                // Premultiplied already, so the colour is not divided by alpha.\n                gl_FragColor = vec4(c, a);\n            }\n        ");
        GLES20.glCompileShader(glCreateShader2);
        int glCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(glCreateProgram, glCreateShader);
        GLES20.glAttachShader(glCreateProgram, glCreateShader2);
        GLES20.glLinkProgram(glCreateProgram);
        this.c = glCreateProgram;
        this.g = GLES20.glGetAttribLocation(glCreateProgram, "aPosition");
        this.h = GLES20.glGetAttribLocation(this.c, "aTexCoord");
        this.i = GLES20.glGetUniformLocation(this.c, "uStMatrix");
        this.j = GLES20.glGetUniformLocation(this.c, "uScale");
        int glCreateShader3 = GLES20.glCreateShader(35633);
        GLES20.glShaderSource(glCreateShader3, "\n            attribute vec4 aPosition;\n            attribute vec2 aTexCoord;\n            uniform mat4 uStMatrix;\n            uniform vec2 uScale;\n            varying vec2 vTex;\n            void main() {\n                gl_Position = vec4(aPosition.xy * uScale, 0.0, 1.0);\n                vTex = (uStMatrix * vec4(aTexCoord.x, 1.0 - aTexCoord.y, 0.0, 1.0)).xy;\n            }\n        ");
        GLES20.glCompileShader(glCreateShader3);
        int glCreateShader4 = GLES20.glCreateShader(35632);
        GLES20.glShaderSource(glCreateShader4, "\n            #extension GL_OES_EGL_image_external : require\n            precision mediump float;\n            uniform samplerExternalOES uTexture;\n            varying vec2 vTex;\n            void main() {\n                gl_FragColor = vec4(texture2D(uTexture, vTex).rgb, 1.0);\n            }\n        ");
        GLES20.glCompileShader(glCreateShader4);
        int glCreateProgram2 = GLES20.glCreateProgram();
        GLES20.glAttachShader(glCreateProgram2, glCreateShader3);
        GLES20.glAttachShader(glCreateProgram2, glCreateShader4);
        GLES20.glLinkProgram(glCreateProgram2);
        this.q = glCreateProgram2;
        this.r = GLES20.glGetAttribLocation(glCreateProgram2, "aPosition");
        this.s = GLES20.glGetAttribLocation(this.q, "aTexCoord");
        this.t = GLES20.glGetUniformLocation(this.q, "uStMatrix");
        this.u = GLES20.glGetUniformLocation(this.q, "uScale");
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i = iArr[0];
        this.d = i;
        GLES20.glBindTexture(36197, i);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.d);
        surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: U8
            @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
            public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                V8 v8 = V8.this;
                v8.f = true;
                v8.b.a();
            }
        });
        this.e = surfaceTexture;
        this.a.l(surfaceTexture);
    }
}
