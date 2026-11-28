package defpackage;

/* renamed from: vk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8150vk2 implements InterfaceC8069vQ1 {
    public final /* synthetic */ InterfaceC8069vQ1 a;
    public final C2840aX b;
    public final C2840aX c;

    public C8150vk2(InterfaceC8069vQ1 interfaceC8069vQ1, C8400wk2 c8400wk2) {
        this.a = interfaceC8069vQ1;
        this.b = AbstractC6217o03.e(new C7900uk2(c8400wk2, 1));
        this.c = AbstractC6217o03.e(new C7900uk2(c8400wk2, 0));
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final boolean a() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final boolean b() {
        return this.a.b();
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final boolean c() {
        return ((Boolean) this.b.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final float d(float f) {
        return this.a.d(f);
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final Object e(EnumC2407Xd1 enumC2407Xd1, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        return this.a.e(enumC2407Xd1, interfaceC0959Jf0, cs);
    }
}
