package defpackage;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import com.getmaya.android.automation.MayaNotificationListener;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Objects;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Mp0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1310Mp0 implements CT, InterfaceC5330kT, FB1, TD1, OT, InterfaceC4551hM {
    public final /* synthetic */ int N;

    public /* synthetic */ C1310Mp0(int i) {
        this.N = i;
    }

    public static boolean A(Context context) {
        Object rk1;
        try {
            if (((HashSet) C0136Bh1.a(context)).contains(context.getPackageName())) {
                return true;
            }
        } catch (Throwable unused) {
        }
        try {
            rk1 = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str = (String) rk1;
        if (str == null) {
            str = "";
        }
        if (AbstractC2396Xa2.p(str)) {
            return false;
        }
        ComponentName componentName = new ComponentName(context.getApplicationContext(), (Class<?>) MayaNotificationListener.class);
        List d0 = AbstractC1564Pa2.d0(str, new char[]{':'}, 0, 6);
        if (d0.isEmpty()) {
            return false;
        }
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            String obj = AbstractC1564Pa2.s0((String) it.next()).toString();
            if (AbstractC2396Xa2.o(obj, componentName.flattenToString()) || AbstractC2396Xa2.o(obj, componentName.flattenToShortString()) || AbstractC1564Pa2.l0(obj, '/', obj).equals(context.getPackageName())) {
                return true;
            }
        }
        return false;
    }

    public static boolean B(int i, String str, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && AbstractC1013Js2.r(str.charAt(i + 1)) != -1 && AbstractC1013Js2.r(str.charAt(i3)) != -1;
    }

    public static String C() {
        Object obj;
        String obj2;
        String str;
        InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
        long currentTimeMillis = System.currentTimeMillis();
        C3886ei c3886ei = MayaNotificationListener.T;
        synchronized (c3886ei) {
            try {
                ListIterator listIterator = c3886ei.listIterator(c3886ei.d());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    }
                    obj = listIterator.previous();
                    if (currentTimeMillis - ((MC2) obj).c <= 1800000) {
                        break;
                    }
                }
                MC2 mc2 = (MC2) obj;
                obj2 = (mc2 == null || (str = mc2.a) == null) ? null : AbstractC1564Pa2.s0(str).toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj2 == null || obj2.length() <= 0) {
            return null;
        }
        return obj2;
    }

    public static List D(int i, String str) {
        List m0;
        C3886ei c3886ei = MayaNotificationListener.T;
        synchronized (c3886ei) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = c3886ei.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (AbstractC1564Pa2.x(((MC2) next).a, str, true)) {
                        arrayList.add(next);
                    }
                }
                m0 = SK.m0(i, arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        return m0;
    }

    public static void E(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        if (obj.length() == 0) {
            return;
        }
        C3886ei c3886ei = MayaNotificationListener.V;
        synchronized (c3886ei) {
            c3886ei.h(new C1727Qp1(obj, Long.valueOf(System.currentTimeMillis())));
            while (true) {
                C3886ei c3886ei2 = MayaNotificationListener.V;
                if (c3886ei2.P > 20) {
                    c3886ei2.o();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [Ss, java.lang.Object] */
    public static String F(String str, int i, int i2, boolean z, int i3) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        int i5 = i;
        while (i5 < i2) {
            char charAt = str.charAt(i5);
            if (charAt == '%' || (charAt == '+' && z)) {
                ?? obj = new Object();
                obj.u0(i, str, i5);
                while (i5 < i2) {
                    int codePointAt = str.codePointAt(i5);
                    if (codePointAt != 37 || (i4 = i5 + 2) >= i2) {
                        if (codePointAt == 43 && z) {
                            obj.f0(32);
                            i5++;
                        }
                        obj.w0(codePointAt);
                        i5 += Character.charCount(codePointAt);
                    } else {
                        int r = AbstractC1013Js2.r(str.charAt(i5 + 1));
                        int r2 = AbstractC1013Js2.r(str.charAt(i4));
                        if (r != -1 && r2 != -1) {
                            obj.f0((r << 4) + r2);
                            i5 = Character.charCount(codePointAt) + i4;
                        }
                        obj.w0(codePointAt);
                        i5 += Character.charCount(codePointAt);
                    }
                }
                return obj.P();
            }
            i5++;
        }
        return str.substring(i, i2);
    }

    public static List G(List list, long j) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (j - ((C2400Xb2) obj).b <= 604800000) {
                arrayList.add(obj);
            }
        }
        return arrayList.size() <= 500 ? arrayList : SK.q0(arrayList.subList(arrayList.size() - 500, arrayList.size()));
    }

    public static byte[] H(byte[] bArr, int i, int i2) {
        if (bArr.length < 4 || i == i2 || i <= 0 || i2 <= 0) {
            return bArr;
        }
        int length = bArr.length / 2;
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        wrap.order(byteOrder).asShortBuffer().get(new short[length]);
        int max = Math.max(1, (int) Math.round((length * i2) / i));
        ByteBuffer order = ByteBuffer.allocate(max * 2).order(byteOrder);
        double d = max > 1 ? (length - 1) / (max - 1) : 0.0d;
        for (int i3 = 0; i3 < max; i3++) {
            double d2 = i3 * d;
            int i4 = (int) d2;
            int i5 = length - 1;
            if (i4 > i5) {
                i4 = i5;
            }
            int i6 = i4 + 1;
            if (i6 <= i5) {
                i5 = i6;
            }
            double d3 = d2 - i4;
            order.putShort((short) BU2.l((int) Math.round((r1[i5] * d3) + ((1 - d3) * r1[i4])), -32768, 32767));
        }
        return order.array();
    }

    public static String J(Context context, String str, String str2) {
        LinkedHashMap linkedHashMap = MayaNotificationListener.X;
        synchronized (linkedHashMap) {
            InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
            String h = h(str);
            if (h == null) {
                return null;
            }
            K31 k31 = (K31) linkedHashMap.get(h);
            if (k31 == null) {
                return null;
            }
            RemoteInput[] remoteInputs = k31.a.getRemoteInputs();
            if (remoteInputs == null) {
                return null;
            }
            try {
                Intent addFlags = new Intent().addFlags(268435456);
                Bundle bundle = new Bundle();
                for (RemoteInput remoteInput : remoteInputs) {
                    bundle.putCharSequence(remoteInput.getResultKey(), str2);
                }
                RemoteInput.addResultsToIntent(remoteInputs, addFlags, bundle);
                k31.a.actionIntent.send(context, 0, addFlags);
                E(str2);
                return h;
            } catch (Exception unused) {
                LinkedHashMap linkedHashMap2 = MayaNotificationListener.X;
                synchronized (linkedHashMap2) {
                    return null;
                }
            }
        }
    }

    public static String K(MC2 mc2) {
        return mc2.a + "\u0001" + mc2.b + "\u0001" + mc2.c;
    }

    public static String L(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        for (String str2 : TK.m("You:", "Aap:")) {
            if (AbstractC2396Xa2.u(obj, str2, true)) {
                return AbstractC1564Pa2.s0(AbstractC1564Pa2.A(str2.length(), obj)).toString();
            }
        }
        return obj;
    }

    public static ArrayList M(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int K = AbstractC1564Pa2.K(str, '&', i, false, 4);
            if (K == -1) {
                K = str.length();
            }
            int K2 = AbstractC1564Pa2.K(str, '=', i, false, 4);
            if (K2 == -1 || K2 > K) {
                arrayList.add(str.substring(i, K));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, K2));
                arrayList.add(str.substring(K2 + 1, K));
            }
            i = K + 1;
        }
        return arrayList;
    }

    public static final String c(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5 = -1;
        byte[] bArr3 = PublicSuffixDatabase.e;
        int length = bArr.length;
        int i6 = 0;
        while (i6 < length) {
            int i7 = (i6 + length) / 2;
            while (i7 > i5 && bArr[i7] != 10) {
                i7 += i5;
            }
            int i8 = i7 + 1;
            int i9 = 1;
            while (true) {
                i2 = i8 + i9;
                if (bArr[i2] == 10) {
                    break;
                }
                i9++;
            }
            int i10 = i2 - i8;
            int i11 = i;
            boolean z2 = false;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                if (z2) {
                    i3 = 46;
                    z = false;
                } else {
                    byte b = bArr2[i11][i12];
                    byte[] bArr4 = AbstractC1013Js2.a;
                    int i14 = b & 255;
                    z = z2;
                    i3 = i14;
                }
                byte b2 = bArr[i8 + i13];
                byte[] bArr5 = AbstractC1013Js2.a;
                i4 = i3 - (b2 & 255);
                if (i4 != 0) {
                    break;
                }
                i13++;
                i12++;
                if (i13 == i10) {
                    break;
                }
                if (bArr2[i11].length != i12) {
                    z2 = z;
                } else {
                    if (i11 == bArr2.length - 1) {
                        break;
                    }
                    i11++;
                    z2 = true;
                    i12 = -1;
                }
            }
            if (i4 >= 0) {
                if (i4 <= 0) {
                    int i15 = i10 - i13;
                    int length2 = bArr2[i11].length - i12;
                    int length3 = bArr2.length;
                    for (int i16 = i11 + 1; i16 < length3; i16++) {
                        length2 += bArr2[i16].length;
                    }
                    if (length2 >= i15) {
                        if (length2 <= i15) {
                            return new String(bArr, i8, i10, StandardCharsets.UTF_8);
                        }
                    }
                }
                i6 = i2 + 1;
                i5 = -1;
            }
            length = i7;
            i5 = -1;
        }
        return null;
    }

    public static final boolean d(C5173jq1 c5173jq1) {
        C5173jq1 c5173jq12 = C6796qK1.e;
        return !AbstractC2396Xa2.m(c5173jq1.b(), ".class", true);
    }

    public static final void e(MC2 mc2) {
        InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
        LinkedHashMap linkedHashMap = MayaNotificationListener.W;
        synchronized (linkedHashMap) {
            linkedHashMap.put(K(mc2), Long.valueOf(mc2.c));
            while (true) {
                LinkedHashMap linkedHashMap2 = MayaNotificationListener.W;
                if (linkedHashMap2.size() > 60) {
                    linkedHashMap2.remove(SK.J(linkedHashMap2.keySet()));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0067 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0556Fi1 f(Bundle bundle) {
        Parcelable parcelable;
        Uri uri;
        Icon icon;
        InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
        Parcelable[] parcelableArray = bundle.getParcelableArray("android.messages");
        Parcelable parcelable2 = parcelableArray != null ? (Parcelable) AbstractC6140ni.C(parcelableArray) : null;
        Bundle bundle2 = parcelable2 instanceof Bundle ? (Bundle) parcelable2 : null;
        if (bundle2 != null) {
            String string = bundle2.getString("type");
            if (string == null || !AbstractC2396Xa2.u(string, "image/", false)) {
                bundle2 = null;
            }
            if (bundle2 != null) {
                parcelable = bundle2.getParcelable("uri");
                uri = !(parcelable instanceof Uri) ? (Uri) parcelable : null;
                Parcelable parcelable3 = bundle.getParcelable("android.picture");
                Bitmap bitmap = !(parcelable3 instanceof Bitmap) ? (Bitmap) parcelable3 : null;
                if (Build.VERSION.SDK_INT >= 31) {
                    Parcelable parcelable4 = bundle.getParcelable("android.pictureIcon");
                    if (parcelable4 instanceof Icon) {
                        icon = (Icon) parcelable4;
                        if (uri != null && bitmap == null && icon == null) {
                            return null;
                        }
                        return new C0556Fi1(uri, bitmap, icon, 10);
                    }
                }
                icon = null;
                if (uri != null) {
                }
                return new C0556Fi1(uri, bitmap, icon, 10);
            }
        }
        parcelable = null;
        if (!(parcelable instanceof Uri)) {
        }
        Parcelable parcelable32 = bundle.getParcelable("android.picture");
        if (!(parcelable32 instanceof Bitmap)) {
        }
        if (Build.VERSION.SDK_INT >= 31) {
        }
        icon = null;
        if (uri != null) {
        }
        return new C0556Fi1(uri, bitmap, icon, 10);
    }

    public static final boolean g(MC2 mc2, long j) {
        boolean z;
        InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
        LinkedHashMap linkedHashMap = MayaNotificationListener.W;
        synchronized (linkedHashMap) {
            if (linkedHashMap.remove(K(mc2)) != null) {
                z = j - mc2.c < 60000;
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x025a A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String h(String str) {
        Object next;
        C7041rJ1 c7041rJ1;
        C7041rJ1 next2;
        C7041rJ1 next3;
        C6534pH1 c6534pH1 = AbstractC7291sJ1.a;
        Collection values = MayaNotificationListener.X.values();
        ArrayList arrayList = new ArrayList(UK.t(values, 10));
        Iterator it = values.iterator();
        while (it.hasNext()) {
            arrayList.add(((K31) it.next()).b);
        }
        long currentTimeMillis = System.currentTimeMillis();
        String a = AbstractC7291sJ1.a(str);
        if (a.length() != 0) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (true) {
                boolean hasNext = it2.hasNext();
                C6534pH1 c6534pH12 = AbstractC7291sJ1.a;
                if (!hasNext) {
                    break;
                }
                Object next4 = it2.next();
                if (AbstractC7291sJ1.a(((C7041rJ1) next4).a).equals(a)) {
                    arrayList2.add(next4);
                }
            }
            Iterator it3 = arrayList2.iterator();
            if (it3.hasNext()) {
                next = it3.next();
                if (it3.hasNext()) {
                    long j = ((C7041rJ1) next).d;
                    do {
                        Object next5 = it3.next();
                        long j2 = ((C7041rJ1) next5).d;
                        if (j < j2) {
                            next = next5;
                            j = j2;
                        }
                    } while (it3.hasNext());
                }
            } else {
                next = null;
            }
            c7041rJ1 = (C7041rJ1) next;
            if (c7041rJ1 == null) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    Object next6 = it4.next();
                    String a2 = AbstractC7291sJ1.a(((C7041rJ1) next6).b);
                    if (a.length() != 0 && a2.length() != 0) {
                        if (!a.equals(a2) && !AbstractC2396Xa2.s(a, " ", "", false).equals(AbstractC2396Xa2.s(a2, " ", "", false))) {
                            int i = 0;
                            while (true) {
                                if (i >= a.length()) {
                                    int i2 = 0;
                                    while (true) {
                                        if (i2 >= a2.length()) {
                                            StringBuilder sb = new StringBuilder();
                                            int length = a.length();
                                            for (int i3 = 0; i3 < length; i3++) {
                                                char charAt = a.charAt(i3);
                                                if (Character.isDigit(charAt)) {
                                                    sb.append(charAt);
                                                }
                                            }
                                            String sb2 = sb.toString();
                                            StringBuilder sb3 = new StringBuilder();
                                            int length2 = a2.length();
                                            for (int i4 = 0; i4 < length2; i4++) {
                                                char charAt2 = a2.charAt(i4);
                                                if (Character.isDigit(charAt2)) {
                                                    sb3.append(charAt2);
                                                }
                                            }
                                            String sb4 = sb3.toString();
                                            if (sb2.length() >= 7 && sb4.length() >= 7 && AbstractC1564Pa2.q0(10, sb2).equals(AbstractC1564Pa2.q0(10, sb4))) {
                                            }
                                        } else {
                                            if (Character.isLetter(a2.charAt(i2))) {
                                                break;
                                            }
                                            i2++;
                                        }
                                    }
                                } else {
                                    if (Character.isLetter(a.charAt(i))) {
                                        break;
                                    }
                                    i++;
                                }
                            }
                        }
                        arrayList3.add(next6);
                    }
                }
                Iterator it5 = arrayList3.iterator();
                if (it5.hasNext()) {
                    next2 = it5.next();
                    if (it5.hasNext()) {
                        long j3 = ((C7041rJ1) next2).d;
                        do {
                            Object next7 = it5.next();
                            long j4 = ((C7041rJ1) next7).d;
                            next2 = next2;
                            if (j3 < j4) {
                                next2 = next7;
                                j3 = j4;
                            }
                        } while (it5.hasNext());
                    }
                } else {
                    next2 = 0;
                }
                c7041rJ1 = next2;
                if (c7041rJ1 == null) {
                    if (a.length() >= 2) {
                        List d0 = AbstractC1564Pa2.d0(a, new char[]{' '}, 0, 6);
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it6 = arrayList.iterator();
                        while (it6.hasNext()) {
                            Object next8 = it6.next();
                            C7041rJ1 c7041rJ12 = (C7041rJ1) next8;
                            if (!c7041rJ12.c && currentTimeMillis - c7041rJ12.d <= 1800000 && AbstractC1564Pa2.d0(AbstractC7291sJ1.a(c7041rJ12.b), new char[]{' '}, 0, 6).containsAll(d0)) {
                                arrayList4.add(next8);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList(UK.t(arrayList4, 10));
                        Iterator it7 = arrayList4.iterator();
                        while (it7.hasNext()) {
                            arrayList5.add(AbstractC7291sJ1.a(((C7041rJ1) it7.next()).b));
                        }
                        if (SK.E(arrayList5).size() == 1) {
                            Iterator it8 = arrayList4.iterator();
                            if (it8.hasNext()) {
                                next3 = it8.next();
                                if (it8.hasNext()) {
                                    long j5 = ((C7041rJ1) next3).d;
                                    do {
                                        Object next9 = it8.next();
                                        long j6 = ((C7041rJ1) next9).d;
                                        next3 = next3;
                                        if (j5 < j6) {
                                            next3 = next9;
                                            j5 = j6;
                                        }
                                    } while (it8.hasNext());
                                }
                            } else {
                                next3 = 0;
                            }
                            c7041rJ1 = next3;
                        }
                    }
                }
            }
            if (c7041rJ1 == null) {
                return c7041rJ1.a;
            }
            return null;
        }
        c7041rJ1 = null;
        if (c7041rJ1 == null) {
        }
    }

    public static J31 j(InterfaceC0543Ff0 interfaceC0543Ff0) {
        StatusBarNotification[] statusBarNotificationArr;
        Notification notification;
        String packageName;
        CharSequence charSequence;
        String obj;
        MayaNotificationListener mayaNotificationListener = MayaNotificationListener.Y;
        if (mayaNotificationListener != null) {
            if (!MayaNotificationListener.Z) {
                mayaNotificationListener = null;
            }
            if (mayaNotificationListener != null) {
                try {
                    statusBarNotificationArr = mayaNotificationListener.getActiveNotifications();
                } catch (Throwable unused) {
                    statusBarNotificationArr = null;
                }
                if (statusBarNotificationArr == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int i = 0;
                for (StatusBarNotification statusBarNotification : statusBarNotificationArr) {
                    if (statusBarNotification != null) {
                        try {
                            notification = statusBarNotification.getNotification();
                        } catch (Throwable unused2) {
                        }
                    } else {
                        notification = null;
                    }
                    if (notification != null && TX2.b(notification.category, "call") && (packageName = statusBarNotification.getPackageName()) != null && !packageName.equals(mayaNotificationListener.getPackageName())) {
                        if (((Boolean) interfaceC0543Ff0.l(packageName)).booleanValue()) {
                            i++;
                            Notification.Action[] actionArr = notification.actions;
                            if (actionArr != null) {
                                int length = actionArr.length;
                                for (int i2 = 0; i2 < length; i2++) {
                                    Notification.Action action = actionArr[i2];
                                    String obj2 = (action == null || (charSequence = action.title) == null || (obj = charSequence.toString()) == null) ? null : AbstractC1564Pa2.s0(obj).toString();
                                    if (obj2 == null) {
                                        obj2 = "";
                                    }
                                    if (obj2.length() > 0) {
                                        arrayList.add(new I31(obj2, action.actionIntent));
                                    }
                                }
                            }
                        } else {
                            linkedHashSet.add(packageName);
                        }
                    }
                }
                return new J31(i, arrayList, SK.q0(linkedHashSet));
            }
        }
        return null;
    }

    public static boolean k(String str) {
        Notification.Action action;
        RemoteInput[] remoteInputs;
        LinkedHashMap linkedHashMap = MayaNotificationListener.X;
        synchronized (linkedHashMap) {
            InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
            String h = h(str);
            boolean z = false;
            if (h == null) {
                return false;
            }
            K31 k31 = (K31) linkedHashMap.get(h);
            if (k31 != null && (action = k31.a) != null && (remoteInputs = action.getRemoteInputs()) != null) {
                if (!(remoteInputs.length == 0)) {
                    z = true;
                }
            }
            return z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [Ss, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [Ss] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static String l(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i3) {
        int i4 = 0;
        int i5 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z5 = (i3 & 8) != 0 ? false : z;
        boolean z6 = (i3 & 16) != 0 ? false : z2;
        boolean z7 = (i3 & 32) != 0 ? false : z3;
        boolean z8 = (i3 & 64) != 0 ? false : z4;
        int i6 = i5;
        while (i6 < length) {
            int codePointAt = str.codePointAt(i6);
            int i7 = 32;
            int i8 = 43;
            if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= 128 && !z8) || AbstractC1564Pa2.y(str2, (char) codePointAt) || ((codePointAt == 37 && (!z5 || (z6 && !B(i6, str, length)))) || (codePointAt == 43 && z7)))) {
                ?? obj = new Object();
                obj.u0(i5, str, i6);
                ?? r2 = 0;
                while (i6 < length) {
                    int codePointAt2 = str.codePointAt(i6);
                    if (!z5 || (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12 && codePointAt2 != 13)) {
                        if (codePointAt2 == i8 && z7) {
                            String str3 = z5 ? "+" : "%2B";
                            obj.u0(i4, str3, str3.length());
                        } else {
                            if (codePointAt2 >= i7 && codePointAt2 != 127) {
                                if ((codePointAt2 < 128 || z8) && !AbstractC1564Pa2.y(str2, (char) codePointAt2) && (codePointAt2 != 37 || (z5 && (!z6 || B(i6, str, length))))) {
                                    obj.w0(codePointAt2);
                                    i6 += Character.charCount(codePointAt2);
                                    i4 = 0;
                                    i7 = 32;
                                    i8 = 43;
                                    r2 = r2;
                                }
                            }
                            if (r2 == 0) {
                                r2 = new Object();
                            }
                            r2.w0(codePointAt2);
                            while (!r2.K()) {
                                byte readByte = r2.readByte();
                                obj.f0(37);
                                char[] cArr = C1414Np0.k;
                                obj.f0(cArr[((readByte & 255) >> 4) & 15]);
                                obj.f0(cArr[readByte & 15]);
                            }
                            i6 += Character.charCount(codePointAt2);
                            i4 = 0;
                            i7 = 32;
                            i8 = 43;
                            r2 = r2;
                        }
                    }
                    i6 += Character.charCount(codePointAt2);
                    i4 = 0;
                    i7 = 32;
                    i8 = 43;
                    r2 = r2;
                }
                return obj.P();
            }
            i6 += Character.charCount(codePointAt);
        }
        return str.substring(i5, length);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /* JADX WARN: Type inference failed for: r10v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri m(File file, C1476Oe2 c1476Oe2) {
        Uri uri;
        int i;
        ContentResolver contentResolver = (ContentResolver) c1476Oe2.O;
        Objects.requireNonNull(contentResolver);
        ContentValues contentValues = (ContentValues) c1476Oe2.Q;
        ContentValues contentValues2 = contentValues != null ? new ContentValues(contentValues) : new ContentValues();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            contentValues2.put("is_pending", (Integer) 1);
        }
        try {
            try {
                uri = contentResolver.insert((Uri) c1476Oe2.P, contentValues2);
                try {
                    if (uri == null) {
                        throw new C4182ft0(1, "Failed to insert a MediaStore URI.", null);
                    }
                    n(file, uri, contentResolver);
                    if (i2 >= 29) {
                        ContentValues contentValues3 = new ContentValues();
                        if (i2 >= 29) {
                            contentValues3.put("is_pending", (Integer) 0);
                        }
                        contentResolver.update(uri, contentValues3, null, null);
                    }
                    return uri;
                } catch (IOException e) {
                    e = e;
                    throw new C4182ft0(1, "Failed to write to MediaStore URI: " + uri, e);
                } catch (SecurityException e2) {
                    e = e2;
                    throw new C4182ft0(1, "Failed to write to MediaStore URI: " + uri, e);
                }
            } catch (Throwable th) {
                th = th;
                if (c1476Oe2 != 0 && (i = Build.VERSION.SDK_INT) >= 29) {
                    ContentValues contentValues4 = new ContentValues();
                    if (i >= 29) {
                        contentValues4.put("is_pending", (Integer) 0);
                    }
                    contentResolver.update(c1476Oe2, contentValues4, null, null);
                }
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            uri = null;
            throw new C4182ft0(1, "Failed to write to MediaStore URI: " + uri, e);
        } catch (SecurityException e4) {
            e = e4;
            uri = null;
            throw new C4182ft0(1, "Failed to write to MediaStore URI: " + uri, e);
        } catch (Throwable th2) {
            th = th2;
            c1476Oe2 = 0;
            if (c1476Oe2 != 0) {
                ContentValues contentValues42 = new ContentValues();
                if (i >= 29) {
                }
                contentResolver.update(c1476Oe2, contentValues42, null, null);
            }
            throw th;
        }
    }

    public static void n(File file, Uri uri, ContentResolver contentResolver) {
        OutputStream openOutputStream = contentResolver.openOutputStream(uri);
        try {
            if (openOutputStream == null) {
                throw new FileNotFoundException(uri + " cannot be resolved.");
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read <= 0) {
                        fileInputStream.close();
                        openOutputStream.close();
                        return;
                    }
                    openOutputStream.write(bArr, 0, read);
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (openOutputStream != null) {
                try {
                    openOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    public static ArrayList o(JSONArray jSONArray) {
        C9204zy0 v = BU2.v(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        C8954yy0 it = v.iterator();
        while (it.P) {
            JSONObject optJSONObject = jSONArray.optJSONObject(it.a());
            Object obj = null;
            if (optJSONObject != null) {
                long optLong = optJSONObject.optLong("id");
                C3160bo0 c3160bo0 = EnumC8561xO1.O;
                String optString = optJSONObject.optString("kind");
                c3160bo0.getClass();
                Iterator it2 = EnumC8561xO1.S.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (TX2.b(((EnumC8561xO1) next).N, optString)) {
                        obj = next;
                        break;
                    }
                }
                EnumC8561xO1 enumC8561xO1 = (EnumC8561xO1) obj;
                if (enumC8561xO1 == null) {
                    enumC8561xO1 = EnumC8561xO1.P;
                }
                obj = new C8811yO1(optLong, enumC8561xO1, optJSONObject.optString("text"), optJSONObject.optLong("dueAt"), optJSONObject.optLong("repeatMinutes"), optJSONObject.optLong("createdAt"), optJSONObject.optLong("lastRunAt"), optJSONObject.optInt("runs"), optJSONObject.optString("lastOutcome"), optJSONObject.optLong("owedAt"), optJSONObject.optLong("startedAt"), optJSONObject.optLong("deferredAt"), optJSONObject.optBoolean("active", true), optJSONObject.optBoolean("ownerProof", false), optJSONObject.optBoolean("unlockConsent", false));
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static C7041rJ1 p(String str) {
        C7041rJ1 c7041rJ1;
        K31 k31;
        LinkedHashMap linkedHashMap = MayaNotificationListener.X;
        synchronized (linkedHashMap) {
            InterfaceC0543Ff0 interfaceC0543Ff0 = MayaNotificationListener.N;
            String h = h(str);
            c7041rJ1 = null;
            if (h != null && (k31 = (K31) linkedHashMap.get(h)) != null) {
                c7041rJ1 = k31.b;
            }
        }
        return c7041rJ1;
    }

    public static JSONArray q(List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C8811yO1 c8811yO1 = (C8811yO1) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", c8811yO1.a);
            jSONObject.put("kind", c8811yO1.b.N);
            jSONObject.put("text", c8811yO1.c);
            jSONObject.put("dueAt", c8811yO1.d);
            jSONObject.put("repeatMinutes", c8811yO1.e);
            jSONObject.put("createdAt", c8811yO1.f);
            jSONObject.put("lastRunAt", c8811yO1.g);
            jSONObject.put("runs", c8811yO1.h);
            jSONObject.put("lastOutcome", c8811yO1.i);
            jSONObject.put("owedAt", c8811yO1.j);
            jSONObject.put("startedAt", c8811yO1.k);
            jSONObject.put("deferredAt", c8811yO1.l);
            jSONObject.put("active", c8811yO1.m);
            jSONObject.put("ownerProof", c8811yO1.n);
            jSONObject.put("unlockConsent", c8811yO1.o);
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    public static void r(Context context) {
        MayaNotificationListener mayaNotificationListener = MayaNotificationListener.Y;
        if (mayaNotificationListener != null) {
            if (!MayaNotificationListener.Z) {
                mayaNotificationListener = null;
            }
            if (mayaNotificationListener != null) {
                mayaNotificationListener.c();
                return;
            }
        }
        if (A(context)) {
            try {
                NotificationListenerService.requestRebind(new ComponentName(context.getApplicationContext(), (Class<?>) MayaNotificationListener.class));
            } catch (Throwable unused) {
            }
        }
    }

    public static String s(List list) {
        return list.isEmpty() ? "No recent WhatsApp messages captured." : SK.R(list, "\n", null, null, new C7147rk(new SimpleDateFormat("HH:mm", Locale.getDefault()), 1), 30);
    }

    public static ArrayList t(String str) {
        Object rk1;
        try {
            rk1 = new JSONObject(str).getJSONArray("entries");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        JSONArray jSONArray = (JSONArray) rk1;
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            if (optJSONObject != null) {
                long optLong = optJSONObject.optLong("at");
                String optString = optJSONObject.optString("outcome");
                if (optLong > 0 && optString.length() != 0) {
                    arrayList.add(new C2400Xb2(optJSONObject.optLong("id", optLong), optLong, optJSONObject.optString("chat"), optJSONObject.optString("kind"), optJSONObject.optBoolean("owner"), optJSONObject.optString("note"), optString));
                }
            }
        }
        return arrayList;
    }

    public static boolean z(Context context) {
        return (MayaNotificationListener.Z && MayaNotificationListener.Y != null) || A(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0083, code lost:
    
        if (r9 == null) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object I(Context context, String str, String str2, EnumC2336Wl2 enumC2336Wl2, CS cs) {
        C0788Ho1 c0788Ho1;
        int i;
        Iterator it;
        QY1 qy1;
        Object rk1;
        if (cs instanceof C0788Ho1) {
            c0788Ho1 = (C0788Ho1) cs;
            int i2 = c0788Ho1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0788Ho1.W = i2 - Integer.MIN_VALUE;
                Object obj = c0788Ho1.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0788Ho1.W;
                if (i != 0) {
                    LX2.c(obj);
                    C6656pm c6656pm = C6656pm.a;
                    c0788Ho1.getClass();
                    c0788Ho1.Q = context;
                    c0788Ho1.R = str;
                    c0788Ho1.S = str2;
                    c0788Ho1.T = enumC2336Wl2;
                    c0788Ho1.W = 1;
                    obj = c6656pm.a(context, c0788Ho1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    enumC2336Wl2 = c0788Ho1.T;
                    str2 = c0788Ho1.S;
                    str = c0788Ho1.R;
                    context = c0788Ho1.Q;
                    LX2.c(obj);
                }
                List list = (List) obj;
                C4905im c4905im = C4905im.a;
                it = C4905im.c(list, str, str2, enumC2336Wl2).iterator();
                while (true) {
                    if (it.hasNext()) {
                        qy1 = null;
                        break;
                    }
                    C6906qm c6906qm = (C6906qm) it.next();
                    LinkedHashSet d = AbstractC0570Fm.d(context, c6906qm);
                    if (AbstractC0570Fm.e(d)) {
                        qy1 = new QY1(c6906qm, d);
                        break;
                    }
                }
                if (str != null) {
                    if (AbstractC2396Xa2.p(str)) {
                        str = null;
                    }
                }
                str = "(default)";
                String lowerCase = enumC2336Wl2.name().toLowerCase(Locale.ROOT);
                if (qy1 != null) {
                    File file = W5.a;
                    int size = list.size();
                    StringBuilder o = AbstractC8195vw.o("AVATAR overlay -> orb: nobody to show wanted=", str, " persona=", str2, " tier=");
                    o.append(lowerCase);
                    o.append(" catalog=");
                    o.append(size);
                    W5.c(o.toString());
                } else {
                    try {
                        rk1 = AbstractC0470En.c(context);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Object obj2 = EnumC0366Dn.Q;
                    if (rk1 instanceof RK1) {
                        rk1 = obj2;
                    }
                    EnumC0366Dn enumC0366Dn = (EnumC0366Dn) rk1;
                    String concat = enumC0366Dn == EnumC0366Dn.N ? "" : " bg_start=".concat(enumC0366Dn.name().toLowerCase(Locale.ROOT));
                    File file2 = W5.a;
                    String str3 = qy1.a.a;
                    int size2 = qy1.b.size();
                    StringBuilder o2 = AbstractC8195vw.o("AVATAR overlay shown=", str3, " wanted=", str, " clips=");
                    AbstractC8195vw.t(size2, " persona=", str2, " tier=", o2);
                    AbstractC8195vw.z(o2, lowerCase, concat);
                }
                return qy1;
            }
        }
        c0788Ho1 = new C0788Ho1(this, cs);
        Object obj3 = c0788Ho1.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0788Ho1.W;
        if (i != 0) {
        }
        List list2 = (List) obj3;
        C4905im c4905im2 = C4905im.a;
        it = C4905im.c(list2, str, str2, enumC2336Wl2).iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        if (str != null) {
        }
        str = "(default)";
        String lowerCase2 = enumC2336Wl2.name().toLowerCase(Locale.ROOT);
        if (qy1 != null) {
        }
        return qy1;
    }

    @Override // defpackage.FB1
    public void a(DB1 db1) {
    }

    @Override // defpackage.CT
    public Object b(BT bt) {
        throw bt;
    }

    @Override // defpackage.TD1
    public Object get() {
        return new C5182js2(1);
    }

    @Override // defpackage.InterfaceC4551hM
    public Object i(OK1 ok1) {
        switch (this.N) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new C7363sb1(0, (byte) 0);
            default:
                return new RI1(ok1.f(C7562tO2.class));
        }
    }

    public C6029nG0 u(Context context) {
        C6029nG0 c6029nG0 = C6029nG0.j;
        if (c6029nG0 == null) {
            synchronized (this) {
                c6029nG0 = C6029nG0.j;
                if (c6029nG0 == null) {
                    c6029nG0 = new C6029nG0(context.getApplicationContext());
                    C6029nG0.j = c6029nG0;
                }
            }
        }
        return c6029nG0;
    }

    public C3534dI1 v(Context context) {
        C3534dI1 c3534dI1 = C3534dI1.Y;
        if (c3534dI1 == null) {
            synchronized (this) {
                c3534dI1 = C3534dI1.Y;
                if (c3534dI1 == null) {
                    c3534dI1 = new C3534dI1(context.getApplicationContext());
                    C3534dI1.Y = c3534dI1;
                }
            }
        }
        return c3534dI1;
    }

    public C9061zO1 w(Context context) {
        C9061zO1 c9061zO1 = C9061zO1.f;
        if (c9061zO1 == null) {
            synchronized (this) {
                c9061zO1 = C9061zO1.f;
                if (c9061zO1 == null) {
                    c9061zO1 = new C9061zO1(context.getApplicationContext());
                    C9061zO1.f = c9061zO1;
                }
            }
        }
        return c9061zO1;
    }

    public C2608Zb2 x(Context context) {
        C2608Zb2 c2608Zb2 = C2608Zb2.g;
        if (c2608Zb2 == null) {
            synchronized (this) {
                c2608Zb2 = C2608Zb2.g;
                if (c2608Zb2 == null) {
                    c2608Zb2 = new C2608Zb2(new File(context.getApplicationContext().getFilesDir(), "support_log.json"));
                    C2608Zb2.g = c2608Zb2;
                }
            }
        }
        return c2608Zb2;
    }

    public C5671lp2 y(Context context) {
        C5671lp2 c5671lp2 = C5671lp2.h;
        if (c5671lp2 == null) {
            synchronized (this) {
                c5671lp2 = C5671lp2.h;
                if (c5671lp2 == null) {
                    c5671lp2 = new C5671lp2(context.getApplicationContext());
                    C5671lp2.h = c5671lp2;
                }
            }
        }
        return c5671lp2;
    }
}
