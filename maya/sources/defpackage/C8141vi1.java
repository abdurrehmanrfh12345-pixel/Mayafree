package defpackage;

/* renamed from: vi1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8141vi1 implements InterfaceC1693Qh {
    public final InterfaceC1693Qh a;
    public final int b;
    public int c;

    public C8141vi1(InterfaceC1693Qh interfaceC1693Qh, int i) {
        this.a = interfaceC1693Qh;
        this.b = i;
    }

    @Override // defpackage.InterfaceC1693Qh
    public final void a(int i, Object obj) {
        this.a.a(i + (this.c == 0 ? this.b : 0), obj);
    }

    @Override // defpackage.InterfaceC1693Qh
    public final void b(Object obj) {
        this.c++;
        this.a.b(obj);
    }

    @Override // defpackage.InterfaceC1693Qh
    public final void c(int i, Object obj) {
        this.a.c(i + (this.c == 0 ? this.b : 0), obj);
    }

    @Override // defpackage.InterfaceC1693Qh
    public final void clear() {
        ZE2.c("Clear is not valid on OffsetApplier");
        throw null;
    }

    @Override // defpackage.InterfaceC1693Qh
    public final void e(int i, int i2, int i3) {
        int i4 = this.c == 0 ? this.b : 0;
        this.a.e(i + i4, i2 + i4, i3);
    }

    @Override // defpackage.InterfaceC1693Qh
    public final Object f() {
        return this.a.f();
    }

    @Override // defpackage.InterfaceC1693Qh
    public final void g(int i, int i2) {
        this.a.g(i + (this.c == 0 ? this.b : 0), i2);
    }

    @Override // defpackage.InterfaceC1693Qh
    public final void h() {
        int i = this.c;
        if (!(i > 0)) {
            ZE2.c("OffsetApplier up called with no corresponding down");
            throw null;
        }
        this.c = i - 1;
        this.a.h();
    }
}
