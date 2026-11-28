package defpackage;

import android.opengl.EGLSurface;

/* renamed from: vl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8151vl {
    public final EGLSurface a;
    public final int b;
    public final int c;

    public C8151vl(EGLSurface eGLSurface, int i, int i2) {
        if (eGLSurface == null) {
            throw new NullPointerException("Null eglSurface");
        }
        this.a = eGLSurface;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8151vl)) {
            return false;
        }
        C8151vl c8151vl = (C8151vl) obj;
        return this.a.equals(c8151vl.a) && this.b == c8151vl.b && this.c == c8151vl.c;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OutputSurface{eglSurface=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        return AbstractC5894mj.m(sb, this.c, "}");
    }
}
