package defpackage;

/* renamed from: Jr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1009Jr2 extends Exception {
    public final int N;
    public final String O;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1009Jr2(String str, int i, String str2) {
        super(str2);
        if (str2 == null) {
            switch (i) {
                case 1:
                    str2 = "OFFLINE";
                    break;
                case 2:
                    str2 = "EXPIRED";
                    break;
                case 3:
                    str2 = "CORRUPT";
                    break;
                case 4:
                    str2 = "NOT_OURS";
                    break;
                case 5:
                    str2 = "UNVERIFIED";
                    break;
                case 6:
                    str2 = "NO_SPACE";
                    break;
                case 7:
                    str2 = "CANCELLED";
                    break;
                case 8:
                    str2 = "INSTALLER";
                    break;
                case 9:
                    str2 = "UNKNOWN";
                    break;
                default:
                    throw null;
            }
        }
        this.N = i;
        this.O = str;
    }
}
