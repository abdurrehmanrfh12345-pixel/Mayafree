package defpackage;

import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: jC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5012jC0 {
    public static final byte[] a;
    public static final byte[] b;
    public static final byte[] c;

    static {
        Charset charset = GC.b;
        a = "maya-agentic-wrap".getBytes(charset);
        b = "llm-key:v1".getBytes(charset);
        c = "kid:v1".getBytes(charset);
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3, int i) {
        Mac mac = Mac.getInstance("HmacSHA256");
        if (bArr2.length == 0) {
            bArr2 = new byte[32];
        }
        mac.init(new SecretKeySpec(bArr2, "HmacSHA256"));
        mac.init(new SecretKeySpec(mac.doFinal(bArr), "HmacSHA256"));
        byte[] bArr4 = new byte[i];
        byte[] bArr5 = new byte[0];
        int i2 = 1;
        int i3 = 0;
        while (i3 < i) {
            mac.update(bArr5);
            mac.update(bArr3);
            mac.update((byte) i2);
            bArr5 = mac.doFinal();
            int min = Math.min(bArr5.length, i - i3);
            System.arraycopy(bArr5, 0, bArr4, i3, min);
            i3 += min;
            i2++;
        }
        return bArr4;
    }

    public static String b(String str) {
        Object rk1;
        try {
            rk1 = Base64.getDecoder().decode(AbstractC1564Pa2.s0(str).toString());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        byte[] bArr = (byte[]) rk1;
        return (bArr != null && bArr.length >= 5 && bArr[0] == 1) ? AbstractC6140ni.y(AbstractC6140ni.m(bArr, 1, 5), "", null, null, C0619Fy0.X, 30) : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [RK1] */
    public static AbstractC4763iC0 c(String str, byte[] bArr) {
        Object rk1;
        AbstractC4763iC0 abstractC4763iC0;
        int length = bArr.length;
        C4512hC0 c4512hC0 = C4512hC0.a;
        if (length != 32) {
            return c4512hC0;
        }
        try {
            rk1 = Base64.getDecoder().decode(AbstractC1564Pa2.s0(str).toString());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        byte[] bArr2 = (byte[]) rk1;
        AbstractC4763iC0 abstractC4763iC02 = C4010fC0.b;
        if (bArr2 == null || bArr2.length == 0) {
            return abstractC4763iC02;
        }
        if (bArr2[0] != 1) {
            return C4010fC0.c;
        }
        if (bArr2.length < 34) {
            return abstractC4763iC02;
        }
        byte[] m = AbstractC6140ni.m(bArr2, 0, 5);
        byte[] m2 = AbstractC6140ni.m(m, 1, 5);
        byte[] bArr3 = c;
        byte[] bArr4 = a;
        if (!MessageDigest.isEqual(m2, a(bArr, bArr4, bArr3, 4))) {
            return c4512hC0;
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, new SecretKeySpec(a(bArr, bArr4, b, 32), "AES"), new GCMParameterSpec(128, bArr2, 5, 12));
            cipher.updateAAD(m);
            abstractC4763iC0 = new C4261gC0(new String(cipher.doFinal(bArr2, 17, bArr2.length - 17), GC.a));
        } catch (Throwable th2) {
            abstractC4763iC0 = new RK1(th2);
        }
        if (!(abstractC4763iC0 instanceof RK1)) {
            abstractC4763iC02 = abstractC4763iC0;
        }
        return abstractC4763iC02;
    }
}
