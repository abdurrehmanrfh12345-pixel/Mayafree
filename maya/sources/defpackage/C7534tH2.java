package defpackage;

import java.util.Arrays;

/* renamed from: tH2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7534tH2 {
    public final C6374oe a;
    public final C3605da0 b;

    public /* synthetic */ C7534tH2(C6374oe c6374oe, C3605da0 c3605da0) {
        this.a = c6374oe;
        this.b = c3605da0;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C7534tH2)) {
            C7534tH2 c7534tH2 = (C7534tH2) obj;
            if (AbstractC8312wO2.a(this.a, c7534tH2.a) && AbstractC8312wO2.a(this.b, c7534tH2.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        C4275gF2 c4275gF2 = new C4275gF2(this);
        c4275gF2.g(this.a, "key");
        c4275gF2.g(this.b, "feature");
        return c4275gF2.toString();
    }
}
