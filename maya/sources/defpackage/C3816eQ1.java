package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: eQ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3816eQ1 implements InterfaceC8069vQ1 {
    public static final C4275gF2 i;
    public final C2663Zp1 a;
    public float e;
    public final C2663Zp1 b = AbstractC5717m03.i(0);
    public final C7121rd1 c = new C7121rd1();
    public final C2663Zp1 d = AbstractC5717m03.i(Reader.READ_DONE);
    public final XV f = new XV(new C6428or1(this, 15));
    public final C2840aX g = AbstractC6217o03.e(new C3566dQ1(this, 1));
    public final C2840aX h = AbstractC6217o03.e(new C3566dQ1(this, 0));

    static {
        C8807yN1 c8807yN1 = C8807yN1.Z;
        C3315cQ1 c3315cQ1 = C3315cQ1.P;
        C4275gF2 c4275gF2 = AbstractC8057vN1.a;
        i = new C4275gF2(15, c8807yN1, c3315cQ1);
    }

    public C3816eQ1(int i2) {
        this.a = AbstractC5717m03.i(i2);
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final boolean a() {
        return ((Boolean) this.h.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final boolean b() {
        return this.f.b();
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final boolean c() {
        return ((Boolean) this.g.getValue()).booleanValue();
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final float d(float f) {
        return this.f.d(f);
    }

    @Override // defpackage.InterfaceC8069vQ1
    public final Object e(EnumC2407Xd1 enumC2407Xd1, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        Object e = this.f.e(enumC2407Xd1, interfaceC0959Jf0, cs);
        return e == EnumC7579tT.N ? e : C0589Fq2.a;
    }

    public final int f() {
        return this.d.h();
    }

    public final int g() {
        return this.a.h();
    }
}
