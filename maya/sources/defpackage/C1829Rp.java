package defpackage;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* renamed from: Rp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1829Rp {
    public static final C1829Rp a = new Object();

    public final BlendModeColorFilter a(long j, int i) {
        F9.i();
        return F9.e(AbstractC5216k03.j(j), AbstractC8078vS2.c(i));
    }

    public final C1725Qp b(BlendModeColorFilter blendModeColorFilter) {
        int color;
        BlendMode mode;
        int ordinal;
        int i;
        color = blendModeColorFilter.getColor();
        long b = AbstractC5216k03.b(color);
        mode = blendModeColorFilter.getMode();
        int[] iArr = G9.a;
        ordinal = mode.ordinal();
        switch (iArr[ordinal]) {
            case 1:
                i = 0;
                break;
            case 2:
                i = 1;
                break;
            case 3:
                i = 2;
                break;
            case 4:
            default:
                i = 3;
                break;
            case 5:
                i = 4;
                break;
            case 6:
                i = 5;
                break;
            case 7:
                i = 6;
                break;
            case 8:
                i = 7;
                break;
            case 9:
                i = 8;
                break;
            case 10:
                i = 9;
                break;
            case 11:
                i = 10;
                break;
            case 12:
                i = 11;
                break;
            case TYPE_UINT32_VALUE:
                i = 12;
                break;
            case TYPE_ENUM_VALUE:
                i = 13;
                break;
            case 15:
                i = 14;
                break;
            case 16:
                i = 15;
                break;
            case TYPE_SINT32_VALUE:
                i = 16;
                break;
            case TYPE_SINT64_VALUE:
                i = 17;
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                i = 18;
                break;
            case 20:
                i = 19;
                break;
            case 21:
                i = 20;
                break;
            case 22:
                i = 21;
                break;
            case 23:
                i = 22;
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                i = 23;
                break;
            case 25:
                i = 24;
                break;
            case 26:
                i = 25;
                break;
            case 27:
                i = 26;
                break;
            case 28:
                i = 27;
                break;
            case 29:
                i = 28;
                break;
        }
        return new C1725Qp(b, i, blendModeColorFilter);
    }
}
