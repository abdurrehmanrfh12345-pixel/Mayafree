package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/* renamed from: gS2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4327gS2 implements InterfaceC4943iv2 {
    public static byte[] a(char[] cArr, byte[] bArr, int i) {
        PBEKeySpec pBEKeySpec = new PBEKeySpec(cArr, bArr, i, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(pBEKeySpec).getEncoded();
        } finally {
            pBEKeySpec.clearPassword();
        }
    }

    public static byte[] b(char[] cArr, byte[] bArr, int i, N2 n2) {
        byte[] a = a(cArr, bArr, i);
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init((SecretKey) n2.O);
            return mac.doFinal(a);
        } finally {
            Arrays.fill(a, 0, a.length, (byte) 0);
        }
    }
}
