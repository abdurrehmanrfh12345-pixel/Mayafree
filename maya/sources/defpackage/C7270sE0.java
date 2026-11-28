package defpackage;

/* renamed from: sE0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7270sE0 implements YE0 {
    public final QE0 a;

    public C7270sE0(QE0 qe0) {
        this.a = qe0;
    }

    @Override // defpackage.YE0
    public final int b() {
        return this.a.g().j;
    }

    @Override // defpackage.YE0
    public final int c() {
        return ((FE0) SK.S(this.a.g().g)).a;
    }

    @Override // defpackage.YE0
    public final boolean d() {
        return !this.a.g().g.isEmpty();
    }

    @Override // defpackage.YE0
    public final void e() {
        UD0 ud0 = this.a.h;
        if (ud0 != null) {
            ud0.k();
        }
    }

    @Override // defpackage.YE0
    public final int f() {
        return this.a.b.a();
    }
}
