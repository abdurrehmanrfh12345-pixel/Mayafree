package defpackage;

/* renamed from: so, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7413so {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public float h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;

    public final void a(int i) {
        int C = AbstractC8195vw.C(i);
        if (C == 1) {
            this.c++;
        } else if (C == 2) {
            this.d++;
        } else {
            if (C != 3) {
                return;
            }
            this.e++;
        }
    }

    public final void b(C3159bo c3159bo) {
        this.a++;
        if (c3159bo.d) {
            this.b++;
        }
        int i = this.g;
        int i2 = c3159bo.b;
        if (i2 > i) {
            this.g = i2;
        }
        float f = this.h;
        float f2 = c3159bo.c;
        if (f2 > f) {
            this.h = f2;
        }
        if (c3159bo.e) {
            this.i++;
        }
    }

    public final void c() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0.0f;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
    }
}
