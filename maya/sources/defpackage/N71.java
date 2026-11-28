package defpackage;

import android.content.Context;
import java.util.Set;

/* loaded from: classes.dex */
public final class N71 {
    public static final Set c = AbstractC7835uU1.h("jpg", "jpeg", "png", "webp", "heic", "heif");
    public static final Set d = AbstractC7835uU1.h("docx", "xlsx", "pptx");
    public static volatile C1727Qp1 e;
    public final Context a;
    public final G81 b;

    public N71(Context context) {
        this.a = context;
        this.b = G81.o.m(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, String str2, byte[] bArr, String str3, InterfaceC1063Kf0 interfaceC1063Kf0, CS cs) {
        J71 j71;
        int i;
        byte[] bArr2;
        String str4;
        InterfaceC1063Kf0 interfaceC1063Kf02;
        String str5;
        String str6;
        N71 n71;
        I71 i71;
        if (cs instanceof J71) {
            j71 = (J71) cs;
            int i2 = j71.Y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j71.Y = i2 - Integer.MIN_VALUE;
                J71 j712 = j71;
                Object obj = j712.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = j712.Y;
                if (i != 0) {
                    LX2.c(obj);
                    j712.Q = this;
                    j712.R = str;
                    j712.S = str2;
                    bArr2 = bArr;
                    j712.T = bArr2;
                    j712.U = str3;
                    j712.V = interfaceC1063Kf0;
                    j712.Y = 1;
                    obj = KX2.h(AbstractC7349sY.b, new M71(str, str2, this, bArr, null), j712);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str4 = str2;
                    interfaceC1063Kf02 = interfaceC1063Kf0;
                    str5 = str3;
                    str6 = str;
                    n71 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    InterfaceC1063Kf0 interfaceC1063Kf03 = j712.V;
                    String str7 = j712.U;
                    byte[] bArr3 = j712.T;
                    String str8 = j712.S;
                    String str9 = j712.R;
                    n71 = j712.Q;
                    LX2.c(obj);
                    interfaceC1063Kf02 = interfaceC1063Kf03;
                    str5 = str7;
                    bArr2 = bArr3;
                    str4 = str8;
                    str6 = str9;
                }
                i71 = (I71) obj;
                if (i71 instanceof H71) {
                    if (i71 instanceof G71) {
                        return new C5748m81(((G71) i71).a);
                    }
                    throw new RuntimeException();
                }
                G81 g81 = n71.b;
                String str10 = ((H71) i71).a;
                j712.Q = null;
                j712.R = null;
                j712.S = null;
                j712.T = null;
                j712.U = null;
                j712.V = null;
                j712.Y = 2;
                g81.getClass();
                obj = KX2.h(AbstractC7349sY.b, new C6997r81(str10, g81, bArr2, str6, str5, interfaceC1063Kf02, str4, null), j712);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        j71 = new J71(this, cs);
        J71 j7122 = j71;
        Object obj2 = j7122.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = j7122.Y;
        if (i != 0) {
        }
        i71 = (I71) obj2;
        if (i71 instanceof H71) {
        }
    }
}
