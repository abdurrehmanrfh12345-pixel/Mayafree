package defpackage;

import android.content.Context;
import android.media.Image;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.provider.Settings;
import android.view.View;
import android.view.ViewParent;
import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: tQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7567tQ implements InterfaceC8340wV2 {
    public static final C7562tO2 f = new C7562tO2(24);
    public static volatile C7567tQ g;
    public boolean a;
    public Object b;
    public Object c = AbstractC6209nz0.a(0.0f);
    public Object d = new ArrayList();
    public Object e;

    public C7567tQ(boolean z, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.a = z;
        this.b = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC8340wV2
    public ArrayList a(C6701px0 c6701px0) {
        C3462d03[] c3462d03Arr;
        if (((HI2) this.e) == null) {
            c();
        }
        HI2 hi2 = (HI2) this.e;
        if (hi2 == null) {
            throw new C0836Ia1("Error initializing the legacy barcode scanner.", 14);
        }
        RI2 ri2 = new RI2(c6701px0.c, c6701px0.d, 0, AbstractC6217o03.c(c6701px0.e), 0L);
        try {
            int i = c6701px0.f;
            if (i == -1) {
                BinderC3387ci1 binderC3387ci1 = new BinderC3387ci1(c6701px0.a);
                Parcel c = hi2.c();
                int i2 = CK2.a;
                c.writeStrongBinder(binderC3387ci1);
                c.writeInt(1);
                ri2.writeToParcel(c, 0);
                Parcel f2 = hi2.f(c, 2);
                C3462d03[] c3462d03Arr2 = (C3462d03[]) f2.createTypedArray(C3462d03.CREATOR);
                f2.recycle();
                c3462d03Arr = c3462d03Arr2;
            } else if (i == 17) {
                c3462d03Arr = hi2.h(new BinderC3387ci1(null), ri2);
            } else if (i == 35) {
                Image.Plane[] a = c6701px0.a();
                AbstractC8082vT2.k(a);
                ri2.N = a[0].getRowStride();
                c3462d03Arr = hi2.h(new BinderC3387ci1(a[0].getBuffer()), ri2);
            } else {
                if (i != 842094169) {
                    throw new C0836Ia1("Unsupported image format: " + c6701px0.f, 3);
                }
                c3462d03Arr = hi2.h(new BinderC3387ci1(VU2.d(c6701px0)), ri2);
            }
            ArrayList arrayList = new ArrayList();
            for (C3462d03 c3462d03 : c3462d03Arr) {
                arrayList.add(new C3910eo(new C1121Kt2(c3462d03)));
            }
            return arrayList;
        } catch (RemoteException e) {
            throw new C0836Ia1("Failed to detect with legacy barcode detector", e);
        }
    }

    @Override // defpackage.InterfaceC8340wV2
    public void b() {
        HI2 hi2 = (HI2) this.e;
        if (hi2 != null) {
            try {
                hi2.g(hi2.c(), 3);
            } catch (RemoteException unused) {
            }
            this.e = null;
        }
    }

    @Override // defpackage.InterfaceC8340wV2
    public boolean c() {
        IInterface abstractC5785mH2;
        Context context = (Context) this.b;
        if (((HI2) this.e) != null) {
            return false;
        }
        try {
            IBinder b = C4472h20.c(context, C4472h20.b, "com.google.android.gms.vision.dynamite").b("com.google.android.gms.vision.barcode.ChimeraNativeBarcodeDetectorCreator");
            int i = MI2.b;
            if (b == null) {
                abstractC5785mH2 = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
                abstractC5785mH2 = queryLocalInterface instanceof OI2 ? (OI2) queryLocalInterface : new AbstractC5785mH2(b, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator", 2);
            }
            HI2 h = ((II2) abstractC5785mH2).h(new BinderC3387ci1(context), (AI2) this.c);
            this.e = h;
            C5221k13 c5221k13 = (C5221k13) this.d;
            if (h == null && !this.a) {
                C3605da0[] c3605da0Arr = AbstractC6662pn1.a;
                C6039nI2 c6039nI2 = AbstractC8288wI2.O;
                Object[] objArr = {"barcode"};
                NU2.e(objArr, 1);
                AbstractC6662pn1.a(context, new NI2(objArr, 1));
                this.a = true;
                AbstractC8542xJ2.b(c5221k13, BY2.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new C0836Ia1("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            AbstractC8542xJ2.b(c5221k13, BY2.NO_ERROR);
            return false;
        } catch (RemoteException e) {
            throw new C0836Ia1("Failed to create legacy barcode detector.", e);
        } catch (C3719e20 e2) {
            throw new C0836Ia1("Failed to load deprecated vision dynamite module.", e2);
        }
    }

    public C7817uQ d(EnumC4457gz0 enumC4457gz0, String str, boolean z, boolean z2, String str2) {
        Long valueOf;
        Object rk1;
        synchronized (this.d) {
            try {
                List m = m();
                long currentTimeMillis = System.currentTimeMillis();
                Iterator it = m.iterator();
                Object obj = null;
                if (it.hasNext()) {
                    valueOf = Long.valueOf(((C7817uQ) it.next()).a);
                    while (it.hasNext()) {
                        Long valueOf2 = Long.valueOf(((C7817uQ) it.next()).a);
                        if (valueOf.compareTo(valueOf2) < 0) {
                            valueOf = valueOf2;
                        }
                    }
                } else {
                    valueOf = null;
                }
                long longValue = valueOf != null ? valueOf.longValue() : 0L;
                long j = currentTimeMillis > longValue ? currentTimeMillis : longValue + 1;
                String obj2 = AbstractC1564Pa2.s0(str).toString();
                String str3 = "";
                if (obj2.length() != 0) {
                    try {
                        str3 = SK.R(AbstractC6140ni.G(8, MessageDigest.getInstance("SHA-256").digest(obj2.getBytes(GC.a))), "", null, null, EG.o0, 30);
                    } catch (Exception unused) {
                    }
                    try {
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                }
                rk1 = Settings.Secure.getString(((Context) this.b).getContentResolver(), "android_id");
                if (!(rk1 instanceof RK1)) {
                    obj = rk1;
                }
                String str4 = (String) obj;
                try {
                    C7817uQ c7817uQ = new C7817uQ(j, str3, str4 == null ? "unknown" : str4, enumC4457gz0.a(), currentTimeMillis, 1, z, z2, str2);
                    m.add(c7817uQ);
                    while (m.size() > 200) {
                        m.remove(0);
                    }
                    p(m);
                    return c7817uQ;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }

    public boolean e(float f2, float f3, boolean z) {
        ViewParent k;
        if (!this.a || (k = k(0)) == null) {
            return false;
        }
        try {
            return AbstractC0817Hv2.a(k, (View) this.d, f2, f3, z);
        } catch (AbstractMethodError unused) {
            Objects.toString(k);
            return false;
        }
    }

    public boolean f(float f2, float f3) {
        ViewParent k;
        if (!this.a || (k = k(0)) == null) {
            return false;
        }
        try {
            return AbstractC0817Hv2.b(k, (View) this.d, f2, f3);
        } catch (AbstractMethodError unused) {
            Objects.toString(k);
            return false;
        }
    }

    public boolean g(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        ViewParent k;
        int i4;
        int i5;
        if (!this.a || (k = k(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        View view = (View) this.d;
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            if (((int[]) this.e) == null) {
                this.e = new int[2];
            }
            iArr = (int[]) this.e;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        if (k instanceof InterfaceC2415Xf1) {
            ((InterfaceC2415Xf1) k).h(i, i2, i3, iArr);
        } else if (i3 == 0) {
            try {
                AbstractC0817Hv2.c(k, view, i, i2, iArr);
            } catch (AbstractMethodError unused) {
                Objects.toString(k);
            }
        }
        if (iArr2 != null) {
            view.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public void h(int i, int i2, int i3, int[] iArr) {
        i(0, i, 0, i2, null, i3, iArr);
    }

    public boolean i(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent k;
        int i6;
        int i7;
        int[] iArr3;
        if (!this.a || (k = k(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        View view = (View) this.d;
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr2 == null) {
            if (((int[]) this.e) == null) {
                this.e = new int[2];
            }
            int[] iArr4 = (int[]) this.e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        boolean z = k instanceof InterfaceC2519Yf1;
        View view2 = (View) this.d;
        if (z) {
            ((InterfaceC2519Yf1) k).f(view2, i, i2, i3, i4, i5, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i3;
            iArr3[1] = iArr3[1] + i4;
            if (k instanceof InterfaceC2415Xf1) {
                ((InterfaceC2415Xf1) k).g(view2, i, i2, i3, i4, i5);
            } else if (i5 == 0) {
                try {
                    AbstractC0817Hv2.d(k, view2, i, i2, i3, i4);
                } catch (AbstractMethodError unused) {
                    Objects.toString(k);
                }
            }
        }
        if (iArr != null) {
            view.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    public void j(InterfaceC2712a10 interfaceC2712a10, float f2, long j) {
        float floatValue = ((Number) ((C1569Pc) this.c).d()).floatValue();
        if (floatValue > 0.0f) {
            long b = ZK.b(floatValue, j);
            if (!this.a) {
                interfaceC2712a10.D(b, f2, (r19 & 4) != 0 ? interfaceC2712a10.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                return;
            }
            float d = C5716m02.d(interfaceC2712a10.d());
            float b2 = C5716m02.b(interfaceC2712a10.d());
            C4526hF2 F = interfaceC2712a10.F();
            long C = F.C();
            F.t().o();
            try {
                ((CP) F.O).p(0.0f, 0.0f, d, b2, 1);
                interfaceC2712a10.D(b, f2, (r19 & 4) != 0 ? interfaceC2712a10.Y() : 0L, 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
            } finally {
                AbstractC5894mj.r(F, C);
            }
        }
    }

    public ViewParent k(int i) {
        if (i == 0) {
            return (ViewParent) this.b;
        }
        if (i != 1) {
            return null;
        }
        return (ViewParent) this.c;
    }

    public void l(InterfaceC1139Ky0 interfaceC1139Ky0, InterfaceC7329sT interfaceC7329sT) {
        boolean z = interfaceC1139Ky0 instanceof C2138Uo0;
        ArrayList arrayList = (ArrayList) this.d;
        if (z) {
            arrayList.add(interfaceC1139Ky0);
        } else if (interfaceC1139Ky0 instanceof C2242Vo0) {
            arrayList.remove(((C2242Vo0) interfaceC1139Ky0).a);
        } else if (interfaceC1139Ky0 instanceof C0115Bc0) {
            arrayList.add(interfaceC1139Ky0);
        } else if (interfaceC1139Ky0 instanceof C0219Cc0) {
            arrayList.remove(((C0219Cc0) interfaceC1139Ky0).a);
        } else if (interfaceC1139Ky0 instanceof I00) {
            arrayList.add(interfaceC1139Ky0);
        } else if (interfaceC1139Ky0 instanceof J00) {
            arrayList.remove(((J00) interfaceC1139Ky0).a);
        } else if (!(interfaceC1139Ky0 instanceof H00)) {
            return;
        } else {
            arrayList.remove(((H00) interfaceC1139Ky0).a);
        }
        InterfaceC1139Ky0 interfaceC1139Ky02 = (InterfaceC1139Ky0) SK.T(arrayList);
        if (TX2.b((InterfaceC1139Ky0) this.e, interfaceC1139Ky02)) {
            return;
        }
        if (interfaceC1139Ky02 != null) {
            C5300kL1 c5300kL1 = (C5300kL1) ((InterfaceC0439Ef0) this.b).a();
            float f2 = z ? c5300kL1.c : interfaceC1139Ky0 instanceof C0115Bc0 ? c5300kL1.b : interfaceC1139Ky0 instanceof I00 ? c5300kL1.a : 0.0f;
            C0793Hp2 c0793Hp2 = AL1.a;
            boolean z2 = interfaceC1139Ky02 instanceof C2138Uo0;
            C0793Hp2 c0793Hp22 = AL1.a;
            if (!z2) {
                if (interfaceC1139Ky02 instanceof C0115Bc0) {
                    c0793Hp22 = new C0793Hp2(45, AbstractC5473l20.d, 2);
                } else if (interfaceC1139Ky02 instanceof I00) {
                    c0793Hp22 = new C0793Hp2(45, AbstractC5473l20.d, 2);
                }
            }
            KX2.d(interfaceC7329sT, null, 0, new O92(this, f2, c0793Hp22, null), 3);
        } else {
            InterfaceC1139Ky0 interfaceC1139Ky03 = (InterfaceC1139Ky0) this.e;
            C0793Hp2 c0793Hp23 = AL1.a;
            boolean z3 = interfaceC1139Ky03 instanceof C2138Uo0;
            C0793Hp2 c0793Hp24 = AL1.a;
            if (!z3 && !(interfaceC1139Ky03 instanceof C0115Bc0) && (interfaceC1139Ky03 instanceof I00)) {
                c0793Hp24 = new C0793Hp2(150, AbstractC5473l20.d, 2);
            }
            KX2.d(interfaceC7329sT, null, 0, new P92(this, c0793Hp24, null), 3);
        }
        this.e = interfaceC1139Ky02;
    }

    public List m() {
        int i;
        HashSet hashSet;
        List list = (List) this.e;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        try {
            C1074Ki c = T03.c((File) this.c, EG.n0);
            this.a = T03.d(c);
            String str = c.a;
            if (str != null) {
                JSONArray jSONArray = new JSONArray(str);
                int length = jSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i3);
                    String optString = jSONObject.optString("event");
                    if (!AbstractC2396Xa2.p(optString)) {
                        arrayList.add(new C7817uQ(jSONObject.optLong("id", System.currentTimeMillis() + i3), jSONObject.optString("user_id"), jSONObject.optString("device_id"), jSONObject.optString("intimacy_level"), jSONObject.optLong("opted_in_at"), jSONObject.optInt("terms_version"), jSONObject.optBoolean("age_declared_18_plus"), jSONObject.optBoolean("payment_verified"), optString));
                    }
                }
            }
        } catch (Exception unused) {
        }
        HashSet hashSet2 = new HashSet(arrayList.size());
        int size = arrayList.size();
        long j = 0;
        boolean z = false;
        while (i2 < size) {
            C7817uQ c7817uQ = (C7817uQ) arrayList.get(i2);
            if (hashSet2.add(Long.valueOf(c7817uQ.a))) {
                long j2 = c7817uQ.a;
                if (j2 > j) {
                    j = j2;
                }
                i = size;
                hashSet = hashSet2;
            } else {
                j++;
                i = size;
                arrayList.set(i2, new C7817uQ(j, c7817uQ.b, c7817uQ.c, c7817uQ.d, c7817uQ.e, c7817uQ.f, c7817uQ.g, c7817uQ.h, c7817uQ.i));
                hashSet = hashSet2;
                hashSet.add(Long.valueOf(j));
                z = true;
            }
            i2++;
            hashSet2 = hashSet;
            size = i;
        }
        this.e = arrayList;
        if (z) {
            p(arrayList);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int n(C4275gF2 c4275gF2, InterfaceC4258gB1 interfaceC4258gB1, boolean z) {
        Object[] objArr;
        C4526hF2 c4526hF2;
        int i;
        C8410wn0 c8410wn0 = (C8410wn0) this.e;
        if (this.a) {
            return 0;
        }
        try {
            this.a = true;
            C4862ib k = ((C0123Be0) this.d).k(c4275gF2, interfaceC4258gB1);
            C6553pM0 c6553pM0 = (C6553pM0) k.P;
            int e = c6553pM0.e();
            for (int i2 = 0; i2 < e; i2++) {
                OA1 oa1 = (OA1) c6553pM0.f(i2);
                if (!oa1.d && !oa1.h) {
                }
                objArr = false;
                break;
            }
            objArr = true;
            int e2 = c6553pM0.e();
            int i3 = 0;
            while (true) {
                c4526hF2 = (C4526hF2) this.c;
                if (i3 >= e2) {
                    break;
                }
                OA1 oa12 = (OA1) c6553pM0.f(i3);
                if (objArr != false || AbstractC2827aT2.a(oa12)) {
                    ((UD0) this.b).w(oa12.c, (C8410wn0) this.e, AbstractC5333kT2.j(oa12.i, 1), true);
                    if (!c8410wn0.isEmpty()) {
                        c4526hF2.f(oa12.a, c8410wn0, AbstractC2827aT2.a(oa12));
                        c8410wn0.clear();
                    }
                }
                i3++;
            }
            ((C2253Vr) c4526hF2.P).d();
            boolean n = c4526hF2.n(k, z);
            if (!k.O) {
                int e3 = c6553pM0.e();
                for (int i4 = 0; i4 < e3; i4++) {
                    OA1 oa13 = (OA1) c6553pM0.f(i4);
                    if ((!C7891ui1.c(AbstractC2827aT2.i(oa13, true), 0L)) && oa13.b()) {
                        i = 2;
                        break;
                    }
                }
            }
            i = 0;
            int i5 = (n ? 1 : 0) | i;
            this.a = false;
            return i5;
        } catch (Throwable th) {
            this.a = false;
            throw th;
        }
    }

    public void o() {
        if (this.a) {
            return;
        }
        C6553pM0 c6553pM0 = (C6553pM0) ((C0123Be0) this.d).O;
        int i = c6553pM0.Q;
        Object[] objArr = c6553pM0.P;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            objArr[i3] = null;
        }
        c6553pM0.Q = 0;
        c6553pM0.N = false;
        C4526hF2 c4526hF2 = (C4526hF2) this.c;
        C2199Vd1 c2199Vd1 = ((C2253Vr) c4526hF2.P).a;
        int i4 = c2199Vd1.P;
        if (i4 > 0) {
            Object[] objArr2 = c2199Vd1.N;
            do {
                ((C7383sg1) objArr2[i2]).f();
                i2++;
            } while (i2 < i4);
        }
        ((C2253Vr) c4526hF2.P).a.h();
    }

    public void p(List list) {
        this.e = list;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C7817uQ c7817uQ = (C7817uQ) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", c7817uQ.a);
                jSONObject.put("user_id", c7817uQ.b);
                jSONObject.put("device_id", c7817uQ.c);
                jSONObject.put("intimacy_level", c7817uQ.d);
                jSONObject.put("opted_in_at", c7817uQ.e);
                jSONObject.put("terms_version", c7817uQ.f);
                jSONObject.put("age_declared_18_plus", c7817uQ.g);
                jSONObject.put("payment_verified", c7817uQ.h);
                jSONObject.put("event", c7817uQ.i);
                jSONArray.put(jSONObject);
            }
            boolean z = this.a;
            boolean isEmpty = list.isEmpty();
            if (z && isEmpty) {
                return;
            }
            AbstractC4084fU2.j((File) this.c, jSONArray.toString());
        } catch (Exception unused) {
        }
    }
}
