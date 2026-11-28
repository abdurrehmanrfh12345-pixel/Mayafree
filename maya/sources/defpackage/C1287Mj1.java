package defpackage;

import android.content.Context;

/* renamed from: Mj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1287Mj1 implements InterfaceC7206ry2 {
    public final Context a;
    public final Object b;

    public C1287Mj1(Context context, Object obj) {
        this.a = context;
        this.b = obj;
    }

    @Override // defpackage.InterfaceC7206ry2
    public final C1548Ow2 a(String str, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        InterfaceC0872Ij1 interfaceC0872Ij1 = (InterfaceC0872Ij1) KX2.f(F30.N, new C1184Lj1(this, str, interfaceC0543Ff02, null));
        if (interfaceC0872Ij1 instanceof C0664Gj1) {
            return null;
        }
        if (interfaceC0872Ij1 instanceof C0560Fj1) {
            return ((C0560Fj1) interfaceC0872Ij1).a.a();
        }
        if (TX2.b(interfaceC0872Ij1, C0456Ej1.a)) {
            return new C1548Ow2(3, "still loading");
        }
        if (TX2.b(interfaceC0872Ij1, C0768Hj1.a)) {
            return new C1548Ow2(4, "nothing sayable");
        }
        throw new RuntimeException();
    }

    @Override // defpackage.InterfaceC7206ry2
    public final void b() {
    }

    @Override // defpackage.InterfaceC7206ry2
    public final int c() {
        return 0;
    }

    @Override // defpackage.InterfaceC7206ry2
    public final String getName() {
        return "hunter_local";
    }
}
