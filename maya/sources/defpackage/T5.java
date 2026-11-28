package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class T5 {
    public final String a;
    public final List b;
    public final int c;
    public final String d;
    public final Integer e;
    public final String f;

    public T5(String str, List list, int i, String str2, Integer num, String str3) {
        this.a = str;
        this.b = list;
        this.c = i;
        this.d = str2;
        this.e = num;
        this.f = str3;
    }

    public static T5 a(T5 t5, List list, int i, String str, Integer num, String str2, int i2) {
        if ((i2 & 2) != 0) {
            list = t5.b;
        }
        List list2 = list;
        if ((i2 & 4) != 0) {
            i = t5.c;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str = t5.d;
        }
        String str3 = str;
        if ((i2 & 16) != 0) {
            num = t5.e;
        }
        Integer num2 = num;
        if ((i2 & 32) != 0) {
            str2 = t5.f;
        }
        return new T5(t5.a, list2, i3, str3, num2, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T5)) {
            return false;
        }
        T5 t5 = (T5) obj;
        return TX2.b(this.a, t5.a) && TX2.b(this.b, t5.b) && this.c == t5.c && TX2.b(this.d, t5.d) && TX2.b(this.e, t5.e) && TX2.b(this.f, t5.f);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC3637di0.i(this.c, AbstractC8232w42.d(this.b, this.a.hashCode() * 31, 31), 31), this.d, 31);
        Integer num = this.e;
        int hashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("AgentTaskState(title=");
        sb.append(this.a);
        sb.append(", steps=");
        sb.append(this.b);
        sb.append(", phase=");
        switch (this.c) {
            case 1:
                str = "PLANNING";
                break;
            case 2:
                str = "RUNNING";
                break;
            case 3:
                str = "WAITING_CONFIRM";
                break;
            case 4:
                str = "DONE";
                break;
            case 5:
                str = "FAILED";
                break;
            case 6:
                str = "CANCELLED";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", statusLine=");
        sb.append(this.d);
        sb.append(", currentStepId=");
        sb.append(this.e);
        sb.append(", captionPreview=");
        return AbstractC6454oy.g(sb, this.f, ")");
    }

    public /* synthetic */ T5(int i, int i2, String str, String str2, List list) {
        this(str, list, i, (i2 & 8) != 0 ? "" : str2, null, null);
    }
}
