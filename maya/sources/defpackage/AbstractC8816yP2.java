package defpackage;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;

/* renamed from: yP2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8816yP2 {
    public static final W92 a = new Object();

    public static String a(C3658dn1 c3658dn1) {
        StringBuilder sb = new StringBuilder(128);
        sb.append("{\"ts\":");
        sb.append(d(c3658dn1.a));
        sb.append(",\"kind\":");
        sb.append(c(c3658dn1.b));
        String str = c3658dn1.c;
        if (str.length() > 0) {
            sb.append(",\"tag\":");
            sb.append(c(str));
        }
        Boolean bool = c3658dn1.d;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            sb.append(",\"ok\":");
            sb.append(booleanValue);
        }
        Long l = c3658dn1.e;
        if (l != null) {
            long longValue = l.longValue();
            sb.append(",\"dur_ms\":");
            sb.append(longValue);
        }
        Map map = c3658dn1.f;
        boolean z = true;
        if (!map.isEmpty()) {
            sb.append(",\"data\":{");
            for (Map.Entry entry : map.entrySet()) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                if (!z) {
                    sb.append(',');
                }
                sb.append(c(str2));
                sb.append(':');
                sb.append(c(str3));
                z = false;
            }
            sb.append('}');
        }
        sb.append('}');
        return sb.toString();
    }

    public static H70 b(A70 a70) {
        float[] fArr = a70.f;
        float f = (fArr[0] + fArr[2]) / 2.0f;
        float f2 = (fArr[1] + fArr[3]) / 2.0f;
        float f3 = ((fArr[7] + fArr[9]) / 2.0f) - f2;
        return new H70((fArr[4] - f) / BU2.e(a70.a(), 1.0f), (fArr[5] - f2) / (Math.abs(f3) >= 1.0f ? f3 : 1.0f));
    }

    public static String c(String str) {
        if (str == null) {
            return "\"\"";
        }
        StringBuilder sb = new StringBuilder(str.length() + 8);
        sb.append('\"');
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == '\"') {
                sb.append("\\\"");
            } else if (charAt == '\\') {
                sb.append("\\\\");
            } else if (charAt == '\n') {
                sb.append("\\n");
            } else if (charAt == '\r') {
                sb.append("\\r");
            } else if (charAt == '\t') {
                sb.append("\\t");
            } else if (TX2.c(charAt, 32) < 0) {
                sb.append("\\u");
                sb.append(String.format(Locale.ROOT, "%04x", Arrays.copyOf(new Object[]{Integer.valueOf(charAt)}, 1)));
            } else {
                sb.append(charAt);
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    public static String d(long j) {
        long j2 = 1000;
        long j3 = j / j2;
        int i = (int) (j % j2);
        if (i <= 0) {
            return String.valueOf(j3);
        }
        return j3 + "." + AbstractC1564Pa2.v0(AbstractC1564Pa2.U(String.valueOf(i), 3, '0'), '0');
    }
}
