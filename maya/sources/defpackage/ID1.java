package defpackage;

/* loaded from: classes2.dex */
public final class ID1 extends JD1 implements WA0, InterfaceC0959Jf0 {
    @Override // defpackage.AbstractC1749Qv
    public final NA0 c() {
        AbstractC5784mH1.a.getClass();
        return this;
    }

    public final void h() {
        if (this.T) {
            throw new UnsupportedOperationException("Kotlin reflection is not yet supported for synthetic Java properties");
        }
        NA0 f = f();
        if (f == this) {
            throw new Error("Kotlin reflection implementation is not found at runtime. Make sure you have kotlin-reflect.jar in the classpath");
        }
        ((ID1) ((WA0) f)).h();
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        h();
        throw null;
    }
}
