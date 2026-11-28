package defpackage;

/* renamed from: oS2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6329oS2 {
    public static int a(String str, int i, String str2) {
        return (i * 258) + ((str2.length() + str.length()) / 4);
    }

    public static boolean b(Long l, Long l2) {
        return l != null && Math.abs(l.longValue() - l2.longValue()) < 60000;
    }
}
