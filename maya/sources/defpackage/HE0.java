package defpackage;

/* loaded from: classes.dex */
public final class HE0 {
    public final /* synthetic */ int a;
    public final C2663Zp1 b;
    public final C2663Zp1 c;
    public boolean d;
    public Object e;
    public final C5275kF0 f;

    public HE0(int i, int i2, int i3) {
        this.a = i3;
        switch (i3) {
            case 1:
                this.b = AbstractC5717m03.i(i);
                this.c = AbstractC5717m03.i(i2);
                this.f = new C5275kF0(i, 30, 100);
                return;
            default:
                this.b = AbstractC5717m03.i(i);
                this.c = AbstractC5717m03.i(i2);
                this.f = new C5275kF0(i, 90, 200);
                return;
        }
    }

    public final int a() {
        switch (this.a) {
            case 0:
                return this.b.h();
            default:
                return this.b.h();
        }
    }

    public final int b() {
        switch (this.a) {
            case 0:
                return this.c.h();
            default:
                return this.c.h();
        }
    }

    public final void c(int i, int i2) {
        switch (this.a) {
            case 0:
                if (i >= 0.0f) {
                    this.b.i(i);
                    this.f.c(i);
                    this.c.i(i2);
                    return;
                } else {
                    throw new IllegalArgumentException(("Index should be non-negative (" + i + ')').toString());
                }
            default:
                if (i >= 0.0f) {
                    this.b.i(i);
                    this.f.c(i);
                    this.c.i(i2);
                    return;
                } else {
                    throw new IllegalArgumentException(("Index should be non-negative (" + i + ')').toString());
                }
        }
    }
}
