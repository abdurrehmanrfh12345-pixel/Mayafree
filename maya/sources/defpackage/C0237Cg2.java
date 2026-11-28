package defpackage;

import java.util.Arrays;

/* renamed from: Cg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0237Cg2 implements InterfaceC1365Nd {
    public static final C0237Cg2 c = new C0237Cg2(null);
    public final String b;

    public /* synthetic */ C0237Cg2(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0237Cg2) {
            return AbstractC8312wO2.a(this.b, ((C0237Cg2) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b});
    }
}
