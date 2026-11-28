package defpackage;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/* renamed from: Cl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0254Cl {
    public static final C0254Cl c;
    public static final C0254Cl d;
    public static final C0254Cl e;
    public static final C0254Cl f;
    public static final C0254Cl g;
    public static final C0254Cl h;
    public static final C0254Cl i;
    public static final HashSet j;
    public static final List k;
    public final int a;
    public final String b;

    static {
        C0254Cl c0254Cl = new C0254Cl(4, "SD");
        c = c0254Cl;
        C0254Cl c0254Cl2 = new C0254Cl(5, "HD");
        d = c0254Cl2;
        C0254Cl c0254Cl3 = new C0254Cl(6, "FHD");
        e = c0254Cl3;
        C0254Cl c0254Cl4 = new C0254Cl(8, "UHD");
        f = c0254Cl4;
        C0254Cl c0254Cl5 = new C0254Cl(0, "LOWEST");
        g = c0254Cl5;
        C0254Cl c0254Cl6 = new C0254Cl(1, "HIGHEST");
        h = c0254Cl6;
        i = new C0254Cl(-1, "NONE");
        j = new HashSet(Arrays.asList(c0254Cl5, c0254Cl6, c0254Cl, c0254Cl2, c0254Cl3, c0254Cl4));
        k = Arrays.asList(c0254Cl4, c0254Cl3, c0254Cl2, c0254Cl);
    }

    public C0254Cl(int i2, String str) {
        this.a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0254Cl)) {
            return false;
        }
        C0254Cl c0254Cl = (C0254Cl) obj;
        return this.a == c0254Cl.a && this.b.equals(c0254Cl.b);
    }

    public final int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ConstantQuality{value=");
        sb.append(this.a);
        sb.append(", name=");
        return AbstractC6454oy.g(sb, this.b, "}");
    }
}
