package defpackage;

/* loaded from: classes.dex */
public final class ZI0 extends Exception {
    public final int N;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ZI0(int i) {
        super(r0);
        String str;
        switch (i) {
            case 1:
                str = "OFFLINE";
                break;
            case 2:
                str = "SERVER";
                break;
            case 3:
                str = "BUSY";
                break;
            case 4:
                str = "BAD_CREDENTIALS";
                break;
            case 5:
                str = "EMAIL_TAKEN";
                break;
            case 6:
                str = "CODE_INVALID";
                break;
            case 7:
                str = "BAD_RESPONSE";
                break;
            case 8:
                str = "REFUSED";
                break;
            case 9:
                str = "NOT_SIGNED_IN";
                break;
            case 10:
                str = "QR_EMPTY";
                break;
            case 11:
                str = "QR_MALFORMED";
                break;
            case 12:
                str = "QR_NOT_HTTPS";
                break;
            case TYPE_UINT32_VALUE:
                str = "QR_WRONG_HOST";
                break;
            default:
                throw null;
        }
        this.N = i;
    }
}
