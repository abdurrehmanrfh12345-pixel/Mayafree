package defpackage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.room.MultiInstanceInvalidationService;

/* renamed from: Sc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1883Sc1 extends Binder implements IInterface {
    public final /* synthetic */ MultiInstanceInvalidationService a;

    public BinderC1883Sc1(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.a = multiInstanceInvalidationService;
        attachInterface(this, "androidx.room.IMultiInstanceInvalidationService");
    }

    public final void a(int i, String[] strArr) {
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.a;
        synchronized (multiInstanceInvalidationService.P) {
            try {
                String str = (String) multiInstanceInvalidationService.O.get(Integer.valueOf(i));
                if (str == null) {
                    return;
                }
                int beginBroadcast = multiInstanceInvalidationService.P.beginBroadcast();
                for (int i2 = 0; i2 < beginBroadcast; i2++) {
                    try {
                        Integer num = (Integer) multiInstanceInvalidationService.P.getBroadcastCookie(i2);
                        int intValue = num.intValue();
                        String str2 = (String) multiInstanceInvalidationService.O.get(num);
                        if (i != intValue && str.equals(str2)) {
                            try {
                                ((C8680xs0) multiInstanceInvalidationService.P.getBroadcastItem(i2)).a(strArr);
                            } catch (RemoteException unused) {
                            }
                        }
                    } finally {
                        multiInstanceInvalidationService.P.finishBroadcast();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public final int b(C8680xs0 c8680xs0, String str) {
        int i = 0;
        if (str == null) {
            return 0;
        }
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.a;
        synchronized (multiInstanceInvalidationService.P) {
            try {
                int i2 = multiInstanceInvalidationService.N + 1;
                multiInstanceInvalidationService.N = i2;
                if (multiInstanceInvalidationService.P.register(c8680xs0, Integer.valueOf(i2))) {
                    multiInstanceInvalidationService.O.put(Integer.valueOf(i2), str);
                    i = i2;
                } else {
                    multiInstanceInvalidationService.N--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [xs0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [xs0, java.lang.Object] */
    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.room.IMultiInstanceInvalidationService");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.room.IMultiInstanceInvalidationService");
            return true;
        }
        C8680xs0 c8680xs0 = null;
        C8680xs0 c8680xs02 = null;
        if (i == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                if (queryLocalInterface == null || !(queryLocalInterface instanceof C8680xs0)) {
                    ?? obj = new Object();
                    obj.a = readStrongBinder;
                    c8680xs0 = obj;
                } else {
                    c8680xs0 = (C8680xs0) queryLocalInterface;
                }
            }
            int b = b(c8680xs0, parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(b);
        } else if (i == 2) {
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("androidx.room.IMultiInstanceInvalidationCallback");
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof C8680xs0)) {
                    ?? obj2 = new Object();
                    obj2.a = readStrongBinder2;
                    c8680xs02 = obj2;
                } else {
                    c8680xs02 = (C8680xs0) queryLocalInterface2;
                }
            }
            int readInt = parcel.readInt();
            MultiInstanceInvalidationService multiInstanceInvalidationService = this.a;
            synchronized (multiInstanceInvalidationService.P) {
                multiInstanceInvalidationService.P.unregister(c8680xs02);
            }
            parcel2.writeNoException();
        } else {
            if (i != 3) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            a(parcel.readInt(), parcel.createStringArray());
        }
        return true;
    }
}
