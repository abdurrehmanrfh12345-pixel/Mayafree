package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public final class IR {
    public static final IR a = new Object();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Context context, String str, String str2, String str3, boolean z, CS cs) {
        FR fr;
        int i;
        C6216o02 c6216o02;
        byte[] bArr;
        String str4;
        String str5 = str3;
        if (cs instanceof FR) {
            FR fr2 = (FR) cs;
            int i2 = fr2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fr2.T = i2 - Integer.MIN_VALUE;
                fr = fr2;
                Object obj = fr.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = fr.T;
                if (i != 0) {
                    LX2.c(obj);
                    c6216o02 = z ? C1642Pu0.b : C1642Pu0.a;
                    Bitmap a2 = C7771uE1.a(C7771uE1.a, context, null, str, "", str2, EnumC7521tE1.R, c6216o02, 0.0f, 128);
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((a2.getWidth() * a2.getHeight()) / 4);
                        try {
                            a2.compress(Bitmap.CompressFormat.JPEG, 92, byteArrayOutputStream);
                            bArr = byteArrayOutputStream.toByteArray();
                            PZ2.s(byteArrayOutputStream, null);
                        } finally {
                        }
                    } catch (Throwable unused) {
                        bArr = null;
                    }
                    a2.recycle();
                    if (bArr != null) {
                        LV lv = AbstractC7349sY.b;
                        GR gr = new GR(null, context, str5, bArr);
                        fr.Q = str5;
                        fr.R = c6216o02;
                        fr.T = 1;
                        obj = KX2.h(lv, gr, fr);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                    return null;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C6216o02 c6216o022 = fr.R;
                String str6 = fr.Q;
                LX2.c(obj);
                c6216o02 = c6216o022;
                str5 = str6;
                str4 = (String) obj;
                if (str4 != null) {
                    C1850Ru0.a.b(str4, str5, c6216o02);
                    return str4;
                }
                return null;
            }
        }
        fr = new DS(cs);
        Object obj2 = fr.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = fr.T;
        if (i != 0) {
        }
        str4 = (String) obj2;
        if (str4 != null) {
        }
        return null;
    }
}
