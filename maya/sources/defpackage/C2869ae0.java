package defpackage;

/* renamed from: ae0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2869ae0 {
    public final int a;

    public C2869ae0(int i) {
        this.a = i;
    }

    public final String a() {
        return "wght";
    }

    public final float b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2869ae0)) {
            return false;
        }
        C2869ae0 c2869ae0 = (C2869ae0) obj;
        c2869ae0.getClass();
        return "wght".equals("wght") && this.a == c2869ae0.a;
    }

    public final int hashCode() {
        return 113071012 + this.a;
    }

    public final String toString() {
        return AbstractC5894mj.l(new StringBuilder("FontVariation.Setting(axisName='wght', value="), this.a, ')');
    }
}
