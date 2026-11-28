package defpackage;

import java.io.InputStream;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public abstract class YQ2 {
    public static C7045rK1 a(int i, C3370ce0 c3370ce0) {
        return new C7045rK1(i, c3370ce0, 0, new C3120be0(new C2869ae0[0]), 0);
    }

    public static final void c(TO to, InterfaceC0959Jf0 interfaceC0959Jf0, Object obj) {
        if (to.O || !TX2.b(to.Q(), obj)) {
            to.l0(obj);
            to.c(obj, interfaceC0959Jf0);
        }
    }

    public static String d(InputStream inputStream, InterfaceC0439Ef0 interfaceC0439Ef0) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        try {
            byte[] bArr = new byte[262144];
            while (!((Boolean) interfaceC0439Ef0.a()).booleanValue()) {
                int read = inputStream.read(bArr);
                int i = 0;
                if (read < 0) {
                    PZ2.s(inputStream, null);
                    StringBuilder sb = new StringBuilder(64);
                    byte[] digest = messageDigest.digest();
                    int length = digest.length;
                    while (i < length) {
                        byte b = digest[i];
                        sb.append("0123456789abcdef".charAt((b & 255) >>> 4));
                        i = AbstractC5894mj.c("0123456789abcdef", b & 15, sb, i, 1);
                    }
                    return sb.toString();
                }
                messageDigest.update(bArr, 0, read);
            }
            PZ2.s(inputStream, null);
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                PZ2.s(inputStream, th);
                throw th2;
            }
        }
    }

    public abstract void b(Object obj);

    public abstract void e();
}
