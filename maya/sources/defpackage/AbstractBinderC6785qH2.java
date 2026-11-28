package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* renamed from: qH2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC6785qH2 extends Binder implements IInterface {
    public final /* synthetic */ int a;

    public AbstractBinderC6785qH2(String str, int i) {
        this.a = i;
        switch (i) {
            case 1:
                attachInterface(this, str);
                return;
            default:
                attachInterface(this, str);
                return;
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        int i = this.a;
        return this;
    }

    public abstract boolean f(int i, Parcel parcel, Parcel parcel2);

    public boolean g(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        switch (this.a) {
            case 0:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return f(i, parcel, parcel2);
            case 1:
                if (i <= 16777215) {
                    parcel.enforceInterface(getInterfaceDescriptor());
                } else if (super.onTransact(i, parcel, parcel2, i2)) {
                    return true;
                }
                return g(i, parcel, parcel2);
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }
}
