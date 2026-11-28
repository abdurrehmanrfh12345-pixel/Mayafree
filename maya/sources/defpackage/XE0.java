package defpackage;

/* loaded from: classes.dex */
public final class XE0 implements InterfaceC0632Gb1 {
    public static final VE0 g = new Object();
    public final YE0 b;
    public final C0123Be0 c;
    public final boolean d;
    public final HD0 e;
    public final EnumC2135Un1 f;

    public XE0(YE0 ye0, C0123Be0 c0123Be0, boolean z, HD0 hd0, EnumC2135Un1 enumC2135Un1) {
        this.b = ye0;
        this.c = c0123Be0;
        this.d = z;
        this.e = hd0;
        this.f = enumC2135Un1;
    }

    @Override // defpackage.InterfaceC0632Gb1
    public final QD1 getKey() {
        return AbstractC2137Uo.a;
    }

    @Override // defpackage.InterfaceC0632Gb1
    public final Object getValue() {
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x002e, code lost:
    
        if (r3 == defpackage.EnumC2135Un1.N) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r3 == defpackage.EnumC2135Un1.O) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r0 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(UE0 ue0, int i) {
        boolean z;
        boolean a = AbstractC5591lV2.a(i, 5) ? true : AbstractC5591lV2.a(i, 6);
        EnumC2135Un1 enumC2135Un1 = this.f;
        if (!a) {
            if (!(AbstractC5591lV2.a(i, 3) ? true : AbstractC5591lV2.a(i, 4))) {
                if (!(AbstractC5591lV2.a(i, 1) ? true : AbstractC5591lV2.a(i, 2))) {
                    throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction".toString());
                }
            }
            z = false;
        }
        if (z) {
            return false;
        }
        if (n(i)) {
            if (ue0.b < this.b.b() - 1) {
                return true;
            }
        } else if (ue0.a > 0) {
            return true;
        }
        return false;
    }

    public final boolean n(int i) {
        if (!AbstractC5591lV2.a(i, 1)) {
            if (AbstractC5591lV2.a(i, 2)) {
                return true;
            }
            boolean a = AbstractC5591lV2.a(i, 5);
            boolean z = this.d;
            if (!a) {
                if (!AbstractC5591lV2.a(i, 6)) {
                    boolean a2 = AbstractC5591lV2.a(i, 3);
                    HD0 hd0 = this.e;
                    if (a2) {
                        int ordinal = hd0.ordinal();
                        if (ordinal != 0) {
                            if (ordinal != 1) {
                                throw new RuntimeException();
                            }
                            if (!z) {
                                return true;
                            }
                        }
                    } else {
                        if (!AbstractC5591lV2.a(i, 4)) {
                            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction".toString());
                        }
                        int ordinal2 = hd0.ordinal();
                        if (ordinal2 != 0) {
                            if (ordinal2 != 1) {
                                throw new RuntimeException();
                            }
                        } else if (!z) {
                            return true;
                        }
                    }
                } else if (!z) {
                    return true;
                }
            }
            return z;
        }
        return false;
    }
}
