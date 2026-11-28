package defpackage;

/* loaded from: classes.dex */
public final class AI0 {
    public EnumC6037nI0 a;
    public InterfaceC8286wI0 b;

    public final void a(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
        EnumC6037nI0 a = enumC5787mI0.a();
        EnumC6037nI0 enumC6037nI0 = this.a;
        if (a.compareTo(enumC6037nI0) < 0) {
            enumC6037nI0 = a;
        }
        this.a = enumC6037nI0;
        this.b.w(interfaceC9036zI0, enumC5787mI0);
        this.a = a;
    }
}
