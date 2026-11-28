package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class II2 extends AbstractC5785mH2 implements OI2 {
    /* JADX WARN: Multi-variable type inference failed */
    public final HI2 h(BinderC3387ci1 binderC3387ci1, AI2 ai2) {
        HI2 hi2;
        Parcel c = c();
        int i = CK2.a;
        c.writeStrongBinder(binderC3387ci1);
        c.writeInt(1);
        ai2.writeToParcel(c, 0);
        Parcel f = f(c, 1);
        IBinder readStrongBinder = f.readStrongBinder();
        if (readStrongBinder == null) {
            hi2 = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            hi2 = queryLocalInterface instanceof HI2 ? (HI2) queryLocalInterface : new AbstractC5785mH2(readStrongBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector", 2);
        }
        f.recycle();
        return hi2;
    }
}
