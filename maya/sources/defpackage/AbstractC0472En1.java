package defpackage;

import android.graphics.Canvas;

/* renamed from: En1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0472En1 {
    public final EnumC0576Fn1 a;
    public float b = -1.0f;
    public float c;
    public float d;

    public AbstractC0472En1(EnumC0576Fn1 enumC0576Fn1) {
        this.a = enumC0576Fn1;
    }

    public final float a(C0056An1 c0056An1, float f) {
        float f2 = c0056An1.d;
        float f3 = f2 - this.c;
        if (f3 < 0.0f) {
            f3 += 1.0f;
        }
        this.c = f2;
        float f4 = ((f3 * f) + this.d) - ((int) r0);
        if (f4 < 0.0f) {
            f4 += 1.0f;
        }
        this.d = f4;
        return f4;
    }

    public final void b(Canvas canvas, C0056An1 c0056An1, C0160Bn1 c0160Bn1) {
        float f = c0056An1.c;
        if (f <= 0.0f) {
            return;
        }
        if (f != this.b) {
            this.b = f;
            d(f);
        }
        c(canvas, c0056An1, c0160Bn1);
    }

    public abstract void c(Canvas canvas, C0056An1 c0056An1, C0160Bn1 c0160Bn1);

    public void d(float f) {
    }
}
