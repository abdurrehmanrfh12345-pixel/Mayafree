package defpackage;

/* renamed from: fM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4051fM1 {
    public int c;
    public boolean e;
    public String f;
    public final int a = 6;
    public final C3886ei b = new C3886ei();
    public String d = "";

    public final synchronized void a(String str, boolean z) {
        this.f = str;
        if (z) {
            this.e = true;
        }
    }

    public final synchronized void b() {
        this.b.clear();
        this.c = 0;
        this.f = null;
        this.e = false;
        this.d = "";
    }

    public final synchronized void c() {
        this.b.clear();
        this.c = 0;
        if (this.f == null) {
            this.e = false;
        }
    }
}
