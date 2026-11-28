package defpackage;

/* loaded from: classes.dex */
public abstract class W03 {
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0023, code lost:
    
        if (r1 != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0017, code lost:
    
        r3 = r3 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0014, code lost:
    
        if (r6 == false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int a(int i, int i2, int i3, boolean z) {
        boolean z2;
        if (i2 >= i3) {
            if (z) {
                return 0;
            }
        } else if (!z) {
            if (z ? i3 - i2 <= i : i2 > i) {
                if (z2) {
                    return 0;
                }
            }
        } else if (z) {
            if (z2) {
            }
        } else if (z2) {
        }
        return i3 - i2;
    }

    public static final int b(int i, CharSequence charSequence) {
        int length = charSequence.length();
        while (i < length) {
            if (charSequence.charAt(i) == '\n') {
                return i;
            }
            i++;
        }
        return charSequence.length();
    }

    public static final int c(int i, CharSequence charSequence) {
        while (i > 0) {
            if (charSequence.charAt(i - 1) == '\n') {
                return i;
            }
            i--;
        }
        return 0;
    }
}
