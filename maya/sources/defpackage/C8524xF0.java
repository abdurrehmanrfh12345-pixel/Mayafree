package defpackage;

/* renamed from: xF0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8524xF0 implements YE0 {
    public final JF0 a;
    public final int b;

    public C8524xF0(JF0 jf0, int i) {
        this.a = jf0;
        this.b = i;
    }

    @Override // defpackage.YE0
    public final int b() {
        return this.a.h().m;
    }

    @Override // defpackage.YE0
    public final int c() {
        return Math.min(b() - 1, ((EF0) SK.S(this.a.h().j)).a + this.b);
    }

    @Override // defpackage.YE0
    public final boolean d() {
        return !this.a.h().j.isEmpty();
    }

    @Override // defpackage.YE0
    public final void e() {
        UD0 ud0 = this.a.k;
        if (ud0 != null) {
            ud0.k();
        }
    }

    @Override // defpackage.YE0
    public final int f() {
        return Math.max(0, this.a.d.a() - this.b);
    }
}
