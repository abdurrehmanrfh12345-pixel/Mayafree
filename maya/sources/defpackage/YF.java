package defpackage;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class YF {
    public final int a;
    public final Method b;

    public YF(int i, Method method) {
        this.a = i;
        this.b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YF)) {
            return false;
        }
        YF yf = (YF) obj;
        return this.a == yf.a && this.b.getName().equals(yf.b.getName());
    }

    public final int hashCode() {
        return this.b.getName().hashCode() + (this.a * 31);
    }
}
