package defpackage;

/* renamed from: Va2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC2188Va2 extends AbstractC2084Ua2 {
    public static Double j(String str) {
        try {
            if (WO1.a.e(str)) {
                return Double.valueOf(Double.parseDouble(str));
            }
            return null;
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
