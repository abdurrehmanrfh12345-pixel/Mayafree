package defpackage;

/* renamed from: cs2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3428cs2 {
    public boolean d;
    public long f;
    public boolean g;
    public long h;
    public long i;
    public boolean k;
    public int n;
    public final long a = 2000;
    public final long b = 1100;
    public final int c = 500;
    public boolean e = true;
    public boolean j = true;
    public float l = 0.005f;
    public final C3886ei m = new C3886ei();

    public final void a(C9202zx2 c9202zx2) {
        this.k = false;
        C3886ei c3886ei = this.m;
        if (c3886ei.isEmpty()) {
            return;
        }
        while (!c3886ei.isEmpty()) {
            c9202zx2.l(c3886ei.o());
        }
        this.n = 0;
    }

    public final void b() {
        this.m.clear();
        this.n = 0;
        this.g = false;
        this.h = 0L;
        this.i = 0L;
        this.j = true;
        this.k = false;
        this.e = true;
        this.f = 0L;
        this.l = 0.005f;
    }
}
