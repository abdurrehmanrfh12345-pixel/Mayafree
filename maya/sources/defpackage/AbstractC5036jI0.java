package defpackage;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;

/* renamed from: jI0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5036jI0 {
    public static final SecureRandom a = new SecureRandom();

    public static String a() {
        byte[] bArr = new byte[32];
        a.nextBytes(bArr);
        return Base64.getEncoder().withoutPadding().encodeToString(bArr);
    }

    public static byte[] b(String str, String str2, List list) {
        Object rk1;
        Object rk12;
        Object rk13;
        if (str.length() == 0 || str2.length() == 0 || list.isEmpty()) {
            return null;
        }
        try {
            rk1 = Base64.getDecoder().decode(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        byte[] bArr = (byte[]) rk1;
        if (bArr == null) {
            return null;
        }
        try {
            rk12 = Base64.getDecoder().decode(str2);
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        if (rk12 instanceof RK1) {
            rk12 = null;
        }
        byte[] bArr2 = (byte[]) rk12;
        if (bArr2 == null || bArr.length == 0 || bArr2.length == 0) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            if (bArr3.length != 0) {
                try {
                    PublicKey generatePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(bArr3));
                    Signature signature = Signature.getInstance("SHA256withECDSA");
                    signature.initVerify(generatePublic);
                    signature.update(bArr);
                    rk13 = Boolean.valueOf(signature.verify(bArr2));
                } catch (Throwable th3) {
                    rk13 = new RK1(th3);
                }
                Object obj = Boolean.FALSE;
                if (rk13 instanceof RK1) {
                    rk13 = obj;
                }
                if (((Boolean) rk13).booleanValue()) {
                    return bArr;
                }
            }
        }
        return null;
    }
}
