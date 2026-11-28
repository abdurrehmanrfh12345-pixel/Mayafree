package defpackage;

/* loaded from: classes.dex */
public final class V10 {
    public static final V10 c = new V10(0, 0);
    public static final V10 d = new V10(1, 8);
    public static final V10 e = new V10(3, 10);
    public static final V10 f = new V10(4, 10);
    public static final V10 g = new V10(5, 10);
    public static final V10 h = new V10(6, 10);
    public static final V10 i = new V10(6, 8);
    public final int a;
    public final int b;

    public V10(int i2, int i3) {
        this.a = i2;
        this.b = i3;
    }

    public final boolean a() {
        return b() && this.a != 1 && this.b == 10;
    }

    public final boolean b() {
        int i2 = this.a;
        return (i2 == 0 || i2 == 2 || this.b == 0) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof V10)) {
            return false;
        }
        V10 v10 = (V10) obj;
        return this.a == v10.a && this.b == v10.b;
    }

    public final int hashCode() {
        return this.b ^ ((this.a ^ 1000003) * 1000003);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DynamicRange@");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("{encoding=");
        switch (this.a) {
            case 0:
                str = "UNSPECIFIED";
                break;
            case 1:
                str = "SDR";
                break;
            case 2:
                str = "HDR_UNSPECIFIED";
                break;
            case 3:
                str = "HLG";
                break;
            case 4:
                str = "HDR10";
                break;
            case 5:
                str = "HDR10_PLUS";
                break;
            case 6:
                str = "DOLBY_VISION";
                break;
            default:
                str = "<Unknown>";
                break;
        }
        sb.append(str);
        sb.append(", bitDepth=");
        return AbstractC5894mj.m(sb, this.b, "}");
    }
}
