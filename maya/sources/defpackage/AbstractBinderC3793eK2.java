package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: eK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC3793eK2 extends DJ2 implements InterfaceC4546hK2 {
    public static InterfaceC4546hK2 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
        return queryLocalInterface instanceof InterfaceC4546hK2 ? (InterfaceC4546hK2) queryLocalInterface : new C3543dK2(iBinder);
    }

    @Override // defpackage.DJ2
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i != 1) {
            return false;
        }
        InterfaceC8930ys0 h = BinderC3387ci1.h(parcel.readStrongBinder());
        FJ2 fj2 = (FJ2) DK2.a(parcel, FJ2.CREATOR);
        DK2.b(parcel);
        IInterface newBarcodeScanner = newBarcodeScanner(h, fj2);
        parcel2.writeNoException();
        if (newBarcodeScanner == null) {
            parcel2.writeStrongBinder(null);
        } else {
            parcel2.writeStrongBinder(((DJ2) newBarcodeScanner).asBinder());
        }
        return true;
    }
}
