package defpackage;

/* renamed from: Iy, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0930Iy implements InterfaceC0947Jc0 {
    public static final C0930Iy a = new Object();
    public static Boolean b;

    @Override // defpackage.InterfaceC0947Jc0
    public final boolean a() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        EX2.f("canFocus is read before it is written");
        throw null;
    }

    @Override // defpackage.InterfaceC0947Jc0
    public final void b(boolean z) {
        b = Boolean.valueOf(z);
    }
}
