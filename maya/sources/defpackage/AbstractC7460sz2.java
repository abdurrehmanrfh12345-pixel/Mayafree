package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;

/* renamed from: sz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7460sz2 {
    public static volatile List a = H30.N;

    public static String a(String str, C7210rz2 c7210rz2, long j) {
        long j2 = j - c7210rz2.a;
        String format = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7210rz2.e)}, 1));
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" ");
        sb.append(j2);
        sb.append("ms after a ");
        sb.append(c7210rz2.b);
        sb.append(" near-miss (streak=");
        sb.append(c7210rz2.c);
        sb.append("/");
        AbstractC8195vw.t(c7210rz2.d, " peak=", format, " why=", sb);
        return AbstractC6454oy.g(sb, c7210rz2.f, ")");
    }

    public static C7210rz2 b(List list, long j, long j2, long j3) {
        Object obj;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            long j4 = j - ((C7210rz2) obj).a;
            if (j3 <= j4 && j4 <= j2) {
                break;
            }
        }
        return (C7210rz2) obj;
    }
}
