package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* renamed from: eS2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3825eS2 extends AbstractBinderC6785qH2 implements InterfaceC4538hI2 {
    public final int b;

    public AbstractBinderC3825eS2(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 1);
        if (bArr.length != 25) {
            throw new IllegalArgumentException();
        }
        this.b = Arrays.hashCode(bArr);
    }

    public static byte[] h(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof InterfaceC4538hI2)) {
            try {
                InterfaceC4538hI2 interfaceC4538hI2 = (InterfaceC4538hI2) obj;
                if (((AbstractBinderC3825eS2) interfaceC4538hI2).b != this.b) {
                    return false;
                }
                return Arrays.equals(i(), (byte[]) BinderC3387ci1.i(new BinderC3387ci1(((AbstractBinderC3825eS2) interfaceC4538hI2).i())));
            } catch (RemoteException unused) {
            }
        }
        return false;
    }

    @Override // defpackage.AbstractBinderC6785qH2
    public final boolean g(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            BinderC3387ci1 binderC3387ci1 = new BinderC3387ci1(i());
            parcel2.writeNoException();
            BK2.c(parcel2, binderC3387ci1);
        } else {
            if (i != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(this.b);
        }
        return true;
    }

    public final int hashCode() {
        return this.b;
    }

    public abstract byte[] i();
}
