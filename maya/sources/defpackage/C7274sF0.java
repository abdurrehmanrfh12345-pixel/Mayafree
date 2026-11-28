package defpackage;

/* renamed from: sF0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7274sF0 implements InterfaceC7024rF0 {
    public final /* synthetic */ JF0 a;
    public final /* synthetic */ boolean b;

    public C7274sF0(JF0 jf0, boolean z) {
        this.a = jf0;
        this.b = z;
    }

    @Override // defpackage.InterfaceC7024rF0
    public final Object a(int i, CS cs) {
        C4275gF2 c4275gF2 = JF0.x;
        Object j = this.a.j(i, 0, cs);
        return j == EnumC7579tT.N ? j : C0589Fq2.a;
    }

    @Override // defpackage.InterfaceC7024rF0
    public final int b() {
        long a;
        JF0 jf0 = this.a;
        if (jf0.h().n == EnumC2135Un1.N) {
            J61 j61 = jf0.h().q;
            a = OX2.a(j61.b(), j61.a()) & 4294967295L;
        } else {
            J61 j612 = jf0.h().q;
            a = OX2.a(j612.b(), j612.a()) >> 32;
        }
        return (int) a;
    }

    @Override // defpackage.InterfaceC7024rF0
    public final float c() {
        JF0 jf0 = this.a;
        return (jf0.d.b.h() * 500) + jf0.d.c.h();
    }

    @Override // defpackage.InterfaceC7024rF0
    public final RK d() {
        return this.b ? new RK(-1, 1) : new RK(1, -1);
    }

    @Override // defpackage.InterfaceC7024rF0
    public final int e() {
        JF0 jf0 = this.a;
        return (-jf0.h().k) + jf0.h().o;
    }

    @Override // defpackage.InterfaceC7024rF0
    public final float f() {
        JF0 jf0 = this.a;
        int h = jf0.d.b.h();
        int h2 = jf0.d.c.h();
        return jf0.c() ? (h * 500) + h2 + 100 : (h * 500) + h2;
    }
}
