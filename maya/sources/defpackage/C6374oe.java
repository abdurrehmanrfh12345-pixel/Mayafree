package defpackage;

import java.util.Arrays;

/* renamed from: oe, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6374oe {
    public final int a;
    public final C6527pF2 b;
    public final InterfaceC1365Nd c;
    public final String d;

    public C6374oe(C6527pF2 c6527pF2, InterfaceC1365Nd interfaceC1365Nd, String str) {
        this.b = c6527pF2;
        this.c = interfaceC1365Nd;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{c6527pF2, interfaceC1365Nd, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C6374oe)) {
            return false;
        }
        C6374oe c6374oe = (C6374oe) obj;
        return AbstractC8312wO2.a(this.b, c6374oe.b) && AbstractC8312wO2.a(this.c, c6374oe.c) && AbstractC8312wO2.a(this.d, c6374oe.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
