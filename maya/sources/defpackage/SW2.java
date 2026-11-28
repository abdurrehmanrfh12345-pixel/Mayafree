package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.Image;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;

/* loaded from: classes2.dex */
public final class SW2 implements InterfaceC8340wV2 {
    public static final RL2 h;
    public boolean a;
    public boolean b;
    public boolean c;
    public final Context d;
    public final C4412go e;
    public final C5221k13 f;
    public F13 g;

    static {
        C4801iL2 c4801iL2 = AbstractC6051nL2.O;
        Object[] objArr = {"com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite"};
        AbstractC3587dV2.f(objArr, 2);
        h = new RL2(objArr, 2);
    }

    public SW2(Context context, C4412go c4412go, C5221k13 c5221k13) {
        this.d = context;
        this.e = c4412go;
        this.f = c5221k13;
    }

    @Override // defpackage.InterfaceC8340wV2
    public final ArrayList a(C6701px0 c6701px0) {
        BinderC3387ci1 binderC3387ci1;
        int i = 17;
        if (this.g == null) {
            c();
        }
        F13 f13 = this.g;
        AbstractC8082vT2.k(f13);
        if (!this.a) {
            try {
                f13.g(f13.c(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new C0836Ia1("Failed to init barcode scanner.", e);
            }
        }
        int i2 = c6701px0.c;
        if (c6701px0.f == 35) {
            Image.Plane[] a = c6701px0.a();
            AbstractC8082vT2.k(a);
            i2 = a[0].getRowStride();
        }
        int i3 = c6701px0.f;
        int i4 = c6701px0.d;
        int c = AbstractC6217o03.c(c6701px0.e);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int i5 = c6701px0.f;
        if (i5 != -1) {
            if (i5 != 17) {
                if (i5 == 35) {
                    binderC3387ci1 = new BinderC3387ci1(c6701px0.b != null ? (Image) c6701px0.b.N : null);
                } else if (i5 != 842094169) {
                    throw new C0836Ia1(AbstractC4244g8.j("Unsupported image format: ", c6701px0.f), 3);
                }
            }
            AbstractC8082vT2.k(null);
            throw null;
        }
        Bitmap bitmap = c6701px0.a;
        AbstractC8082vT2.k(bitmap);
        binderC3387ci1 = new BinderC3387ci1(bitmap);
        try {
            Parcel c2 = f13.c();
            int i6 = CK2.a;
            c2.writeStrongBinder(binderC3387ci1);
            c2.writeInt(1);
            int j = XX2.j(c2, 20293);
            XX2.l(c2, 1, 4);
            c2.writeInt(i3);
            XX2.l(c2, 2, 4);
            c2.writeInt(i2);
            XX2.l(c2, 3, 4);
            c2.writeInt(i4);
            XX2.l(c2, 4, 4);
            c2.writeInt(c);
            XX2.l(c2, 5, 8);
            c2.writeLong(elapsedRealtime);
            XX2.k(c2, j);
            Parcel f = f13.f(c2, 3);
            ArrayList createTypedArrayList = f.createTypedArrayList(E13.CREATOR);
            f.recycle();
            ArrayList arrayList = new ArrayList();
            Iterator it = createTypedArrayList.iterator();
            while (it.hasNext()) {
                arrayList.add(new C3910eo(new C9126ze2((E13) it.next(), i)));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new C0836Ia1("Failed to run barcode scanner.", e2);
        }
    }

    @Override // defpackage.InterfaceC8340wV2
    public final void b() {
        F13 f13 = this.g;
        if (f13 != null) {
            try {
                f13.g(f13.c(), 2);
            } catch (RemoteException unused) {
            }
            this.g = null;
            this.a = false;
        }
    }

    /* JADX WARN: Type inference failed for: r4v8, types: [Aj0, UH2] */
    @Override // defpackage.InterfaceC8340wV2
    public final boolean c() {
        boolean z = false;
        if (this.g != null) {
            return this.b;
        }
        Context context = this.d;
        boolean z2 = C4472h20.a(context, ModuleDescriptor.MODULE_ID) > 0;
        C5221k13 c5221k13 = this.f;
        if (z2) {
            this.b = true;
            try {
                this.g = d(C4472h20.c, ModuleDescriptor.MODULE_ID, "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (RemoteException e) {
                throw new C0836Ia1("Failed to create thick barcode scanner.", e);
            } catch (C3719e20 e2) {
                throw new C0836Ia1("Failed to load the bundled barcode module.", e2);
            }
        } else {
            this.b = false;
            C3605da0[] c3605da0Arr = AbstractC6662pn1.a;
            C0247Cj0.b.getClass();
            int a = C0247Cj0.a(context);
            RL2 rl2 = h;
            if (a >= 221500000) {
                try {
                    C2966b13 c = new AbstractC0039Aj0(context, UH2.j, InterfaceC1365Nd.a, C9144zj0.b).c(new RW2(AbstractC6662pn1.b(AbstractC6662pn1.d, rl2), 1));
                    C5435kt0 c5435kt0 = new C5435kt0(21);
                    c.getClass();
                    c.a(AbstractC6135ng2.a, c5435kt0);
                    z = ((C0944Jb1) GJ2.c(c)).N;
                } catch (C3719e20 | InterruptedException | ExecutionException unused) {
                }
            } else {
                C4801iL2 listIterator = rl2.listIterator(0);
                while (listIterator.hasNext()) {
                    C4472h20.c(context, C4472h20.b, (String) listIterator.next());
                }
                z = true;
            }
            if (!z) {
                if (!this.c) {
                    Object[] objArr = {"barcode", "tflite_dynamite"};
                    AbstractC3587dV2.f(objArr, 2);
                    AbstractC6662pn1.a(context, new RL2(objArr, 2));
                    this.c = true;
                }
                AbstractC8542xJ2.b(c5221k13, BY2.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new C0836Ia1("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.g = d(C4472h20.b, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (RemoteException | C3719e20 e3) {
                AbstractC8542xJ2.b(c5221k13, BY2.OPTIONAL_MODULE_INIT_ERROR);
                throw new C0836Ia1("Failed to create thin barcode scanner.", e3);
            }
        }
        AbstractC8542xJ2.b(c5221k13, BY2.NO_ERROR);
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [mH2] */
    public final F13 d(InterfaceC4221g20 interfaceC4221g20, String str, String str2) {
        IInterface abstractC5785mH2;
        Context context = this.d;
        IBinder b = C4472h20.c(context, interfaceC4221g20, str).b(str2);
        int i = H13.b;
        F13 f13 = null;
        if (b == null) {
            abstractC5785mH2 = null;
        } else {
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
            abstractC5785mH2 = queryLocalInterface instanceof I13 ? (I13) queryLocalInterface : new AbstractC5785mH2(b, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator", 2);
        }
        BinderC3387ci1 binderC3387ci1 = new BinderC3387ci1(context);
        this.e.getClass();
        G13 g13 = (G13) abstractC5785mH2;
        Parcel c = g13.c();
        int i2 = CK2.a;
        c.writeStrongBinder(binderC3387ci1);
        c.writeInt(1);
        int j = XX2.j(c, 20293);
        XX2.l(c, 1, 4);
        c.writeInt(0);
        XX2.l(c, 2, 4);
        c.writeInt(0);
        XX2.k(c, j);
        Parcel f = g13.f(c, 1);
        IBinder readStrongBinder = f.readStrongBinder();
        if (readStrongBinder != null) {
            IInterface queryLocalInterface2 = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            f13 = queryLocalInterface2 instanceof F13 ? (F13) queryLocalInterface2 : new AbstractC5785mH2(readStrongBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner", 2);
        }
        f.recycle();
        return f13;
    }
}
