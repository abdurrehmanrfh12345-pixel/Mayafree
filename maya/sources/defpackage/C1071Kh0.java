package defpackage;

/* renamed from: Kh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1071Kh0 implements InterfaceC7251s91 {
    public static final C1071Kh0 b = new C1071Kh0(0);
    public final /* synthetic */ int a;

    public /* synthetic */ C1071Kh0(int i) {
        this.a = i;
    }

    @Override // defpackage.InterfaceC7251s91
    public final boolean isSupported(Class cls) {
        switch (this.a) {
            case 0:
                return AbstractC1382Nh0.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override // defpackage.InterfaceC7251s91
    public final GE1 messageInfoFor(Class cls) {
        switch (this.a) {
            case 0:
                if (!AbstractC1382Nh0.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (GE1) AbstractC1382Nh0.g(cls.asSubclass(AbstractC1382Nh0.class)).f(3);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
