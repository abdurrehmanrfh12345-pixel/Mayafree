package defpackage;

import org.tensorflow.lite.Interpreter;

/* renamed from: qz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6961qz2 {
    public final Interpreter a;
    public final Interpreter b;
    public final Interpreter c;
    public final Interpreter d;
    public final Interpreter e;
    public final Interpreter f;
    public final String g;
    public final Object h = new Object();
    public volatile boolean i;
    public volatile boolean j;

    public C6961qz2(Interpreter interpreter, Interpreter interpreter2, Interpreter interpreter3, Interpreter interpreter4, Interpreter interpreter5, Interpreter interpreter6, String str) {
        this.a = interpreter;
        this.b = interpreter2;
        this.c = interpreter3;
        this.d = interpreter4;
        this.e = interpreter5;
        this.f = interpreter6;
        this.g = str;
    }

    public final void a() {
        synchronized (this.h) {
            this.i = true;
            try {
                this.a.close();
            } catch (Throwable unused) {
            }
            try {
                this.b.close();
            } catch (Throwable unused2) {
            }
            try {
                this.c.close();
            } catch (Throwable unused3) {
            }
            try {
                this.d.close();
            } catch (Throwable unused4) {
            }
            Interpreter interpreter = this.e;
            if (interpreter != null) {
                try {
                    interpreter.close();
                } catch (Throwable unused5) {
                }
            }
            Interpreter interpreter2 = this.f;
            if (interpreter2 != null) {
                try {
                    interpreter2.close();
                } catch (Throwable unused6) {
                }
            }
        }
    }
}
