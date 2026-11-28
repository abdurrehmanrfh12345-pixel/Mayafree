package defpackage;

/* renamed from: ei0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3887ei0 {
    public boolean a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public boolean f;
    public int g;
    public int h;
    public long i;

    public /* synthetic */ C3887ei0(int i, int i2, int i3) {
        this(false, false, 0L, 0, 0, false, (i3 & 64) != 0 ? 0 : i, (i3 & 128) != 0 ? -1000 : i2, -1L);
    }

    public final boolean a(boolean z) {
        return this.g - this.h >= (z ? 3 : 10);
    }

    public final void b() {
        this.a = false;
        this.b = false;
        this.d = 0;
        this.e = 0;
        this.f = false;
        this.c = 0L;
    }

    public C3887ei0(boolean z, boolean z2, long j, int i, int i2, boolean z3, int i3, int i4, long j2) {
        this.a = z;
        this.b = z2;
        this.c = j;
        this.d = i;
        this.e = i2;
        this.f = z3;
        this.g = i3;
        this.h = i4;
        this.i = j2;
    }
}
