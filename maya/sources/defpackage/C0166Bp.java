package defpackage;

import androidx.security.crypto.MasterKey;
import java.util.Locale;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/* renamed from: Bp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0166Bp extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0894Ip R;
    public final /* synthetic */ C5589lV0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0166Bp(C0894Ip c0894Ip, C5589lV0 c5589lV0, CS cs) {
        super(2, cs);
        this.R = c0894Ip;
        this.S = c5589lV0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0166Bp) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0166Bp(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        byte[] encoded;
        LX2.c(obj);
        C6089nV0 c6089nV0 = C6089nV0.a;
        String str = ((C4416gp) this.R.b).a;
        String upperCase = AbstractC1564Pa2.s0(this.S.a).toString().toUpperCase(Locale.ROOT);
        if (str.length() == 0) {
            return null;
        }
        if (C6089nV0.n.e(upperCase)) {
            try {
                encoded = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(new PBEKeySpec(str.toCharArray(), "MAYA-BLE:".concat(upperCase).getBytes(GC.b), 20000, MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE)).getEncoded();
                if (encoded == null) {
                    return null;
                }
                if (encoded.length != 32) {
                    return null;
                }
            } catch (Exception unused) {
                return null;
            }
        }
        return encoded;
    }
}
